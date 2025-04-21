<template>
	<xn-form-container
		:title="formData.id ? '编辑班组管理' : '增加班组管理'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-form-item label="班组名称：" name="className">
				<a-input v-model:value="formData.className" placeholder="请输入班组名称" allow-clear />
			</a-form-item>
			<a-form-item label="班组状态：" name="classStatus">
				<!-- <a-input v-model:value="formData.classStatus" placeholder="请输入班组状态(0:未启用 1:启用)" allow-clear /> -->
				<a-switch v-model:checked="formData.classStatus" />
			</a-form-item>
			<a-form-item label="班组类型：" name="classType">
				<!-- <a-input v-model:value="formData.classType" placeholder="请输入班组类型(0:巡检 1:保养)" allow-clear /> -->
				<!-- <a-radio-group v-model:value="formData.classType">
					<a-radio value="0">巡检</a-radio>
					<a-radio value="1">点检</a-radio>
				</a-radio-group> -->
				<a-select v-model:value="formData.classType">
					<a-select-option value="0">巡检</a-select-option>
					<a-select-option value="1">点检</a-select-option>
					<a-select-option value="2">保养</a-select-option>
					<a-select-option value="3">维修</a-select-option>
				</a-select>
			</a-form-item>
			<a-form-item label="班组人员：" name="userIdList">
				<a-select
					v-model:value="formData.userIdList"
					placeholder="请选择班组人员"
					mode="multiple"
					show-search
					:default-open="true"
					:filter-option="(input, option) => option.label.toLowerCase().indexOf(input.toLowerCase()) >= 0"
					optionFilterProp="label"
				>
					<a-select-option
						v-for="item in userInfoList"
						:key="item.staffId"
						:value="item.staffId"
						:label="item.staffName"
						>{{ item.staffName }}</a-select-option
					>
				</a-select>
			</a-form-item>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizEquipmentClassForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizEquipmentClassApi from '@/api/biz/bizEquipmentClassApi'
	// import bizUserApi from '@/api/biz/bizUserApi'
	import bizEquipmentStaffApi from '@/api/biz/bizEquipmentStaffApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const userInfoList = ref([])
	// 打开抽屉
	const getUsers = () => {
		bizEquipmentStaffApi.bizEquipmentStaffList().then((res) => {
			userInfoList.value = res
		})
	}

	const onOpen = (record) => {
		open.value = true
		getUsers()
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
			formData.value.classStatus = formData.value.classStatus == 1 ? true : false
			formData.value.classType = formData.value.classType == 0 ? '0' : '1'
			formData.value.userIdList = record.userList.map((item) => item.id)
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
		className: [{ required: true, message: '请输入班组名称', trigger: ['blur', 'change'] }],
		classStatus: [{ required: true, message: '请选择班组状态', trigger: ['blur', 'change'] }],
		classType: [{ required: true, message: '请选择班组类型', trigger: ['blur', 'change'] }]
		// userIdList:[{required:true, message:'请选择班组人员', trigger:['blur', 'change']}]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			formDataParam.classStatus = formDataParam.classStatus ? 1 : 0
			bizEquipmentClassApi
				.bizEquipmentClassSubmitForm(formDataParam, formDataParam.id)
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
