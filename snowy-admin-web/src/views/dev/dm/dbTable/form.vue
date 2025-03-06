<template>
	<xn-form-container title="数据库表" :width="600" :open="visible" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-form-item label="数据源：" name="dbsId">
				<a-select
					:disabled="true"
					v-model:value="formData.dbsId"
					:options="dbsList"
					style="width: 100%"
					placeholder="请选择数据源"
				/>
			</a-form-item>
			<a-form-item v-if="!isEdit" label="表名称：" name="tableName">
				<a-input v-model:value="formData.tableName" placeholder="请输入表名称" allow-clear />
			</a-form-item>
			<a-form-item v-if="!!isEdit" label="表名称：" name="newTableName">
				<a-input v-model:value="formData.newTableName" placeholder="请输入表名称" allow-clear />
			</a-form-item>
			<a-form-item label="表注释：" name="tableRemark">
				<a-input v-model:value="formData.tableRemark" placeholder="请输入表注释" allow-clear />
			</a-form-item>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
		</template>
	</xn-form-container>
</template>

<script setup>
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import dmApi from '@/api/dev/dmApi'
	// 抽屉状态
	const visible = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	// 定义
	const dbsList = ref([])
	const submitLoading = ref(false)

	const isEdit = ref(false)

	// 打开抽屉
	const onOpen = (record) => {
		visible.value = true
		formData.value = {}
		initData(record)
	}

	// 初始化基础
	const initData = (record) => {
		// 获取数据源
		submitLoading.value = true
		// 获取数据源
		dmApi
			.dbInfoList()
			.then((data) => {
				dbsList.value = data.map((item) => {
					return {
						value: item['id'],
						label: item['poolName']
					}
				})
			})
			.finally(() => {
				submitLoading.value = false
			})
		if (record) {
			let recordData = cloneDeep(record)
			isEdit.value = recordData.isEdit
			if (isEdit.value) {
				recordData.isEdit = undefined
				recordData.newTableName = recordData.tableName
			}
			formData.value = Object.assign({}, recordData)
		}
	}

	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		visible.value = false
	}
	// 默认要校验的
	const formRules = {
		dbsId: [required('请选择数据源')],
		tableName: [required('请输入表名称')],
		newTableName: [required('请输入表名称')],
		tableRemark: [required('请输入表注释')]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value
			.validate()
			.then(() => {
				submitLoading.value = true
				const formDataParam = cloneDeep(formData.value)
				if (!isEdit.value) {
					dmApi
						.addTable(formDataParam)
						.then(() => {
							onClose()
							emit('successful')
						})
						.finally(() => {
							submitLoading.value = false
						})
				} else {
					dmApi
						.editTable(formDataParam)
						.then(() => {
							onClose()
							emit('successful')
						})
						.finally(() => {
							submitLoading.value = false
						})
				}
			})
			.catch(() => {})
	}
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
