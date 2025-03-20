<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="物资名称" name="materialName">
						<a-input v-model:value="searchFormState.materialName" placeholder="请输入物资名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="采购类型" name="purchaseType">
						<a-select
							v-model:value="searchFormState.purchaseType"
							placeholder="请选择采购类型"
							:options="purchaseTypeOptions"
						/>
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
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
		>
			<template #operator class="table-operator">
				<a-space>
					<a-button type="primary" @click="FlowSend()">
						<template #icon><plus-outlined /></template>
						发起采购需求申请流程
					</a-button>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'purchaseType'">
					{{ $TOOL.dictTypeData('MATERIAL_TYPE', record.purchaseType) }}
				</template>
				<!-- <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('flowPurchaserequestformEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['flowPurchaserequestformEdit', 'flowPurchaserequestformDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteFlowPurchaserequestform(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('flowPurchaserequestformDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template> -->
			</template>
		</s-table>
	</a-card>

	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="flowpurchaserequestform">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import flowPurchaserequestformApi from '@/api/srm/flowPurchaserequestformApi'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import dayjs from 'dayjs'
	import processMyApi from '@/api/flw/processMyApi'
	import { message } from 'ant-design-vue'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const startProcessRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const myModelList = ref([])

	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '序号',
			align: 'center',
			width: 60,
			customRender: ({ index }) => index + 1
		},
		{
			title: '申请部门',
			align: 'center',
			dataIndex: 'department'
		},
		{
			title: '申请人',
			align: 'center',
			dataIndex: 'applicant'
		},
		{
			title: '物资名称',
			align: 'center',
			dataIndex: 'materialName'
		},
		{
			title: '规格型号',
			align: 'center',
			dataIndex: 'specifications'
		},
		{
			title: '采购类型',
			align: 'center',
			dataIndex: 'purchaseType'
		},
		{
			title: '单位',
			align: 'center',
			dataIndex: 'unit'
		},
		{
			title: '数量',
			align: 'center',
			dataIndex: 'quantity'
		},
		{
			title: '预算单价',
			align: 'center',
			dataIndex: 'budgetPrice'
		},

		{
			title: '预算总额',
			align: 'center',
			dataIndex: 'totalBudget'
		},
		{
			title: '采购原因',
			align: 'center',
			dataIndex: 'reason'
		},

		{
			title: '紧急程度',
			align: 'center',
			dataIndex: 'urgency'
		},

		{
			title: '申请日期',
			align: 'center',
			dataIndex: 'applyDate',
			customRender: ({ text }) => dayjs(text).format('YYYY-MM-DD')
		},
		{
			title: '联系电话',
			align: 'center',
			dataIndex: 'contactPhone'
		}
	]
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
		return flowPurchaserequestformApi
			.flowPurchaserequestformPage(Object.assign(parameter, searchFormParam))
			.then((data) => {
				return data
			})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}

	// 发起采购需求申请流程
	const isLoading = ref(false)
	const FLOW_NAME = '采购需求申请流程'

	const FlowSend = async () => {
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

			// 获取采购需求申请流程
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

	const purchaseTypeOptions = tool.dictList('MATERIAL_TYPE')
</script>
