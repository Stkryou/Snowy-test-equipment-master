<template>
	<a-card :bordered="false">
		<a-form
			ref="searchFormRef"
			name="advanced_search"
			:model="searchFormState"
			class="ant-advanced-search-form"
			@submit.prevent="refreshTable"
		>
			<a-row :gutter="24">
				<a-col :span="5">
					<a-form-item label="设备分类" name="equipmentCategoryId">
						<a-select
							v-model:value="searchFormState.equipmentCategoryId"
							placeholder="请选择设备分类"
							:options="categoryData"
							allow-clear
							@change="refreshTable"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="设备名称" name="equipmentName">
						<a-input v-model:value="searchFormState.equipmentName" placeholder="请输入设备名称" />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="设备编号" name="equipmentNumber">
						<a-input v-model:value="searchFormState.equipmentNumber" placeholder="请输入设备编号" />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="设备状态" name="status">
						<a-input v-model:value="searchFormState.status" placeholder="请输入设备状态" />
					</a-form-item>
				</a-col>
				<a-col :span="4">
					<a-button type="primary" html-type="submit">查询</a-button>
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
			<template #toolbar_buttons>
				<a-space>
					<a-button type="primary" @click="formRef?.onOpen()" v-if="hasPerm('bizEquipmentBasicInfoAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<a-button @click="ImpExpRef.onOpen()">
						<template #icon><import-outlined /></template>
						<span>导入</span>
					</a-button>
					<a-dropdown>
						<a-button>
							<template #icon><export-outlined /></template>
							导出
						</a-button>
						<template #overlay>
							<a-menu>
								<a-menu-item key="1" @click="exportData('current')">导出当前页</a-menu-item>
								<a-menu-item key="2" @click="exportData('all')">导出全部数据</a-menu-item>
							</a-menu>
						</template>
					</a-dropdown>
				</a-space>
			</template>
			<template #qrcode="{ row }">
				<div class="barcode-container" @click="showQrCodeModal(row)">
					<img :src="getImageSrc(row.equipmentQrCode)" alt="二维码" @error="handleImageError" class="qrcode-image" />
				</div>
			</template>
			<template #code="{ rowIndex }">{{ rowIndex + 1 }}</template>
			<!-- <template #status="{ row }">	
				<a-tag :color="row.status === '在用' ? 'success' : row.status === '报废' ? 'error' : 'default'">
					{{ row.status }}
				</a-tag>
			</template> -->
			<template #status="{ row }">
			<a-tag :color="$TOOL.dictTypeData('EQUIPMENT_STATUS', row.status) === '在用' ? 'success' : $TOOL.dictTypeData('EQUIPMENT_STATUS', row.status) === '报废' ? 'error' : 'default'">
				{{ $TOOL.dictTypeData('EQUIPMENT_STATUS', row.status) }}
			</a-tag>
			</template>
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
	<a-modal v-model:open="qrCodeModalVisible" title="设备二维码" :footer="null" width="500px" :destroyOnClose="true">
		<div class="qr-code-modal-content" ref="qrCodeContent">
			<img
				:src="getImageSrc(currentQrCode)"
				alt="二维码"
				@error="handleImageError"
				style="width: 100%; max-width: 450px"
			/>
			<div style="text-align: center; margin-top: 10px" class="print-hide">
				<a-button type="primary" @click="printQrCode">打印二维码</a-button>
			</div>
		</div>
	</a-modal>
</template>

<script setup name="equipmentbasicinfo" lang="jsx">
	import { ref, reactive, computed, onMounted } from 'vue'
	import { useRouter } from 'vue-router'
	import Form from './form.vue'
	import bizEquipmentCategoryApi from '@/api/biz/bizEquipmentCategoryApi'
	import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
	import dayjs from 'dayjs'
	import ImpExp from './equipmentImpExp.vue'
	import { PlusOutlined, ExportOutlined, ImportOutlined } from '@ant-design/icons-vue'
	import { message } from 'ant-design-vue'

	const searchFormState = reactive({ equipmentName: '', equipmentNumber: '', equipmentCategoryId: '' })
	const searchFormRef = ref(null)
	const tableRef = ref(null)
	const formRef = ref(null)
	const ImpExpRef = ref(null)
	const selectedRowKeys = ref([])
	const selectedRows = ref([])
	const categoryData = ref([])
	const qrCodeModalVisible = ref(false)
	const currentQrCode = ref('')
	const qrCodeContent = ref(null)

	const tableHeight = computed(() => `${window.innerHeight - 130}px`)

	const getEquipmentCategoryList = async () => {
		const loadingMessage = message.loading('加载设备分类数据...', 0)
		const router = useRouter()

		try {
			const res = await bizEquipmentCategoryApi.bizEquipmentCategoryList()
			if (!res?.length) {
				message.warning('未找到设备分类数据，请先创建设备分类')
				router.push('/biz/equipmentcategory')
				return []
			}

			categoryData.value = res.map(({ categoryName, id }) => ({ label: categoryName, value: id }))
			return categoryData.value
		} catch (error) {
			message.error('获取设备分类数据失败，请稍后重试')
			return []
		} finally {
			loadingMessage()
		}
	}

	const baseColumns = [
		{ type: 'checkbox', width: 40, align: 'center', fixed: 'left' },
		{ title: '序号', field: 'code', align: 'center', width: 80, fixed: 'left', slots: { default: 'code' } },
		{ title: '设备名称', field: 'equipmentName', align: 'center', fixed: 'left', minWidth: 200 },
		{ title: '设备条码', field: 'equipmentBillCode', align: 'center', width: 100 },
		{ title: '设备编号', field: 'equipmentNumber', align: 'center', width: 100 },
		{ title: '设备分类', field: 'equipmentCategoryName', align: 'center', width: 120 },
		{ title: '设备规格', field: 'equipmentSpecification', align: 'center', width: 180 },
		{ title: '保管部门', field: 'equipmentLaibelDept', align: 'center', width: 120 },
		{ title: '责任人', field: 'equipmentLaibel', align: 'center', width: 100 },
		{ title: '商标', field: 'equipmentManufacturer', align: 'center', width: 140 },
		{ title: '二维码', field: 'equipmentQrCode', align: 'center', width: 100, slots: { default: 'qrcode' } },
		{
			title: '启用时间',
			field: 'enableTime',
			width: 120,
			align: 'center',
			formatter: ({ cellValue }) => (cellValue ? dayjs(cellValue).format('YYYY-MM-DD') : '')
		},
		{ title: '使用年限(年)', field: 'usefulLife', align: 'center', width: 120 },
		{ title: '设备状态', field: 'status', align: 'center', width: 100, slots: { default: 'status' } }
	]

	const createColumns = () => {
		const columns = [...baseColumns]
		if (hasPerm(['bizEquipmentBasicInfoEdit', 'bizEquipmentBasicInfoDelete'])) {
			columns.push({
				title: '操作',
				field: 'action',
				align: 'center',
				width: 120,
				fixed: 'right',
				slots: { default: 'action' }
			})
		}
		return columns
	}

	const gridOptions = reactive({
		border: true,
		showHeaderOverflow: true,
		showOverflow: true,
		keepSource: true,
		id: 'fullEdit',
		columns: createColumns(),
		rowConfig: { keyField: 'id', isHover: true },
		checkboxConfig: { highlight: true, reserve: true },
		toolbarConfig: {
			perfect: true,
			refresh: true,
			export: false,
			zoom: true,
			custom: true,
			slots: { buttons: 'toolbar_buttons' }
		},
		exportConfig: {
			filename: '设备台账列表',
			type: 'xlsx',
			sheetName: '设备台账数据',
			original: false,
			isHeader: true,
			useColumnTitle: true,
			download: true,
			message: false,
			modes: ['all'],
			columnFilterMethod: ({ column }) =>
				column.field !== 'action' && column.type !== 'checkbox' && column.field !== 'code'
		},
		pagerConfig: { perfect: true },
		loading: false,
		data: [],
		pagerConfig: {
			perfect: true,
			visible: true, // 显示分页器
			pageSize: 50, // 默认显示 50条/页（对应你图片中选中的值）
			pageSizes: [10, 15, 20, 50, 100, 500], // 配置下拉选项（和你图片完全一致）
			layouts: [
				'Sizes', // 显示每页条数下拉框
				'PrevJump',
				'PrevPage',
				'Number',
				'NextPage',
				'NextJump',
				'Total'
			]
		},
		proxyConfig: {
			seq: true,
			ajax: {
				query: ({ page }) => {
					gridOptions.loading = true
					return bizEquipmentBasicInfoApi
						.bizEquipmentBasicInfoPage({
							current: page.currentPage,
							size: page.pageSize,
							...searchFormState
						})
						.then((res) => ({
							page: { total: res.total, pageSize: page.pageSize },
							result: res.records
						}))
						.catch(() => message.error('获取数据失败，请稍后重试'))
						.finally(() => (gridOptions.loading = false))
				},
				queryAll: () =>
					bizEquipmentBasicInfoApi
						.bizEquipmentBasicInfoPage({ current: 1, size: 9999 })
						.then((res) => res.records)
						.catch(() => message.error('获取数据失败，请稍后重试'))
			}
		}
	})

	const handleCheckboxAll = ({ checked, records }) => {
		selectedRowKeys.value = checked ? records.map((item) => item.id) : []
		selectedRows.value = checked ? records : []
	}

	const handleCheckboxChange = ({ checked, records }) => {
		records.forEach((record) => {
			const index = selectedRowKeys.value.indexOf(record.id)
			if (checked && index === -1) {
				selectedRowKeys.value.push(record.id)
				selectedRows.value.push(record)
			} else if (!checked && index > -1) {
				selectedRowKeys.value.splice(index, 1)
				selectedRows.value.splice(index, 1)
			}
		})
	}

	const getImageSrc = (base64Text) =>{
	return	base64Text ? (base64Text.startsWith('data:') ? base64Text : `data:image/png;base64,${base64Text}`) : ''
}
	const handleImageError = (e) => {
		e.target.src = '/default-barcode.png'
	}

	const refreshTable = () => tableRef.value?.commitProxy('query')

	const deleteBizEquipmentBasicInfo = async (record) => {
		try {
			await bizEquipmentBasicInfoApi.bizEquipmentBasicInfoDelete([{ id: record.id }])
			message.success('删除成功')
			refreshTable()
		} catch (error) {
			message.error('删除失败')
		}
	}

	const reset = () => {
		searchFormRef.value?.resetFields()
		Object.keys(searchFormState).forEach((key) => (searchFormState[key] = ''))
		refreshTable()
	}

	const exportData = async (mode = 'current') => {
		try {
			let exportPromise

			if (mode === 'all') {
				// 获取全部数据
				const res = await bizEquipmentBasicInfoApi.bizEquipmentBasicInfoPage({
					current: 1,
					size: 9999, // 设置足够大的size获取所有数据
					...searchFormState
				})

				// 使用静态数据导出
				exportPromise = tableRef.value.exportData({
					data: res.records,
					filename: '设备台账列表(全部)',
					type: 'xlsx',
					original: false,
					message: true,
					isHeader: true
				})
			} else {
				// 导出当前页
				exportPromise = tableRef.value.exportData({
					filename: '设备台账列表(当前页)',
					type: 'xlsx',
					mode: 'current',
					original: false,
					message: true,
					isHeader: true
				})
			}

			await exportPromise
			message.success('导出成功')
		} catch (error) {
			message.error('导出失败: ' + error.message)
		}
	}

	const showQrCodeModal = (row) => {
		currentQrCode.value = row.equipmentQrCode
		qrCodeModalVisible.value = true
	}

	const printQrCode = () => {
		const printWindow = window.open('', '_blank')
		const content = qrCodeContent.value.innerHTML
		printWindow.document.write(`
			<html>
				<head>
					<title>打印二维码</title>
					<style>
						body {
							display: flex;
							justify-content: center;
							align-items: center;
							height: 100vh;
							margin: 0;
						}
						img {
							max-width: 100%;
							width: 400px;
							height: auto;
						}
						@media print {
							img {
								width: 400px !important;
								height: auto !important;
							}
							.print-hide {
								display: none !important;
							}
						}
					</style>
				</head>
				<body>
					${content}
				</body>
			</html>
		`)
		printWindow.document.close()
		printWindow.focus()
		setTimeout(() => {
			printWindow.print()
			printWindow.close()
		}, 1000)
	}

	onMounted(getEquipmentCategoryList)
</script>

<style lang="less" scoped>
	.vxe-grid {
		border-radius: 2px;
		width: 100%;
	}
	.qr-code-modal-content {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 20px;
	}

</style>
