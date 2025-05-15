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
		<a-form ref="formRef" :model="formData" layout="horizontal">
			<a-card class="custom-card">
				<template #title>
					<span class="card-title">基本信息</span>
				</template>
				<a-row :gutter="16">
					<a-col :span="12">
						<a-form-item label="质检类型" name="actionType">
							<a-input v-model:value="formData.actionType" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="生产工单" name="productId">
							<a-input v-model:value="formData.productId" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="产品编码" name="productNumber">
							<a-input v-model:value="formData.productNumber" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="产品名称" name="actionName">
							<a-input v-model:value="formData.actionName" disabled />
						</a-form-item>
					</a-col>
				</a-row>
			</a-card>
			<a-card>
				<template #title>
					<span class="card-title">质检项</span>
				</template>
				<a-table
					ref="tableRef"
					:columns="baseColumns"
					:data-source="dataSource"
					:loading="loading"
					bordered
					:row-key="(record) => record.id"
					:scroll="{ x: 1500 }"
					size="middle"
				>
					<template #bodyCell="{ column, record }">
						<template v-if="editableColumns.includes(column.dataIndex)">
							<div>
								<template v-if="column.dataIndex === 'qualityCheckResult'">
									<a-select v-model:value="record[column.dataIndex]" style="width: 100%" :options="QUALITY_RESULTS" />
								</template>
								<template v-else>
									<a-input v-model:value="record[column.dataIndex]" placeholder="请输入" />
								</template>
							</div>
						</template>
						<template v-else>
							<span>{{ record[column.dataIndex] }}</span>
						</template>
					</template>
				</a-table>
			</a-card>
		</a-form>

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
	import { ref } from 'vue'
	import { message } from 'ant-design-vue'
	import qmsQualityManagmentInspectionTaskApi from '@/api/qms/qmsQualityManagmentInspectionTaskApi'

	// 常量定义
	const QUALITY_RESULTS = [
		{ label: '合格', value: '合格' },
		{ label: '不合格', value: '不合格' },
		// { label: '未检验', value: '未检验'}
	]

	const DEFAULT_PAGE_SIZE = 999
	const DEFAULT_QUALITY_RESULT = '未检验'

	// 响应式状态
	const formData = ref({})
	const dataSource = ref([])
	const loading = ref(false)
	const open = ref(false)
	const tableRef = ref()
	const submitLoading = ref(false)
	const title = ref('执行检查')
	const actionId = ref('')

	const emit = defineEmits(['successful'])

	// 定义可编辑的列
	const editableColumns = ['qualityCheckResult', 'qualityCheckResultValue']

	// 基础列定义
	const baseColumns = [
		{ title: '质检项目名称', dataIndex: 'projectName', align: 'center', width: 150, fixed: 'left' },
		{ title: '工序名称', dataIndex: 'processName', align: 'center', width: 120 },
		{ title: '质检计划名称', dataIndex: 'inspectionName', align: 'center', width: 150 },
		{ title: '上控制限', dataIndex: 'limitUp', align: 'center', width: 100 },
		{ title: '下控制限', dataIndex: 'limitDown', align: 'center', width: 100 },
		{ title: '单位', dataIndex: 'abbreviation', align: 'center', width: 80 },
		{ title: '判定结果', dataIndex: 'judgmentResult', align: 'center', width: 100 },
		{ title: '图片是否上传', dataIndex: 'isImageUpload', align: 'center', width: 120 },
		{ title: '检测工具', dataIndex: 'checkTool', align: 'center', width: 120 },
		{ title: '质检结果', dataIndex: 'qualityCheckResult', align: 'center', width: 120, fixed: 'right' },
		{ title: '质检结果数值', dataIndex: 'qualityCheckResultValue', align: 'center', width: 120, fixed: 'right' }
	]

	const loadData = async (parameter) => {
		loading.value = true
		try {
			const data = await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskPage(parameter)
			dataSource.value = data.records.map((item) => ({
				...item,
				editable: false,
				qualityCheckResult: item.qualityCheckResult || DEFAULT_QUALITY_RESULT
			}))
			return data
		} catch (error) {
			message.error('加载数据失败：' + (error instanceof Error ? error.message : '未知错误'))
			throw error
		} finally {
			loading.value = false
		}
	}

	// 打开抽屉
	const onOpen = async (record) => {
		open.value = true
		if (record) {
			formData.value = cloneDeep(record)
			actionId.value = record.id
			title.value = `执行检查( ${record.actionType} )`
			await loadData({
				pageSize: DEFAULT_PAGE_SIZE,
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
		formData.value = {}
		dataSource.value = []
	}

	// 验证并提交数据
	const onSubmit = async () => {
		if (!dataSource.value.length) {
			message.warning('没有可提交的数据')
			return
		}

		try {
			submitLoading.value = true

			const submitData = dataSource.value.map((item) => ({
				...item,
				actionId: actionId.value
			}))

			await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskSubmitForm(submitData)
			message.success('提交成功')
			onClose()
			emit('successful')
		} catch (error) {
			message.error('提交失败：' + (error instanceof Error ? error.message : '未知错误'))
		} finally {
			submitLoading.value = false
		}
	}

	defineExpose({
		onOpen
	})
</script>
