<template>
	<xn-form-container
		:title="title"
		:width="1000"
		v-model:open="open"
		:destroy-on-close="true"
		@click.stop
		:close-on-click-modal="false"
		:close-on-press-escape="false"
		:mask-closable="false"
	>
		<a-table
			ref="tableRef"
			:columns="columns"
			:data-source="dataSource"
			:loading="loading"
			bordered
			:row-key="(record) => record.id"
			:scroll="{ x: 1500 }"
			size="middle"
			:style="{ marginTop: '16px' }"
		>
			<template #bodyCell="{ column, record }">
				<template v-if="editableColumns.includes(column.dataIndex)">
					<div>
						<a-input
							v-model:value="record[column.dataIndex]"
							placeholder="请输入"
							@change="handleCellChange(record, column.dataIndex)"
						/>
					</div>
				</template>
				<template v-else>
					<span>{{ record[column.dataIndex] }}</span>
				</template>
			</template>
		</a-table>
		<template #footer>
			<a-space>
				<a-button @click="onClose()">关闭</a-button>
				<a-button type="primary" :loading="submitLoading" @click="onSubmit()">保存</a-button>
			</a-space>
		</template>
	</xn-form-container>
</template>

<script setup name="qualityManagmentInspectionActionForm">
	import { cloneDeep } from 'lodash-es'
	import { defineExpose } from 'vue'
	import { reactive, ref } from 'vue'
	import tool from '@/utils/tool'
	import { message } from 'ant-design-vue'
	import qmsQualityManagmentInspectionTaskApi from '@/api/qms/qmsQualityManagmentInspectionTaskApi'

	const dataSource = ref([])
	const loading = ref(false)
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const tableRef = ref()
	const submitLoading = ref(false)
	const title = ref('执行检查')
	const actionId = ref('')

	// 定义可编辑的列
	const editableColumns = [
		'limitUp',
		'limitDown',
		'judgmentResult',
		'isImageUpload',
		'checkTool',
		'showSpc',
		'isRequiredFirst',
		'sampleQuanityFirst',
		'triggerTypeFirst',
		'intervalTimeFirst',
		'isRequiredPatrol',
		'sampleQuanityPatrol',
		'triggerTypePatrol',
		'intervalTimePatrol',
		'isRequiredSelf',
		'sampleQuanitySelf',
		'triggerTypeSelf',
		'intervalTimeSelf',
		'isRequiredFinal',
		'sampleQuanityFinal',
		'triggerTypeFinal',
		'intervalTimeFinal'
	]

	// 基础列定义
	const baseColumns = [
		{ title: '生产工单ID', dataIndex: 'processOrderId', align: 'center', width: 120 },
		{ title: '产品编码', dataIndex: 'productNumber', align: 'center', width: 120 },
		{ title: '产品名称', dataIndex: 'productName', align: 'center', width: 150 },
		{ title: '产品规格', dataIndex: 'productSpecification', align: 'center', width: 120 },
		{ title: '质检定义模板ID', dataIndex: 'modelId', align: 'center', width: 120 },
		{ title: '工序名称', dataIndex: 'processName', align: 'center', width: 120 },
		{ title: '质检计划名称', dataIndex: 'inspectionName', align: 'center', width: 150 },
		{ title: '质检项目名称', dataIndex: 'projectName', align: 'center', width: 150 },
		{ title: '上控制限', dataIndex: 'limitUp', align: 'center', width: 100 },
		{ title: '下控制限', dataIndex: 'limitDown', align: 'center', width: 100 },
		{ title: '单位', dataIndex: 'abbreviation', align: 'center', width: 80 },
		{ title: '判定结果', dataIndex: 'judgmentResult', align: 'center', width: 100 },
		{ title: '图片是否上传', dataIndex: 'isImageUpload', align: 'center', width: 120 },
		{ title: '检测工具', dataIndex: 'checkTool', align: 'center', width: 120 }
	]

	// 检查类型特定列
	const checkTypeColumns = {
		首检: [
			{ title: '质检类型', dataIndex: 'qualityCheckTypeFirst', align: 'center', width: 100 },
			{ title: '是否必须', dataIndex: 'isRequiredFirst', align: 'center', width: 100 },
			{ title: '样本数量', dataIndex: 'sampleQuanityFirst', align: 'center', width: 100 },
			{ title: '触发类型', dataIndex: 'triggerTypeFirst', align: 'center', width: 100 },
			{ title: '间隔时间', dataIndex: 'intervalTimeFirst', align: 'center', width: 100 }
		],
		巡检: [
			{ title: '质检类型', dataIndex: 'qualityCheckTypePatrol', align: 'center', width: 100 },
			{ title: '是否必须', dataIndex: 'isRequiredPatrol', align: 'center', width: 100 },
			{ title: '样本数量', dataIndex: 'sampleQuanityPatrol', align: 'center', width: 100 },
			{ title: '触发类型', dataIndex: 'triggerTypePatrol', align: 'center', width: 100 },
			{ title: '间隔时间', dataIndex: 'intervalTimePatrol', align: 'center', width: 100 }
		],
		自检: [
			{ title: '质检类型', dataIndex: 'qualityCheckTypeSelf', align: 'center', width: 100 },
			{ title: '是否必须', dataIndex: 'isRequiredSelf', align: 'center', width: 100 },
			{ title: '样本数量', dataIndex: 'sampleQuanitySelf', align: 'center', width: 100 },
			{ title: '触发类型', dataIndex: 'triggerTypeSelf', align: 'center', width: 100 },
			{ title: '间隔时间', dataIndex: 'intervalTimeSelf', align: 'center', width: 100 }
		],
		终检: [
			{ title: '质检类型', dataIndex: 'qualityCheckTypeFinal', align: 'center', width: 100 },
			{ title: '是否必须', dataIndex: 'isRequiredFinal', align: 'center', width: 100 },
			{ title: '样本数量', dataIndex: 'sampleQuanityFinal', align: 'center', width: 100 },
			{ title: '触发类型', dataIndex: 'triggerTypeFinal', align: 'center', width: 100 },
			{ title: '间隔时间', dataIndex: 'intervalTimeFinal', align: 'center', width: 100 }
		]
	}

	const columns = ref([...baseColumns])

	// 处理单元格数据变化
	const handleCellChange = (record, dataIndex) => {
		if (['limitUp', 'limitDown'].includes(dataIndex)) {
			const value = parseFloat(record[dataIndex])
			if (isNaN(value)) {
				message.error('请输入有效的数值')
				record[dataIndex] = ''
				return
			}
		}
	}

	const loadData = async (parameter) => {
		loading.value = true
		try {
			const checkType = parameter.checkType
			columns.value = [...baseColumns, ...(checkTypeColumns[checkType] || [])]

			const data = await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskPage(parameter)
			dataSource.value = data.records.map((item) => ({ ...item, editable: false }))
			return data
		} catch (error) {
			message.error('加载数据失败')
		} finally {
			loading.value = false
		}
	}

	// 打开抽屉
	const onOpen = async (record) => {
		open.value = true
		if (record) {
			actionId.value = record.id
			title.value = '执行检查' + '( ' + record.actionType + ' )'
			await loadData({
				pageSize: 999,
				current: 1,
				actionId: record.id,
				checkType: record.actionType
			})
		}
	}

	// 关闭抽屉
	const onClose = () => {
		open.value = false
		actionId.value = ''
	}

	// 验证并提交数据
	const onSubmit = async () => {
		try {
			submitLoading.value = true

			const invalidData = dataSource.value.some((item) => {
				if (item.limitUp && item.limitDown) {
					return parseFloat(item.limitUp) < parseFloat(item.limitDown)
				}
				return false
			})

			if (invalidData) {
				message.error('上控制限不能小于下控制限')
				return
			}

			const submitData = dataSource.value.map((item) => ({
				...item,
				actionId: actionId.value
			}))

			await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskSubmitForm(submitData)
			onClose()
			emit('successful')
		} catch (error) {
			message.error('提交失败')
		} finally {
			submitLoading.value = false
		}
	}

	defineExpose({
		onOpen
	})
</script>
