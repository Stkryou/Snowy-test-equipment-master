<template>
	<xn-form-container title="还车登记" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form
			ref="formRef"
			:model="formData"
			:rules="formRules"
			layout="vertical"
			:labelCol="{ style: { width: '120px' } }"
		>
			<a-form-item label="用车结束时间：" name="carEndTime">
				<a-date-picker
					v-model:value="formData.carEndTime"
					value-format="YYYY-MM-DD HH:mm:ss"
					show-time
					placeholder="请选择用车结束时间"
					style="width: 100%"
				/>
			</a-form-item>
			<a-form-item label="还车里程：" name="carEndMileage">
				<a-input v-model:value="formData.carEndMileage" placeholder="请输入还车里程" allow-clear />
			</a-form-item>

			<a-form-item label="还车地点：" name="carPickingLocation">
				<a-input v-model:value="formData.carPickingLocation" placeholder="请输入还车地点" allow-clear />
			</a-form-item>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizRegistrationCarForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizRegistrationCarApi from '@/api/biz/bizRegistrationCarApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const submitLoading = ref(false)
	// 表单数据
	const formData = ref({})
	// 打开抽屉
	const onOpen = (record) => {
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
		carEndMileage: [{ required: true, message: '请输入还车里程', trigger: 'blur' }]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizRegistrationCarApi
				.bizRegistrationCarSubmitForm(formDataParam, formDataParam.id)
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
