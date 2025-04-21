<template>
	<a-spin :spinning="loadSpinning">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical" :label-col="labelCol">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="左上角LOGO：" name="SNOWY_SCREENLEFT_LOGO">
						<a-upload
							v-model:file-list="formData.SNOWY_SCREENLEFT_LOGO"
							class="avatar-uploader"
							list-type="picture-card"
							:show-upload-list="false"
							:custom-request="handleLeftLogoUpload"
							accept="image/png, image/jpeg, image/jpg"
						>
							<img v-if="leftLogoUrl" :src="leftLogoUrl" alt="左上角LOGO" class="uploaded-image" />
							<div v-else class="upload-placeholder">
								<plus-outlined />
								<div class="ant-upload-text">上传</div>
							</div>
						</a-upload>
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="右上角LOGO：" name="SNOWY_SCREENRIGHT_LOGO">
						<a-upload
							v-model:file-list="formData.SNOWY_SCREENRIGHT_LOGO"
							class="avatar-uploader"
							list-type="picture-card"
							:show-upload-list="false"
							:custom-request="handleRightLogoUpload"
							accept="image/png, image/jpeg, image/jpg"
						>
							<img v-if="rightLogoUrl" :src="rightLogoUrl" alt="右上角LOGO" class="uploaded-image" />
							<div v-else class="upload-placeholder">
								<plus-outlined />
								<div class="ant-upload-text">上传</div>
							</div>
						</a-upload>
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="24">
				<a-col :span="12">
					<a-form-item label="大屏名称：" name="SNOWY_SCREEN_NAME">
						<a-input v-model:value="formData.SNOWY_SCREEN_NAME" placeholder="请输入大屏名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="企业文化：" name="SNOWY_SCREEN_CULTURE">
						<a-input v-model:value="formData.SNOWY_SCREEN_CULTURE" placeholder="请输入企业文化" allow-clear />
					</a-form-item>
				</a-col>
			</a-row>

			<a-row>
				<a-col :span="24" class="form-actions">
					<a-space>
						<a-button type="primary" :loading="submitLoading" @click="onSubmit">保存</a-button>
						<a-button @click="resetForm">重置</a-button>
					</a-space>
				</a-col>
			</a-row>
		</a-form>
	</a-spin>
</template>

<script setup name="sysConfig">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import { message } from 'ant-design-vue'
	import { globalStore } from '@/store'
	import configApi from '@/api/dev/configApi'
	import tool from '@/utils/tool'
	import MenuTreeSelect from '@/components/TreeSelect/menuTreeSelect.vue'

	// 定义emit事件
	const emit = defineEmits({ successful: null })

	// 响应式状态
	const formRef = ref(null)
	const formData = ref({
		SNOWY_SCREEN_NAME: '数字化平台',
		SNOWY_SCREEN_CULTURE: '[共赢]、[创新]、[高效]、[诚信]'
	})
	const submitLoading = ref(false)
	const leftLogoUrl = ref('')
	const rightLogoUrl = ref('')
	const menuTreeSelectRef = ref()
	const loadSpinning = ref(true)
	const store = globalStore()

	// 表单验证规则
	const formRules = {
		SNOWY_SCREEN_NAME: [required('请输入大屏名称')],
		SNOWY_SCREEN_CULTURE: [required('请输入企业文化')],
		SNOWY_SCREENLEFT_LOGO: [required('请上传左上角LOGO')],
		SNOWY_SCREENRIGHT_LOGO: [required('请上传右上角LOGO')]
	}

	// 表单标签样式
	const labelCol = ref({
		style: {
			width: '120px'
		}
	})

	// 初始化数据
	const initData = async () => {
		try {
			const data = await configApi.configList({ category: 'SYS_SCREEN' })
			if (data) {
				data.forEach((item) => {
					if (item.configKey === 'SNOWY_SCREENLEFT_LOGO') {
						formData.value[item.configKey] = [item.configValue]
						leftLogoUrl.value = item.configValue
					} else if (item.configKey === 'SNOWY_SCREENRIGHT_LOGO') {
						formData.value[item.configKey] = [item.configValue]
						rightLogoUrl.value = item.configValue
					} else {
						formData.value[item.configKey] = item.configValue
					}
				})
			} else {
				message.warning('表单项不存在，请初始化数据库')
			}
		} catch (error) {
			message.error('获取配置信息失败')
		} finally {
			loadSpinning.value = false
		}
	}

	// 处理图片上传
	const handleLeftLogoUpload = async (data) => {
		try {
			const base64 = await getBase64(data.file)
			leftLogoUrl.value = base64
			formData.value.SNOWY_SCREENLEFT_LOGO = [base64]
		} catch (error) {
			message.error('图片上传失败')
		}
	}

	const handleRightLogoUpload = async (data) => {
		try {
			const base64 = await getBase64(data.file)
			rightLogoUrl.value = base64
			formData.value.SNOWY_SCREENRIGHT_LOGO = [base64]
		} catch (error) {
			message.error('图片上传失败')
		}
	}

	// 文件转base64
	const getBase64 = (file) => {
		return new Promise((resolve, reject) => {
			const reader = new FileReader()
			reader.readAsDataURL(file)
			reader.onload = () => resolve(reader.result)
			reader.onerror = (error) => reject(error)
		})
	}

	// 提交表单
	const onSubmit = async () => {
		try {
			await formRef.value.validate()
			submitLoading.value = true

			const submitParam = cloneDeep(formData.value)
			const param = Object.entries(submitParam).map(([configKey, configValue]) => ({
				configKey,
				configValue: Array.isArray(configValue) ? configValue[0] : configValue
			}))

			await configApi.configEditForm(param)
			tool.data.set('SNOWY_SYS_SCREEN_CONFIG', submitParam)
			// store.setSysScreenConfig(submitParam)
		} catch (error) {
			message.error('保存失败')
		} finally {
			submitLoading.value = false
		}
	}

	// 重置表单
	const resetForm = () => {
		formRef.value?.resetFields()
		leftLogoUrl.value = ''
		rightLogoUrl.value = ''
		formData.value = {
			SNOWY_SCREEN_NAME: '数字化平台',
			SNOWY_SCREEN_CULTURE: '[共赢]、[创新]、[高效]、[诚信]'
		}
	}

	// 初始化
	initData()
</script>

<style lang="less" scoped>
	.avatar-uploader {
		:deep(.ant-upload) {
			width: 128px;
			height: 128px;
		}
	}

	.uploaded-image {
		max-width: 100%;
		max-height: 100%;
		object-fit: contain;
	}

	.upload-placeholder {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		height: 100%;
	}

	.form-actions {
		margin-top: 24px;
		text-align: center;
	}
</style>
