<template>
	<xn-form-container
		:title="formData.id ? '编辑设备管理-调拨与迁移' : '增加设备管理-调拨与迁移'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="设备编码：" name="equipmentNumber">
						<a-input v-model:value="formData.equipmentNumber" placeholder="请输入设备编码" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="设备名称：" name="equipmentName">
						<a-input v-model:value="formData.equipmentName" placeholder="请输入设备名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="设备原责任部门：" name="laibelDeptFrom">
						<a-input v-model:value="formData.laibelDeptFrom" placeholder="请输入设备原责任部门" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="设备现责任部门：" name="laibelDeptTo">
						<a-input v-model:value="formData.laibelDeptTo" placeholder="请输入设备现责任部门" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="设备调拨时间：" name="transferTime">
						<a-date-picker
							v-model:value="formData.transferTime"
							value-format="YYYY-MM-DD HH:mm:ss"
							show-time
							placeholder="请选择设备调拨时间"
							style="width: 100%"
						/>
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

<script setup name="equipmentTransferForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import equipmentTransferApi from '@/api/biz/equipmentTransferApi'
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
			equipmentTransferApi
				.equipmentTransferSubmitForm(formDataParam, formDataParam.id)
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
