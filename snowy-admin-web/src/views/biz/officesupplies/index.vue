<template>
	<a-card :bordered="false" id="table" style="height: calc(100vh - 180px)">
		<vxe-grid
			ref="tableRef"
			v-bind="gridOptions"
			@checkbox-all="handleCheckboxAll"
			@checkbox-change="handleCheckboxChange"
		>
			<!-- 顶部工具栏 -->
			<template #toolbar_buttons>
				<a-space>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOfficeSuppliesAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button type="primary" @click="receiveFormRef.onOpen()" v-if="hasPerm('bizOfficeSuppliesAdd')">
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
					<!-- <a-button type="primary" @click="handleExport">
						<template #icon><export-outlined /></template>
						导出
					</a-button> -->
				</a-space>
			</template>

			<!-- 自定义状态列 -->
			<template #status="{ row }">
				<span :style="{ color: row.status === 1 ? '#52c41a' : '#ff4d4f' }">
					{{ row.status === 1 ? '启用' : '禁用' }}
				</span>
			</template>

			<!-- 自定义操作列 -->
			<template #action="{ row }">
				<a-space>
					<a @click="formRef.onOpen(row)" v-if="hasPerm('bizOfficeSuppliesEdit')">编辑</a>
					<a-divider type="vertical" v-if="hasPerm(['bizOfficeSuppliesEdit', 'bizOfficeSuppliesDelete'], 'and')" />
					<a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficeSupplies(row)">
						<a-button type="link" danger size="small" v-if="hasPerm('bizOfficeSuppliesDelete')">删除</a-button>
					</a-popconfirm>
				</a-space>
			</template>
		</vxe-grid>

		<Form ref="formRef" @successful="refreshTable" />
		<ReceiveForm ref="receiveFormRef" />
	</a-card>
</template>

<script setup name="officesupplies">
	import { ref, reactive, computed, onMounted } from 'vue'
	import Form from './form.vue'
	import ReceiveForm from './receiveform.vue'
	import bizOfficeSuppliesApi from '@/api/biz/bizOfficeSuppliesApi'
	import { message } from 'ant-design-vue'

	const tableRef = ref()
	const formRef = ref()
	const receiveFormRef = ref()
	const selectedRowKeys = ref([])
	const selectedRows = ref([])

	// 定义列配置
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
	{
		columns.push({
			title: '操作',
			field: 'action',
			align: 'center',
			width: 150,
			slots: { default: 'action' }
		})
	}

	// vxe-table grid配置
	const gridOptions = reactive({
		border: true,
		showHeaderOverflow: true,
		showOverflow: true,
		keepSource: true,
		id: 'fullEdit', // 表格唯一ID
		columns: columns,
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
			refresh: true, // 保持刷新功能
			export: true, // 保持导出功能
			zoom: true, // 保持缩放功能
			custom: true, // 保持列设置功能
			// 自定义按钮插槽
			slots: {
				// 自定义插槽模板
				buttons: 'toolbar_buttons'
			}
		},
		// 添加导出配置
		exportConfig: {
			// 默认的文件名
			filename: '办公用品列表',
			// 导出文件类型
			type: 'xlsx',
			// Excel的工作表名称
			sheetName: '办公用品数据',
			// 可选：是否为源数据导出（不进行格式化）
			original: false,
			// 可选：是否导出表头
			isHeader: true,
			// 使用列的title属性作为表头
			useColumnTitle: true,
			download: true,

			// 添加列过滤方法，排除操作列
			columnFilterMethod({ column }) {
				// 排除列(操作列, 复选框列)
				return column.field !== 'action' && column.type !== 'checkbox'
			}
		},

		pagerConfig: {
			perfect: true
		},
		loading: false,
		data: [],
		proxyConfig: {
			seq: true, // 启用动态序号
			ajax: {
				query: ({ page, sorts, filters }) => {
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
									page: {
										total: res.total
									},
									result: res.records
								})
							})
							.finally(() => {
								gridOptions.loading = false
							})
					})
				},
				queryAll: () => {
					return new Promise((resolve) => {
						bizOfficeSuppliesApi.export().then((res) => {
							resolve(res)
						})
					})
				}
			}
		}
	})

	// // 导出数据到Excel
	// const handleExport = async () => {
	// 	const key = 'exporting'
	// 	try {
	// 		message.loading({ content: '正在导出数据，请稍候...', key })

	// 		// 获取所有数据后再导出
	// 		const result = await bizOfficeSuppliesApi.export()

	// 		// 使用VXE表格的API导出
	// 		tableRef.value?.exportData({
	// 			data: result, // 使用API返回的完整数据
	// 			filename: '办公用品列表',
	// 			type: 'xlsx',
	// 			download: true, // 确保设置为true以触发下载
	// 			message: false, // 关闭内置消息
	// 			dataFilterMethod({ row }) {
	// 				const newRow = { ...row }
	// 				newRow.status = newRow.status === 1 ? '启用' : '禁用'
	// 				return newRow
	// 			}
	// 		})

	// 		message.success({ content: '导出成功！', key })
	// 	} catch (error) {
	// 		console.error('导出失败:', error)
	// 		message.error({ content: '导出失败，请稍后重试', key })
	// 	}
	// }
	// 处理全选
	const handleCheckboxAll = ({ checked, records }) => {
		if (checked) {
			selectedRowKeys.value = records.map((item) => item.id)
			selectedRows.value = records
		} else {
			selectedRowKeys.value = []
			selectedRows.value = []
		}
	}

	// 处理单选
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

	// 刷新表格
	const refreshTable = () => {
		tableRef.value.commitProxy('query')
	}

	// 删除
	const deleteBizOfficeSupplies = (record) => {
		let params = [{ id: record.id }]
		bizOfficeSuppliesApi.bizOfficeSuppliesDelete(params).then(() => {
			refreshTable()
		})
	}

	// 批量删除
	const deleteBatchBizOfficeSupplies = (params) => {
		bizOfficeSuppliesApi.bizOfficeSuppliesDelete(params).then(() => {
			selectedRowKeys.value = []
			selectedRows.value = []
			refreshTable()
		})
	}

	// 状态字段启用禁用功能
	const handleStatusChange = (record) => {
		let params = {
			id: record.id,
			status: record.status === 1 ? 0 : 1
		}
		bizOfficeSuppliesApi.bizOfficeSuppliesSubmitForm(params, true).then(() => {
			refreshTable()
		})
	}

	// 组件挂载时加载数据
	onMounted(() => {
		refreshTable()
	})
</script>

<style lang="less" scoped>
	// 可添加需要的样式
</style>
