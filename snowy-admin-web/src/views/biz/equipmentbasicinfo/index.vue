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
				<a-col :span="6">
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
					<!-- <xn-batch-button
						v-if="hasPerm('bizEquipmentBasicInfoBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizEquipmentBasicInfo"
					/> -->
				</a-space>
			</template>
			<template #qrcode="{ row }">
  				<div class="barcode-container">
    			<!-- 自动补充数据头并处理加载失败 -->
    			<img
      				:src="getImageSrc(row.equipmentQrCode)"
      				alt="条码"
      				@error="handleImageError"
      				style="max-width: 100px; max-height: 50px;"
    			/>
  				</div>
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

<script setup name="equipmentbasicinfo" lang="jsx">
	import { ref, reactive, computed, onMounted } from 'vue'
	import { useRouter } from 'vue-router'
	import Form from './form.vue'
	import bizEquipmentCategoryApi from '@/api/biz/bizEquipmentCategoryApi'
	import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
	import dayjs from 'dayjs'
	import ImpExp from './equipmentImpExp.vue'
	import { PlusOutlined } from '@ant-design/icons-vue'
	import { message } from 'ant-design-vue'

	// 响应式状态
	const searchFormState = reactive({ equipmentName: '', equipmentNumber: '', equipmentCategoryId: '' })
	const searchFormRef = ref(null)
	const tableRef = ref(null)
	const formRef = ref(null)
	const ImpExpRef = ref(null)
	const selectedRowKeys = ref([])
	const selectedRows = ref([])
	const categoryData = ref([])

	// 表格高度计算（响应式）
	const tableHeight = computed(() => `${window.innerHeight - 130}px`)

	// 获取设备分类列表
	const getEquipmentCategoryList = () => {
		const loadingMessage = message.loading('加载设备分类数据...', 0)
		const router = useRouter()

		return bizEquipmentCategoryApi
			.bizEquipmentCategoryList()
			.then((res) => {
				// 检查设备分类列表是否为空
				if (!res || res.length === 0) {
					message.warning('未找到设备分类数据，请先创建设备分类')
					// 路由跳转到设备分类页面
					router.push('/biz/equipmentcategory')
					return []
				}

				const categoryList = res.map((item) => ({
					label: item.categoryName,
					value: item.id
				}))

				categoryData.value = categoryList
				return categoryList
			})
			.catch((error) => {
				console.error('获取设备分类失败:', error)
				message.error('获取设备分类数据失败，请稍后重试')
				return []
			})
			.finally(() => {
				loadingMessage() // 关闭加载提示
			})
	}

	// 表格列定义
	const createColumns = () => {
		const columns = [
			{ type: 'checkbox', width: 40, align: 'center', fixed: 'left' },
			{
				title: '序号',
				field: 'code',
				align: 'center',
				width: 80,
				fixed: 'left',
				slots: {
					default: 'code'
				}
			},
			{
				title: '设备名称',
				field: 'equipmentName',
				align: 'center',
				fixed: 'left',
				minWidth: 200
			},
			{
				title: '设备编号',
				field: 'equipmentNumber',
				align: 'center',
				width: 100
			},
			{
				title: '设备分类',
				field: 'equipmentCategoryName',
				align: 'center',
				width: 120
			},
			{
				title: '设备规格',
				field: 'equipmentSpecification',
				align: 'center',
				width: 180
			},
			{
				title: '保管部门',
				field: 'equipmentLaibelDept',
				align: 'center',
				width: 120
			},
			{
				title: '责任人',
				field: 'equipmentLaibel',
				align: 'center',
				width: 100
			},
			{
				title: '商标',
				field: 'equipmentManufacturer',
				align: 'center',
				width: 140
			},
			{
				title: '条码',
				field: 'equipmentQrCode',
				align: 'center',
				width: 100,
				slot:{default: 'qrcode'}
			},
			{
				title: '启用时间',
				field: 'enableTime',
				width: 120,
				align: 'center',
				formatter: ({ cellValue }) => {
					return cellValue ? dayjs(cellValue).format('YYYY-MM-DD') : ''
				}
			},
			{
				title: '使用年限(年)',
				field: 'usefulLife',
				align: 'center',
				width: 120
			},
			{
				title: '设备状态',
				field: 'status',
				align: 'center',
				width: 100,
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
				fixed: 'right',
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
			filename: '设备台账列表',
			type: 'xlsx',
			sheetName: '设备台账数据',
			original: false,
			isHeader: true,
			useColumnTitle: true,
			download: true,
			modes: ['all'], //全量导出，调用queryAll方法
			columnFilterMethod({ column }) {
				//排除下面两个列
				return column.field !== 'action' && column.type !== 'checkbox' && column.field !== 'code'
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
						...searchFormState
					}
					return new Promise((resolve) => {
						gridOptions.loading = true
						bizEquipmentBasicInfoApi
							.bizEquipmentBasicInfoPage(params)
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
						bizEquipmentBasicInfoApi
							.bizEquipmentBasicInfoPage(params)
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

	// 处理 Base64 数据头
	const getImageSrc = (base64Text) => {
	  if (!base64Text) return '';
	  // 自动补充数据头
	  const prefix = base64Text.startsWith('data:')
		? ''
		: 'data:image/png;base64,';
	  return `${prefix}${base64Text}`;
	};

	// 图片加载失败处理
	const handleImageError = (e) => {
	  console.error('图片加载失败:', e.target.src);
	  e.target.src = '/default-barcode.png'; // 替换为您的默认图片路径
	};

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
			.catch(() => {})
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
			.catch(() => {})
	}

	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		// 确保重置后所有字段都清空
		Object.keys(searchFormState).forEach((key) => {
			searchFormState[key] = ''
		})
		console.log('Base64 Data:', text);
		refreshTable()
	}

	// 初始化
	onMounted(() => {
		// 加载设备分类数据
		getEquipmentCategoryList()

		// 加载表格数据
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
