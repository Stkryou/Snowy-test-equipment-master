<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="生产任务" name="taskCode">
						<a-input v-model:value="searchFormState.taskCode" placeholder="请输入生产任务" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="产品名称" name="productName">
						<a-input v-model:value="searchFormState.productName" placeholder="请输入产品名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="产品编码" name="productNumber">
						<a-input v-model:value="searchFormState.productNumber" placeholder="请输入产品编码" allow-clear />
					</a-form-item>
				</a-col>
				<!-- <a-col :span="6">
					<a-form-item label="生产车间" name="workshop">
						<a-input v-model:value="searchFormState.workshop" placeholder="请输入生产车间" />
					</a-form-item>
				</a-col> -->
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
		>
			<template #operator>
				<a-space>
					<a-button
						type="primary"
						@click="formRef.onOpen()"
						v-if="hasPerm('qualityManagmentInspectionProductOrderAdd')"
					>
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button @click="handleImport">
						<template #icon><import-outlined /></template>
						<span>{{ $t('common.imports') }}</span>
					</a-button>
					<!-- <xn-batch-button
						v-if="hasPerm('qualityManagmentInspectionProductOrderBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchQualityManagmentInspectionProductOrder"
					/> -->
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a-button
							type="link"
							@click="formRef.onOpen(record)"
							v-if="hasPerm('qualityManagmentInspectionProductOrderEdit')"
						>
							编辑
						</a-button>
						<a-divider
							type="vertical"
							v-if="
								hasPerm(
									['qualityManagmentInspectionProductOrderEdit', 'qualityManagmentInspectionProductOrderDelete'],
									'and'
								)
							"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteQualityManagmentInspectionProductOrder(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('qualityManagmentInspectionProductOrderDelete')">
								删除
							</a-button>
						</a-popconfirm>
					</a-space>
				</template>
				<template v-if="column.dataIndex === 'generateInspectionTask'">
					<a-button
						type="link"
						size="small"
						@click="generateInspectionTask(record, '首检')"
						:disabled="record.inspectionStatus.CHECK_TYPE_FIRST"
						>首检</a-button
					>

					<a-button
						type="link"
						size="small"
						@click="generateInspectionTask(record, '巡检')"
						:disabled="record.inspectionStatus.CHECK_TYPE_PATROL"
						>巡检</a-button
					>

					<a-button
						type="link"
						size="small"
						@click="generateInspectionTask(record, '末检')"
						:disabled="record.inspectionStatus.CHECK_TYPE_FINAL"
						>末检</a-button
					>

					<a-button type="link" size="small" @click="generateInspectionTask(record, '自检')">自检</a-button>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<Formzjzx ref="formzjzxRef" @successful="tableRef.refresh(true)" />

	<!-- 导入组件 -->
	<Qualitymanagementimport ref="importRef" @importSuccess="handleImportSuccess" />
</template>

<script setup name="qualitymanagmentinspectionproductorder">
	import tool from '@/utils/tool'
	import dayjs from 'dayjs'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import Formzjzx from './formzjzx.vue'
	import { ref, computed } from 'vue'
	import qualityManagmentInspectionProductOrderApi from '@/api/qms/qualityManagmentInspectionProductOrderApi'
	import Qualitymanagementimport from './qualitymanagementimport.vue'
	import { Tag } from 'ant-design-vue'

	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const formzjzxRef = ref()
	const importRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	// 列配置对象（key为dataIndex，value为显示状态）
	const columnVisibility = ref({
		modelId: false // 控制modelId列显示
	})
	//任务状态显示增强
	const statusMap = {
		0: { text: '新单', color: 'block' },
		2: { text: '在制', color: 'blue' },
		5: { text: '完工', color: 'green' },
		'02': { text: '返工', color: 'red' }
	}
	const columns = [
		{
			title: '生产任务',
			dataIndex: 'taskCode',
			align: 'center',
			fixed: 'left',
			width: 200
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
			width: 200
		},
		{
			title: '规格型号',
			dataIndex: 'productSpecification',
			align: 'center',
			width: 200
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
				const status = statusMap[text]
				return status ? status.text : text
			}
		},
		{
			title: '创建时间',
			dataIndex: 'createTime',
			align: 'center',
			customRender: ({ text }) => {
				return dayjs(text).format('YY-MM-DD HH:mm:ss')
			}
		},
		{
			title: '创建人',
			dataIndex: 'createUserName',
			align: 'center'
		},
		{
			title: '生成检查任务',
			dataIndex: 'generateInspectionTask',
			align: 'center',
			width: '200px',
			fixed: 'right'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['qualityManagmentInspectionProductOrderEdit', 'qualityManagmentInspectionProductOrderDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '150px',
			fixed: 'right'
		})
	}
	// 动态计算可见列
	const visibleColumns = computed(() => {
		return allColumns.value.filter((column) => {
			// 根据columnVisibility动态判断
			return columnVisibility.value[column.dataIndex] !== false
		})
	})
	// 切换列显示的方法
	const toggleColumn = (dataIndex) => {
		columnVisibility.value[dataIndex] = !columnVisibility.value[dataIndex]
	}
	//执行检查
	const generateInspectionTask = (record, checkType) => {
		console.log(record, checkType)
		formzjzxRef.value.onOpen(record, checkType)
	}

	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: false,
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
		return qualityManagmentInspectionProductOrderApi
			.qualityManagmentInspectionProductOrderPage(Object.assign(parameter, searchFormParam))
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
	const deleteQualityManagmentInspectionProductOrder = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		qualityManagmentInspectionProductOrderApi.qualityManagmentInspectionProductOrderDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchQualityManagmentInspectionProductOrder = (params) => {
		qualityManagmentInspectionProductOrderApi.qualityManagmentInspectionProductOrderDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}

	//导入
	const handleImport = () => {
		importRef.value.onOpen()
	}
	//导入成功
	const handleImportSuccess = () => {
		tableRef.value.refresh(true)
	}
</script>

<style>
	/* 关键样式 */
	.hidden-column {
		visibility: hidden !important;
		/* 隐藏元素但保留空间 */
		opacity: 0 !important;
		/* 完全透明 */
		pointer-events: none !important;
		/* 禁用交互（可选） */
	}
</style>

<style scoped>
	.word-wrap-span {
		word-wrap: break-word;
		overflow-wrap: break-word;
	}
</style>
