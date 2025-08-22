<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="生产工单编号" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入生产工单编号" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="生产工单名称" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入生产工单名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="工单状态" name="state">
						<a-input v-model:value="searchFormState.state" placeholder="请输入工单状态" />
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
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpProductProductOrderAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('erpProductProductOrderBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchErpProductProductOrder"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('erpProductProductOrderEdit')">编辑</a>
						<a @click="changeStatus(record)" v-if="record.state == '待启用'"> 启动 </a>
						<a @click="testformRef.onOpen(record)" v-if="record.state == '待检验'"> 成品检验 </a>
						<a @click="testrecordformRef.onOpen(record)" v-if="record.state == '已完成'"> 检验记录 </a>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteErpProductProductOrder(record)">
							<a v-if="hasPerm('erpProductProductOrderDelete')" style="color: #ff4d4f">删除</a>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<TestForm ref="testformRef" @successful="tableRef.refresh(true)" />
	<TestRecordForm ref="testrecordformRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpproductproductorder">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import erpProductProductOrderApi from '@/api/erp/erpProductProductOrderApi'
	import { message } from 'ant-design-vue'
	import { onMounted } from 'vue'
	import { useRouter } from 'vue-router' // 导入路由
  import TestForm from '../erpfinishproductinspectionrecord/form.vue'
	import TestRecordForm from './components/testRecordForm.vue'

	const router = useRouter() // 获取路由实例
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const testformRef = ref()
	const testrecordformRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '生产工单编号',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '生产工单名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '生产班组',
			dataIndex: 'team',
			align: 'center'
		},
		{
			title: '工单开始日期',
			dataIndex: 'startDate',
			align: 'center'
		},
		{
			title: '工单完工日期',
			dataIndex: 'endDate',
			align: 'center'
		},
		{
			title: '工单状态',
			dataIndex: 'state',
			align: 'center'
		},
		{
			title: '产成品批次号',
			dataIndex: 'productBillCode',
			align: 'center'
		},
		{
			title: '生产计划ID',
			dataIndex: 'productionPlanId',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['erpProductProductOrderEdit', 'erpProductProductOrderDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '170px'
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
		return erpProductProductOrderApi
			.erpProductProductOrderPage(Object.assign(parameter, searchFormParam))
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
	const deleteErpProductProductOrder = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		erpProductProductOrderApi.erpProductProductOrderDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchErpProductProductOrder = (params) => {
		erpProductProductOrderApi.erpProductProductOrderDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	//切换状态
	const changeStatus = (record) => {
		const params = {
			...record,
			state: '待检验'
		}
		erpProductProductOrderApi.erpProductProductOrderSubmitForm(params, true).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 监听路由变化
	watch(
		() => router.path,
		(newPath, oldPath) => {
			if (newPath === '/erp/erpproductproductplan') {
				// 调用你的数据加载方法
				loadData()
			}
		}
	)

	// 或者更精确的监听方式
	watch(
		() => router.query,
		(newQuery) => {
			// 当有特定查询参数变化时刷新
			loadData()
		},
		{ deep: true }
	)
</script>
