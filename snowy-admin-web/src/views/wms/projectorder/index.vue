<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="状态" name="orderAudit">
						<a-select v-model:value="searchFormState.orderAudit">
							<a-select-option value="0">未审核</a-select-option>
							<a-select-option value="1">审核中</a-select-option>
							<a-select-option value="2">通过</a-select-option>
							<a-select-option value="3">未通过</a-select-option>
						</a-select>
						<!-- <a-input
							v-model:value="searchFormState.orderAudit"
							placeholder="请输入销售订单审核(0:未审核 1:审核中 2:通过 3：未通过)"
						/> -->
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="合同编号" name="contractCode">
						<a-input v-model:value="searchFormState.contractCode" placeholder="请输入合同编号" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="项目名称" name="orderName">
						<a-input v-model:value="searchFormState.orderName" placeholder="请输入项目名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6" v-show="advanced">
					<a-form-item label="要求交货日期" name="requestDate">
						<a-range-picker v-model:value="searchFormState.requestDate" value-format="YYYY-MM-DD HH:mm:ss" />
					</a-form-item>
				</a-col>
				<a-col :span="6" v-show="advanced">
					<a-form-item label="签订日期" name="conclusionDate">
						<a-range-picker v-model:value="searchFormState.conclusionDate" value-format="YYYY-MM-DD HH:mm:ss" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
					<a @click="toggleAdvanced" style="margin-left: 8px">
						{{ advanced ? '收起' : '展开' }}
						<component :is="advanced ? 'up-outlined' : 'down-outlined'" />
					</a>
				</a-col>
			</a-row>
		</a-form>
	</a-card>
	<a-card style="margin-top: 16px">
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
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizProjectOrderAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizProjectOrderBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizProjectOrder"
						:isDeleteFlag="isDeleteFlag"
					/>
					<a-button type="primary" v-if="hasPerm('bizProjectOrderBatchSubmit')" @click="submitBatchAuditInfo">
						批量提交
					</a-button>
					<a-button type="primary" v-if="hasPerm('bizProjectOrderBatchAudit')" @click="submitBatchAudit">
						批量审核
					</a-button>
				</a-space>
			</template>
			<template #bodyCell="{ column, record, text }">
				<template v-if="column.dataIndex === 'contractAnnex'">
					<!-- {{ formatMoney(record.amount) }} -->
					<a v-if="text" :href="text" target="_blank">附件下载</a>
				</template>
				<template v-if="column.dataIndex === 'orderAudit'">
					<a-tag :color="text === 0 ? 'red' : text === 1 ? 'blue' : text === 2 ? 'green' : 'pink'">{{
						text === 0 ? '未审核' : text === 1 ? '审核中' : text === 2 ? '通过' : text === 3 ? '未通过' : ''
					}}</a-tag>
				</template>
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a-button
							type="link"
							@click="formRef.onOpen(record)"
							v-if="hasPerm('bizProjectOrderEdit')"
							:disabled="record.orderAudit != 0"
							>编辑</a-button
						>
						<a-divider type="vertical" v-if="hasPerm(['bizProjectOrderEdit', 'bizProjectOrderDelete'], 'and')" />

						<a
							@click="submitAuditInfo(record)"
							v-if="hasPerm('bizProjectOrderSubmit')"
							:disabled="record.orderAudit != 1"
							>提交</a
						>
						<a-divider type="vertical" />
						<a
							@click="auditFormRef.onOpen(record)"
							v-if="hasPerm('bizProjectOrderAudit')"
							:disabled="record.orderAudit != 2 || record.orderAudit != 3"
							>审核</a
						>

						<a-divider type="vertical" />

						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizProjectOrder(record)">
							<a-button
								type="link"
								danger
								size="small"
								:disabled="record.orderAudit != 0"
								v-if="hasPerm('bizProjectOrderDelete')"
								>删除</a-button
							>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<auditForm ref="auditFormRef" @successful="tableRef.clearRefreshSelected()" />
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="projectorder">
	import dayjs from 'dayjs'
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import auditForm from './auditForm.vue'
	import bizProjectOrderApi from '@/api/wms/bizProjectOrderApi'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const auditFormRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	// 查询区域显示更多控制
	const advanced = ref(false)
	const toggleAdvanced = () => {
		advanced.value = !advanced.value
	}
	const isDeleteFlag = ref(false)
	const columns = [
		{
			title: '序号',
			dataIndex: 'index',
			customRender: ({ index }) => index + 1,
			align: 'center'
		},

		{
			title: '客户',
			dataIndex: 'customerName',
			align: 'center'
		},
		{
			title: '合同编号',
			dataIndex: 'contractCode',
			align: 'center'
		},
		{
			title: '项目名称',
			dataIndex: 'orderName',
			align: 'center'
		},
		{
			title: '总金额',
			dataIndex: 'amount',
			align: 'center'
		},
		{
			title: '折扣金额',
			dataIndex: 'discountAmount',
			align: 'center'
		},
		{
			title: '应付金额',
			dataIndex: 'actualAmount',
			align: 'center'
		},

		{
			title: '要求交货日期',
			dataIndex: 'requestDate',
			align: 'center',
			customRender: ({ text }) => {
				return text ? dayjs(text).format('YYYY-MM-DD') : ''
			}
		},
		{
			title: '签订日期',
			dataIndex: 'conclusionDate',
			align: 'center',
			customRender: ({ text }) => {
				return text ? dayjs(text).format('YYYY-MM-DD') : ''
			}
		},
		{
			title: '业务员',
			dataIndex: 'salesName',
			align: 'center'
		},
		{
			title: '项目经理',
			dataIndex: 'projectManagerName',
			align: 'center'
		},
		{
			title: '合同附件',
			dataIndex: 'contractAnnex',
			align: 'center'
		},
		{
			title: '状态',
			dataIndex: 'orderAudit',
			align: 'center'
		},
		// {
		// 	title: '审核用户',
		// 	dataIndex: 'auditUser',
		// 	align: 'center'
		// },
		// {
		// 	title: '审核结果',
		// 	dataIndex: 'result',
		// 	align: 'center'
		// },
		{
			title: '备注',
			dataIndex: 'notes',
			align: 'center'
		}
		// {
		// 	title: '排序码',
		// 	dataIndex: 'sortCode',
		// 	align: 'center'
		// },
		// {
		// 	title: '扩展信息',
		// 	dataIndex: 'extJson',
		// 	align: 'center'
		// }
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizProjectOrderEdit', 'bizProjectOrderDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '350px'
		})
	}
	const selectedRowKeys = ref([])
	const selectedRowInfos = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = ref([])
				selectedRowInfos.value = ref([])
			}
		},
		rowSelection: {
			onChange: (selectedRowKey, selectedRows) => {
				selectedRowKeys.value = selectedRowKey
				selectedRowInfos.value = selectedRows
				if (selectedRows.length > 0) {
					isDeleteFlag.value = selectedRows.some((item) => item.productState == 0)
				} else {
					isDeleteFlag.value = false
				}
			}
		}
	}
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		// requestDate范围查询条件重载
		if (searchFormParam.requestDate) {
			searchFormParam.startRequestDate = searchFormParam.requestDate[0]
			searchFormParam.endRequestDate = searchFormParam.requestDate[1]
			delete searchFormParam.requestDate
		}
		// conclusionDate范围查询条件重载
		if (searchFormParam.conclusionDate) {
			searchFormParam.startConclusionDate = searchFormParam.conclusionDate[0]
			searchFormParam.endConclusionDate = searchFormParam.conclusionDate[1]
			delete searchFormParam.conclusionDate
		}
		return bizProjectOrderApi.bizProjectOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}

	//批量暂停\批量终止\批量提交
	const submitBatchAudit = (value) => {
		if (selectedRowKeys.value.length) {
			let status = selectedRowInfos.value[0].every((item) => item.orderAudit === 0)
			if (status) {
				auditFormRef.value.onOpen(selectedRowKeys)
			} else {
				message.warning('请选择已经审核的销售订单')
			}
		} else {
			message.warning('请选择需要审核的销售订单')
		}
	}
	//提交审核
	const submitAuditInfo = (record) => {
		let params = {
			bizProjectOrderIdList: [record.id],
			auditStatus: 1
		}

		bizProjectOrderApi.bizProjectOrderAudit(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	//提交批量审核
	const submitBatchAuditInfo = () => {
		if (selectedRowKeys.value.length) {
			let status = selectedRowInfos.value[0].every((item) => item.orderAudit === 0)
			if (status) {
				let params = {
					bizProjectOrderIdList: selectedRowKeys.value,
					auditStatus: 1
				}
				bizProjectOrderApi.bizProjectOrderAudit(params).then(() => {
					tableRef.value.refresh(true)
				})
			} else {
				message.warning('请选择未审核的销售订单')
			}
		} else {
			message.warning('请选择需要审核的销售订单')
		}
	}
	// 删除
	const deleteBizProjectOrder = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizProjectOrderApi.bizProjectOrderDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizProjectOrder = (params) => {
		bizProjectOrderApi.bizProjectOrderDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
