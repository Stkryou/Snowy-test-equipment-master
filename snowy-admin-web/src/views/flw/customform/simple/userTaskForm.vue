<template>
	<div style="text-align: center; margin-bottom: 10px"><h2>审批单</h2></div>
	<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
		<a-form-item label="名称：" name="name">
			<a-input v-model:value="formData.name" :disabled="props.disabled" placeholder="请输入名称" allow-clear />
		</a-form-item>
		<a-form-item label="分类：" name="category">
			<a-input v-model:value="formData.category" :disabled="props.disabled" placeholder="请输入分类" allow-clear />
		</a-form-item>
		<a-form-item label="排序：" name="sortCode">
			<a-input-number
				v-model:value="formData.sortCode"
				:disabled="props.disabled"
				placeholder="请输入排序"
				:max="1000"
				style="width: 100%"
			/>
		</a-form-item>
	</a-form>
	<a-form ref="dynamicFormRef" :model="dynamicFormData" layout="vertical">
		<xn-form-item
			v-for="(item, index) in dynamicFieldConfigList"
			:key="index"
			:index="index"
			:fieldConfig="item"
			:formData="dynamicFormData"
			:disabled="true"
		/>
	</a-form>
</template>

<script setup name="levelUserTaskForm">
	import { required } from '@/utils/formRules'
	import XnFormItem from '@/components/XnFormItem/index.vue'
	const formRef = ref()
	const formData = ref({})
	const formRules = {
		name: [required('请输入名称')],
		category: [required('请输入分类')],
		sortCode: [required('请输入排序')]
	}

	// 动态表单
	const dynamicFormRef = ref()
	const dynamicFieldConfigList = ref([])
	const dynamicFormData = ref({})

	// 接受参数
	const props = defineProps({
		value: {
			type: Object,
			default: () => {}
		},
		modelId: {
			type: String,
			default: () => ''
		},
		disabled: {
			type: Boolean,
			default: () => false
		}
	})
	// 监听
	watch(
		() => props.value,
		(newVal, oldVal) => {
			if (newVal) {
				formData.value = newVal
				if (!formData.value.extJson) {
					return
				}
				dynamicFormData.value = JSON.parse(formData.value.extJson) || {}
			}
		},
		{ deep: true, immediate: true }
	)
	// 数据提交，此方法提供给工作流界面使用
	const getData = () => {
		const promiseList = []
		promiseList.push(
			new Promise((resolve, reject) => {
				formRef.value
					.validate()
					.then((result) => {
						resolve(result)
					})
					.catch((err) => {
						reject(err)
					})
			})
		)
		promiseList.push(
			new Promise((resolve, reject) => {
				dynamicFormRef.value
					.validate()
					.then((result) => {
						resolve(result)
					})
					.catch((err) => {
						reject(err)
					})
			})
		)
		return new Promise((resolve, reject) => {
			try {
				Promise.all(promiseList).then(() => {
					formData.value.extJson = JSON.stringify(dynamicFormData.value)
					// 这里工作流要表单数据，直接把表单数据给到工作流就行
					resolve(formData.value)
				})
			} catch (error) {
				reject(error)
			}
		})
	}
	// 重置
	const resetForm = () => {
		formRef.value.resetFields()
		dynamicFormRef.value.resetFields()
	}
	// 存储业务数据-这个方法是工作流发起成功后进行回调的
	const setData = (value) => {
		// value是表单数据，回传过来进行存储的
		// 调用自己的业务api，例如编辑接口啥的，存储就行，不用在操心流程那边的情况
	}
	defineExpose({
		getData,
		setData,
		resetForm
	})
</script>
