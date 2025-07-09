<template>
	<xn-form-container
		:title="formData.id ? '编辑工序' : '增加工序'"
		:width="800"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form
			ref="formRef"
			:model="formData"
			:rules="formRules"
			layout="horizontal"
			:label-col="{ style: 'width:100px' }"
		>
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="工序编码：" name="processCode">
						<a-input v-model:value="formData.processCode" placeholder="系统自动生成" allow-clear readonly />
					</a-form-item>
				</a-col>
				<a-col :span="8">
					<a-form-item label="工序名称：" name="processName">
						<a-input v-model:value="formData.processName" placeholder="请输入工序名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="8">
					<a-form-item label="是否启用：" name="enabled">
						<a-switch v-model:checked="formData.enabled" />
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="工序描述" name="processDesc">
						<a-textarea v-model:value="formData.processDesc" placeholder="请输入作工序描述" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="通用工序：" name="ifCommon">
						<a-switch v-model:checked="formData.ifCommon" />
					</a-form-item>
				</a-col>
				<a-col :span="24" v-if="formData.ifCommon">
					<a-form-item label="上传esop" name="sopUrls">
						<a-upload-dragger
							v-model:file-list="formData.sopUrls"
							:show-upload-list="true"
							:multiple="true"
							:custom-request="customRequestLocal"
							accept=".pdf"
							@remove="handleRemove"
						>
							<p class="ant-upload-drag-icon">
								<inbox-outlined></inbox-outlined>
							</p>
							<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
							<p class="ant-upload-hint">支持多个.pdf文件上传</p>
						</a-upload-dragger>
						<div v-if="formData.sopUrls && formData.sopUrls.length" class="file-actions">
							<a-button @click="downloadAll">下载全部</a-button>
							<!-- <a-button @click="previewAll">预览全部</a-button> -->
						</div>
						<div class="file-list" v-if="formData.sopUrls && formData.sopUrls.length">
							<div v-for="(file, index) in formData.sopUrls" :key="index" class="file-item">
								<span>{{ file.name }}</span>
								<a-space>
									<a-button size="small" @click="downloadFile(file)">下载</a-button>
									<a-button size="small" @click="previewFile(file)">预览</a-button>
									<a-button size="small" danger @click="removeFile(index)">删除</a-button>
								</a-space>
							</div>
						</div>
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<previewForm ref="previewFormRef" />
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizMesProcessForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizMesProcessApi from '@/api/mes/bizMesProcessApi'
	import fileApi from '@/api/dev/fileApi'
	import previewForm from './previewform.vue'
	import { message } from 'ant-design-vue'

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const previewFormRef = ref()
	// 表单数据
	const formData = ref({ ifCommon: false, sopUrls: [] })
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		formData.value.enabled = true
		formData.value.processCheck = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
			if (record.sopUrls && record.sopUrls.length) {
				formData.value.sopUrls = record.sopUrls.map((item) => ({
					...item,
					name: item.fileTitle || item.name,
					uid: item.uid || Math.random().toString(36).substring(2),
					status: 'done'
				}))
			}
		}
	}

	// 关闭抽屉
	const onClose = () => {
		formRef.value?.resetFields()
		formData.value = { ifCommon: false, sopUrls: [] }
		open.value = false
	}

	// 默认要校验的
	const formRules = {
		processName: [{ required, message: '请输入工序名称', trigger: 'blur' }],
		enabled: [{ required, message: '请选择是否启用', trigger: 'blur' }]
	}

	// 上传loading
	const uploadLoading = ref(false)

	// 上传本地文件
	const customRequestLocal = async (data) => {
		uploadLoading.value = true
		try {
			const fileData = new FormData()
			fileData.append('file', data.file)
			const res = await fileApi.fileUploadLocalReturnUrl(fileData)

			// 添加到文件列表
			const newFile = {
				...data.file,
				response: res, // 保存服务器返回的URL
				status: 'done'
			}

			if (!formData.value.sopUrls) {
				formData.value.sopUrls = []
			}
			formData.value.sopUrls.push(newFile)

			data.onSuccess(res, data.file)
		} catch (error) {
			data.onError(error)
			message.error('上传失败')
		} finally {
			uploadLoading.value = false
		}
	}

	// 删除文件
	const handleRemove = (file) => {
		const index = formData.value.sopUrls.findIndex((f) => f.uid === file.uid)
		if (index !== -1) {
			formData.value.sopUrls.splice(index, 1)
		}
	}

	// 删除文件按钮
	const removeFile = (index) => {
		formData.value.sopUrls.splice(index, 1)
	}

	// 下载单个文件
	const downloadFile = (file) => {
		try {
			const url = file.response || file.fileUrl
			if (url) {
				window.open(url)
			} else {
				message.warning('文件URL不存在')
			}
		} catch (e) {
			message.error('下载失败')
		}
	}

	// 下载全部文件
	const downloadAll = () => {
		if (!formData.value.sopUrls?.length) return

		formData.value.sopUrls.forEach((file) => {
			const url = file.response || file.fileUrl
			if (url) {
				window.open(url)
			}
		})
	}

	// 预览单个文件
	const previewFile = (file) => {
		const url = file.response || file.fileUrl
		if (url) {
			previewFormRef.value.onOpen(file)
		} else {
			message.warning('文件URL不存在')
		}
	}

	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)

			if (formDataParam.ifCommon && formDataParam.sopUrls) {
				formDataParam.sopUrls = formDataParam.sopUrls.map((file) => ({
					fileTitle: file.name,
					fileUrl: file.response || file.fileUrl,
					fileSuffix: '.pdf'
				}))
			}

			bizMesProcessApi
				.bizMesProcessSubmitForm(formDataParam, formDataParam.id)
				.then(() => {
					onClose()
					emit('successful')
				})
				.finally(() => {
					submitLoading.value = false
				})
		})
	}

	// 抛出函数
	defineExpose({
		onOpen
	})
</script>

<style scoped>
	.file-actions {
		margin: 10px 0;
	}

	.file-list {
		margin-top: 10px;
	}

	.file-item {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 8px;
		border: 1px solid #d9d9d9;
		border-radius: 4px;
		margin-bottom: 8px;
	}

	.file-item span {
		flex: 1;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		margin-right: 10px;
	}
</style>
