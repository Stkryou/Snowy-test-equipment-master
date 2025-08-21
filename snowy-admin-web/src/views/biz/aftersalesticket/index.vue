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
				<template v-if="column.dataIndex === 'serviceType'">
					{{ $TOOL.dictTypeData('SERVICE_TYPE', String(record.serviceType)) }}
				</template>
				<template v-if="column.dataIndex === 'workResult'">
					{{ $TOOL.dictTypeData('WORKFORM_RESULT', String(record.workResult)) }}
				</template>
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
			title: '合同编号',
			dataIndex: 'contractNumber',
			align: 'center'
		},
		{
			title: '售后问题记录',
			dataIndex: 'salesProblem',
			align: 'center'
		},
		{
			title: '问题时间',
			dataIndex: 'problemTime',
			align: 'center'
		},
		{
			title: '影响程度',
			dataIndex: 'incidence',
			align: 'center'
		},
		{
			title: '负责人',
			dataIndex: 'internalManagerName', // 显示负责人名称
			align: 'center',
			customRender: ({ text, record }) => {
				// 如果没有名称但有ID，显示ID
				if (!text && record.internalManager) {
					return record.internalManager
				}
				return text || '-'
			}
		},
		{
			title: '负责部门',
			dataIndex: 'responsibleDepartment', // 显示负责部门名称
			align: 'center'
			// customRender: ({ text }) => {
			// 	return text || '-'
			// }
		},
		{
			title: '服务类型',
			dataIndex: 'serviceType',
			align: 'center'
		},
		{
			title: '解决时间',
			dataIndex: 'maintenanceTime',
			align: 'center'
		},
		{
			title: '解决方式',
			dataIndex: 'resolutionWays',
			align: 'center'
		},
		{
			title: '客户反馈',
			dataIndex: 'customerFeedback',
			align: 'center'
		},
		{
			title: '工单结果',
			dataIndex: 'workResult',
			align: 'center'
		},

		{
			title: '售后问题分析',
			dataIndex: 'afterSalesIssues',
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
	// 修改列表字段映射，确保编辑时传递正确的字段名
	const loadData = (parameter) => {
		try {
			return bizAfterSalesTicketApi.bizAfterSalesTicketPage(Object.assign(parameter)).then((data) => {
				// 统一字段名：将 contractCode 映射为 contractNumber
				if (data && data.records) {
					data.records = data.records.map((item) => ({
						...item,
						contractNumber: item.contractCode || item.contractNumber // 优先使用 contractCode
					}))
				}
				return data
			})
		} catch (err) {
			console.error('请求失败:', err)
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
