<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="模版名称" name="moudleName">
						<a-input v-model:value="searchFormState.moudleName" placeholder="请输入模版名称" />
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
			<template #operator>
				<a-space class="table-operator">
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qualityManagementInspectionDefModelAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button @click="ImpExpRef.onOpen()">
						<template #icon><import-outlined /></template>
						<span>{{ $t('common.imports') }}</span>
					</a-button>
					<xn-batch-button
						v-if="hasPerm('qualityManagementInspectionDefModelBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchQualityManagementInspectionDefModel"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('qualityManagementInspectionDefModelEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="
								hasPerm(['qualityManagementInspectionDefModelEdit', 'qualityManagementInspectionDefModelDelete'], 'and')
							"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteQualityManagementInspectionDefModel(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('qualityManagementInspectionDefModelDelete')"
								>删除</a-button
							>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Qualitymanagementimport ref="ImpExpRef" @importSuccess="handleImportSuccess" />
	<!-- 新增监听事件 -->
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualitymanagementinspectiondefmodel">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import qualityManagementInspectionDefModelApi from '@/api/qms/qualityManagementInspectionDefModelApi'
	import Qualitymanagementimport from './qualitymanagementimport.vue'

	const ImpExpRef = ref(null)
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '模版名称',
			dataIndex: 'moudleName',
			align: 'center'
		},
		{
			title: '产品编号',
			dataIndex: 'productNumber',
			align:'center'
		},
		{
			title: '产品名称',
			dataIndex: 'productName',
			align:'center'
		},
		{
			title: '规格型号',
			dataIndex: 'productSpecification',
			align:'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['qualityManagementInspectionDefModelEdit', 'qualityManagementInspectionDefModelDelete'])) {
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
		return qualityManagementInspectionDefModelApi
			.qualityManagementInspectionDefModelPage(Object.assign(parameter, searchFormParam))
			.then((data) => {
				return data
			})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteQualityManagementInspectionDefModel = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		qualityManagementInspectionDefModelApi.qualityManagementInspectionDefModelDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchQualityManagementInspectionDefModel = (params) => {
		qualityManagementInspectionDefModelApi.qualityManagementInspectionDefModelDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	// 新增：处理导入成功事件
	const handleImportSuccess = (data) => {
		// 假设 loadData 函数返回的数据结构中有 records 字段存储表格数据
		loadData({}).then((res) => {
			// const newData = [...res.records, ...data];
			// // 这里需要根据实际情况更新表格数据源
			// // 假设 tableRef.value 有更新数据源的方法，这里简单模拟
			// tableRef.value.setDataSource(newData);
			tableRef.value.clearRefresh(true);
		})
	}
</script>
