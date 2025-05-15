<template>
	<xn-form-container
		:title="title"
		:width="1500"
		v-model:open="open"
		:destroy-on-close="true"
		@click.stop
		:close-on-click-modal="false"
		:close-on-press-escape="false"
		:mask-closable="false"
	>
		<a-form ref="formRef" :model="formData" layout="horizontal">
			<a-card>
				<template #title>
					<span class="card-title">质检明细信息</span>
				</template>
				<a-table
					ref="tableRef"
					:columns="columns"
					:data-source="dataSource"
					:loading="loading"
					bordered
					:row-key="(record) => record.id"
					:scroll="{ x: 1500 }"
					size="middle"
				>
				</a-table>
			</a-card>
		</a-form>
	</xn-form-container>
</template>


<script setup name="qualitymanagmentinspectiontask">
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import { defineExpose } from 'vue'
import { ref } from 'vue'
import { message } from 'ant-design-vue'
import qmsQualityManagmentInspectionTaskApi from '@/api/qms/qmsQualityManagmentInspectionTaskApi'

// 响应式状态
const formData = ref({})
const dataSource = ref([])
const loading = ref(false)
const open = ref(false)
const actionId = ref('')

const emit = defineEmits(['successful'])
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }

const DEFAULT_PAGE_SIZE = 999

const columns = [
	{
		title: '生产工单ID',
		dataIndex: 'processOrderId',
		align: 'center'
	},
	{
		title: '产品编码',
		dataIndex: 'productNumber',
		align: 'center'
	},
	{
		title: '产品名称',
		dataIndex: 'productName',
		align: 'center'
	},
	{
		title: '产品规格',
		dataIndex: 'productSpecification',
		align: 'center'
	},
	{
		title: '质检定义模板ID',
		dataIndex: 'modelId',
		align: 'center'
	},
	{
		title: '工序名称',
		dataIndex: 'processName',
		align: 'center'
	},
	{
		title: '质检计划名称',
		dataIndex: 'inspectionName',
		align: 'center'
	},
	{
		title: '质检项目名称',
		dataIndex: 'projectName',
		align: 'center'
	},
	{
		title: '上控制限',
		dataIndex: 'limitUp',
		align: 'center'
	},
	{
		title: '下控制限',
		dataIndex: 'limitDown',
		align: 'center'
	},
	{
		title: '单位',
		dataIndex: 'abbreviation',
		align: 'center'
	},
	{
		title: '判定结果',
		dataIndex: 'judgmentResult',
		align: 'center'
	},
	{
		title: '图片是否上传',
		dataIndex: 'isImageUpload',
		align: 'center'
	},
	{
		title: '检测工具',
		dataIndex: 'checkTool',
		align: 'center'
	},
	{
		title: '显示SPC',
		dataIndex: 'showSpc',
		align: 'center'
	},
	{
		title: '质检类型1(首检)',
		dataIndex: 'qualityCheckTypeFirst',
		align: 'center'
	},
	{
		title: '是否必须1',
		dataIndex: 'isRequiredFirst',
		align: 'center'
	},
	{
		title: '样本数量1',
		dataIndex: 'sampleQuanityFirst',
		align: 'center'
	},
	{
		title: '触发类型1',
		dataIndex: 'triggerTypeFirst',
		align: 'center'
	},
	{
		title: '间隔时间1',
		dataIndex: 'intervalTimeFirst',
		align: 'center'
	},
	{
		title: '质检类型2(巡检)',
		dataIndex: 'qualityCheckTypePatrol',
		align: 'center'
	},
	{
		title: '是否必须2',
		dataIndex: 'isRequiredPatrol',
		align: 'center'
	},
	{
		title: '样本数量2',
		dataIndex: 'sampleQuanityPatrol',
		align: 'center'
	},
	{
		title: '触发类型2',
		dataIndex: 'triggerTypePatrol',
		align: 'center'
	},
	{
		title: '间隔时间2',
		dataIndex: 'intervalTimePatrol',
		align: 'center'
	},
	{
		title: '质检类型3(自检)',
		dataIndex: 'qualityCheckTypeSelf',
		align: 'center'
	},
	{
		title: '是否必须3',
		dataIndex: 'isRequiredSelf',
		align: 'center'
	},
	{
		title: '样本数量3',
		dataIndex: 'sampleQuanitySelf',
		align: 'center'
	},
	{
		title: '触发类型3',
		dataIndex: 'triggerTypeSelf',
		align: 'center'
	},
	{
		title: '间隔时间3',
		dataIndex: 'intervalTimeSelf',
		align: 'center'
	},
	{
		title: '质检类型4(末检)',
		dataIndex: 'qualityCheckTypeFinal',
		align: 'center'
	},
	{
		title: '是否必须4',
		dataIndex: 'isRequiredFinal',
		align: 'center'
	},
	{
		title: '样本数量4',
		dataIndex: 'sampleQuanityFinal',
		align: 'center'
	},
	{
		title: '触发类型4',
		dataIndex: 'triggerTypeFinal',
		align: 'center'
	},
	{
		title: '间隔时间4',
		dataIndex: 'intervalTimeFinal',
		align: 'center'
	},
	{
		title: '扩展信息',
		dataIndex: 'extJson',
		align: 'center'
	}
]
const selectedRowKeys = ref([])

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
		// title.value = `执行检查( ${record.actionType} )`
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
defineExpose({
	onOpen
})
</script>
