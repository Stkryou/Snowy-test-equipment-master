<template>
	<a-card :bordered="false">
		<!-- 搜索表单 -->
		<a-form ref="searchFormRef" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="模版名称" name="moudleName">
						<a-input v-model:value="searchFormState.moudleName" placeholder="请输入模版名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-space>
						<a-button type="primary" @click="handleSearch">查询</a-button>
						<a-button @click="handleReset">重置</a-button>
					</a-space>
				</a-col>
			</a-row>
		</a-form>

		<!-- 表格 -->
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="tableAlert"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
			:row-selection="rowSelection"
		>
			<!-- 表格顶部操作区 -->
			<template #operator>
				<a-space class="table-operator">
					<a-button type="primary" @click="handleAdd" v-if="hasPerm('qualityManagementInspectionDefModelAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button type="primary" @click="exportModel"> 导出模版 </a-button>
					<a-button @click="handleImport">
						<template #icon><import-outlined /></template>
						<span>{{ $t('common.imports') }}</span>
					</a-button>
					<!-- <xn-batch-button
						v-if="hasPerm('qualityManagementInspectionDefModelBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="handleBatchDelete"
					/> -->
				</a-space>
			</template>

			<!-- 表格行操作 -->
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="handleEdit(record)" v-if="hasPerm('qualityManagementInspectionDefModelEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="
								hasPerm(['qualityManagementInspectionDefModelEdit', 'qualityManagementInspectionDefModelDelete'], 'and')
							"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="handleDelete(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('qualityManagementInspectionDefModelDelete')"
								>删除</a-button
							>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>

	<!-- 导入组件 -->
	<Qualitymanagementimport ref="importRef" @importSuccess="handleImportSuccess" />

	<!-- 表单组件 -->
	<Form ref="formRef" @successful="handleFormSuccess" />
</template>

<script setup name="qualitymanagementinspectiondefmodel">
	import { ref, reactive, computed, onMounted } from 'vue'
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './components/form.vue'
	import qualityManagementInspectionDefModelApi from '@/api/qms/qualityManagementInspectionDefModelApi'
	import Qualitymanagementimport from './components/qualitymanagementimport.vue'
	import { message } from 'ant-design-vue'
	import downloadUtil from '@/utils/downloadUtil'

	// 组件引用
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const importRef = ref()

	// 表单状态
	const searchFormState = ref({})

	// 表格状态
	const selectedRowKeys = ref([])

	// 表格配置
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }

	// 表格列定义
	const baseColumns = [
		{ title: '模版名称', dataIndex: 'moudleName', align: 'center' },
		{ title: '产品编号', dataIndex: 'productNumber', align: 'center' },
		{ title: '产品名称', dataIndex: 'productName', align: 'center' },
		{ title: '规格型号', dataIndex: 'productSpecification', align: 'center' }
	]

	// 根据权限动态添加操作列
	const columns = computed(() => {
		const cols = [...baseColumns]
		if (hasPerm(['qualityManagementInspectionDefModelEdit', 'qualityManagementInspectionDefModelDelete'])) {
			cols.push({
				title: '操作',
				dataIndex: 'action',
				align: 'center',
				width: '150px'
			})
		}
		return cols
	})

	// 表格选择配置
	const tableAlert = {
		show: true,
		clear: () => {
			selectedRowKeys.value = []
		}
	}

	const rowSelection = {
		onChange: (selectedRowKey) => {
			selectedRowKeys.value = selectedRowKey
		}
	}

	// 加载表格数据
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		return qualityManagementInspectionDefModelApi
			.qualityManagementInspectionDefModelPage(Object.assign(parameter, searchFormParam))
			.then((data) => data)
	}

	const exportModel = () => {
		if (!selectedRowKeys.value || selectedRowKeys.value.length === 0) {
			message.warn('请至少选中一个模版导出')
			return
		}
		const params = {
			ids: selectedRowKeys.value
				.map((m) => {
					return m
				})
				.join()
		}
		// const ids = selectedRowKeys.value

		qualityManagementInspectionDefModelApi
			.exportModel(params)
			.then((res) => {
				downloadUtil.resultDownloadZip(res)
				message.success('导出成功')
			})
			.catch((error) => {
				message.error('导出失败: ' + (error.message || '未知错误'))
			})
	}

	// 处理搜索
	const handleSearch = () => {
		tableRef.value.refresh(true)
	}

	// 重置搜索
	const handleReset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}

	// 新增操作
	const handleAdd = () => {
		formRef.value.openForm()
	}

	// 编辑操作
	const handleEdit = (record) => {
		formRef.value.openForm(record)
	}

	// 删除单条记录
	const handleDelete = (record) => {
		const params = [{ id: record.id }]
		qualityManagementInspectionDefModelApi.qualityManagementInspectionDefModelDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}

	// 批量删除
	const handleBatchDelete = (params) => {
		qualityManagementInspectionDefModelApi.qualityManagementInspectionDefModelDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}

	// 导入操作
	const handleImport = () => {
		importRef.value.onOpen()
	}

	// 处理导入成功
	const handleImportSuccess = () => {
		tableRef.value.refresh(true)
	}

	// 处理表单提交成功
	const handleFormSuccess = () => {
		tableRef.value.refresh(true)
	}
</script>
