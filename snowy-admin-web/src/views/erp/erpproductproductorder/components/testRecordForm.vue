<template>
  <xn-form-container :title="'成品检验记录'" :width="1200" v-model:open="open" :destroy-on-close="true" @close="onClose">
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
			<template #decide="{ row }">
				{{ $TOOL.dictTypeData('结论', row.decide) }}
			</template>
			<template #processingConclusion="{ row }">
				{{ $TOOL.dictTypeData('处理结论', row.processingConclusion) }}
			</template>
		</vxe-grid>
	</xn-form-container> 
</template>

<script setup name="testrecordform">
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import bizErpFinishProductInspectionRecordApi from '@/api/erp/bizErpFinishProductInspectionRecordApi'
    import { message } from 'ant-design-vue'
    import { ExportOutlined } from '@ant-design/icons-vue'
		import dayjs from 'dayjs'
    const tableRef = ref()
    const open = ref(false)
    const tableHeight = computed(() => `${window.innerHeight - 130}px`)
    const columns = [
		{ title: '序号', field: 'code', align: 'center', width: 60, fixed: 'left' },
		{ title: '生产工单编号', field: 'productOrderNumber', align: 'center', fixed: 'left', minWidth: 120 },
		{ title: '送检日期', field: 'submissionDate', align: 'center', fixed: 'left', minWidth: 120 },
		{ title: '产品编码', field: 'productCode', align: 'center', width: 120 },
		{ title: '产品名称', field: 'productName', align: 'center', width: 120 },
		{ title: '规格型号', field: 'specificationsMouduels', align: 'center', width: 120 },
		{ title: '订单数量', field: 'orderQuantity', align: 'center', width: 80 },
		{ title: '送检数量', field: 'quantityInspection', align: 'center', width: 80 },
		{ title: '检验方式', field: 'inspectionMethod', align: 'center', width: 100 },
		{ title: '检验单号', field: 'inspectionOrderNumber', align: 'center', width: 140 },
		{ title: '检验项目', field: 'inspectionItem', align: 'center', width: 100 },
		{ title: '抽检数', field: 'inspectionNumber', align: 'center', width: 80 },
		{ title: '不良数', field: 'defectQuantity', align: 'center', width: 80 },
		{ title: '不良原因', field: 'defectCause', align: 'center', width: 140 },
		{ title: '判定', field: 'decide', align: 'center', width: 100, slots: { default: 'decide' } },
		{ title: '处理结论', field: 'processingConclusion', align: 'center', width: 140,slots: { default: 'processingConclusion' } },
		{ title: '检验设备', field: 'inspectionEquipment', align: 'center', width: 140 },
		{ title: '检验值', field: 'testValue', align: 'center', width: 140 },
		{ title: '检验员', field: 'inspector', align: 'center', width: 100 },
		{
			title: '检验完成日期',
			field: 'completionDate',
			width: 120,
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
			filename: '成品检验记录',
			type: 'xlsx',
			sheetName: '成品检验记录数据',
			original: false,
			isHeader: true,
			useColumnTitle: true,
			download: true,
			message: false,
			modes: ['all']
		},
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
					return bizErpFinishProductInspectionRecordApi
			      .getAllIdByProductOrderNumber({
							current: page.currentPage,
							size: page.pageSize,
							productOrderNumber:id.value
						})
						.then((res) => (
							{
							page: { total: res.total, pageSize: page.pageSize },
							result: res.records
							}
						))
						.catch(() => message.error('获取数据失败，请稍后重试'))
						.finally(() => (gridOptions.loading = false))
				},
				queryAll: () =>
					bizErpFinishProductInspectionRecordApi
			      .getAllIdByProductOrderNumber({ current: 1, size: 9999,productOrderNumber:id.value })
						.then((res) => res.records)
						.catch(() => message.error('获取数据失败，请稍后重试'))
			}
		}
	})
   
  const exportData = async (mode = 'current') => {
		try {
			let exportPromise
				// 获取全部数据
				const res = await bizErpFinishProductInspectionRecordApi
			      .getAllIdByProductOrderNumber({
					current: 1,
					size: 9999, // 设置足够大的size获取所有数据
					productOrderNumber:id.value
				})

				// 使用静态数据导出
				exportPromise = tableRef.value.exportData({
					data: res.records,
					filename: '成品检验记录',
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
	const id =ref('')
    // 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
		let recordData = cloneDeep(record)
		id.value = recordData.id
	}
	}

	// 关闭抽屉
	const onClose = () => {
		open.value = false
	}

	// 导出组件方法
	defineExpose({
		onOpen
	})
</script>
