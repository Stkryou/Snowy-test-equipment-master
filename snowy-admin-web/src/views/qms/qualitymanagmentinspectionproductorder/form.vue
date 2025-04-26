<template>
	<xn-form-container
		:title="formData.id ? '编辑生产任务' : '新增生产任务'"
		:width="800"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-row :gutter="24">
				<a-col :span="12">
					<a-form-item label="生产任务名称" name="productTaskName">
						<a-input v-model:value="formData.productTaskName" placeholder="请输入生产任务名称" allow-clear :maxLength="50" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="产品编码" name="productNumber">
						<a-input v-model:value="formData.productNumber" placeholder="请输入产品编码" allow-clear :maxLength="30" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="产品名称" name="productName">
						<a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear :maxLength="100" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="规格型号" name="productSpecification">
						<a-input
							v-model:value="formData.productSpecification"
							placeholder="请输入规格型号"
							allow-clear
							:maxLength="50"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="生产车间" name="workshop">
						<a-input v-model:value="formData.workshop" placeholder="请输入生产车间" allow-clear :maxLength="50" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="生产线" name="productLine">
						<a-input v-model:value="formData.productLine" placeholder="请输入生产线" allow-clear :maxLength="50" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="计划数量" name="plannedQuantity">
						<a-input-number
							v-model:value="formData.plannedQuantity"
							placeholder="请输入计划数量"
							:min="0"
							:precision="0"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="任务状态" name="taskState">
						<a-input v-model:value="formData.taskState" placeholder="请输入任务状态" allow-clear :maxLength="50" />
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">{{ submitButtonText }}</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="qualityManagmentInspectionProductOrderForm">
	import { ref, computed } from 'vue'
	import { cloneDeep } from 'lodash-es'
	import { required, maxLength } from '@/utils/formRules'
	import { message } from 'ant-design-vue'
	import qualityManagmentInspectionProductOrderApi from '@/api/qms/qualityManagmentInspectionProductOrderApi'

	// 定义表单数据类型
	/**
	 * @typedef {Object} FormData
	 * @property {string} [id] - 工单ID
	 * @property {string} productTaskName - 生产任务名称
	 * @property {string} productNumber - 产品编码
	 * @property {string} productName - 产品名称
	 * @property {string} productSpecification - 规格型号
	 * @property {string} workshop - 生产车间
	 * @property {string} productLine - 生产线
	 * @property {number} plannedQuantity - 计划数量
	 * @property {String} taskState - 生产状态
	 */

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits(['successful'])
	const formRef = ref()

	// 表单数据
	/** @type {import('vue').Ref<FormData>} */
	const formData = ref({})
	const submitLoading = ref(false)

	// 表单验证规则
	const formRules = {
		productTaskName: [required('请输入生产任务名称'), maxLength(50)],
		productNumber: [required('请输入产品编码'), maxLength(30)],
		productName: [required('请输入产品名称'), maxLength(100)],
		productSpecification: [required('请输入规格型号'), maxLength(50)],
		workshop: [required('请输入生产车间'), maxLength(50)],
		productLine: [required('请输入生产线'), maxLength(50)],
		plannedQuantity: [required('请输入计划数量')],
		taskState: [required('请输入任务状态'), maxLength(50)]
	}

	// 打开抽屉
	const onOpen = async (record) => {
		open.value = true
		if (record?.id) {
			try {
				const detail = await qualityManagmentInspectionProductOrderApi.qualityManagmentInspectionProductOrderDetail({
					id: record.id
				})
				formData.value = cloneDeep(detail)
			} catch (error) {
				console.error('获取详情失败:', error)
			}
		} else {
			formData.value = {}
		}
	}

	// 关闭抽屉
	const onClose = () => {
		formRef.value?.resetFields()
		formData.value = {}
		open.value = false
	}

	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			qualityManagmentInspectionProductOrderApi
				.qualityManagmentInspectionProductOrderSubmitForm(formDataParam, !!formDataParam.id)
				.then(() => {
					onClose()
					emit('successful')
				})
				.catch((error) => {
					message.error(error.message || '保存失败')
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

	const submitButtonText = computed(() => (submitLoading.value ? '保存中...' : '保存'))
</script>

<style scoped>
	.ant-form-item {
		margin-bottom: 24px;
	}
</style>
