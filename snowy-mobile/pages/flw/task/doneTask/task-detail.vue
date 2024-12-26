<template>
	<view>
		<tui-tabs :top="0" :isFixed="true" :tabs="[{name:'表单'}, {name: '流转记录'}]" :currentTab="curView" @change="(e) => {
				if (curView != e.index) {
					curView = e.index
				}
			}"></tui-tabs>
		<view class="snowy-page" style="margin-top: 80rpx;">
			<snowy-process-state-img :state-code="stateCode || recordData.stateCode" />
			<view v-show="curView === 0" class="snowy-form">
				<view v-if="formType === 'DESIGN'">
					<snowy-form-build :fieldConfigs="fieldConfigs" v-model:formData="formBuildData"></snowy-form-build>
				</view>
				<view v-if="formType === 'DEFINE'">
					<custom-from ref="customFormRef" :code="customFromCode" :key="customFromCode" :value="initiatorDataJson" :disabled="true" :modelId="recordData?.modelId"/>
				</view>
			</view>
			<view v-show="curView === 1" class="snowy-form">
				<snowy-transfer :commentList="commentList"></snowy-transfer>
			</view>
		</view>
	</view>
</template>
<script setup>
	import { nextTick, reactive, ref } from "vue"
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import taskApi from '@/api/flw/task-api'
	import workFlow from '@/utils/work-flow';
	import CustomFrom from '@/pages/flw/customform/index'
	const curView = ref(0)
	const recordData = ref({})
	const formType = ref('DESIGN')
	const stateCode = ref('')
	// 动态表单
	const fieldConfigs = ref([])
	const formBuildData = ref({})
	// 自定义表单
	const customFromCode = ref('')
	const initiatorDataJson = ref()
	// 流转记录
	const commentList = ref([])
	// 加載
	onLoad(async (option) => {
		stateCode.value = option.stateCode
		if (uni.$snowy.tool.isEmpty(option.id)) { return }
		// 获取详情
		const data = await taskApi.taskDetail({ id: option.id })
		if (uni.$snowy.tool.isEmpty(data)) { return }
		recordData.value = data
		if (uni.$snowy.tool.isNotEmpty(data?.formType)) {
			formType.value = data?.formType
		}
		commentList.value = data?.commentList || []
		// 当前节点，里面是增加了相关记录
		const childNode = workFlow.getChildNode(JSON.parse(data?.initiatorModelJson), option?.doneActivityId, data?.commentList)
		if (data?.formType === 'DESIGN') {
			if (uni.$snowy.tool.isNotEmpty(data?.initiatorFormJson) && uni.$snowy.tool.isNotEmpty(data?.initiatorDataJson)) {
				const formJson = JSON.parse(data.initiatorFormJson)
				if (uni.$snowy.tool.isNotEmpty(formJson?.list)) {
					const obj = workFlow.handleSnowyFormJsonList(formJson.list, true)
					fieldConfigs.value = obj?.fieldConfigs || []
					const initData = JSON.parse(data.initiatorDataJson)
					if (uni.$snowy.tool.isEmpty(obj?.topTableName)) {
						formBuildData.value = initData || {}
					}
					if (uni.$snowy.tool.isNotEmpty(obj?.topTableName) && initData[obj.topTableName]) {
						formBuildData.value = initData[obj.topTableName] || {}
					}
				}
			}
		}
		if (data?.formType === 'DEFINE') {
			customFromCode.value = childNode.properties.formInfo.find((f) => f.key === 'MOBILE_FORM_URL').value
			// 表单数据
			initiatorDataJson.value = JSON.parse(data?.initiatorDataJson)
		}
	})
</script>
<style lang="scss" scoped>
</style>
