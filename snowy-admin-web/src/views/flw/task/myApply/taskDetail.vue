<template>
	<xn-form-container
		title="详情"
		:width="drawerWidth"
		v-model:open="visible"
		:destroy-on-close="true"
		:bodyStyle="{ 'padding-top': '0px' }"
		:footer="null"
		@close="onClose"
	>
		<a-card
			id="printform"
			title="审批表单"
			:bordered="true"
			class="custom-card"
			:headStyle="{ fontSize: '16px', fontWeight: 'bold' }"
		>
			<process-detail-state-img :state-code="recordData.stateCode" />

			<snowy-form-build
				v-if="formType === 'DESIGN'"
				ref="formBuildRef"
				:value="jsonData"
				:config="formConfig"
				:app-data="sysConfig.FLW_LICENSE_CODE"
			/>
			<component
				v-else-if="formType === 'DEFINE'"
				:is="customFormsLayouts"
				:value="initiatorDataJson"
				:disabled="true"
				:modelId="recordData.modelId"
			/>
			<div v-else>
				<a-empty :image="Empty.PRESENTED_IMAGE_SIMPLE" description="流程表单类型不正确，请联系管理员重置流程。" />
			</div>
			<div v-if="commentList.length > 0">
				<TimelineFormTable :commentList="commentList" />
			</div>
		</a-card>
		<a-card title="流程图" :bordered="true" class="custom-card" :headStyle="{ fontSize: '16px', fontWeight: 'bold' }">
			<snowy-work-flow-chart
				v-model="modelDesignData"
				:selector-api-function="selectorApiFunction"
				:currentActivityId="currentActivityIds"
				:currentActivityNames="currentActivityNames"
			/>
		</a-card>
		<a-button
			type="primary"
			@click="handlePrint"
			style="position: absolute; top: 14px; left: 110px"
			v-if="commentList.length > 0"
		>
			<template #icon>
				<PrinterOutlined />
			</template>
			打印
		</a-button>
	</xn-form-container>
</template>

<script setup name="myApplyDetail">
	import taskApi from '@/api/flw/taskApi'
	import processApi from '@/api/flw/processApi'
	import userCenterApi from '@/api/sys/userCenterApi'
	import fileApi from '@/api/dev/fileApi'
	import { nextTick } from 'vue'
	import { Empty } from 'ant-design-vue'
	import { isEmpty } from 'lodash-es'
	import { SnowyWorkFlowChart, core } from '@/components/XnWorkFlow/index'
	import ProcessDetailStateImg from '../../process/processDetailStateImg.vue'
	import TimelineFormTable from '../../process/timelineFormTable.vue'
	import customForm from '../../customform/index'
	import sysConfig from '@/config/index'
	import { commonTaskApiFunction } from '@/views/flw/task/common/taskApiFunction'

	const visible = ref(false)
	const recordData = ref({})
	const activeKey = ref('flowForm')
	const formType = ref('DESIGN')
	const customFormsLayouts = ref()
	const formBuildRef = ref()
	const initiatorDataJson = ref()
	const jsonData = ref({})
	const modelDesignData = ref({})
	const commentList = ref([])
	const currentActivityIds = ref()
	const currentActivityNames = ref()
	// 自动获取宽度，默认获取浏览器的宽度的90%
	const drawerWidth = (window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth) * 0.5
	const formConfig = ref({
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
	const onOpen = (id) => {
		visible.value = true
		// 获取详情
		const param = {
			id: id
		}
		processApi
			.processDetail(param)
			.then((data) => {
				currentActivityIds.value = data.currentActivityIds
				currentActivityNames.value = data.currentActivityNames
				recordData.value = data
				modelDesignData.value = core.coalesceDataListChildNode(JSON.parse(data.initiatorModelJson), data.commentList)
				commentList.value = data.commentList
				formType.value = data.formType
				// 判断表单类型
				if (data.formType === 'DESIGN') {
					jsonData.value = core.convFormComponentsDisabled(JSON.parse(data.initiatorFormJson))
					const formData = core.getFormDesignData(data.initiatorDataJson, data.writeDataTable || 'YES')
					nextTick(() => {
						// 设置表单参数
						formBuildRef.value.setData(formData)
					})
				} else if (data.formType === 'DEFINE') {
					// 注意这里用全局配置的表单
					const formUrl = modelDesignData.value.properties.configInfo.processUserTaskFormUrl
					customFormsLayouts.value = customForm.loadComponent(formUrl)
					initiatorDataJson.value = JSON.parse(data.initiatorDataJson)
				}
			})
			.catch(() => {
				visible.value = false
			})
	}
	// 关闭抽屉
	const onClose = () => {
		recordData.value = {}
		activeKey.value = 'flowForm'
		currentActivityIds.value = ''
		currentActivityNames.value = ''
		visible.value = false
	}
	defineExpose({
		onOpen
	})

	// 打印表单内容
	const handlePrint = () => {
		const printContent = document.getElementById('printform')
		if (!printContent) {
			message.error('找不到要打印的内容')
			return
		}

		// 创建打印样式表
		const style = document.createElement('style')
		style.type = 'text/css'
		style.innerHTML = `
    @media print {
      body * {
        visibility: hidden;
      }
      #printform, #printform * {
        visibility: visible;
      }
      #printform {
        position: absolute;
        left: 0;
        top: 0;
        width: 100%;
      }
      .no-print {
        display: none !important;
      }
    }
  `
		document.head.appendChild(style)

		// 执行打印
		window.print()

		// 移除打印样式
		document.head.removeChild(style)
	}
</script>
