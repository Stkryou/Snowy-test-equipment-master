<template>
	<xn-form-container title="上传ESOP" :width="800" :visible="visible" :destroy-on-close="true" @close="onClose">
		<a-upload-dragger
			v-model:file-list="fileList"
			:show-upload-list="true"
			:multiple="true"
			:custom-request="customRequestLocal"
			accept=".pdf"
			@download="handleDownload"
			@remove="handleRemove"
		>
			<p class="ant-upload-drag-icon">
				<inbox-outlined></inbox-outlined>
			</p>
			<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
			<p class="ant-upload-hint">支持多个.pdf文件上传</p>
		</a-upload-dragger>

		<a-space style="margin-top: 16px">
			<a-button @click="downloadAll" v-if="fileList.length > 0">下载全部</a-button>
			<a-button @click="previewCurrent" v-if="fileList.length > 0">预览当前</a-button>
		</a-space>

		<a-list :data-source="fileList" :pagination="{ pageSize: 5 }" style="margin-top: 16px">
			<template #renderItem="{ item, index }">
				<a-list-item>
					<a-list-item-meta>
						<template #title>
							<a @click="previewFile(index)">{{ item.name }}</a>
						</template>
						<template #description> 上传时间: {{ item.uploadTime || '--' }} </template>
					</a-list-item-meta>
					<template #actions>
						<a @click="downloadFile(item)">下载</a>
						<a @click="previewFile(index)">预览</a>
						<a @click="removeFile(index)">删除</a>
					</template>
				</a-list-item>
			</template>
		</a-list>

		<previewForm ref="previewFormRef" />

		<template #footer>
			<a-button class="xn-mr8" @click="onClose">关闭</a-button>
			<a-button class="xn-mr8" @click="onClose">保存</a-button>
			<!-- <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button> -->
		</template>
	</xn-form-container>
</template>

<script setup name="MultiFileUpload">
	import { ref, computed } from 'vue'
	import { InboxOutlined } from '@ant-design/icons-vue'
	import { message } from 'ant-design-vue'
	import fileApi from '@/api/dev/fileApi'
	import bizMesProcessDetailApi from '@/api/mes/bizMesProcessDetailApi'
	import previewForm from '@/components/floweditor/previewform.vue'
	import bizMesFileApi from '@/api/mes/bizMesFileApi'

	const emit = defineEmits(['successful'])
	const visible = ref(false)
	const previewFormRef = ref()
	const submitLoading = ref(false)
	const uploadLoading = ref(false)
	const cellUid = ref('')
	const cellId = ref('')
	const fileList = ref([])

	// 打开弹窗
	const showDiag = async (uid, cell) => {
		visible.value = true
		cellUid.value = uid
		cellId.value = cell.data?.id

		// 加载已有文件
		const data = await getDetail(uid, cellId.value)
		if (data && data.length) {
			fileList.value = data.map((item) => ({
				...item,
				name: item.fileTitle,
				uploadTime: item.createTime,
				uid: item.id,
				status: 'done'
			}))
		} else {
			fileList.value = []
		}
	}

	// 获取文件详情
	const getDetail = (flowChatId, processId) => {
		return bizMesProcessDetailApi.getEsop({ flowChatId, processId })
	}

	// 自定义上传
	const customRequestLocal = async (data) => {
		uploadLoading.value = true
		try {
			const fileData = new FormData()
			fileData.append('file', data.file)

			const res = await fileApi.fileUploadLocalReturnUrl(fileData)

			const newFile = {
				uid: Date.now().toString(),
				name: data.file.name,
				fileUrl: res,
				file: data.file,
				fileTitle: data.file.name,
				fileType: 2,
				fileSuffix: '.pdf',
				status: 'done',
				uploadTime: new Date().toLocaleString()
			}

			fileList.value = [...fileList.value, newFile]
			data.onSuccess(newFile, data.file)

			// 单个文件上传成功后立即保存
			await saveFileToBackend(newFile)
		} catch (error) {
			message.error('上传失败')
			data.onError(error)
		} finally {
			uploadLoading.value = false
		}
	}

	// 保存文件到后端
	const saveFileToBackend = async (file) => {
		try {
			const params = {
				flowChatId: cellUid.value,
				processId: cellId.value,
				fileTitle: file.name,
				fileUrl: file.fileUrl,
				fileType: 2,
				fileSuffix: '.pdf'
			}

			await bizMesProcessDetailApi.saveOrUpdate(params)
			emit('successful', {
				uid: cellUid.value,
				files: fileList.value.map((f) => ({
					name: f.name,
					url: f.fileUrl,
					...f
				}))
			})
		} catch (error) {
			console.error('保存文件信息失败:', error)
		}
	}

	// 下载单个文件
	const downloadFile = (file) => {
		if (file.fileUrl) {
			window.open(file.fileUrl)
		} else {
			message.error('文件地址不存在')
		}
	}

	// 下载全部文件
	const downloadAll = () => {
		fileList.value.forEach((file) => {
			if (file.fileUrl) {
				window.open(file.fileUrl)
			}
		})
	}

	// 预览当前选中文件
	const previewCurrent = () => {
		if (fileList.value.length > 0) {
			previewFile(fileList.value.length - 1)
		}
	}

	// 预览指定文件
	const previewFile = (index) => {
		if (fileList.value[index]?.fileUrl) {
			previewFormRef.value?.onOpen(fileList.value[index].fileUrl)
		}
	}

	// 删除文件
	const removeFile = async (index) => {
		const file = fileList.value[index]
		if (file?.id) {
			try {
				await bizMesFileApi.bizMesFileDelete([{ id: file.id }])
				fileList.value.splice(index, 1)
				message.success('删除成功')
			} catch (error) {
				message.error('删除失败')
			}
		} else {
			fileList.value.splice(index, 1)
		}
	}

	// 关闭弹窗
	const onClose = () => {
		visible.value = false
		fileList.value = []
	}

	// 提交保存
	const onSubmit = async () => {
		submitLoading.value = true
		try {
			// 批量保存所有文件
			const savePromises = fileList.value.map((file) =>
				bizMesProcessDetailApi.saveOrUpdate({
					flowChatId: cellUid.value,
					processId: cellId.value,
					fileTitle: file.name,
					fileUrl: file.fileUrl,
					fileType: 2,
					fileSuffix: '.pdf'
				})
			)

			await Promise.all(savePromises)
			message.success('保存成功')
			onClose()
		} catch (error) {
			message.error('保存失败')
		} finally {
			submitLoading.value = false
		}
	}

	defineExpose({
		showDiag
	})
</script>

<style scoped>
	.ant-upload-drag-icon {
		margin-bottom: 8px;
	}
	.ant-upload-text {
		margin-bottom: 4px;
	}
	.ant-upload-hint {
		color: rgba(0, 0, 0, 0.45);
	}
</style>
