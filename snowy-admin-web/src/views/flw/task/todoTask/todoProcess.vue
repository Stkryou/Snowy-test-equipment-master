<template>
	<xn-form-container
		title="审批流程"
		:width="drawerWidth"
		v-model:open="visible"
		:destroy-on-close="true"
		:bodyStyle="{ 'padding-top': '0px' }"
		@close="onClose"
		:push="false"
	>
		<a-spin :spinning="spinning">
			<a-tabs v-model:activeKey="activeKey">
				<a-tab-pane key="flowForm" tab="表单">
					<snowy-form-build
						v-if="formType === 'DESIGN'"
						ref="formBuild"
						:value="initiatorFormJson"
						:outputString="false"
						:config="formConfig"
						:app-data="sysConfig.LISENSE_CODE"
					/>
					<component
						v-else-if="formType === 'DEFINE'"
						ref="customFormRef"
						:is="customFormsLayouts"
						:value="initiatorDataJson"
						:modelId="recordData.modelId"
					/>
					<div v-else>
						<a-empty :image="Empty.PRESENTED_IMAGE_SIMPLE" description="流程表单类型不正确，请联系管理员重置流程。" />
					</div>
				</a-tab-pane>
				<a-tab-pane key="flowChart" tab="流程图">
					<flow-chart
						v-model="initiatorModelJson"
						:currentActivityId="recordData.taskDefinitionKey"
						:selector-api-function="selectorApiFunction"
					/>
				</a-tab-pane>
				<a-tab-pane key="flowTurnRecord" tab="流转记录">
					<timeline-form :commentList="commentList" />
				</a-tab-pane>
			</a-tabs>
		</a-spin>

		<template #footer v-if="activeKey === 'flowForm' || buttonInfo.length === 0">
			<a-spin :spinning="buttonSpinning">
				<span v-for="button in buttonInfo" :key="button.key">
					<a-button
						style="margin-left: 8px"
						:type="button.type !== 'danger' ? button.type : undefined"
						:danger="button.type === 'danger'"
						@click="buttonClick(button.key)"
						v-if="button.value === 'SHOW'"
					>
						<template #icon>
							<component :is="button.icon" />
						</template>
						{{ button.label }}
					</a-button>
				</span>
			</a-spin>
		</template>
		<pass-reject-form ref="passRejectFormRef" @ok="passRejectFormOk" />
		<task-turn-form ref="taskTurnFormRef" @successful="onClose()" />
		<task-back-form ref="taskBackFormRef" @successful="onClose()" />
		<task-jump-form ref="taskJumpFormRef" @successful="onClose()" />
		<task-add-sign-form ref="taskAddSignFormRef" @successful="onClose()" />
		<xn-print-out ref="printOutRef" />
	</xn-form-container>
</template>

<script setup name="todoProcess">
	import { message, Empty } from 'ant-design-vue'
	import { isEmpty } from 'lodash-es'
	import taskApi from '@/api/flw/taskApi'
	import userCenterApi from '@/api/sys/userCenterApi'
	import fileApi from '@/api/dev/fileApi'
	import FlowChart from '@/components/XnWorkflow/chart/index.vue'
	import workFlowUtils from '@/components/XnWorkflow/core/index'
	import TimelineForm from '../../process/timelineForm.vue'
	import PassRejectForm from './passRejectForm.vue'
	import TaskTurnForm from './taskTurnForm.vue'
	import TaskBackForm from './taskBackForm.vue'
	import TaskJumpForm from './taskJumpForm.vue'
	import TaskAddSignForm from './taskAddSignForm.vue'
	import { loadComponent } from '@/components/XnWorkflow/customForm'
	import tool from '@/utils/tool'
	import sysConfig from '@/config/index'
	import { commonTaskApiFunction } from '@/views/flw/task/common/taskApiFunction'

	const customFormRef = ref()
	const customFormsLayouts = ref()
	// 选中的tab
	const activeKey = ref('flowForm')
	// 整体界面loading
	const spinning = ref(false)
	// 这个界面三个标签界面的值
	const initiatorModelJson = ref({})
	const initiatorFormJson = ref([])
	const initiatorDataJson = ref()
	const commentList = ref([])

	const formBuild = ref()
	// 默认是关闭状态
	const visible = ref(false)
	const emit = defineEmits({ successful: null })

	const recordData = ref({})
	const formData = ref({})
	const formType = ref()
	const buttonInfo = ref()
	const buttonSpinning = ref(false)
	const passRejectFormRef = ref()
	const taskTurnFormRef = ref()
	const taskBackFormRef = ref()
	const taskJumpFormRef = ref()
	const taskAddSignFormRef = ref()
	const fieldHideData = ref({})
	const printOutRef = ref()
	const writeDataTable = ref()
	// 自动获取宽度，默认获取浏览器的宽度的90%
	const drawerWidth = (window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth) * 0.5
	const token = tool.data.get('TOKEN')
	const formConfig = ref({
		uploadFileHeaders: { token: token }, // 上传文件请求头部
		uploadImageHeaders: { token: token }, // 上传图片请求头部
		getOrgTree: (param) => {
			return taskApi.taskOrgTreeSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		},
		getUserPage: (param) => {
			return taskApi.taskUserSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		},
		getOrgPage: (param) => {
			return taskApi.taskOrgSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		},
		getPosPage: (param) => {
			return taskApi.taskPositionSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		},
		getRolePage: (param) => {
			return taskApi.taskRoleSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		},
		getUserDetail: (param) => {
			if (isEmpty(param)) {
				return Promise.resolve([])
			}
			const searchParam = {
				idList: param
			}
			return userCenterApi.userCenterGetUserListByIdList(searchParam).then((data) => {
				return Promise.resolve(data)
			})
		},
		getFileDetail: (param) => {
			if (isEmpty(param)) {
				return Promise.resolve([])
			}
			const searchParam = {
				urlList: param
			}
			return fileApi.fileGetFileListByUrlList(searchParam).then((data) => {
				return Promise.resolve(data)
			})
		},
		getOrgDetail: (param) => {
			if (isEmpty(param)) {
				return Promise.resolve([])
			}
			const searchParam = {
				idList: param
			}
			return userCenterApi.userCenterGetOrgListByIdList(searchParam).then((data) => {
				return Promise.resolve(data)
			})
		},
		getPositionDetail: (param) => {
			if (isEmpty(param)) {
				return Promise.resolve([])
			}
			const searchParam = {
				idList: param
			}
			return userCenterApi.userCenterGetPositionListByIdList(searchParam).then((data) => {
				return Promise.resolve(data)
			})
		},
		getRoleDetail: (param) => {
			if (isEmpty(param)) {
				return Promise.resolve([])
			}
			const searchParam = {
				idList: param
			}
			return userCenterApi.userCenterGetRoleListByIdList(searchParam).then((data) => {
				return Promise.resolve(data)
			})
		}
	})
	// 流程图所需要的API接口
	const selectorApiFunction = {
		processDetailApi: (param) => {
			return taskApi.taskModelDetail(param).then((data) => {
				return Promise.resolve(data)
			})
		}
	}
	// 合并共用的
	Object.assign(selectorApiFunction, commonTaskApiFunction)
	// 打开抽屉
	const onOpen = (id) => {
		// 获取此界面的值
		const param = {
			id: id
		}
		spinning.value = true
		taskApi
			.taskDetail(param)
			.then((data) => {
				// 缓存一条记录
				recordData.value = data
				formType.value = data.formType
				writeDataTable.value = data.writeDataTable || 'YES'
				commentList.value = data.commentList
				if (!data.initiatorDataJson) {
					message.warning('此流程表单无任何数据，无法办理，请联系管理员！')
					return
				}
				// 设置模型，等上面这个方法走完，再执行这个
				initiatorModelJson.value = workFlowUtils.coalesceDataListChildNode(
					JSON.parse(data.initiatorModelJson),
					data.commentList
				)
				// 取节点（用到按钮权限跟字段），并且给节点set一个json，也就是我们的审批记录
				const childNode = workFlowUtils.getChildNode(initiatorModelJson.value, data.taskDefinitionKey, data.commentList)
				// 给按钮赋值，这里就不管按钮了，界面上循环展示就行
				buttonInfo.value = childNode.properties.buttonInfo
				formData.value = data.initiatorDataJson
				if (data.formType === 'DESIGN') {
					// 设置表单 并且 处理显示字段
					initiatorFormJson.value = workFlowUtils.convSettingsField(
						JSON.parse(data.initiatorFormJson),
						childNode.properties.fieldInfo
					)
					const formBuildData = workFlowUtils.getFormDesignData(data.initiatorDataJson, writeDataTable.value)
					nextTick(() => {
						// 为了解决审批时某个字段被隐藏了，下一步就看不到的问题，这里进行处理
						fieldHideData.value = workFlowUtils.fieldHideDataRetain(formBuildData, childNode.properties.fieldInfo)
						// 设置表单参数
						formBuild.value.setData(formBuildData)
					})
				} else if (data.formType === 'DEFINE') {
					if (!childNode.properties.formInfo) {
						message.warning('该节点未配置表单，请联系管理员')
						return
					}
					const userTaskForm = childNode.properties.formInfo.find((f) => f.key === 'FORM_URL').value
					customFormsLayouts.value = loadComponent(userTaskForm)
					initiatorDataJson.value = JSON.parse(data.initiatorDataJson)
				}
			})
			.finally(() => {
				spinning.value = false
			})
		visible.value = true
	}
	// 关闭抽屉
	const onClose = () => {
		emit('successful')
		activeKey.value = 'flowForm'
		fieldHideData.value = {}
		formData.value = {}
		initiatorFormJson.value = []
		writeDataTable.value = ''
		visible.value = false
	}
	const buttonType = ref()
	// 点击按钮
	const buttonClick = (key) => {
		buttonType.value = key
		if (key === 'PASS' || key === 'SUBMIT' || key === 'REJECT' || key === 'SAVE') {
			getDataValue()
		} else if (key === 'BACK') {
			const childNode = workFlowUtils.getChildNode(
				initiatorModelJson.value,
				recordData.value.taskDefinitionKey,
				commentList.value
			)
			taskBackFormRef.value.onOpen(
				recordData.value,
				formData.value,
				initiatorModelJson.value.properties.configInfo.processEnableCommentRequired,
				childNode
			)
		} else if (key === 'ADD_SIGN') {
			taskAddSignFormRef.value.onOpen(
				recordData.value,
				initiatorModelJson.value.properties.configInfo.processEnableCommentRequired
			)
		} else if (key === 'PRINT') {
			// 获得打印模板
			const printTemplateId = initiatorModelJson.value.properties.configInfo.processPrintTemplateId
			if (isEmpty(printTemplateId)) {
				message.warning('未配置打印模板')
				return
			}
			if (typeof formData.value === 'object') {
				printOutRef.value.onPrint(printTemplateId, formData.value)
			} else {
				printOutRef.value.onPrint(printTemplateId, JSON.parse(formData.value))
			}
		} else if (key === 'JUMP') {
			taskJumpFormRef.value.onOpen(
				recordData.value,
				formData.value,
				initiatorModelJson.value.properties.configInfo.processEnableCommentRequired
			)
		} else if (key === 'TURN') {
			taskTurnFormRef.value.onOpen(
				recordData.value,
				initiatorModelJson.value.properties.configInfo.processEnableCommentRequired
			)
		}
	}
	// 同意或拒绝
	const getDataValue = () => {
		if (formType.value === 'DESIGN') {
			formBuild.value.getData().then((value) => {
				// 如果设计表单在进行中，设置了隐藏，我们将其隐藏的值缓存下来合并掉
				value = workFlowUtils.fieldShowDataRetain(writeDataTable.value, fieldHideData.value, value)
				submitCommon(value)
			})
		} else {
			customFormRef.value.getData().then((values) => {
				submitCommon(values)
			})
		}
	}
	// 共用提交中转
	const submitCommon = (values) => {
		formData.value = values
		// 如果是重新提交，不弹框
		if (buttonType.value === 'SUBMIT') {
			const params = {
				id: recordData.value.taskId,
				dataJson: JSON.stringify(values)
			}
			buttonSpinning.value = true
			taskApi
				.taskAdjust(params)
				.then(() => {
					setData(formData.value)
					onClose()
				})
				.finally(() => {
					buttonSpinning.value = false
				})
		} else if (buttonType.value === 'SAVE') {
			const params = {
				id: recordData.value.taskId,
				dataJson: JSON.stringify(values)
			}
			buttonSpinning.value = true
			taskApi
				.taskSave(params)
				.then((data) => {
					message.success('操作成功')
					setData(formData.value)
					onClose()
				})
				.finally(() => {
					buttonSpinning.value = false
				})
		} else {
			// 取节点（用到按钮权限跟字段），并且给节点set一个json，也就是我们的审批记录
			const childNode = workFlowUtils.getChildNode(
				initiatorModelJson.value,
				recordData.value.taskDefinitionKey,
				undefined
			)
			// 剩下就是同意、拒绝 弹出底部抽屉，进行填写同意意见
			passRejectFormRef.value.onOpen(
				buttonType.value,
				initiatorModelJson.value.properties.configInfo.processEnableCommentRequired,
				childNode,
				recordData.value.taskId,
				values
			)
		}
	}
	// 意见框返回，并调用接口，返回数据
	const passRejectFormOk = (value) => {
		value.id = recordData.value.taskId
		value.dataJson = JSON.stringify(formData.value)
		const param = [value]
		buttonSpinning.value = true
		// 同意
		if (buttonType.value === 'PASS') {
			taskApi
				.taskPass(param)
				.then(() => {
					setData(formData.value)
					onClose()
				})
				.finally(() => {
					buttonSpinning.value = false
				})
		}
		// 拒绝
		if (buttonType.value === 'REJECT') {
			taskApi
				.taskReject(param)
				.then(() => {
					setData(formData.value)
					onClose()
				})
				.finally(() => {
					buttonSpinning.value = false
				})
		}
	}
	// 往自定义表单输送数据
	const setData = (formData) => {
		// 只有在自定义表单下，才有dom，才能发送数据，否则会弹出框不提交，表单数据却提交了
		if (formType.value !== 'DESIGN') {
			customFormRef.value.setData(formData)
		}
	}
	// 调用这个函数将子组件的一些数据和方法暴露出去
	defineExpose({
		onOpen
	})
</script>
