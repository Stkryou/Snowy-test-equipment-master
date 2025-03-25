<template>
	<a-card :bordered="false" :body-style="{ 'padding-bottom': '0px' }" class="mb-2">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="8">
					<a-form-item label="名称关键词" name="searchKey">
						<a-input v-model:value="searchFormState.searchKey" placeholder="请输入模块名称关键词" />
					</a-form-item>
				</a-col>
				<a-col :span="8">
					<a-button type="primary" @click="refreshTable">查询</a-button>
					<a-button class="xn-mg08" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
	</a-card>

	<a-card :bordered="false" id="table">
		<vxe-grid
			ref="tableRef"
			:max-height="tableHeight"
			v-bind="gridOptions"
			@checkbox-all="handleCheckboxAll"
			@checkbox-change="handleCheckboxChange"
		>
			<!-- 顶部工具栏 -->
			<template #toolbar_buttons>
				<a-space>
					<a-button type="primary" @click="formRef?.onOpen()" v-if="hasPerm('sysModuleAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('sysModuleBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchModule"
					/>
				</a-space>
			</template>

			<!-- 自定义状态列 -->
			<template #visible="{ row }">
				<a-tag :color="row.visible === 'TRUE' ? 'success' : 'error'" @click="handleVisibleChange(row)">
					{{ row.visible === 'TRUE' ? '是' : '否' }}
				</a-tag>
			</template>

			<!-- 自定义操作列 -->
			<template #action="{ row }">
				<a-space>
					<a @click="formRef?.onOpen(row)" v-if="hasPerm('sysModuleEdit')">编辑</a>
					<a-divider type="vertical" v-if="hasPerm(['sysModuleEdit', 'sysModuleDelete'], 'and')" />
					<a-popconfirm title="确定要删除吗？" @confirm="deleteModule(row)">
						<a-button type="link" danger size="small" v-if="hasPerm('sysModuleDelete')">删除</a-button>
					</a-popconfirm>
				</a-space>
			</template>
		</vxe-grid>

		<Form ref="formRef" @successful="refreshTable" />
	</a-card>
</template>

<script setup name="module">
	import { ref, reactive, computed, onMounted } from 'vue'
	import Form from './form.vue'
	import moduleApi from '@/api/sys/moduleApi'
	import { message } from 'ant-design-vue'
	import { PlusOutlined } from '@ant-design/icons-vue'

	// 响应式状态
	const tableRef = ref(null)
	const searchFormRef = ref(null)
	const formRef = ref(null)
	const selectedRowKeys = ref([])
	const selectedRows = ref([])
	const searchFormState = reactive({
		searchKey: ''
	})

	// 表格高度计算（响应式）
	const tableHeight = computed(() => `${window.innerHeight - 220}px`)

	// 表格列定义
	const createColumns = () => {
		const columns = [
			{ type: 'checkbox', width: 60, align: 'center' },
			{
				title: '序号',
				field: 'index',
				align: 'center',
				width: 60,
				slots: {
					default: ({ rowIndex }) => rowIndex + 1
				}
			},
			{
				title: '模块名称',
				field: 'title',
				align: 'left'
			},
			{
				title: '编码',
				field: 'code',
				align: 'center'
			},
			{
				title: '路径',
				field: 'path',
				align: 'center'
			},
			{
				title: '图标',
				field: 'icon',
				align: 'center'
			},
			{
				title: '排序',
				field: 'sortCode',
				align: 'center'
			},
			{
				title: '可见',
				field: 'visible',
				align: 'center',
				slots: { default: 'visible' }
			}
		]

		// 如果有权限，添加操作列
		columns.push({
			title: '操作',
			field: 'action',
			align: 'center',
			width: 150,
			slots: { default: 'action' }
		})

		return columns
	}

	// VXE-Grid配置
	const gridOptions = reactive({
		border: true,
		showHeaderOverflow: true,
		showOverflow: true,
		keepSource: true,
		id: 'moduleGrid',
		columns: createColumns(),
		rowConfig: {
			keyField: 'id',
			isHover: true
		},
		checkboxConfig: {
			highlight: true,
			reserve: true
		},
		toolbarConfig: {
			perfect: true,
			refresh: true,
			export: true,
			zoom: true,
			custom: true,
			slots: {
				buttons: 'toolbar_buttons'
			}
		},
		exportConfig: {
			filename: '系统模块列表',
			type: 'xlsx',
			sheetName: '模块数据',
			original: false,
			isHeader: true,
			useColumnTitle: true,
			download: true,
			columnFilterMethod({ column }) {
				return column.field !== 'action' && column.type !== 'checkbox'
			}
		},
		pagerConfig: {
			perfect: true
		},
		loading: false,
		data: [],
		proxyConfig: {
			seq: true,
			ajax: {
				query: ({ page }) => {
					const params = {
						current: page.currentPage,
						size: page.pageSize,
						searchKey: searchFormState.searchKey
					}
					return new Promise((resolve) => {
						gridOptions.loading = true
						moduleApi
							.moduleList(params)
							.then((res) => {
								resolve({
									page: { total: res.total },
									result: res.records
								})
							})
							.catch((error) => {
								console.error('获取数据失败:', error)
								message.error('获取数据失败，请稍后重试')
							})
							.finally(() => {
								gridOptions.loading = false
							})
					})
				},
				queryAll: () => {
					return moduleApi.moduleList({ searchKey: searchFormState.searchKey })
				}
			}
		}
	})

	// 选择相关方法
	const handleCheckboxAll = ({ checked, records }) => {
		if (checked) {
			selectedRowKeys.value = records.map((item) => item.id)
			selectedRows.value = records
		} else {
			selectedRowKeys.value = []
			selectedRows.value = []
		}
	}

	const handleCheckboxChange = ({ checked, records }) => {
		if (checked) {
			records.forEach((record) => {
				if (!selectedRowKeys.value.includes(record.id)) {
					selectedRowKeys.value.push(record.id)
					selectedRows.value.push(record)
				}
			})
		} else {
			records.forEach((record) => {
				const index = selectedRowKeys.value.indexOf(record.id)
				if (index > -1) {
					selectedRowKeys.value.splice(index, 1)
					selectedRows.value.splice(index, 1)
				}
			})
		}
	}

	// 表单重置
	const reset = () => {
		searchFormRef.value?.resetFields()
		refreshTable()
	}

	// 业务操作方法
	const refreshTable = () => {
		tableRef.value?.commitProxy('query')
	}

	const deleteModule = (record) => {
		const params = [{ id: record.id }]
		moduleApi
			.moduleDelete(params)
			.then(() => {
				message.success('删除成功')
				refreshTable()
			})
			.catch(() => {
				message.error('删除失败')
			})
	}

	const deleteBatchModule = (params) => {
		moduleApi
			.moduleDelete(params)
			.then(() => {
				message.success('批量删除成功')
				selectedRowKeys.value = []
				selectedRows.value = []
				refreshTable()
			})
			.catch(() => {
				message.error('批量删除失败')
			})
	}

	const handleVisibleChange = (record) => {
		const params = {
			id: record.id,
			visible: record.visible === 'TRUE' ? 'FALSE' : 'TRUE'
		}
		moduleApi
			.moduleSubmitForm(params)
			.then(() => {
				refreshTable()
			})
			.catch(() => {
				message.error(`${params.visible === 'TRUE' ? '显示' : '隐藏'}失败`)
			})
	}

	// 初始化
	onMounted(() => {
		refreshTable()

		// 监听窗口大小变化，调整表格高度
		window.addEventListener('resize', () => {})
	})
</script>

<style lang="less" scoped>
	.vxe-grid {
		border-radius: 2px;
	}
</style>
