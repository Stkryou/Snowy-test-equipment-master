<template>
	<xn-form-container :title="'质检执行'" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="质检类型" name="inspectionType">
						<a-input v-model:value="formData.inspectionType" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="生产工单" name="processOrderId">
						<a-input v-model:value="formData.processOrderId" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="产品编码" name="productNumber">
						<a-input v-model:value="formData.productNumber" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="产品名称" name="productName">
						<a-input v-model:value="formData.productName" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item
						label="质检结果"
						name="inspectionResult"
						:rules="[{ required: true, message: '请选择质检结果' }]"
					>
						<a-select v-model:value="formData.inspectionResult" placeholder="请选择质检结果">
							<a-select-option value="qualified">合格</a-select-option>
							<a-select-option value="unqualified">不合格</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="质检备注" name="inspectionRemark">
						<a-textarea v-model:value="formData.inspectionRemark" placeholder="请输入质检备注" :rows="4" />
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizQualityManagmentInspectionTaskForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import qmsQualityManagmentInspectionTaskApi from '@/api/qms/qmsQualityManagmentInspectionTaskApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = (record, type) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = {
				...recordData,
				inspectionType: type
			}
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 默认要校验的
	const formRules = {
		inspectionResult: [{ required: true, message: '请选择质检结果' }]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			qmsQualityManagmentInspectionTaskApi
				.bizQualityManagmentInspectionTaskSubmitForm(formDataParam, formDataParam.id)
				.then(() => {
					onClose()
					emit('successful')
				})
				.finally(() => {
					submitLoading.value = false
				})
		})
	}
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
