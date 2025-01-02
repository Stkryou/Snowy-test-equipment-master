<template>
	<view class="snowy-form">
		<view v-if="recordData?.formType === 'DESIGN'">
			<snowy-form-build ref="formBuildRef" :fieldConfigs="fieldConfigs" v-model:formData="formBuildData" :useDefault="useDefault">
			</snowy-form-build>
		</view>
		<view v-if="recordData?.formType === 'DEFINE'">
			<custom-form ref="customFormRef" :code="customFromCode" :key="customFromCode" :value="initiatorDataJson" :modelId="'NEW' === openType ? recordData?.id : 'DRAFT' === openType ?  recordData?.modelId : ''"/>
		</view>
		<view v-if="showOptApl" class="snowy-shadow" style="background-color: #f5fff0; padding: 30rpx 40rpx 1rpx 40rpx;">
			<opt-apl ref="optAplRef" :model-design-data="modelDesignData" />
		</view>
		<view v-for="(button,index) in buttonInfo" :key="`vb-${index}`" :index="`vb-${index}`">
			<tui-button v-if="button.value === 'SHOW'" :type="button.type === 'default' ? 'gray-primary' : button.type" margin="30rpx 0" :preventClick="true" :shadow="true" @click="buttonClick(button.key)">
				{{ button.label }}
			</tui-button>
		</view>
		<user-pos ref="userPosRef" @confirm="startProcess"></user-pos>
	</view>
</template>
<script setup>
	import store from '@/store'
	import workFlow from '@/utils/work-flow'
	import CustomForm from '@/pages/flw/customform/index'
	import userPos from './user-pos.vue'
	import optApl from './opt-apl.vue'
	import { onLoad, onUnload, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import { nextTick, reactive, ref, getCurrentInstance } from "vue"
	import processMyApi from '@/api/flw/process-my-api'
	import userCenterApi from '@/api/sys/user-center-api'
	// 打开类型（表单和草稿）
	const openType = ref()
	const recordData = ref()
	const showOptApl = ref(false)
	const optAplRef = ref()
	const modelDesignData = ref({})
	// 动态表单相关变量
	const formBuildRef = ref()
	const fieldConfigs = ref([])
	const formBuildData = ref({})
	const useDefault = ref(true)
	const topTableName = ref('')
	// 自定义表单相关变量
	const customFormRef = ref()
	const customFromCode = ref('')
	const initiatorDataJson = ref({})
	const buttonInfo = ref()
	// 加载
	onLoad(async (option) => {
		if (uni.$snowy.tool.isEmpty(option?.id)) {
			return uni.$snowy.modal.alert('id空异常')
		}
		openType.value = option.openType
		if (openType.value === 'NEW') {
			const data = await processMyApi.modelDetail({ id: option.id })
			handleResData(data)
		}
		if (openType.value === 'DRAFT') {
			const data = await processMyApi.processDraftDetail({ id: option.id })
			handleResData(data)
		}
	})
	// 处理详情接口返回的数据
	const handleResData = (data) => {
		recordData.value = data
		showOptApl.value = data.processJson.includes('CUSTOM') > 0 && data.processJson.includes('selectMode') > 0
		modelDesignData.value = JSON.parse(data.processJson)
		const thisNode = JSON.parse(data.processJson).childNode.childNode;
		buttonInfo.value = thisNode.properties.buttonInfo
		if (data.formType === 'DESIGN') {
			if (thisNode.properties.fieldInfo.length === 0 || thisNode.properties.buttonInfo.length === 0) {
				return uni.$snowy.modal.alert('该节点按钮与字段配置不正确，请联系管理员')
			}
			// 转换数据：隐藏字段
			const formJson = workFlow.convFormFilid(JSON.parse(data.formJson), thisNode.properties.fieldInfo)
			const obj = workFlow.handleSnowyFormJsonList(formJson.list)
			topTableName.value = obj?.topTableName
			fieldConfigs.value = obj?.fieldConfigs
			// 数据初始化
			if (uni.$snowy.tool.isNotEmpty(data?.dataJson)) {
				const initData = JSON.parse(data.dataJson)
				useDefault.value = false
				if (uni.$snowy.tool.isEmpty(topTableName.value)) {
					formBuildData.value = initData || {}
				}
				if (uni.$snowy.tool.isNotEmpty(topTableName.value) && initData[topTableName.value]) {
					formBuildData.value = initData[topTableName.value] || {}
				}
			}
		}
		if (data.formType === 'DEFINE') {
			if (thisNode.properties.buttonInfo.length === 0) {
				return uni.$snowy.modal.alert('该节点按钮配置不正确，请联系管理员')
			}
			if (!thisNode.properties.formInfo) {
				return uni.$snowy.modal.alert('该节点未配置表单，请联系管理员')
			}
			customFromCode.value = thisNode.properties.formInfo.find((f) => {
				return f.key === 'MOBILE_FORM_URL'
			}).value
			if (uni.$snowy.tool.isNotEmpty(data?.dataJson)) {
				initiatorDataJson.value = JSON.parse(data.dataJson)
			}
		}
	}
	// 点击按钮
	const userPosRef = ref()
	const buttonClick = (key) => {
		// 在获取数据之前，如果配置了自选审批人，那么先行判断审批人是否被选择
		if (showOptApl.value && key === 'SUBMIT') {
			const selectData = uni.$xeu.clone(optAplRef.value.getDataInfo(), true)
			if (uni.$snowy.tool.isEmpty(selectData)) {
				return
			}
		}
		if (recordData.value.formType === 'DESIGN') {
			formBuildRef.value.formListEmitAndValidate().then(formData => {
				let subFormData = {}
				if (uni.$snowy.tool.isNotEmpty(topTableName.value)) {
					subFormData[topTableName.value] = formData
				} else {
					subFormData = { ...formData }
				}
				if (key === 'SUBMIT') {
					loadPos(subFormData)
				} else {
					saveDraft(subFormData)
				}
			}).catch(err => {
				console.error(err)
			})
		}
		if (recordData.value.formType === 'DEFINE') {
			customFormRef.value.$refs.taskFormRef.getData().then((values) => {
				if (key === 'SUBMIT') {
					loadPos(values)
				} else {
					saveDraft(values)
				}
			})
		}
	}
	// 加载职位信息，如果只有一个职位，那么我们不让弹窗直接选中
	const loadPos = (subFormData) => {
		userCenterApi.userLoginPositionInfo().then((data) => {
			if (uni.$snowy.tool.isEmpty(data)) {
				return uni.$snowy.modal.alert('发起失败：未获得职位信息！')
			}
			if (data.length === 1) {
				// 拿到主职位信息，直接发起
				return startProcess({ subForm: subFormData, posInfo: data[0] })
			} else {
				// 打开职位选择，让其选择以哪个职位发起
				return userPosRef.value.open(subFormData, data)
			}
		})
	}
	// 发起流程
	const startProcess = async ({ subForm, posInfo }, callback) => {
		let modelId = ''
		if ('NEW' === openType.value) {
			modelId = recordData.value?.id
		}
		if ('DRAFT' === openType.value) {
			modelId = recordData.value?.modelId
		}
		if (uni.$snowy.tool.isEmpty(modelId)) {
			return uni.$snowy.modal.alert('模型id空异常！')
		}
		if (uni.$snowy.tool.isEmpty(posInfo)) {
			return uni.$snowy.modal.alert('用户职位信息空异常！')
		}
		const userInfo = store.getters.userInfo
		// 拼接JSON
		const param = {
			modelId: modelId,
			dataJson: JSON.stringify(subForm),
			initiator: userInfo?.id,
			initiatorName: userInfo?.name,
			initiatorOrgId: posInfo?.orgId,
			initiatorOrgName: posInfo?.orgName,
			initiatorPositionId: posInfo?.positionId,
			initiatorPositionName: posInfo?.positionName
		}
		// 发起人自选列表的审批人
		if (showOptApl.value) {
			const selectData = uni.$xeu.clone(optAplRef.value.getDataInfo(), true)
			if (uni.$snowy.tool.isEmpty(selectData)) {
				return
			}
			selectData.forEach((item) => {
				item.id = 'assignee_' + item.id
			})
			param.initiatorSelectData = JSON.stringify(selectData)
		}
		// 调用接口发起流程
		await processMyApi.processStart(param)
		if ('DRAFT' === openType.value) {
			await processMyApi.processDeleteDraft([{
				id: recordData.value?.id
			}])
		}
		if (!!callback) {
			callback()
		}
		uni.$snowy.tool.setRefresh({
			key: "formBack"
		})
		uni.navigateBack({
			delta: 1
		})
	}
	// 保存草稿
	const saveDraft = (formData) => {
		// 拼接JSON
		const param = {
			title: recordData.value.name,
			dataJson: JSON.stringify(formData)
		}
		if (openType.value === 'NEW') {
			param.modelId = recordData.value.id
			// 新保存的时候，此操作后续业务id就是草稿id
			if (formData.id) {
				param.id = formData.id
			}
		}
		// 草稿再保存
		if (openType.value === 'DRAFT') {
			param.modelId = recordData.value.modelId
			param.id = recordData.value.id
		}
		processMyApi.processSaveDraft(param).then(() => {
			uni.$snowy.tool.setRefresh({
				key: "formBack"
			})
			uni.navigateBack({
				delta: 1
			})
		})
	}
</script>
<style lang="scss" scoped>
</style>
