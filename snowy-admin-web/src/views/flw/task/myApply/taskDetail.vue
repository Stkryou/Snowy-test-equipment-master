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
		<process-detail-state-img :state-code="recordData.stateCode" />
		<a-tabs v-model:activeKey="activeKey">
			<a-tab-pane key="flowForm" tab="表单">
				<a-card>
					<snowy-form-build
						v-if="formType === 'DESIGN'"
						ref="formBuildRef"
						:value="jsonData"
						:config="formConfig"
						:app-data="sysConfig.LISENSE_CODE"
					/>
					<component
						v-else-if="formType === 'DEFINE'"
						:is="customFormsLayouts"
						:value="initiatorDataJson"
						:disabled="true"
					/>
					<div v-else>
						<a-empty :image="Empty.PRESENTED_IMAGE_SIMPLE" description="流程表单类型不正确，请联系管理员重置流程。" />
					</div>
				</a-card>
				<a-card
					title="流转记录"
					:bordered="true"
					class="custom-card"
					:headStyle="{ fontSize: '16px', fontWeight: 'bold' }"
					v-if="commentList.length > 0"
				>
					<timeline-form :commentList="commentList" />
				</a-card>
			</a-tab-pane>

			<a-tab-pane key="flowChart" tab="流程图">
				<flow-chart
					v-model="modelDesignData"
					:selector-api-function="selectorApiFunction"
					:currentActivityId="currentActivityIds"
					:currentActivityNames="currentActivityNames"
				/>
			</a-tab-pane>
			<!-- <a-tab-pane key="flowTrunRecord" tab="流转记录">
				<timeline-form :commentList="commentList" />
			</a-tab-pane> -->
		</a-tabs>
		<a-button type="primary" @click="handlePrint" style="position: absolute; top: 14px; left: 110px">
			<template #icon><PrinterOutlined /></template>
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
	import FlowChart from '@/components/XnWorkflow/chart/index.vue'
	import ProcessDetailStateImg from '../../process/processDetailStateImg.vue'
	import TimelineForm from '../../process/timelineForm.vue'
	import { loadComponent } from '@/components/XnWorkflow/customForm'
	import workFlowUtils from '@/components/XnWorkflow/core'
	import sysConfig from '@/config/index'
	import { PrinterOutlined } from '@ant-design/icons-vue'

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
	// 添加打印方法
	const handlePrint = () => {
		// 保存当前页面的滚动位置
		const scrollPos = window.pageYOffset

		// 创建打印样式
		const style = document.createElement('style')
		style.innerHTML = `
    @media print {
      .ant-btn, .no-print {
        display: none !important;
      }
      body {
        padding: 20px;
      }
    }
  `
		document.head.appendChild(style)

		// 执行打印
		window.print()

		// 打印完成后移除样式
		document.head.removeChild(style)

		// 恢复滚动位置
		window.scrollTo(0, scrollPos)
	}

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
				modelDesignData.value = workFlowUtils.coalesceDataListChildNode(
					JSON.parse(data.initiatorModelJson),
					data.commentList
				)
				commentList.value = data.commentList
				formType.value = data.formType
				// 判断表单类型
				if (data.formType === 'DESIGN') {
					jsonData.value = workFlowUtils.convFormComponentsDisabled(JSON.parse(data.initiatorFormJson))
					const formData = workFlowUtils.getFormDesignData(data.initiatorDataJson, data.writeDataTable)
					nextTick(() => {
						// 设置表单参数
						formBuildRef.value.setData(formData)
					})
				} else if (data.formType === 'DEFINE') {
					// 注意这里用全局配置的表单
					const formUrl = modelDesignData.value.properties.configInfo.processUserTaskFormUrl
					customFormsLayouts.value = loadComponent(formUrl)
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
</script>
