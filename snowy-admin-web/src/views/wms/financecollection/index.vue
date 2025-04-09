<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<!-- <a-col :span="6">
					<a-form-item label="订单ID" name="orderId">
						<a-input v-model:value="searchFormState.orderId" placeholder="请输入订单ID" />
					</a-form-item>
				</a-col> -->
				<a-col :span="6">
					<a-form-item label="状态" name="status">
						<a-select v-model:value="searchFormState.status">
							<a-select-option value="">全部</a-select-option>
							<a-select-option value="0">已收款</a-select-option>
							<a-select-option value="1">未收款</a-select-option>
						</a-select>
						<!-- <a-input v-model:value="searchFormState.status" placeholder="请输入状态(true:已收款 false:未收款)" /> -->
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
			:row-selection="options.rowSelection"
		>
			<template #operator class="table-operator">
				<!-- <a-space>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizFinanceCollectionAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizFinanceCollectionBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizFinanceCollection"
					/>
				</a-space> -->
			</template>
			<template #bodyCell="{ column, record, text }">
				<template v-if="column.dataIndex === 'status'">
					<a-tag :color="text === true ? 'blue' : 'red'">{{ text === true ? '已收款' : '未收款' }}</a-tag>
				</template>
				<template v-if="column.dataIndex === 'action'">
					<a-space :size="10" class="table-action-space">
						<a-button type="link" :disabled="record.status" @click="formRef.onOpen(record)">确认付款</a-button>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="financecollection">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import bizFinanceCollectionApi from '@/api/wms/bizFinanceCollectionApi'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '序号',
			dataIndex: 'index',
			align: 'center',
			customRender: ({ index }) => index + 1
		},
		{
			title: '订单',
			dataIndex: 'orderName',
			align: 'center'
		},

		{
			title: '金额',
			dataIndex: 'amount',
			align: 'center'
		},
		{
			title: '折扣',
			dataIndex: 'discountAmount',
			align: 'center'
		},
		{
			title: '应付金额',
			dataIndex: 'actualAmount',
			align: 'center',
			customRender: ({ record }) => {
				let value = 0
				let recordData = cloneDeep(record)
				if (recordData.amount) {
					if (recordData.amount && recordData.discountAmount) {
						value = recordData.amount - recordData.discountAmount
					} else {
						value = recordData.actualAmount
					}
				}
				return value?.toFixed(2)
			}
		},
		{
			title: '状态',
			dataIndex: 'status',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizFinanceCollectionEdit', 'bizFinanceCollectionDelete'])) {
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
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		return bizFinanceCollectionApi.bizFinanceCollectionPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteBizFinanceCollection = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizFinanceCollectionApi.bizFinanceCollectionDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizFinanceCollection = (params) => {
		bizFinanceCollectionApi.bizFinanceCollectionDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
