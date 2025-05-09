<template>
	<xn-form-container title="合同选择" :width="'70%'" :visible="visible" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" layout="horizontal">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="合同编号" name="contractNumber">
						<a-input v-model:value="formData.contractNumber" placeholder="请输入合同编号" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="合同名称" name="contractName">
						<a-input v-model:value="formData.contractName" placeholder="请输入合同名称" />
					</a-form-item>
				</a-col>
				<a-col :span="4">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>

		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			bordered
			:row-key="(record) => record.id"
			:row-selection="rowSelection"
		>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'customerType'">
					<span>{{ getCustomerTypeText(record.customerType) }}</span>
				</template>
			</template>
		</s-table>

		<!-- </a-card> -->
		<template #footer>
			<a-space>
				<a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
				<a-button @click="onClose">关闭</a-button>
			</a-space>
		</template>
	</xn-form-container>
</template>

<script setup name="pchPlanForm">
	import { cloneDeep } from 'lodash-es'
	import { message } from 'ant-design-vue'
	import crmContractApi from '@/api/crm/crmContractApi'
	const formRef = ref()
	// 抽屉状态
	const visible = ref(false)
	const emit = defineEmits({ successful: null })
	const customerData = ref([])
	const customerId = ref('')
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const tableRef = ref()
	const columns = [
		{
			title: '序号',
			dataIndex: 'index',
			customRender: ({ index }) => index + 1,
			align: 'center'
		},
		{
			title: '合同编号',
			dataIndex: 'contractNumber',
			align: 'center'
		},
		{
			title: '合同类型',
			dataIndex: 'contractType',
			align: 'center'
		},
		{
			title: '客户名称',
			dataIndex: 'customerName',
			align: 'center'
		},
		{
			title: '总金额(元)',
			dataIndex: 'totalAmount',
			align: 'center'
		},
		{
			title: '签约时间',
			dataIndex: 'signingTime',
			align: 'center'
		}
	]

	const getCustomerTypeText = (type) => {
		const typeMap = {
			1: '企业',
			2: '个人'
		}
		return typeMap[type] || '其他'
	}

	// 打开抽屉
	const onOpen = (record) => {
		visible.value = true
		if (record) {
			const recordData = cloneDeep(record)
			const { customerId: id, customerName } = recordData
			if (id) {
				customerData.value = [{ customerId: id, customerName }]
				customerId.value = id
			}
			formData.value = { ...recordData }
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value?.resetFields()
		formData.value = {}
		setTimeout(() => {
			tableRef.value?.clearRefreshSelected()
			visible.value = false
		}, 0)
	}

	// 重置
	const reset = () => {
		formRef.value?.resetFields()
		formData.value = {}
		tableRef.value?.refresh(true)
		tableRef.value?.clearRefreshSelected()
	}

	const loadData = async (parameter) => {
		const searchFormParam = {
			...cloneDeep(formData.value),
			status: 1
		}
		const data = await crmContractApi.crmContractPage({ ...parameter, ...searchFormParam })
		const { records } = data

		if (records?.length && customerId.value) {
			const selectedRows = records.filter((item) => item.id === customerId.value)
			rowSelection.selectedRows = selectedRows
			rowSelection.selectedRowKeys = selectedRows.map((item) => item.id)
		}

		return data
	}

	const rowSelection = {
		onChange: (selectedRowKeys, selectedRows) => {
			customerData.value = selectedRows
		},
		type: 'radio'
	}

	// 验证并提交数据
	const onSubmit = () => {
		if (!customerData.value?.length) {
			return message.error('请选择客户')
		}

		emit('successful', customerData.value[0])
		onClose()
		customerData.value = []
	}
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
<style lang="less" scoped>
	.pdf-class {
		width: 200px;
	}
</style>
