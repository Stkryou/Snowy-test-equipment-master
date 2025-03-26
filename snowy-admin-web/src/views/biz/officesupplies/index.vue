<template>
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
					<a-button type="primary" @click="formRef?.onOpen()" v-if="hasPerm('bizOfficeSuppliesAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button type="primary" @click="receiveFormRef?.onOpen()" v-if="hasPerm('bizOfficeSuppliesAdd')">
						<template #icon><plus-outlined /></template>
						领用
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizOfficeSuppliesBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizOfficeSupplies"
					/>
				</a-space>
			</template>

			<!-- 自定义状态列 -->
			<template #status="{ row }">
				<a-tag :color="row.status === 1 ? 'success' : 'error'" @click="handleStatusChange(row)">
					{{ row.status === 1 ? '启用' : '禁用' }}
				</a-tag>
			</template>

			<!-- 自定义操作列 -->
			<template #action="{ row }">
				<a-space>
					<a @click="formRef?.onOpen(row)" v-if="hasPerm('bizOfficeSuppliesEdit')">编辑</a>
					<a-divider type="vertical" v-if="hasPerm(['bizOfficeSuppliesEdit', 'bizOfficeSuppliesDelete'], 'and')" />
					<a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficeSupplies(row)">
						<a-button type="link" danger size="small" v-if="hasPerm('bizOfficeSuppliesDelete')">删除</a-button>
					</a-popconfirm>
				</a-space>
			</template>
		</vxe-grid>

		<Form ref="formRef" @successful="refreshTable" />
		<ReceiveForm ref="receiveFormRef" @successful="refreshTable" />
	</a-card>
</template>

<script setup name="officesupplies">
	import { ref, reactive, computed, onMounted } from 'vue'
	import Form from './form.vue'
	import ReceiveForm from './receiveform.vue'
	import bizOfficeSuppliesApi from '@/api/biz/bizOfficeSuppliesApi'
	import { message } from 'ant-design-vue'
	import { PlusOutlined } from '@ant-design/icons-vue'

	// 响应式状态
	const tableRef = ref(null)
	const formRef = ref(null)
	const receiveFormRef = ref(null)
	const selectedRowKeys = ref([])
	const selectedRows = ref([])

	// 表格高度计算（响应式）
	const tableHeight = computed(() => `${window.innerHeight - 100}px`)

	// 表格列定义
	const createColumns = () => {
		const columns = [
			{ type: 'checkbox', width: 60, align: 'center' },
			{
				title: '序号',
				field: 'code',
				align: 'center',
				width: 60,
				slots: {
					default: ({ rowIndex }) => rowIndex + 1
				}
			},
			{
				title: '用品名称',
				field: 'suppliesName',
				align: 'center'
			},
			{
				title: '单位',
				field: 'suppliesUnit',
				align: 'center'
			},
			{
				title: '状态',
				field: 'status',
				align: 'center',
				slots: { default: 'status' }
			},
			{
				title: '库存',
				field: 'num',
				align: 'center'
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
		id: 'fullEdit',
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
			filename: '办公用品列表',
			type: 'xlsx',
			sheetName: '办公用品数据',
			original: false,
			isHeader: true,
			useColumnTitle: true,
			download: true,
			modes: ['all'], //全量导出，调用queryAll方法
			columnFilterMethod({ column }) {
				return column.field !== 'action' && column.type !== 'checkbox' && column.field !== 'code'
			},
			sheetMethod({ options, workbook, worksheet, table }) {
				worksheet.eachRow((row, rowNumber) => {
					row.eachCell((cell, colNumber) => {
						if (colNumber === 3) {
							//状态列
							if (cell.value === 1) {
								cell.value = '启用'
							} else if (cell.value === 0) {
								cell.value = '禁用'
							}
						}
					})
				})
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
						size: page.pageSize
					}
					return new Promise((resolve) => {
						gridOptions.loading = true
						bizOfficeSuppliesApi
							.bizOfficeSuppliesPage(params)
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
					const params = {
						current: 1,
						size: 9999
					}
					return new Promise((resolve) => {
						bizOfficeSuppliesApi
							.bizOfficeSuppliesPage(params)
							.then((res) => {
								resolve(res.records)
							})
							.catch((error) => {
								console.error('获取数据失败:', error)
								message.error('获取数据失败，请稍后重试')
							})
					})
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

	// 业务操作方法
	const refreshTable = () => {
		tableRef.value?.commitProxy('query')
	}

	const deleteBizOfficeSupplies = (record) => {
		const params = [{ id: record.id }]
		bizOfficeSuppliesApi
			.bizOfficeSuppliesDelete(params)
			.then(() => {
				message.success('删除成功')
				refreshTable()
			})
			.catch(() => {
				message.error('删除失败')
			})
	}

	const deleteBatchBizOfficeSupplies = (params) => {
		bizOfficeSuppliesApi
			.bizOfficeSuppliesDelete(params)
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

	const handleStatusChange = (record) => {
		const params = {
			id: record.id,
			status: record.status === 1 ? 0 : 1
		}
		bizOfficeSuppliesApi
			.bizOfficeSuppliesSubmitForm(params, true)
			.then(() => {
				refreshTable()
			})
			.catch(() => {
				message.error(`${params.status === 1 ? '启用' : '禁用'}失败`)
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
