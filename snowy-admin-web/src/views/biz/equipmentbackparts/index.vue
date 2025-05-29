<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="备件编码" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入备件编码" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="备件名称" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入备件名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="型号规格" name="specification">
						<a-input v-model:value="searchFormState.specification" placeholder="请输入型号规格" />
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
				<a-space>
					<a-button type="primary" @click="handleExport()" v-if="hasPerm('equipmentBackPartsExport')">
						<template #icon> <download-outlined /></template>
						导出
					</a-button>
					<a-button type="primary" @click="handleImport" v-if="hasPerm('equipmentBackPartsImport')">
						<template #icon><import-outlined /></template>
						导入
					</a-button>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('equipmentBackPartsAdd')">
						<template #icon><plus-outlined /></template>
						添加
					</a-button>
					<xn-batch-button
						v-if="hasPerm('equipmentBackPartsBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchEquipmentBackParts"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a-button @click="backpartsDetailRef.onOpen(record)" style="color: blue">详情</a-button>
						<!-- <a @click="formRef.onOpen(record)" v-if="hasPerm('equipmentBackPartsEdit')">编辑</a> -->
						<a-button type="success" danger size="small" v-if="hasPerm('equipmentBackPartsIn')" @click="handlePush(record)"> 入库 </a-button>
						<a-button type="warning" danger size="small" v-if="hasPerm('equipmentBackPartsOut')" @click="handlePop(record)"> 出库 </a-button>
						<a-divider type="vertical" v-if="hasPerm(['equipmentBackPartsEdit', 'equipmentBackPartsDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteEquipmentBackParts(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('equipmentBackPartsDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<detail ref="backpartsDetailRef" @successful="tableRef.refresh(true)"></detail>
	<!-- 导入组件 -->
	<backpartimport ref="importRef" @importSuccess="tableRef.refresh(true)" />
	<backpartexport ref="exportRef" @importSuccess="tableRef.refresh(true)" />
	<backpartpush ref="pushRef" @importSuccess="tableRef.refresh(true)" />
	<backpartpop ref="popRef" @importSuccess="tableRef.refresh(true)" />

</template>

<script setup name="equipmentbackparts">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import equipmentBackPartsApi from '@/api/biz/bizEquipmentBackPartsApi'
	import detail from './components/detail.vue'
	import backpartimport from './components/backpartimport.vue'
	import backpartexport from './components/backpartexport.vue'
	import backpartpush from './components/backpartpush.vue'
	import backpartpop from './components/backpartpop.vue'

	const importRef = ref()
	const exportRef = ref()
	const pushRef = ref()
	const popRef = ref()

	const backpartsDetailRef = ref()
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }

	const columns = [
		{
			title: '备件编码',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '备件名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '型号规格',
			dataIndex: 'specification',
			align: 'center'
		},
		{
			title: '备件数量',
			dataIndex: 'count',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'unit',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (
		hasPerm(['equipmentBackPartsEdit', 'equipmentBackPartsDelete', 'equipmentBackPartsIn', 'equipmentBackPartsOut'])
	) {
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
		return equipmentBackPartsApi.equipmentBackPartsPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteEquipmentBackParts = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		equipmentBackPartsApi.equipmentBackPartsDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchEquipmentBackParts = (params) => {
		equipmentBackPartsApi.equipmentBackPartsDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	// 导入操作
	const handleImport = () => {
		importRef.value.onOpen()
	}
	//导出操作
	const handleExport = () => {
		// 获取搜索表单中的具体字段
		// const { number, name, specification } = cloneDeep(searchFormState.value)

		// 合并搜索表单参数和表格参数
		const exportParams = {
			// number,
			// name,
			// specification,
			...searchFormState.value,
			size: tableRef.value?.pagination?.pageSize || 10,
			current: tableRef.value?.pagination?.current || 1
		}

		// 传递给导出组件
		exportRef.value.onOpen(exportParams)
	}
	//入库操作
	const handlePush = (record) =>{
		pushRef.value.onOpen(record)
	}
	//出库操作
	const handlePop = (record) =>{
		popRef.value.onOpen(record)
	}
</script>
