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
						<!-- <a-radio-group v-model:value="formData.enabled" name="enabled">
							<a-radio :value="true">是</a-radio>
							<a-radio :value="false">否</a-radio>
						</a-radio-group> -->
						<a-switch v-model:checked="formData.enabled" />
					</a-form-item>
					<!-- <a-form-item label="1：启用   0：停用：" name="enabled">
                        <a-input v-model:value="formData.enabled" placeholder="请输入1：启用   0：停用" allow-clear />
                    </a-form-item> -->
				</a-col>
				<a-col :span="24">
					<a-form-item label="工序描述" name="processDesc">
						<a-textarea v-model:value="formData.processDesc" placeholder="请输入作工序描述" allow-clear />
					</a-form-item>
				</a-col>

				<!-- <a-col :span="12">
					<a-form-item label="是否工序检：" name="processCheck">
						<a-radio-group v-model:value="formData.processCheck" name="enabled">
							<a-radio :value="true">是</a-radio>
							<a-radio :value="false">否</a-radio>
						</a-radio-group>
					</a-form-item>

				</a-col> -->
				<a-col :span="24">
					<a-form-item label="通用工序：" name="ifCommon">
						<a-switch v-model:checked="formData.ifCommon" />
					</a-form-item>
				</a-col>
				<a-col :span="24" v-if="formData.ifCommon">
					<a-form-item label="上传esop" name="sopUrl">
						<a-upload-dragger
							v-model:file-list="formData.sopUrl"
							:show-upload-list="true"
							:multiple="false"
							:custom-request="customRequestLocal"
							accept=".pdf"
						>
							<p class="ant-upload-drag-icon">
								<inbox-outlined></inbox-outlined>
							</p>
							<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
							<p class="ant-upload-hint">仅支持单个.pdf文件上传</p>
						</a-upload-dragger>
						<a-space>
							<a-button @click="download" v-if="formData.sopUrl && formData.sopUrl.length">下载</a-button>
							<a-button
								@click="previewFormRef.onOpen(formData.sopUrl[0])"
								v-if="formData.sopUrl && formData.sopUrl.length"
								>预览</a-button
							>
						</a-space>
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
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const previewFormRef = ref()
	// 表单数据
	const formData = ref({ ifCommon: false })
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		formData.value.enabled = true
		formData.value.processCheck = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
			console.log(record, 'record')
			if (record.sopUrl && record.sopUrl.length) {
				record.sopUrl.forEach((item) => {
					item.name = item.fileTitle
				})
				formData.value.sopUrl = record.sopUrl
			}
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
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
	const customRequestLocal = (data) => {
		uploadLoading.value = true
		const fileData = new FormData()
		fileData.append('file', data.file)
		fileApi
			.fileUploadLocalReturnUrl(fileData)
			.then((res) => {
				formData.value.sopUrl = res
				data.onSuccess(res, data.file)
				// onClose()
			})
			.finally(() => {
				uploadLoading.value = false
			})
	}

	const download = () => {
		try {
			if (formData.value.sopUrl && formData.value.sopUrl.length > 0) {
				window.open(formData.value.sopUrl[0].fileUrl)
				// downloadUtil.resultDownload(formData.value.fileUrl[0].fileUrl)
			}
			// console.log(formData.value.fileUrl)
		} catch (e) {
			message.error('下载失败')
		}
	}

	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			if (formDataParam.ifCommon == true) {
				formDataParam.sopUrl = [
					{
						fileTitle: formDataParam.sopUrl[0]?.name,
						fileUrl: formDataParam.sopUrl[0]?.response,
						fileSuffix: '.pdf'
					}
				]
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
