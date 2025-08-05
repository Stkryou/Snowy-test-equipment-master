<template>
	<xn-form-container
		:title="title"
		:width="'90%'"
		v-model:open="open"
		:destroy-on-close="true"
		@click.stop
		:close-on-click-modal="false"
		:close-on-press-escape="false"
		:mask-closable="false"
	>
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
					<a-table
						ref="tableRef"
						:columns="baseColumns"
						:data-source="dataSource"
						:loading="loading"
						bordered
						:row-key="(record) => record.id"
						:scroll="{ x: 1500 }"
						size="middle"
						:pagination="{
							current: currentPage,
							pageSize: pageSize,
							total: total,
							showSizeChanger: true,
							showQuickJumper: true,
							showTotal: (total) => `共 ${total} 条`
						}"
						@change="handleTableChange"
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
							<template v-if="column.dataIndex === 'action'">
								<a-space>
									<a-button type="primary" size="small" @click="saveSingleRow(record)"> 保存 </a-button>
								</a-space>
							</template>
							<template v-if="column.dataIndex === 'imageBase64'">
								<!-- 情况1：已有图片（已上传或服务器已有） -->
								<template v-if="record.imageUpload || record.thumbnailImage">
									<div class="image-cell">
										<a-button type="link" @click="handleViewImage(record)">
											{{ record.imageLoaded ? '查看图片' : '查看图片' }}
										</a-button>
										<a-upload
											v-if="record.isImageUpload === '是'"
											class="reupload-btn"
											:show-upload-list="false"
											:custom-request="(e) => handleUpload(e, record)"
											accept="image/*"
										>
											<!-- <a-button type="link">重新上传</a-button> -->
										</a-upload>
									</div>
								</template>

								<!-- 情况2：需要上传图片 -->
								<template v-else-if="record.isImageUpload === '是'">
									<a-upload
										class="avatar-uploader"
										:show-upload-list="false"
										:custom-request="(e) => handleUpload(e, record)"
										accept="image/*"
									>
										<div>
											<plus-outlined />
											<div style="margin-top: 8px">上传图片</div>
										</div>
									</a-upload>
								</template>

								<!-- 情况3：不需要图片 -->
								<span v-else>无需上传</span>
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
	import { Modal } from 'ant-design-vue'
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
	const currentPage = ref(1)
	const pageSize = ref(10)
	const total = ref(0)

	const emit = defineEmits(['successful'])

	// 定义可编辑的列
	const editableColumns = ['qualityCheckResult', 'qualityCheckResultValue']

	// 基础列定义
	const baseColumns = [
		{ title: '质检项目名称', dataIndex: 'projectName', align: 'center', width: 150, fixed: 'left' },
		{
			title: '工序名称',
			dataIndex: 'processName',
			align: 'center',
			width: 120,
			filters: [], // 这里会动态填充筛选选项
			filterMultiple: false, // 允许多选
			onFilter: (value, record) => record.processName === value // 筛选函数
		},
		{ title: '质检计划名称', dataIndex: 'inspectionName', align: 'center', width: 150 },
		{ title: '上控制限', dataIndex: 'limitUp', align: 'center', width: 100 },
		{ title: '下控制限', dataIndex: 'limitDown', align: 'center', width: 100 },
		{ title: '单位', dataIndex: 'abbreviation', align: 'center', width: 80 },
		{ title: '判定结果', dataIndex: 'judgmentResult', align: 'center', width: 100 },
		{ title: '图片是否上传', dataIndex: 'isImageUpload', align: 'center', width: 120 },
		{ title: '图片上传', dataIndex: 'imageBase64', align: 'center' },
		{ title: '检测工具', dataIndex: 'checkTool', align: 'center', width: 120 },
		{
			title: '质检结果',
			dataIndex: 'qualityCheckResult',
			align: 'center',
			width: 120,
			fixed: 'right',
			filters: [
				{ text: '合格', value: '合格' },
				{ text: '不合格', value: '不合格' },
				{ text: '未检验', value: '未检验' }
			],
			filterMultiple: false,
			onFilter: (value, record) => record.qualityCheckResult === value
		},
		{ title: '质检结果数值', dataIndex: 'qualityCheckResultValue', align: 'center', width: 120, fixed: 'right' },
		{ title: '操作', dataIndex: 'action', align: 'center', width: 80, fixed: 'right' }
	]

	// 添加图片加载缓存
	const imageCache = new Map()

	const loadData = async (parameter) => {
		loading.value = true
		try {
			// 更新分页信息
			currentPage.value = parameter.current || 1
			pageSize.value = parameter.size || 10

			// 添加筛选参数
			const params = {
				...parameter,
				processName: parameter.processName // 添加工序名称筛选
			}

			const data = await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskPage(params)
			total.value = data.total || 0

			// 使用 Map 优化数据查找
			const existingDataMap = new Map(dataSource.value.map((item) => [item.id, item]))

			dataSource.value = data.records.map((item) => {
				const existingItem = existingDataMap.get(item.id)
				return {
					...item,
					editable: false,
					qualityCheckResult: item.qualityCheckResult || DEFAULT_QUALITY_RESULT,
					imageLoaded: existingItem?.imageLoaded || false,
					imageSrc: existingItem?.imageSrc || ''
				}
			})

			// // 直接加载当前页的图片
			// await Promise.all(
			// 	dataSource.value
			// 		.filter((record) => record.thumbnailImage && !record.imageLoaded)
			// 		.map((record) => loadImage(record))
			// )
			// 动态设置工序名称的筛选选项（从后端获取所有可能的工序名称）
			const allProcessNames = await qmsQualityManagmentInspectionTaskApi.getAllProcessNames(parameter)
			const processFilter = baseColumns.find((col) => col.dataIndex === 'processName')
			processFilter.filters = allProcessNames.map((name) => ({
				text: name,
				value: name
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
				size: pageSize.value,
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
		imageCache.clear() // 清理图片缓存
		currentPage.value = 1
		pageSize.value = 10
		total.value = 0
	}
	// 修改后的方法
	const handleViewImage = async (record) => {
		// 如果图片正在加载中，则直接返回（防止重复点击）
		if (record.imageLoading) {
			return
		}

		// 如果图片已经加载过，直接预览
		if (record.imageLoaded) {
			previewImage(record)
			return
		}

		try {
			record.imageLoading = true
			await loadSingleImage(record)
			previewImage(record)
		} finally {
			record.imageLoading = false
		}
	}
	// 图片预览
	const previewImage = (record) => {
		if (!record.imageSrc) {
			message.warning('图片尚未加载完成')
			return
		}
		Modal.info({
			title: '图片预览',
			width: '60%',
			content: h('img', {
				src: `data:image/jpeg;base64,${record.imageSrc}`,
				style: { width: '100%' }
			}),
			okText: '关闭'
		})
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
					record.imageSrc = base64Data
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

	// 获取图片显示地址
	const getImageSrc = (record) => {
		if (record?.thumbnailImage) {
			// 检查缓存中是否存在
			const cacheKey = record.thumbnailImage
			if (imageCache.has(cacheKey)) {
				return `data:image/jpeg;base64,${imageCache.get(cacheKey)}`
			}
			return record.imageSrc ? `data:image/jpeg;base64,${record.imageSrc}` : ''
		}
		return record.imageUpload ? `data:image/jpeg;base64,${record.imageUpload}` : ''
	}

	// 优化图片加载方法
	const loadSingleImage = async (record) => {
		if (record.imageLoaded) return

		try {
			if (!record.thumbnailImage && record.imageSrc) {
				//上传了图片但是没保存的时候
				// 检查缓存
				const cacheKey = record.thumbnailImage
				if (imageCache.has(cacheKey)) {
					record.imageSrc = imageCache.get(cacheKey)
					record.imageLoaded = true
					return
				}
				// 存入缓存
				imageCache.set(cacheKey, record.imageSrc)
				record.imageLoaded = true
			} else {
				const searchParams = new URL(record.thumbnailImage).searchParams
				const id = searchParams.get('id')
				if (!id) {
					console.error('图片ID不存在')
					return
				}

				const params = { id }

				// 检查缓存
				const cacheKey = record.thumbnailImage
				if (imageCache.has(cacheKey)) {
					record.imageSrc = imageCache.get(cacheKey)
					record.imageLoaded = true
					return
				}

				const base64 = await fileApi.filePreview(params)
				if (base64?.base64) {
					// 存入缓存
					imageCache.set(cacheKey, base64.base64)
					record.imageSrc = base64.base64
					record.imageLoaded = true
				} else {
					throw new Error('获取图片失败')
				}
			}
		} catch (e) {
			console.error('图片加载失败:', e)
			record.imageSrc = ''
			record.imageLoaded = true
			message.error('图片加载失败')
		}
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
			const newData = await qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskDetail({
				id: record.id
			})
			const idx = dataSource.value.findIndex((item) => item.id === record.id)
			if (idx !== -1 && newData && newData.length > 0) {
				// 保留图片相关状态
				const existingItem = dataSource.value[idx]
				dataSource.value[idx] = {
					...dataSource.value[idx],
					...newData[0],
					imageLoaded: existingItem.imageLoaded,
					imageSrc: existingItem.imageSrc
				}
			}
		} catch (error) {
			message.error('保存失败：' + (error instanceof Error ? error.message : '未知错误'))
		} finally {
			globalLoading.value = false
		}
	}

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

	// 添加表格分页变化处理方法
	const handleTableChange = (pagination, filters, sorter) => {
		const params = {
			size: pagination.pageSize,
			current: pagination.current,
			actionId: actionId.value,
			checkType: formData.value.actionType,
			processName: filters.processName ? filters.processName[0] : null, // 添加筛选条件
			qualityCheckResult: filters.qualityCheckResult ? filters.qualityCheckResult[0] : null // 添加质检结果筛选
		}
		loadData(params)
	}

	defineExpose({
		onOpen
	})
</script>
