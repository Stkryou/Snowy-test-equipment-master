<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="5">
					<a-form-item label="任务清单名称" name="actionName">
						<a-input v-model:value="searchFormState.actionName" placeholder="请输入任务清单名称" />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="清单类型" name="actionType">
						<a-input v-model:value="searchFormState.actionType" placeholder="请输入清单类型" />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="产品编码" name="productNumber">
						<a-input v-model:value="searchFormState.productNumber" placeholder="请输入产品编码" />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="选择日期" name="createTime">
						<a-date-picker v-model:value="searchFormState.createTime" placeholder="请选择日期" style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
		<s-table ref="tableRef1" :columns="columns1" :data="list" :alert="options.alert.show" bordered
			:row-key="(record) => record.id" :tool-config="toolConfig" v-if="list.length > 0">
		</s-table>
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
		>
			<template #operator>
				<a-space class="table-operator">
					<a-button type="primary" v-if="hasPerm('qualityManagmentInspectionActionAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('qualityManagmentInspectionActionBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchQualityManagmentInspectionAction"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'executeCheck'">
					<a-space>
						<a-button type="link" size="small" @click="handleInspection(record)">检查</a-button>
					</a-space>
				</template>
				<template v-if="column.dataIndex === 'actionName'">
					<a-button type="link" size="small" @click="handleInspection(record)">{{ record.actionName }}</a-button>
				</template>
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a-button type="link" size="small" @click="handleResult(record)">台账</a-button>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>

	<Taskform ref="taskformRef" @successful="tableRef.refresh(true)" />
	<TaskResultForm ref="taskresultRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualitymanagmentinspectionaction">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Taskform from './components/taskform.vue'
	import TaskResultForm from './components/taskresultform.vue'
  import { ref } from 'vue'
	import { useRoute } from 'vue-router'
	import qualityManagmentInspectionActionApi from '@/api/qms/qualityManagmentInspectionActionApi'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
  
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const taskformRef = ref()
  const taskresultRef = ref()
	const Route = useRoute()
	onMounted(() => {
		if (Route.query.list) {
			list.value = Route.query.list
			taskCode
		}
	})
	const list = ref([])
	const columns1 = [
	{
		title: '生产任务',
		dataIndex: 'taskCode',
		align: 'center',
		fixed: 'left',
		width: 200,
	},
	{
		title: '产品编码',
		dataIndex: 'productNumber',
		align: 'center'
	},
	{
		title: '产品名称',
		dataIndex: 'productName',
		align: 'center',
		width: 200,
	},
	{
		title: '规格型号',
		dataIndex: 'productSpecification',
		align: 'center',
		width: 200,
	},
	{
		title: '生产车间',
		dataIndex: 'workshop',
		align: 'center'
	},
	{
		title: '生产线',
		dataIndex: 'productLine',
		align: 'center'
	},
	{
		title: '计划数量',
		dataIndex: 'plannedQuantity',
		align: 'center'
	},
	{
		title: '任务状态',
		dataIndex: 'taskState',
		align: 'center',
		customRender: ({ text }) => {
			const status = statusMap[text];
			return status ? status.text : text;
		},
	},
	{
		title: '创建时间',
		dataIndex: 'createTime',
		align: 'center',
		customRender: ({ text }) => {
			return dayjs(text).format('YY-MM-DD HH:mm:ss');
		}
	},
	{
		title: '创建人',
		dataIndex: 'createUserName',
		align: 'center'
	}
]
	const columns = [
		{
			title: '清单类型',
			dataIndex: 'actionType',
			align: 'center'
		},
		{
			title: '产品编码',
			dataIndex: 'productNumber',
			align: 'center'
		},
		{
			title: '执行检查',
			dataIndex: 'executeCheck',
			align: 'center'
		},
		{
			title: '任务清单名称',
			dataIndex: 'actionName',
			align: 'center'
		},
		{
			title: '任务清单检查结果',
			dataIndex: 'result',
			align: 'center'
		},

		{
			title: '创建人',
			dataIndex: 'createUserName',
			align: 'center'
		},
		{
			title: '创建时间',
			dataIndex: 'createTime',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	// // if ({{ formData.value.result }} === '合格') {
	columns.push({
		title: '操作',
		dataIndex: 'action',
		align: 'center',
		width: '150px'
	})
	// // }

	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: false,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		}
	}
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		return qualityManagmentInspectionActionApi
			.qualityManagmentInspectionActionPage(Object.assign(parameter, searchFormParam))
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
	const deleteQualityManagmentInspectionAction = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		qualityManagmentInspectionActionApi.qualityManagmentInspectionActionDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchQualityManagmentInspectionAction = (params) => {
		qualityManagmentInspectionActionApi.qualityManagmentInspectionActionDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	// 处理质检任务检查
	const handleInspection = (record) => {
		taskformRef.value.onOpen(record)
	}

	//处理质检结果清单
	const handleResult = (record) => {
		taskresultRef.value.onOpen(record)
	}
</script>
