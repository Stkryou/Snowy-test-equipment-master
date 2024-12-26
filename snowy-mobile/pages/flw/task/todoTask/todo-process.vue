<template>
	<view>
		<tui-tabs :top="0" :isFixed="true" :tabs="[{name:'表单'}, {name: '流转记录'}]" :currentTab="curView" @change="(e) => {
				if (curView != e.index) {
					curView = e.index
				}
			}"></tui-tabs>
		<view class="snowy-page" style="margin-top: 80rpx;">
			<view v-show="curView === 0" class="snowy-form">
				<view v-if="formType === 'DESIGN'">
					<snowy-form-build ref="formBuildRef" :fieldConfigs="fieldConfigs" v-model:formData="formBuildData"></snowy-form-build>
				</view>
				<view v-if="formType === 'DEFINE'">
					<custom-from ref="customFormRef" :code="customFromCode" :key="customFromCode" :value="initiatorDataJson" :modelId="recordData?.modelId" />
				</view>
				<view v-for="(button,index) in buttonInfo" :key="index" class="todo-pro-btn">
					<!-- 打印和保存按钮暂时隐藏 -->
					<tui-button v-if="button.value === 'SHOW' && button.key !== 'PRINT' && button.key !== 'SAVE'" :type="button.type === 'default' ? 'gray-primary' : button.type" margin="30rpx 0" :preventClick="true" :shadow="true" @click="buttonClick(button.key)">
						{{ button.label }}
					</tui-button>
				</view>
			</view>
			<view v-show="curView === 1" class="snowy-form">
				<snowy-transfer :commentList="commentList"></snowy-transfer>
			</view>
			<pass-reject-form ref="passRejectFormRef" @handleOk="passRejectOk" />
			<task-back-form ref="taskBackFormRef" @handleOk="handleOk" />
			<task-turn-form ref="taskTurnFormRef" @handleOk="handleOk" />
			<task-add-sign-form ref="taskAddSignFormRef" @handleOk="handleOk" />
			<task-jump-form ref="taskJumpFormRef" @handleOk="handleOk" />
		</view>
	</view>
</template>
<script setup>
	import { nextTick, reactive, ref } from "vue"
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import CustomFrom from '@/pages/flw/customform/index'
	import processApi from '@/api/flw/process-api'
	import taskApi from '@/api/flw/task-api'
	import workFlow from '@/utils/work-flow'
	import passRejectForm from './pass-reject-form.vue'
	import taskBackForm from './task-back-form.vue'
	import taskTurnForm from './task-turn-form.vue'
	import taskAddSignForm from './task-add-sign-form.vue'
	import taskJumpForm from './task-jump-form.vue'
	const curView = ref(0)
	// 数据记录
	const recordData = ref({})
	// 表单类型
	const formType = ref('')
	// 表单数据
	const formData = ref()
	// 模型数据
	const initiatorModelJson = ref({})
	// 动态表单
	const formBuildRef = ref()
	const fieldConfigs = ref([])
	const formBuildData = ref({})
	// 自定义表单
	const customFormRef = ref()
	const customFromCode = ref('')
	const initiatorDataJson = ref({})
	// 表单处理之后的结果数据
	const formResultData = ref({})
	// 按钮
	const buttonInfo = ref([])
	const buttonType = ref()
	// 流转记录
	const commentList = ref([])
	const topTableName = ref('')
	// 同意或拒绝
	const passRejectFormRef = ref()
	// 退回
	const taskBackFormRef = ref()
	// 转办
	const taskTurnFormRef = ref()
	// 加签
	const taskAddSignFormRef = ref()
	// 跳转
	const taskJumpFormRef = ref()
	// 加载
	onLoad((option) => {
		if (uni.$snowy.tool.isEmpty(option?.id)) {
			return
		}
		// 获取此界面的值 taskDefinitionKey
		const param = {
			id: option.id
		}
		taskApi.taskDetail(param).then((data) => {
			// 缓存一条记录
			recordData.value = data
			formType.value = data?.formType
			commentList.value = data?.commentList || []
			if (uni.$xeu.isEmpty(data?.initiatorDataJson)) {
				return uni.$snowy.modal.alert('此流程表单无任何数据，无法办理，请联系管理员！')
			}
			// 表单数据
			formData.value = data?.initiatorDataJson
			// 模型数据
			initiatorModelJson.value = JSON.parse(data?.initiatorModelJson)
			// 取节点（用到按钮权限跟字段），并且给节点set一个json，也就是我们的审批记录
			const childNode = workFlow.getChildNode(initiatorModelJson.value, recordData.value.taskDefinitionKey, commentList.value)
			// 给按钮赋值，这里就不管按钮了，界面上循环展示就行
			buttonInfo.value = childNode?.properties?.buttonInfo || []
			if (formType.value === 'DESIGN') {
				// 设置表单 并且 处理显示字段
				const formJson = workFlow.convFormFilid(JSON.parse(data?.initiatorFormJson), childNode?.properties?.fieldInfo)
				const obj = workFlow.handleSnowyFormJsonList(formJson?.list)
				fieldConfigs.value = obj?.fieldConfigs
				topTableName.value = obj?.topTableName
				// 表单数据数据初始化
				if (uni.$snowy.tool.isNotEmpty(data?.initiatorDataJson)) {
					const initData = JSON.parse(data.initiatorDataJson)
					if (uni.$snowy.tool.isEmpty(topTableName.value)) {
						formBuildData.value = initData || {}
					}
					if (uni.$snowy.tool.isNotEmpty(topTableName.value) && initData[topTableName.value]) {
						formBuildData.value = initData[topTableName.value] || {}
					}
				}
			}
			if (formType.value === 'DEFINE') {
				if (uni.$xeu.isEmpty(childNode?.properties?.formInfo)) {
					return uni.$snowy.modal.alert('该节点未配置表单，请联系管理员！')
				}
				customFromCode.value = childNode.properties.formInfo.find((f) => f.key === 'MOBILE_FORM_URL').value
				// 表单数据
				initiatorDataJson.value = JSON.parse(data?.initiatorDataJson)
			}
		})
	})
	const buttonClick = (key) => {
		buttonType.value = key
		if (key === 'PASS' || key === 'SUBMIT' || key === 'REJECT' || key === 'SAVE') {
			getDataValue()
		} else if (key === 'BACK') {
			const childNode = workFlow.getChildNode(initiatorModelJson.value, recordData.value.taskDefinitionKey, commentList.value)
			taskBackFormRef.value.onOpen(recordData.value, formData.value, initiatorModelJson.value.properties.configInfo.processEnableCommentRequired, childNode)
		} else if (key === 'ADD_SIGN') {
			taskAddSignFormRef.value.onOpen(recordData.value, initiatorModelJson.value.properties.configInfo.processEnableCommentRequired)
		} else if (key === 'TURN') {
			taskTurnFormRef.value.onOpen(recordData.value, initiatorModelJson.value?.properties?.configInfo?.processEnableCommentRequired)
		} else if (key === 'PRINT') {
			uni.showToast({
				title: '模块建设中'
			})
		} else if (key === 'JUMP') {
			taskJumpFormRef.value.onOpen(recordData.value, formData.value, initiatorModelJson.value.properties.configInfo.processEnableCommentRequired)
		}
	}
	// 同意
	const getDataValue = () => {
		if (formType.value === 'DESIGN') {
			formBuildRef.value.formListEmitAndValidate().then(values => {
				if (uni.$snowy.tool.isNotEmpty(topTableName.value)) {
					formResultData.value = {
						[topTableName.value]: values
					}
				} else {
					formResultData.value = { ...values }
				}
				submitCommon(formResultData.value)
			})
		}
		if (formType.value === 'DEFINE') {
			customFormRef.value.$refs.taskFormRef.getData().then((values) => {
				formResultData.value = values || {}
				submitCommon(values)
			})
		}
	}
	// 共用提交中转
	const submitCommon = (values) => {
		if (buttonType.value === 'SUBMIT') {
			const params = {
				id: recordData.value.taskId,
				dataJson: JSON.stringify(values)
			}
			taskApi.taskAdjust(params).then(() => {
				setData(formResultData.value)
				uni.$snowy.tool.setRefresh({
					key: "formBack"
				})
				uni.navigateBack({
					delta: 1
				})
			})
		} else if (buttonType.value === 'SAVE') {
			const params = {
				id: recordData.value.taskId,
				dataJson: JSON.stringify(values)
			}
			taskApi.taskSave(params).then((data) => {
				setData(formResultData.value)
				uni.$snowy.tool.setRefresh({
					key: "formBack"
				})
				uni.navigateBack({
					delta: 1
				})
			})
		} else {
			// 弹出底部抽屉，进行填写同意意见
			passRejectFormRef.value.onOpen(buttonType.value, initiatorModelJson.value.properties.configInfo.processEnableCommentRequired)
		}
	}
	// 意见框返回，并调用接口，返回数据
	const passRejectOk = (value) => {
		value.id = recordData.value.taskId
		value.dataJson = JSON.stringify(formResultData.value)
		// 同意
		if (buttonType.value === 'PASS') {
			taskApi.taskPass([value]).then(() => {
				setData(formResultData.value)
				uni.$snowy.tool.setRefresh({
					key: "formBack"
				})
				uni.navigateBack({
					delta: 1
				})
			})
		}
		// 驳回
		if (buttonType.value === 'REJECT') {
			taskApi.taskReject([value]).then(() => {
				setData(formResultData.value)
				uni.$snowy.tool.setRefresh({
					key: "formBack"
				})
				uni.navigateBack({
					delta: 1
				})
			})
		}
	}
	// 往自定义表单输送数据
	const setData = (formData) => {
		// 只有在自定义表单下，才有dom，才能发送数据，否则会弹出框不提交，表单数据却提交了
		if (formType.value !== 'DESIGN') {
			customFormRef.value.$refs.taskFormRef.setData(formData)
		}
	}
	const handleOk = () => {
		uni.$snowy.tool.setRefresh({
			key: "formBack"
		})
		uni.navigateBack({
			delta: 1
		})
	}
</script>
<style lang="scss" scoped>
</style>
