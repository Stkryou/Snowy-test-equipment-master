<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="选择模版" name="modelId">
						<a-input v-model:value="searchFormState.modelId" placeholder="请输入选择模版" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
		<s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
			:row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
			<template #operator class="table-operator">
				<a-space>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qualityIpqcActionAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button v-if="hasPerm('qualityIpqcActionBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchQualityIpqcAction" />
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('qualityIpqcActionEdit')">编辑</a>
						<a-divider type="vertical"
							v-if="hasPerm(['qualityIpqcActionEdit', 'qualityIpqcActionDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteQualityIpqcAction(record)">
							<a-button type="link" danger size="small"
								v-if="hasPerm('qualityIpqcActionDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualityipqcaction">

import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import qualityIpqcActionApi from '@/api/qms/qualityIpqcActionApi'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
	{
		title: '选择模版',
		dataIndex: 'modelName',
		align: 'center'
	},
	{
		title: '巡检名称',
		dataIndex: 'patrolName',
		align: 'center'
	},
	{
		title: '巡检员',
		dataIndex: 'patrolInspector',
		align: 'center'
	},
	{
		title: '巡检内容',
		dataIndex: 'content',
		align: 'center',
		width: '1500px'
	},
]
// 操作栏通过权限判断是否显示
if (hasPerm(['qualityIpqcActionEdit', 'qualityIpqcActionDelete'])) {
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
	return qualityIpqcActionApi.qualityIpqcActionPage(Object.assign(parameter, searchFormParam)).then((data) => {
		return data
	})
}
// 重置
const reset = () => {
	searchFormRef.value.resetFields()
	tableRef.value.refresh(true)
}
// 删除
const deleteQualityIpqcAction = (record) => {
	let params = [
		{
			id: record.id
		}
	]
	qualityIpqcActionApi.qualityIpqcActionDelete(params).then(() => {
		tableRef.value.refresh(true)
	})
}
// 批量删除
const deleteBatchQualityIpqcAction = (params) => {
	qualityIpqcActionApi.qualityIpqcActionDelete(params).then(() => {
		tableRef.value.clearRefreshSelected()
	})
}
</script>
