<template>
	<xn-form-container :title="getFormTitle()" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="模版名称：" name="moudleName">
						<a-input v-model:value="formData.moudleName" placeholder="请输入模版名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="产品编码：" name="productNumber">
						<a-input v-model:value="formData.productNumber" placeholder="请输入产品编码" allow-clear />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="产品名称：" name="productName">
						<a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="规格型号：" name="productSpecification">
						<a-input v-model:value="formData.productSpecification" placeholder="请输入规格型号" allow-clear />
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

<script setup name="qualityManagementInspectionDefModelForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import qualityManagementInspectionDefModelApi from '@/api/qms/qualityManagementInspectionDefModelApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)

	// 打开抽屉
	const openForm = (record) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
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
		moudleName: [required('请输入模版名称')],
		productName: [required('请输入产品名称')],
		productNumber: [required('请输入产品编码')],
		productSpecification: [required('请输入规格型号')]
	}

	// 获取表单标题
	const getFormTitle = () => {
		return formData.id ? '编辑质检模版' : '新增质检模版'
	}

	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			qualityManagementInspectionDefModelApi
				.qualityManagementInspectionDefModelSubmitForm(formDataParam, formDataParam.id)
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
		openForm
	})
</script>
