<template>
	<xn-form-container title="生产订单信息导入" :width="700" :visible="visible" :destroy-on-close="true" @close="onClose">
		<!-- 导入说明区域 -->
		<div class="import-instruction">
			<a-space>
				<span>导入数据格式严格按照系统模板进行数据录入，请点击</span>
				<a-button type="primary" size="small" @click="downloadImportEquipmentTemplate"> 下载模板 </a-button>
			</a-space>
		</div>

		<a-divider dashed />

		<!-- 上传区域 -->
		<div class="upload-container">
			<a-spin :spinning="impUploadLoading">
				<a-upload-dragger
					:show-upload-list="false"
					:custom-request="handleFileUpload"
					:accept="uploadAccept"
					:disabled="impUploadLoading"
				>
					<p class="ant-upload-drag-icon">
						<inbox-outlined />
					</p>
					<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
					<p class="ant-upload-hint">仅支持 .xls、.xlsx 格式文件</p>
				</a-upload-dragger>
			</a-spin>
		</div>

		<!-- 导入结果提示 - 成功或有错误时 -->
		<a-alert
			v-if="impAlertStatus && !impResultData.msg"
			type="info"
			:show-icon="false"
			banner
			closable
			@close="onImpClose"
			class="mt-3"
		>
			<template #description>
				<a-space direction="vertical" style="width: 100%">
					<p>导入总数：{{ impResultData.totalCount || 0 }} 条</p>
					<p>导入成功：{{ impResultData.successCount || 0 }} 条</p>

					<div v-if="impResultData.errorCount > 0" class="error-result">
						<p><span class="xn-color-red">失败条数：</span>{{ impResultData.errorCount }} 条</p>
						<a-table
							:dataSource="impResultErrorDataSource"
							:columns="impErrorColumns"
							size="small"
							:pagination="{ pageSize: 5 }"
							:scroll="{ y: 200 }"
						/>
					</div>
				</a-space>
			</template>
		</a-alert>

		<!-- 特殊消息提示 -->
		<a-alert
			v-if="impAlertStatus && impResultData.msg"
			type="info"
			:show-icon="false"
			banner
			closable
			@close="onImpClose"
			class="mt-4"
		>
			<template #description>
				<p>{{ impResultData.msg }}</p>
				<div class="mt-2 text-right">
					<a-button type="primary" @click="duplicateImport" style="margin-right: 8px"> 重新导入 </a-button>
					<a-button @click="onClose"> 取消 </a-button>
				</div>
			</template>
		</a-alert>
	</xn-form-container>
</template>

<script setup name="qualityManagementImport">
	import { ref, defineEmits, defineExpose } from 'vue'
	import { message } from 'ant-design-vue'
	import { InboxOutlined } from '@ant-design/icons-vue'
	import qualityManagementInspectionDefModelApi from '@/api/qms/qualityManagementInspectionDefModelApis'
	import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'
	import downloadUtil from '@/utils/downloadUtil'

	// 组件状态
	const visible = ref(false)
	const impUploadLoading = ref(false)
	const impAlertStatus = ref(false)
	const impResultData = ref({})
	const impResultErrorDataSource = ref([])
	const importedExcelData = ref(null)
	const modelId = ref(null)

	// 允许的文件类型配置
	const impAccept = [
		{
			extension: '.xls',
			mimeType: 'application/vnd.ms-excel'
		},
		{
			extension: '.xlsx',
			mimeType: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
		}
	]

	// 指定能选择的文件类型
	const uploadAccept = impAccept.map((item) => item.mimeType).join(',')

	// 文件上传处理
	const handleFileUpload = (data) => {
		impUploadLoading.value = true

		// 文件类型验证
		if (!validateFileType(data.file)) {
			impUploadLoading.value = false
			return false
		}

		// 准备提交数据
		const fileData = new FormData()
		fileData.append('file', data.file)

		// 调用API解析文件
		return qualityManagementInspectionDefModelApi
			.qualityManagementInspectionDefModelParse(fileData)
			.then((res) => {
				// 保存数据供后续使用
				importedExcelData.value = data

				if (res.modelID) {
					modelId.value = res.modelID
				}

				// 更新UI状态
				updateImportResult(res)

				// 通知父组件导入成功
				emit('importSuccess', res.data)
			})
			.catch((error) => {
				message.error('导入失败: ' + (error.message || '未知错误'))
			})
			.finally(() => {
				impUploadLoading.value = false
			})
	}

	// 校验文件类型
	const validateFileType = (file) => {
		const extension = '.' + file.name.split('.').pop().toLowerCase()
		const mimeType = file.type

		// 提取允许的扩展名和MIME类型
		const extensionArr = impAccept.map((item) => item.extension)
		const mimeTypeArr = impAccept.map((item) => item.mimeType)

		// 验证文件类型
		if (!extensionArr.includes(extension) || !mimeTypeArr.includes(mimeType)) {
			message.warning('上传文件类型仅支持xls、xlsx格式文件！')
			return false
		}
		return true
	}

	// 更新导入结果显示
	const updateImportResult = (res) => {
		impAlertStatus.value = true
		impResultData.value = res
		impResultErrorDataSource.value = res.errorDetail || []
	}

	// 下载用户导入模板
	const downloadImportEquipmentTemplate = () => {
		qualityManagementInspectionDefModelApi.getQmsModTemplate().then((res) => {
			downloadUtil.resultDownload(res)
		})
	}

	/**
	 * 处理重新导入
	 * 当存在数据冲突时，用户可以选择替换现有数据
	 * @returns {Promise<void>}
	 */
	const duplicateImport = async () => {
		// 验证必要条件
		if (!importedExcelData.value?.file) {
			message.error('请先上传有效的Excel文件')
			return
		}

		if (!modelId.value) {
			message.error('缺少模型ID，无法执行重新导入')
			return
		}

		try {
			// 显示加载状态
			impUploadLoading.value = true

			// 准备表单数据
			const fileData = new FormData()
			fileData.append('file', importedExcelData.value.file)
			fileData.append('modelId', modelId.value)

			// 调用API执行重新导入
			const res = await qualityManagmentInspectionItemApi.qualityManagmentDuplicateImport(fileData)

			// 处理响应结果
			if (res) {
				updateImportResult(res)

				// 根据导入结果提供不同反馈
				if (res.successCount > 0) {
					message.success(`重新导入成功，成功导入 ${res.successCount} 条数据`)
					emit('importSuccess', res) // 通知父组件导入成功
				} else {
					message.warning('导入完成，但没有成功导入任何数据')
				}
			} else {
				message.warning('导入返回的数据格式异常，请联系管理员')
			}
		} catch (error) {
			message.error('重新导入失败: ' + (error.message || '未知错误'))
		} finally {
			// 无论成功失败，都需要关闭加载状态
			impUploadLoading.value = false
		}
	}

	// 关闭导入提示
	const onImpClose = () => {
		impAlertStatus.value = false
	}

	// 错误列表列定义
	const impErrorColumns = [
		{
			title: '索引',
			dataIndex: 'index',
			width: '80px'
		},
		{
			title: '原因',
			dataIndex: 'msg'
		}
	]

	// 组件事件定义
	const emit = defineEmits(['successful', 'importSuccess'])

	// 打开抽屉
	const onOpen = () => {
		visible.value = true
	}

	// 关闭抽屉
	const onClose = () => {
		visible.value = false
		onImpClose()
	}

	// 导出组件方法
	defineExpose({
		onOpen
	})
</script>
