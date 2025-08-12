<template>
	<a-card :bordered="false">
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
			:row-selection="options.rowSelection"
            @loadError="handleLoadError"
		>
			<template #operator class="table-operator">
				<a-space>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizAfterSalesTicketAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizAfterSalesTicketBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizAfterSalesTicket"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('bizAfterSalesTicketEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['bizAfterSalesTicketEdit', 'bizAfterSalesTicketDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizAfterSalesTicket(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('bizAfterSalesTicketDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="aftersalesticket">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import bizAfterSalesTicketApi from '@/api/aftersalesticket/bizAfterSalesTicketApi'
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '客户id',
			dataIndex: 'customerId',
			align: 'center'
		},
		{
			title: '合同标题',
			dataIndex: 'contractTitle',
			align: 'center'
		},
		{
			title: '合同编号',
			dataIndex: 'contractCode',
			align: 'center'
		},
		{
			title: '合同金额',
			dataIndex: 'contractMoney',
			align: 'center'
		},
		{
			title: '产品型号',
			dataIndex: 'productModel',
			align: 'center'
		},
		{
			title: '序列号',
			dataIndex: 'sn',
			align: 'center'
		},
		{
			title: '合同签订日期',
			dataIndex: 'signingDate',
			align: 'center'
		},
		{
			title: '内部负责人',
			dataIndex: 'internalManager',
			align: 'center'
		},
		{
			title: '扩展信息',
			dataIndex: 'extJson',
			align: 'center'
		}
	]

	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizAfterSalesTicketEdit', 'bizAfterSalesTicketDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '150px'
		})
	}
	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		},
		rowSelection: {
			onChange: (selectedRowKey, selectedRows) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}
	const loadData = (parameter) => {
        try{
		return bizAfterSalesTicketApi.bizAfterSalesTicketPage(Object.assign(parameter)).then((data) => {
			return data
		})
    }catch(err) {
    console.error('请求失败:', err);
  }
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteBizAfterSalesTicket = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizAfterSalesTicketApi.bizAfterSalesTicketDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizAfterSalesTicket = (params) => {
		bizAfterSalesTicketApi.bizAfterSalesTicketDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
