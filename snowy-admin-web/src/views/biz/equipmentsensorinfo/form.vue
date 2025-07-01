<template>
	<xn-form-container
		:title="formData.id ? '编辑设备管理-传感器' : '增加设备管理-传感器'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="传感器编号：" name="number">
						<a-input v-model:value="formData.number" placeholder="请输入传感器编号" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="传感器名称：" name="name">
						<a-input v-model:value="formData.name" placeholder="请输入传感器名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="运行状态：" name="status">
						<a-input v-model:value="formData.status" placeholder="请输入运行状态" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="数值：" name="value">
						<a-input v-model:value="formData.value" placeholder="请输入数值" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="数值范围：" name="valueRange">
						<a-input v-model:value="formData.valueRange" placeholder="请输入数值范围" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="采集时间：" name="collectionTime">
						<a-date-picker
							v-model:value="formData.collectionTime"
							value-format="YYYY-MM-DD HH:mm:ss"
							show-time
							placeholder="请选择采集时间"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="传感器类型：" name="type">
						<a-input v-model:value="formData.type" placeholder="请输入传感器类型" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="数据是否异常：" name="isExcpetion">
						<a-input v-model:value="formData.isExcpetion" placeholder="请输入数据是否异常" allow-clear />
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

<script setup name="bizEquipmentSensorInfoForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizEquipmentSensorInfoApi from '@/api/biz/bizEquipmentSensorInfoApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)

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
	const formRules = {}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizEquipmentSensorInfoApi
				.bizEquipmentSensorInfoSubmitForm(formDataParam, formDataParam.id)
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
