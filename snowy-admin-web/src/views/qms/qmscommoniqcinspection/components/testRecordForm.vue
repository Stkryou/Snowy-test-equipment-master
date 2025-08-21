<template>
  <xn-form-container :title="'检验记录'" :width="1200" v-model:open="open" :destroy-on-close="true" @close="onClose">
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
		</vxe-grid>
	</xn-form-container> 
</template>

<script setup name="testrecordform">
    import { cloneDeep } from 'lodash-es'
		import qmsCommonIqcInspectionApi from '@/api/qms/qmsCommonIqcInspectionApi'
    import { message } from 'ant-design-vue'
    import { ExportOutlined } from '@ant-design/icons-vue'
		import dayjs from 'dayjs'
    const tableRef = ref()
    const open = ref(false)
    const tableHeight = computed(() => `${window.innerHeight - 130}px`)
    const columns = [
			{ title: '序号', field: 'code', align: 'center', width: 60, fixed: 'left' },
			{ title: '采购单号', field: 'purchaseOrderNubmer', align: 'center', fixed: 'left', minWidth: 120 },
			{ title: '物料编码', field: 'materialCode', align: 'center', width: 120 },
			{ title: '物料名称', field: 'materialName', align: 'center', width: 120 },
			{ title: '规格型号', field: 'specifications', align: 'center', width: 120 },
			{ title: '批号', field: 'pch', align: 'center', width: 80 },
			{ title: '供应商', field: 'supplier', align: 'center', width: 80 },
			{ title: '检验结果', field: 'checkResult', align: 'center', width: 100 },
			{ title: '单位', field: 'unit', align: 'center', width: 140 },
			{ title: '来料数量', field: 'materialCount', align: 'center', width: 100 },
			{ title: '检验数量', field: 'checkQuantity', align: 'center', width: 80 },
			{ title: '合格数量', field: 'passQuantity', align: 'center', width: 80 },
			{ title: '不合格数量', field: 'denyQauntity', align: 'center', width: 140 },
			{ title: '检验员', field: 'inspector', align: 'center', width: 120 },
			{ title: '抽检产品id', field: 'productId', align: 'center', width: 100 },
			{ title: '外观检验', field: 'visualInspection', align: 'center', width: 140 },
			{ title: '功能检验', field: 'fuctionInspection', align: 'center', width: 140 },
			{ title: '结论', field: 'conclusion', align: 'center', width: 100 },
			{
				title: '登记时间',
				field: 'registration',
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
			filename: '检验记录',
			type: 'xlsx',
			sheetName: '检验记录数据',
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
					return qmsCommonIqcInspectionApi
			      .getInspectionAndItem({
							current: page.currentPage,
							size: page.pageSize,
							id:ids.value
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
					qmsCommonIqcInspectionApi
			      .getInspectionAndItem({ current: 1, size: 9999,id:ids.value })
						.then((res) => res.records)
						.catch(() => message.error('获取数据失败，请稍后重试'))
			}
		}
	})
   
  const exportData = async (mode = 'current') => {
		try {
			let exportPromise
				// 获取全部数据
				const res = await qmsCommonIqcInspectionApi
			      .getInspectionAndItem({
					current: 1,
					size: 9999, // 设置足够大的size获取所有数据
					id:ids.value
				})

				// 使用静态数据导出
				exportPromise = tableRef.value.exportData({
					data: res.records,
					filename: '来料检验记录',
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
	const ids =ref('')
    // 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
		let recordData = cloneDeep(record)
		ids.value = recordData.id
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
