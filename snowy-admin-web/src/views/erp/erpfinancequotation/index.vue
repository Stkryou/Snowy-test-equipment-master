<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="报价单编码" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入报价单编码" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="出库仓库" name="outboundWarehouse">
						<a-input v-model:value="searchFormState.outboundWarehouse" placeholder="请输入出库仓库" />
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
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpFinanceQuotationAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('erpFinanceQuotationBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchErpFinanceQuotation"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a-button type="primary" @click="quotationFlwSend(record)" v-if="record.flwState != 'COMPLETED'">
							<template #icon><plus-outlined /></template>
							发起报价单审批流程
						</a-button>
						<a-button type="primary" v-if="record.flwState === 'COMPLETED'" @click="pushDown(record)"> 下推 </a-button>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('erpFinanceQuotationEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['erpFinanceQuotationEdit', 'erpFinanceQuotationDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteErpFinanceQuotation(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('erpFinanceQuotationDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="erpfinancequotation">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import erpFinanceQuotationApi from '@/api/erp/erpFinanceQuotationApi'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import processMyApi from '@/api/flw/processMyApi'
	import { message } from 'ant-design-vue'
	import { useRouter } from 'vue-router' // 导入路由
	const router = useRouter() // 获取路由实例
	const startProcessRef = ref()
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const myModelList = ref([])
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '报价单编码',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '客户编码',
			dataIndex: 'customNumber',
			align: 'center'
		},
		{
			title: '出库仓库',
			dataIndex: 'outboundWarehouse',
			align: 'center'
		},
		{
			title: '报价日期',
			dataIndex: 'quatationDate',
			align: 'center'
		},
		{
			title: '销售原价总额',
			dataIndex: 'totalOriginalPrice',
			align: 'center'
		},
		{
			title: '优惠金额',
			dataIndex: 'discountAmount',
			align: 'center'
		},
		{
			title: '整单折扣率',
			dataIndex: 'discountRate',
			align: 'center'
		},
		{
			title: '销售订单金额（含税）',
			dataIndex: 'agreedTotalPrice',
			align: 'center'
		},
		{
			title: '报价毛利率',
			dataIndex: 'quotationGrossMargin',
			align: 'center'
		},
		{
			title: '成本总价',
			dataIndex: 'totalCost',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['erpFinanceQuotationEdit', 'erpFinanceQuotationDelete'])) {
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
		return erpFinanceQuotationApi.erpFinanceQuotationPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteErpFinanceQuotation = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		erpFinanceQuotationApi.erpFinanceQuotationDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchErpFinanceQuotation = (params) => {
		erpFinanceQuotationApi.erpFinanceQuotationDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	// 发起报价单审批流程
	const isLoading = ref(false)
	const FLOW_NAME = '报价单审批流程'

	const quotationFlwSend = async (record) => {
		try {
			isLoading.value = true
			const data = await processMyApi.processMyModelList()
			myModelList.value = data

			// 检查返回数据有效性
			if (!myModelList.value || !Array.isArray(myModelList.value)) {
				message.error({
					content: '获取流程模型列表失败，请检查系统配置',
					duration: 3
				})
				return
			}

			// 获取报价单审批流程
			const flow = myModelList.value.find((item) => item.name === FLOW_NAME)

			if (!flow) {
				message.warning({
					content: `未找到"${FLOW_NAME}"流程配置，请联系管理员进行配置`,
					duration: 4
				})
				return
			}

			startProcessRef.value.onOpen(flow.id, 'NEW')
		} catch (error) {
			message.error({
				content: '系统异常，获取流程模型失败，请稍后重试',
				duration: 3
			})
		} finally {
			isLoading.value = false
		}
	}
	//流程下推-报价单生成销售订单
	const pushDown = async (params) => {
		try {
			const res = await erpFinanceQuotationApi.erpFinanceQuotationPushDown(params)
			console.log('API数据：', res)
			if (res.error) {
				// 如果返回error信息，弹出提示
				message.warning(res.error)
			} else if (res.sucess) {
				// 如果返回success，弹出成功提示并跳转
				message.success(res.success)
				// 其他成功情况
				message.success(res.msg || '操作成功')
			}
			router.push('/erp/erpsaleorder')
		} catch (error) {
			// 捕获异常情况
			console.error('下推报价单出错:', error)
			message.error('请求失败，请稍后重试')
		}
	}

	// const purchaseTypeOptions = tool.dictList('MATERIAL_TYPE')
</script>
