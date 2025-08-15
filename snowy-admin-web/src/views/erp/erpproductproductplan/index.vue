<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="生产计划编号" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入生产计划编号" />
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
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpProductProductPlanAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('erpProductProductPlanBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchErpProductProductPlan"
					/>
					<a-button @click="handleImport">
						<template #icon><import-outlined /></template>
						<span>导入</span>
					</a-button>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('erpProductProductPlanEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['erpProductProductPlanEdit', 'erpProductProductPlanDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteErpProductProductPlan(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('erpProductProductPlanDelete')">删除</a-button>
						</a-popconfirm>
						<a>
							<a-button
								type="link"
								danger
								size="small"
								:disabled="record.existProductOrder"
								@click="actionProductPlan(record)"
								>执行</a-button
							>
						</a>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<!-- 导入组件 -->
	<Qualitymanagementimport ref="importRef" @importSuccess="handleImportSuccess" />
</template>

<script setup name="erpproductproductplan">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
  import Form from './form.vue'
	import Qualitymanagementimport from './components/qualitymanagementimport.vue'
	import erpProductProductPlanApi from '@/api/erp/erpProductProductPlanApi'
	import { message } from 'ant-design-vue'
	import { onMounted } from 'vue'
	import { useRouter } from 'vue-router' // 导入路由
	const router = useRouter() // 获取路由实例
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
  const formRef = ref()
	const importRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	//是否存在工单了
	const existOrder = ref()
	const columns = [
		{
			title: '生产计划编号',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '销售订单',
			dataIndex: 'saleOrderName',
			align: 'center'
		},
		{
			title: '客户编号',
			dataIndex: 'customNumber',
			align: 'center'
		},
		{
			title: '计划开始日期',
			dataIndex: 'startDate',
			align: 'center'
		},
		{
			title: '计划完工日期',
			dataIndex: 'endDate',
			align: 'center'
		},
		{
			title: '领料仓库',
			dataIndex: 'stockName',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['erpProductProductPlanEdit', 'erpProductProductPlanDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '180px'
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
		return erpProductProductPlanApi
			.erpProductProductPlanPage(Object.assign(parameter, searchFormParam))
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
	const deleteErpProductProductPlan = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		erpProductProductPlanApi.erpProductProductPlanDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchErpProductProductPlan = (params) => {
		erpProductProductPlanApi.erpProductProductPlanDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	//执行生产计划
	const actionProductPlan = async (params) => {
		try {
			const res = await erpProductProductPlanApi.actionProductPlan(params)
			if (res.warning) {
				// 如果返回error信息，弹出提示
				message.warning(res.warning)
			} else if (res.error) {
				message.warning(res.error)
			} else if (res.sucess) {
				// 如果返回success，弹出成功提示并跳转
				message.success(res.success)
			} else {
				// 其他成功情况
				message.success(res.msg || '操作成功')
			}
			router.push({
				path: '/erp/erpproductproductorder',
				state: { shouldRefresh: true }
			})
		} catch (error) {
			// 捕获异常情况
			console.error('生产计划下推出错:', error)
			message.error('请求失败，请稍后重试')
		}
	}
	//生产计划已经执行？
	const existProductOrder = (record) => {
		let params = {
			id: record.id
		}
		return erpProductProductPlanApi.existProductOrder(params)
	}

	onMounted(() => {
		if (router.currentRoute.value.state?.shouldRefresh) {
			loadData()
			// 清除状态，避免后退时再次触发
			router.replace({ ...router.currentRoute.value, state: {} })
		}
	})

	// 导入操作
	const handleImport = () => {
		importRef.value.onOpen()
	}

	// 处理导入成功
	const handleImportSuccess = () => {
		tableRef.value.refresh(true)
	}

</script>
