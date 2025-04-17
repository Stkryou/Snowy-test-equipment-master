<template>
	<xn-form-container :title="formTitle" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="工序名称" name="processName">
						<a-input v-model:value="formData.processName" placeholder="请输入工序名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="质检计划名称" name="inspectionName">
						<a-input v-model:value="formData.inspectionName" placeholder="请输入质检计划名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="质检项目名称" name="projectName">
						<a-input v-model:value="formData.projectName" placeholder="请输入质检项目名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="标准值" name="targetValue">
						<a-input v-model:value="formData.targetValue" placeholder="请输入标准值" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="上控制限" name="limitUp">
						<a-input-number
							v-model:value="formData.limitUp"
							style="width: 100%"
							placeholder="请输入上控制限"
							:precision="2"
							:min="0"
							:max="999999"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="下控制限" name="limitDown">
						<a-input-number
							v-model:value="formData.limitDown"
							style="width: 100%"
							placeholder="请输入下控制限"
							:precision="2"
							:min="0"
							:max="999999"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="单位" name="abbreviation">
						<a-input v-model:value="formData.abbreviation" placeholder="请输入单位" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="判定结果" name="judgmentResult">
						<a-select v-model:value="formData.judgmentResult" placeholder="请选择判定结果" allow-clear>
							<a-select-option value="合格">合格</a-select-option>
							<a-select-option value="不合格">不合格</a-select-option>
							<a-select-option value="待定">待定</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="图片是否上传" name="isImageUpload">
						<a-switch v-model:checked="formData.isImageUpload" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="检测工具" name="checkTool">
						<a-input v-model:value="formData.checkTool" placeholder="请输入检测工具" allow-clear />
					</a-form-item>
				</a-col>
				<!-- <a-col :span="12">
					<a-form-item label="首检数量" name="firstCheckNum">
						<a-input-number
							v-model:value="formData.firstCheckNum"
							style="width: 100%"
							placeholder="请输入首检数量"
							:precision="2"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="巡检数量" name="partRolCheckNum">
						<a-input-number
							v-model:value="formData.partRolCheckNum"
							style="width: 100%"
							placeholder="请输入巡检数量"
							:precision="2"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="自检数量" name="selfCheckNum">
						<a-input-number
							v-model:value="formData.selfCheckNum"
							style="width: 100%"
							placeholder="请输入自检数量"
							:precision="2"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="末检数量" name="finalCheckNum">
						<a-input-number
							v-model:value="formData.finalCheckNum"
							style="width: 100%"
							placeholder="请输入末检数量"
							:precision="2"
							allow-clear
						/>
					</a-form-item>
				</a-col> -->
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">取消</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">{{ submitButtonText }}</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="qualityManagmentInspectionItemForm">
	import { ref, reactive, computed } from 'vue'
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import { Form, message } from 'ant-design-vue'
	import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const submitLoading = ref(false)

	// 表单数据
	const formData = ref({})

	// 计算属性：表单标题
	const formTitle = computed(() => (formData.value.id ? '编辑质检计划项' : '新增质检计划项'))

	// 计算属性：提交按钮文本
	const submitButtonText = computed(() => (submitLoading.value ? '保存中...' : '保存'))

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
		formRef.value?.resetFields()
		formData.value = {
			processName: '',
			inspectionName: '',
			projectName: '',
			targetValue: '',
			limitUp: undefined,
			limitDown: undefined,
			abbreviation: '',
			judgmentResult: undefined,
			isImageUpload: false,
			checkTool: ''
		}
		open.value = false
	}

	// 表单校验规则
	const formRules = {
		processName: [required('请输入工序名称')],
		inspectionName: [required('请输入质检计划名称')],
		projectName: [required('请输入质检项目名称')]
	}

	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			qualityManagmentInspectionItemApi
				.qualityManagmentInspectionItemSubmitForm(formDataParam, formDataParam.id)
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
		openForm
	})
</script>
