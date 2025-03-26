<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="设备名称" name="equipmentName">
						<a-input v-model:value="searchFormState.equipmentName" placeholder="请输入设备名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="设备编号" name="equipmentNumber">
						<a-input v-model:value="searchFormState.equipmentNumber" placeholder="请输入设备编号" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="refreshTable()">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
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
					<a-button type="primary" @click="formRef?.onOpen()" v-if="hasPerm('bizEquipmentBasicInfoAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button @click="ImpExpRef.onOpen()">
						<template #icon><import-outlined /></template>
						<span>{{ $t('common.imports') }}</span>
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizEquipmentBasicInfoBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizEquipmentBasicInfo"
					/>
				</a-space>
			</template>

			<!-- 自定义序号列 -->
			<template #code="{ rowIndex }">
				{{ rowIndex + 1 }}
			</template>

			<!-- 自定义状态列 -->
			<template #status="{ row }">
				<a-tag :color="row.status === '在用' ? 'success' : 'default'"> {{ row.status }} </a-tag>
			</template>

			<!-- 自定义操作列 -->
			<template #action="{ row }">
				<a-space>
					<a @click="formRef?.onOpen(row)" v-if="hasPerm('bizEquipmentBasicInfoEdit')">编辑</a>
					<a-divider
						type="vertical"
						v-if="hasPerm(['bizEquipmentBasicInfoEdit', 'bizEquipmentBasicInfoDelete'], 'and')"
					/>
					<a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentBasicInfo(row)">
						<a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentBasicInfoDelete')">删除</a-button>
					</a-popconfirm>
				</a-space>
			</template>
		</vxe-grid>
	</a-card>
	<ImpExp ref="ImpExpRef" />
	<Form ref="formRef" @successful="refreshTable" />
</template>

<script setup name="equipmentbasicinfo">
	import { ref, reactive, computed, onMounted } from 'vue'
	import Form from './form.vue'
	import axios from 'axios'
	import moduleApi from '@/api/mobile/resource/moduleApi'
	import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
	import dayjs from 'dayjs'
	import ImpExp from './equipmentImpExp.vue'
	import { PlusOutlined } from '@ant-design/icons-vue'
	import _default, { message } from 'ant-design-vue'
	import { resolve } from '@antv/x6/lib/registry/node-anchor/util'

	// 响应式状态
	const searchFormState = reactive({ equipmentName: '', equipmentNumber: '' })
	const searchFormRef = ref(null)
	const tableRef = ref(null)
	const formRef = ref(null)
	const ImpExpRef = ref(null)
	const selectedRowKeys = ref([])
	const selectedRows = ref([])

	// 表格高度计算（响应式）
	const tableHeight = computed(() => `${window.innerHeight - 100}px`)

	// 表格列定义
	const createColumns = () => {
		const columns = [
			{ type: 'checkbox', width: 40, align: 'center' },
			{
				title: '序号',
				field: 'code',
				align: 'center',
				width: 'auto',
				slots: {
					default: 'code'
				}
			},
			{
				title: '设备名称',
				field: 'equipmentName',
				align: 'center',
				width: 'auto'
			},
			{
				title: '设备编号',
				field: 'equipmentNumber',
				align: 'center',
				width: 'auto'
			},
			{
				title: '设备分类',
				field: 'equipmentCategoryName',
				align: 'center',
				width: 'auto'
			},
			{
				title: '设备规格',
				field: 'equipmentSpecification',
				align: 'center',
				width: 'auto'
			},
			{
				title: '保管部门',
				field: 'equipmentLaibelDept',
				align: 'center',
				width: 'auto'
			},
			{
				title: '责任人',
				field: 'equipmentLaibel',
				align: 'center',
				width: 'auto'
			},
			{
				title: '商标',
				field: 'equipmentManufacturer',
				align: 'center',
				width: 'auto'
			},
			{
				title: '条码',
				field: 'equipmentBillCode',
				align: 'center',
				width: 'auto'
			},
			{
				title: '启用时间',
				field: 'enableTime',
				width: 'auto',
				align: 'center',
				formatter: ({ cellValue }) => {
					return cellValue ? dayjs(cellValue).format('YYYY-MM-DD') : ''
				}
			},
			{
				title: '使用年限(年)',
				field: 'usefulLife',
				align: 'center',
				width: 'auto'
			},
			{
				title: '设备状态',
				field: 'status',
				align: 'center',
				width: 'auto',
				slots: { default: 'status' }
			}
		]

		// 如果有权限，添加操作列
		if (typeof hasPerm === 'function' && hasPerm(['bizEquipmentBasicInfoEdit', 'bizEquipmentBasicInfoDelete'])) {
			columns.push({
				title: '操作',
				field: 'action',
				align: 'center',
				width: 120,
				slots: { default: 'action' }
			})
		}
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
			//导出功能按钮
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
			//导出设备台账数据
			filename: '设备台账列表',
			type: 'xlsx',
			sheetName: '设备台账数据',
			original: false,
			isHeader: true,
			useColumnTitle: true,
			download: true,
			modes: ['all'],
			//全部数据
			columnFilterMethod({ column }) {
				//排除下面两个列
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
				//交互后端数据
				query: ({ page }) => {
					const params = {
						current: page.currentPage,
						size: page.pageSize,
						...searchFormState.value,
						_default: Date.now() //添加时间戳
					}
					console.log('请求参数:', params)
					return new Promise((resolve) => {
						gridOptions.loading = true
						bizEquipmentBasicInfoApi
							.bizEquipmentBasicInfoPage(params)
							.then((res) => {
								console.log('响应数据:', res)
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
					//导出数据,不用调用后端接口：return bizEquipmentBasicInfoApi.export()
					const param = {
						current: 1,
						size: 100, // 设置较大的分页大小，一次获取更多数据
						sortField: 'sortCode',
						sortOrder: 'ascend',
						searchKey: searchFormState.searchKey
					}
					return new Promise((resolve) => {
						gridOptions.loading = true
						//调用后端导出数据
						axios({
							url: '/mobile/module/export',
							method: 'get',
							responseType: 'blob'
						})
							.then((res) => {
								console.log('导出响应数据:', res)
								// 触发文件下载
								const url = window.URL.createObjectURL(new Blob([res.data]))
								const link = document.createElement('a')
								link.href = url
								link.setAttribute('download', '设备台账列表.xlsx')
								document.body.appendChild(link)
								link.click()
								document.body.removeChild(link)
								resolve([])
							})
							.catch((error) => {
								console.error('导出数据获取失败:', error)
								message.error('导出数据获取失败，请稍后重试')
								resolve([])
							})
							.finally(() => {
								gridOptions.loading = false
							})
					})
				}
			}
		},
		scrollX: {
			visible: false // 禁用水平滚动条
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

	const deleteBizEquipmentBasicInfo = (record) => {
		const params = [{ id: record.id }]
		bizEquipmentBasicInfoApi
			.bizEquipmentBasicInfoDelete(params)
			.then(() => {
				message.success('删除成功')
				refreshTable()
			})
			.catch(() => {
				message.error('删除失败')
			})
	}

	const deleteBatchBizEquipmentBasicInfo = (params) => {
		bizEquipmentBasicInfoApi
			.bizEquipmentBasicInfoDelete(params)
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

	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		refreshTable()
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
		width: 100%;
	}
</style>
