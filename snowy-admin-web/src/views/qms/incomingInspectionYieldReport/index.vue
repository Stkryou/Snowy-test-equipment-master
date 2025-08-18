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
					<a-form-item label="送检日期" name="submissionDate">
						 <a-date-picker v-model:value="searchFormState.submissionDate" value-format="YYYY-MM-DD HH:mm:ss"
                          placeholder="请选择送检日期" style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="供应商" name="supplier">
						<a-input v-model:value="searchFormState.supplier" placeholder="请输入供应商" />
					</a-form-item>
				</a-col>
				<!-- <a-col :span="5">
					<a-form-item label="处理结论" name="processingConclusion">
						<a-select
							v-model:value="searchFormState.processingConclusion"
							placeholder="请选择处理结论"
							:options="conclusionOptions"
							allow-clear
						/>
					</a-form-item>
				</a-col> -->
				<a-col :span="5">
					<a-form-item label="检验员" name="inspector">
						<a-input v-model:value="searchFormState.inspector" placeholder="请输入检验员" />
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
		>
			<template #toolbar_buttons>
				<a-space>
						<a-button @click="exportData()">
							<template #icon><export-outlined /></template>
							导出
						</a-button>
				</a-space>
			</template>
			<!-- <template #decide="{ row }">
				{{ $TOOL.dictTypeData('结论', row.decide) }}
			</template> -->
			<template #defectCause="{ row }">
				{{ $TOOL.dictTypeData('不合格原因', row.defectCause) }}
			</template>
			<template #inspectionMethod="{ row }">
				{{ $TOOL.dictTypeData('检验方式', row.inspectionMethod) }}
			</template>
			<!-- <template #processingConclusion="{ row }">
				{{ $TOOL.dictTypeData('处理结论', row.processingConclusion) }}
			</template> -->
		</vxe-grid>
	</a-card>
</template>

<script setup name="incomingInspectionYieldReport" lang="jsx">
  import { ref, reactive, computed } from 'vue'
  import qmsincomingmaterialinspectionApi from '@/api/qms/qmsincomingmaterialinspectionApi'
	import dayjs from 'dayjs'
	import {  ExportOutlined } from '@ant-design/icons-vue'
  import { message } from 'ant-design-vue'
  import tool from '@/utils/tool'
	
  const conclusionOptions = tool.dictTypeList('处理结论').map((item) => {
		return {
			value: item['dictValue'],
			label: item['name']
		}
  })
	const searchFormState = reactive({ submissionDate:'',supplier: '', processingConclusion: '', inspector: '' })
	const searchFormRef = ref(null)
	const tableRef = ref(null)

	const tableHeight = computed(() => `${window.innerHeight - 130}px`)

	 const columns = [
		{ title: '序号', field: 'code', align: 'center', width: 60, fixed: 'left' },
     {
       title: '送检日期',
       field: 'submissiondate',
       align: 'center',
       fixed: 'left',
       minWidth: 150,
       formatter: ({ cellValue }) => (cellValue ? dayjs(cellValue).format('YYYY-MM-DD HH:mm:ss') : '')
     },
		{ title: '供应商', field: 'supplier', align: 'center', width: 120 },
		{ title: '物料编码', field: 'materialCode', align: 'center', width: 120 },
		{ title: '物料名称', field: 'materialName', align: 'center', width: 120 },
		{ title: '规格型号', field: 'specificationsMouduels', align: 'center', width: 120 },
    { title: '送检数量', field: 'inspectionQuantity', align: 'center', width: 80 },
    { title: '抽检数', field: 'randomInspectionsNumber', align: 'center', width: 80 },
		{ title: '检验方式', field: 'inspectionMethod', align: 'center', width: 100,slots: { default: 'inspectionMethod' } },
		{ title: '检验单号', field: 'inspectionNumber', align: 'center', width: 140 },
		{ title: '检验项目', field: 'inspectionItem', align: 'center', width: 100 },
		{ title: '合格数', field: 'acceptanceNumber', align: 'center', width: 100 },
		{ title: '不良数', field: 'defectQuantity', align: 'center', width: 80 },
    { title: '不合格原因', field: 'defectCause', align: 'center', width: 140,slots: { default: 'defectCause' } },
    { title: '合格率', field: 'yield', align: 'center', width: 140 },
		{ title: '判定', field: 'decide', align: 'center', width: 100,},
		{ title: '检验状态', field: 'inspectionStatus', align: 'center', width: 140 },
		{ title: '检验员', field: 'inspector', align: 'center', width: 100 },
		{
			title: '检验完成日期',
			field: 'completionDate',
			width: 150,
			align: 'center',
			formatter: ({ cellValue }) => (cellValue ? dayjs(cellValue).format('YYYY-MM-DD HH:mm:ss') : '')
		},
		{ title: '备注', field: 'remark', align: 'center', width: 120 },
  ]

	const gridOptions = reactive({
		border: true,
		showHeaderOverflow: true,
		showOverflow: true,
		keepSource: true,
		id: 'fullEdit',
		columns: columns,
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
			filename: '来料检验良率报表',
			type: 'xlsx',
			sheetName: '来料检验良率报表',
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
					return qmsincomingmaterialinspectionApi
						.getAllIdByInspection({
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
					qmsincomingmaterialinspectionApi
						.getAllIdByInspection({ current: 1, size: 9999,...searchFormState })
						.then((res) => res.records)
						.catch(() => message.error('获取数据失败，请稍后重试'))
			}
		}
	})

	const refreshTable = () => tableRef.value?.commitProxy('query')

	const reset = () => {
		searchFormRef.value?.resetFields()
		Object.keys(searchFormState).forEach((key) => (searchFormState[key] = ''))
		refreshTable()
	}

	const exportData = async (mode = 'current') => {
		try {
			let exportPromise
				// 获取全部数据
				const res = await qmsincomingmaterialinspectionApi
						.getAllIdByInspection({
					current: 1,
					size: 9999, // 设置足够大的size获取所有数据
					...searchFormState
				})

				// 使用静态数据导出
				exportPromise = tableRef.value.exportData({
					data: res.records,
					filename: '成品检验良率报表',
					type: 'xlsx',
					original: false,
					message: true,
					isHeader: true
				})
			await exportPromise
			message.success('导出成功')
		} catch (error) {
			message.error('导出失败: ' + error.message)
		}
	}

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
	.barcode-container {
		display: flex;
		justify-content: center;
		align-items: center;
		height: 100%;
		padding: 4px;
		.qrcode-image {
			width: 80px;
			height: 80px;
			object-fit: contain;
			cursor: pointer;
		}
	}
</style>
