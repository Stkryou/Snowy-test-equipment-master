<template>
	<a-card :bordered="false">
		<!-- 搜索表单 -->
		<a-form ref="searchFormRef" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="产品编码" name="productNumber">
						<a-input v-model:value="searchFormState.productNumber" placeholder="请输入产品编码" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="产品名称" name="productName">
						<a-input v-model:value="searchFormState.productName" placeholder="请输入产品名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item>
						<a-space>
							<a-button type="primary" @click="handleSearch">
								<template #icon><search-outlined /></template>
								查询
							</a-button>
							<a-button @click="reset">
								<template #icon><reload-outlined /></template>
								重置
							</a-button>
						</a-space>
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>

		<!-- 表格 -->
		<s-table
			ref="tableRef"
			:columns="tableColumns"
			:data="loadData"
			:alert="tableOptions.alert.show"
			bordered
			row-key="id"
			:tool-config="toolConfig"
			:row-selection="tableOptions.rowSelection"
			:scroll="{ x: 'max-content' }"
			sticky
		>
			<!-- 表格顶部操作区 -->
			<template #operator>
				<a-space>
					<!-- <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qualityManagmentInspectionItemAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button> -->
					<a-button
						danger
						:disabled="selectedRowKeys.length === 0"
						v-if="hasPerm('qualityManagmentInspectionItemBatchDelete')"
						@click="deleteBatchQualityManagmentInspectionItem"
					>
						<template #icon><delete-outlined /></template>
						批量删除({{ selectedRowKeys.length }})
					</a-button>
				</a-space>
			</template>

			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'isImageUpload'">
					<span class="word-wrap-span">{{ record.isImageUpload }}</span>
				</template>
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a-button
							type="link"
							@click="formRef.openForm(record)"
							v-if="hasPerm('qualityManagmentInspectionItemEdit')"
						>
							编辑
						</a-button>
						<a-divider
							type="vertical"
							v-if="hasPerm(['qualityManagmentInspectionItemEdit', 'qualityManagmentInspectionItemDelete'], 'and')"
						/>
						<a-popconfirm
							title="确定要删除此质检项目吗？"
							@confirm="deleteQualityManagmentInspectionItem(record)"
							ok-text="确定"
							cancel-text="取消"
							v-if="hasPerm('qualityManagmentInspectionItemDelete')"
						>
							<a-button type="link" danger size="small"> 删除 </a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="onFormSuccess" />
</template>

<script setup name="qualitymanagmentinspectionitem">
	import { ref, computed } from 'vue'
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'
	import { SearchOutlined, ReloadOutlined, DeleteOutlined } from '@ant-design/icons-vue'
	import { debounce } from 'lodash-es'

	// 搜索表单状态
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()

	// 表格工具配置
	const toolConfig = {
		refresh: true,
		height: true,
		columnSetting: true,
		striped: false
	}

	// 选中行数据
	const selectedRowKeys = ref([])

	// 基础列定义
	const baseColumns = [
		{
			title: '产品编码',
			dataIndex: 'productNumber',
			align: 'center',
			fixed: 'left'
		},
		{
			title: '产品名称',
			dataIndex: 'productName',
			align: 'center',
			fixed: 'left'
		},
		{
			title: '规格型号',
			dataIndex: 'productSpecification',
			align: 'center',
			fixed: 'left',
			width: 150
		},
		{
			title: '工序名称',
			dataIndex: 'processName',
			align: 'center'
		},
		{
			title: '质检计划',
			dataIndex: 'inspectionName',
			align: 'center'
		},
		{
			title: '质检项目',
			dataIndex: 'projectName',
			align: 'center'
		},
		{
			title: '标准值',
			dataIndex: 'targetValue',
			align: 'center',
			width: 150
		},
		{
			title: '上控制限',
			dataIndex: 'limitUp',
			align: 'center'
		},
		{
			title: '下控制限',
			dataIndex: 'limitDown',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'abbreviation',
			align: 'center'
		},
		{
			title: '判定结果',
			dataIndex: 'judgmentResult',
			align: 'center'
		},
		{
			title: '图片是否上传',
			dataIndex: 'isImageUpload',
			align: 'center'
		},
		{
			title: '检测工具',
			dataIndex: 'checkTool',
			align: 'center'
		},
		{
			title: '首检数量',
			dataIndex: 'firstCheckNum',
			align: 'center'
		},
		{
			title: '巡检数量',
			dataIndex: 'partRolCheckNum',
			align: 'center'
		},
		{
			title: '自检数量',
			dataIndex: 'selfCheckNum',
			align: 'center'
		},
		{
			title: '末检数量',
			dataIndex: 'finalCheckNum',
			align: 'center'
		}
	]

	// 动态计算表格列
	const tableColumns = computed(() => {
		const columns = [...baseColumns]
		if (hasPerm(['qualityManagmentInspectionItemEdit', 'qualityManagmentInspectionItemDelete'])) {
			columns.push({
				title: '操作',
				dataIndex: 'action',
				align: 'center',
				width: '100px',
				fixed: 'right'
			})
		}
		return columns
	})

	// 表格选择配置
	const tableOptions = {
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = []
			}
		},
		rowSelection: {
			onChange: (selectedRowKey) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}

	// 加载表格数据
	const loadData = async (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		try {
			const data = await qualityManagmentInspectionItemApi.qualityManagmentInspectionItemPage(
				Object.assign(parameter, searchFormParam)
			)
			return data
		} catch (error) {
			console.error('加载数据失败:', error)
			return { data: [], total: 0 }
		}
	}

	// 搜索处理（添加防抖）
	const handleSearch = debounce(() => {
		tableRef.value?.refresh(true)
	}, 300)

	// 表单提交成功回调
	const onFormSuccess = () => {
		tableRef.value?.refresh(true)
	}

	// 重置表单
	const reset = () => {
		searchFormRef.value?.resetFields()
		tableRef.value?.refresh(true)
	}

	// 删除单条记录
	const deleteQualityManagmentInspectionItem = async (record) => {
		try {
			const params = [{ id: record.id }]
			await qualityManagmentInspectionItemApi.qualityManagmentInspectionItemDelete(params)
			tableRef.value?.refresh(true)
		} catch (error) {
			console.error('删除失败:', error)
		}
	}

	// 批量删除记录
	const deleteBatchQualityManagmentInspectionItem = async () => {
		try {
			const params = selectedRowKeys.value.map((id) => ({ id }))
			await qualityManagmentInspectionItemApi.qualityManagmentInspectionItemDelete(params)
			tableRef.value?.clearRefreshSelected()
		} catch (error) {
			console.error('批量删除失败:', error)
		}
	}
</script>

<style scoped>
	.word-wrap-span {
		word-wrap: break-word;
		overflow-wrap: break-word;
	}
</style>
