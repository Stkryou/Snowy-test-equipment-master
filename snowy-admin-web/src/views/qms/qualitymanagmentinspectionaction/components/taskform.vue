<template>
	<xn-form-container :title="title" :width="1000" v-model:open="open" :destroy-on-close="true" @click.stop
		:close-on-click-modal="false" :close-on-press-escape="false" :mask-closable="false">
		<a-spin :spinning="globalLoading" tip="处理中..." size="large" style="height: 100%">
			<a-form ref="formRef" :model="formData" layout="horizontal">
				<!-- 基本信息 -->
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
				<!-- 质检项卡片 -->
				<a-card>
					<template #title>
						<span class="card-title">质检项</span>
					</template>
					<a-table ref="tableRef" :columns="baseColumns" :data-source="dataSource" :loading="loading" bordered
						:row-key="(record) => record.id" :scroll="{ x: 1500 }" size="middle">
						<template #bodyCell="{ column, record }">
							<template v-if="editableColumns.includes(column.dataIndex)">
								<div>
									<template v-if="column.dataIndex === 'qualityCheckResult'">
										<a-select v-model:value="record[column.dataIndex]" style="width: 100%"
											:options="QUALITY_RESULTS" />
									</template>
									<template v-else>
										<a-input v-model:value="record[column.dataIndex]" placeholder="请输入" />
									</template>
								</div>
							</template>
							<template v-else>
								<span>{{ record[column.dataIndex] }}</span>
							</template>
							<template v-if="column.dataIndex === 'action'">
								<a-space>
									<a-button type="primary" size="small" @click="saveSingleRow(record)"> 保存 </a-button>
								</a-space>
							</template>
							<template v-if="column.dataIndex === 'imageBase64'">
								<template v-if="record.isImageUpload === '是'">
									<!-- 上传成功后显示预览 -->
									<template v-if="record.imageUpload || record.thumbnailImage">
										<div class="image-preview">
											<img :src="getImageSrc(record)" alt="预览" style="max-width: 100px" />
											<a-divider type="vertical" />
											<!-- <a @click="previewImage(record.imageUpload)">查看大图</a> -->
										</div>
									</template>
									<!-- 未上传时显示上传组件 -->
									<template v-else>
										<a-upload class="avatar-uploader" list-type="picture-card" :show-upload-list="false"
											:custom-request="(options) => handleUpload(options, record)" accept="image/*">
											<div v-if="!record.imageUpload">
												<plus-outlined />
												<div style="margin-top: 8px">上传图片</div>
											</div>
										</a-upload>
									</template>
								</template>
								<span v-else>未上传</span>
							</template>
						</template>
					</a-table>
				</a-card>
			</a-form>
		</a-spin>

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
import fileApi from '@/api/dev/fileApi'

// 常量定义
const QUALITY_RESULTS = [
	{ label: '合格', value: '合格' },
	{ label: '不合格', value: '不合格' }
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
const globalLoading = ref(false)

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
	{ title: '图片上传', dataIndex: 'imageBase64', align: 'center' },
	{ title: '检测工具', dataIndex: 'checkTool', align: 'center', width: 120 },
	{ title: '质检结果', dataIndex: 'qualityCheckResult', align: 'center', width: 120, fixed: 'right' },
	{ title: '质检结果数值', dataIndex: 'qualityCheckResultValue', align: 'center', width: 120, fixed: 'right' },
	{ title: '操作', dataIndex: 'action', align: 'center', width: 80, fixed: 'right' }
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
		// 加载图片
		await Promise.all(dataSource.value.map(record => refreshImageSrc(record)));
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
			size: DEFAULT_PAGE_SIZE,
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
// 图片处理相关
const handleUpload = async (options, record) => {
	const { file } = options
	try {
		// 检查 file 对象是否存在
		if (!file) {
			message.error('未接收到文件对象')
			return Promise.reject(new Error('No file object received'))
		}
		let rawFileObj = file
		// 获取真实文件对象
		if (file.file && file.file instanceof Blob) {
			rawFileObj = file.file
		} else if (file.originFileObj && file.originFileObj instanceof Blob) {
			rawFileObj = file.originFileObj
		} else {
			// 如果 file.file 不存在，尝试直接使用 file（某些版本可能直接传递 File 对象）
			if (file instanceof Blob) {
				rawFileObj = file
			} else {
				message.error('无效的文件对象')
				return Promise.reject(new Error('Invalid file object'))
			}
		}

		// 检查文件类型
		const validTypes = ['image/jpeg', 'image/png', 'image/webp']
		if (!validTypes.includes(file.type)) {
			message.error('仅支持 JPG/PNG/WebP 格式图片')
			return Promise.reject(new Error('Unsupported file type'))
		}

		// 返回 Promise 来处理异步操作
		return new Promise((resolve, reject) => {
			// 创建 FileReader 对象
			const reader = new FileReader()

			// 读取文件内容为 Data URL
			reader.readAsDataURL(file)

			// 监听读取完成事件
			reader.onload = function (e) {
				const base64Data = e.target.result.split(',')[1] // 去除 data:... 前缀
				console.log('Base64:', base64Data)

				// 3. 构造有效 data URL
				// const validDataURL = `data:image/jpeg;base64,${base64Data}`;
				// console.log('Valid URL:', validDataURL);

				// 更新数据源
				const index = dataSource.value.findIndex((item) => item.id === record.id)
				if (index !== -1) {
					dataSource.value[index].imageUpload = base64Data // 确保字段名正确
					// dataSource.value[index].isImageUpload = '是';
					dataSource.value = [...dataSource.value] // 触发响应式更新
				}
				// 成功和失败返回对应的信息，reader.result一个base64，可以直接使用
				// reader.onload = () => resolve(reader.result)
				// 失败返回失败的信息
				reader.onerror = (error) => reject(error)
			}
		})
	} catch (error) {
		message.error(`图片处理失败: ${error.message}`)
		return Promise.reject(error)
	}
}

// 图片预览处理
const previewImage = (base64Data) => {
	const fullUrl = `data:image/jpeg;base64,${base64Data}`
	window.open(fullUrl, '_blank')
}

// 获取图片显示地址
const getImageSrc = (record) => {

	if (record?.thumbnailImage) {
		return `data:image/jpeg;base64,${record.imageSrc}`
	}
	return `data:image/jpeg;base64,${record.imageUpload}`
}
//保存单条信息
const saveSingleRow = async (record) => {
	try {
		globalLoading.value = true
		const params = {
			...record,
			imageUpload: record.imageUpload || null
		}
		// 1.保存
		await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskSubmitForm([params], true)
		message.success('保存成功')
		// 2.用新数据替换本地dataSource
		const newData = qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskDetail({id: record.id})
		const idx = dataSource.value.findIndex(item => item.id === record.id);
		if (idx !== -1 && newData && newData.length > 0) {
			// 假设返回数组，取第一条
			dataSource.value[idx] = { ...dataSource.value[idx], ...newData[0] };
			// 3. 刷新图片
			await refreshImageSrc(dataSource.value[idx]);
		}
	} catch (error) {
		message.error('保存失败：' + (error instanceof Error ? error.message : '未知错误'))
	} finally {
		globalLoading.value = false
	}
}
// 2. 刷新图片base64
const refreshImageSrc = async (record) => {
	let urlString = record.thumbnailImage;
	if (!urlString) {
		record.imageSrc = '';
		return;
	}
	// 补全为完整URL
	if (!/^https?:\/\//.test(urlString)) {
		urlString = window.location.origin + urlString;
	}
	if (record?.thumbnailImage) {
		try {
			const searchParams = new URL(record.thumbnailImage).searchParams;
			const id = searchParams.get('id');
			const params = {
				id: id
			}
			const base64 = await fileApi.filePreview(params); // 假设返回纯base64
			record.imageSrc = base64.base64
		} catch (e) {
			console.log(e)
			record.imageSrc = ''; // 或错误占位图
		}
	} else if (record.imageUpload) {
		record.imageSrc = record.imageUpload
	} else {
		record.imageSrc = '';
	}
};

// 验证并提交数据
const onSubmit = async () => {
	if (!dataSource.value.length) {
		message.warning('没有可提交的数据')
		return
	}

	try {
		globalLoading.value = true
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
