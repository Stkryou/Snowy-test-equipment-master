<template>
	<xn-form-container :title="title" :width="1500" v-model:open="open" :destroy-on-close="true" @click.stop
		:close-on-click-modal="false" :close-on-press-escape="false" :mask-closable="false">
		<a-form ref="formRef" :model="formData" layout="horizontal">
			<a-card>
				<template #title>
					<span class="card-title">质检单名称：{{formData.actionName}}</span>
					<div>
						<span>
							<a-button type="primary" @click="exportData(actionObj)">导出台账</a-button>
						</span>
					</div>
				</template>
				<a-table ref="tableRef" :columns="columns" :data-source="dataSource" :loading="loading" bordered
					:row-key="(record) => record.id" :scroll="{ x: 1500 }" size="middle">
				</a-table>
				<div>
					<span class="card-footer">
						质检结果：{{formData.result}}
					</span>
				</div>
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
import qualityManagmentInspectionActionApi from '@/api/qms/qualityManagmentInspectionActionApi'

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
const DEFAULT_QUALITY_RESULT = '未检验'
const actionObj = ref({})
const columns = ref([])

const staticColumns = ref([
	// {
	// 	title: '生产工单ID',
	// 	dataIndex: 'processOrderId',
	// 	align: 'center'
	// },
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
	// {
	// 	title: '质检定义模板ID',
	// 	dataIndex: 'modelId',
	// 	align: 'center'
	// },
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
		title: '图片',
		dataIndex: 'imageUpload',
		align: 'center',
		customRender: ({ text, record }) => {
			if (record.isImageUpload === '是' && text) {
				return h('img', {
					src: getImageSrc(text),
					alt: '预览',
					style: 'max-width: 100px; max-height: 100px;'
				});
			}
			return '未上传';
		}
	},
	{
		title: '检测工具',
		dataIndex: 'checkTool',
		align: 'center'
	},
	// {
	// 	title: '显示SPC',
	// 	dataIndex: 'showSpc',
	// 	align: 'center'
	// },

])
const selectedRowKeys = ref([])
// 获取图片显示地址
const getImageSrc = (base64Data) => {
	if (!base64Data) return ''
	return `data:image/jpeg;base64,${base64Data}`
}

const loadData = async (parameter) => {
	loading.value = true
	try {
		//1.重新初始化columns
		const dynamicColumns = [...staticColumns.value]
		//2.根据checkType动态增加后面的字段内容
		if (parameter.checkType === '首检') {
			dynamicColumns.push({
				title: '质检类型',
				dataIndex: 'qualityCheckTypeFirst',
				align: 'center'
			},
				{
					title: '是否必须',
					dataIndex: 'isRequiredFirst',
					align: 'center'
				},
				{
					title: '样本数量',
					dataIndex: 'sampleQuanityFirst',
					align: 'center'
				},
				{
					title: '触发类型',
					dataIndex: 'triggerTypeFirst',
					align: 'center'
				},
				{
					title: '间隔时间',
					dataIndex: 'intervalTimeFirst',
					align: 'center'
				})
		} else if (parameter.checkType === '巡检') {
			dynamicColumns.push({
				title: '质检类型',
				dataIndex: 'qualityCheckTypePatrol',
				align: 'center'
			},
				{
					title: '是否必须',
					dataIndex: 'isRequiredPatrol',
					align: 'center'
				},
				{
					title: '样本数量',
					dataIndex: 'sampleQuanityPatrol',
					align: 'center'
				},
				{
					title: '触发类型',
					dataIndex: 'triggerTypePatrol',
					align: 'center'
				},
				{
					title: '间隔时间',
					dataIndex: 'intervalTimePatrol',
					align: 'center'
				})
		} else if (parameter.checkType === '末检') {
			dynamicColumns.push({
				title: '质检类型',
				dataIndex: 'qualityCheckTypeFinal',
				align: 'center'
			},
				{
					title: '是否必须',
					dataIndex: 'isRequiredFinal',
					align: 'center'
				},
				{
					title: '样本数量',
					dataIndex: 'sampleQuanityFinal',
					align: 'center'
				},
				{
					title: '触发类型',
					dataIndex: 'triggerTypeFinal',
					align: 'center'
				},
				{
					title: '间隔时间',
					dataIndex: 'intervalTimeFinal',
					align: 'center'
				})
		} else if (parameter.checkType === '自检') {
			dynamicColumns.push({
				title: '质检类型',
				dataIndex: 'qualityCheckTypeSelf',
				align: 'center'
			},
				{
					title: '是否必须',
					dataIndex: 'isRequiredSelf',
					align: 'center'
				},
				{
					title: '样本数量',
					dataIndex: 'sampleQuanitySelf',
					align: 'center'
				},
				{
					title: '触发类型',
					dataIndex: 'triggerTypeSelf',
					align: 'center'
				},
				{
					title: '间隔时间',
					dataIndex: 'intervalTimeSelf',
					align: 'center'
				})
		}
		//3.更新 columns
		columns.value = dynamicColumns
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

const exportData = (params) => {
	qualityManagmentInspectionActionApi.qualityManagmentInspectionActionExport(params).then(response => {
		// 从响应头中获取文件名（假设后端设置了 Content-Disposition）
		// const contentDisposition = response.headers['content-disposition'];
		// let fileName = 'export.xlsx'; // 默认文件名
		// if (contentDisposition && contentDisposition.includes('filename=')) {
		//     fileName = contentDisposition.split('filename=')[1].split(';')[0].replace(/['"]/g, '');
		// }
		// 文件名处理
		const now = new Date();
		const str = now.toISOString(); // 获取 ISO 格式时间字符串
		// 提取日期时间部分（YYYYMMDDHHmmss）
		const suffix = str.replace(/[-:.TZ]/g, '').substring(0, 14); // 移除特殊字符并取前14位
		const fileName = `${params.actionName}${suffix}.xlsx`;

		// 创建 Blob 并触发下载
		const blob = new Blob([response.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
		const url = window.URL.createObjectURL(blob);
		const link = document.createElement('a');
		link.href = url;
		link.download = fileName;
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);
		window.URL.revokeObjectURL(url);
	}).catch(error => {
		console.error('导出失败:', error);
		// 处理错误（如提示用户）
	});;
}
// 打开抽屉
const onOpen = async (record) => {
	open.value = true
	if (record) {
		formData.value = cloneDeep(record)
		actionObj.value = record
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
