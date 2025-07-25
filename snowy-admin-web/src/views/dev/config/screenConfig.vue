<template>
	<a-spin :spinning="loadSpinning">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical" :label-col="labelCol">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="左上角LOGO（建议尺寸：180x50）：" name="SNOWY_SCREENLEFT_LOGO">
						<a-upload
							v-model:file-list="formData.SNOWY_SCREENLEFT_LOGO"
							list-type="picture-card"
							:show-upload-list="true"
							:custom-request="handleLeftLogoUpload"
							accept="image/png, image/jpeg, image/jpg"
							@remove="handleLeftLogoRemove"
							:max-count="1"
						>
							<div class="upload-placeholder">
								<plus-outlined />
								<div class="ant-upload-text">上传</div>
							</div>
						</a-upload>
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="右上角LOGO（建议尺寸：180x50）：" name="SNOWY_SCREENRIGHT_LOGO">
						<a-upload
							v-model:file-list="formData.SNOWY_SCREENRIGHT_LOGO"
							class="avatar-uploader"
							list-type="picture-card"
							:show-upload-list="true"
							:custom-request="handleRightLogoUpload"
							accept="image/png, image/jpeg, image/jpg"
							@remove="handleRightLogoRemove"
							:max-count="1"
						>
							<div class="upload-placeholder">
								<plus-outlined />
								<div class="ant-upload-text">上传</div>
							</div>
						</a-upload>
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="图片简介（建议尺寸：400x300）：" name="SNOWY_SCREEN_IMAGE">
						<a-upload
							v-model:file-list="formData.SNOWY_SCREEN_IMAGE"
							list-type="picture-card"
							:show-upload-list="true"
							:custom-request="handleImageUpload"
							accept="image/png, image/jpeg, image/jpg"
							multiple
							@remove="handleImageRemove"
						>
							<div class="upload-placeholder">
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
		SNOWY_SCREEN_IMAGE: [],
		SNOWY_SCREEN_NAME: '数字化平台',
		SNOWY_SCREEN_CULTURE: '[共赢]、[创新]、[高效]、[诚信]'
	})
	const submitLoading = ref(false)
	const imageUrl = ref([])
	const menuTreeSelectRef = ref()
	const loadSpinning = ref(true)
	const store = globalStore()

	// 配置分类常量
	const category = 'SYS_SCREEN'

	// 配置键常量
	const CONFIG_KEYS = {
		LEFT_LOGO: 'SNOWY_SCREENLEFT_LOGO',
		RIGHT_LOGO: 'SNOWY_SCREENRIGHT_LOGO',
		SCREEN_IMAGE: 'SNOWY_SCREEN_IMAGE',
		SCREEN_NAME: 'SNOWY_SCREEN_NAME',
		SCREEN_CULTURE: 'SNOWY_SCREEN_CULTURE'
	}

	// 表单验证规则
	const formRules = {
		[CONFIG_KEYS.SCREEN_NAME]: [required('请输入大屏名称')],
		[CONFIG_KEYS.SCREEN_CULTURE]: [required('请输入企业文化')]
	}

	// 表单标签样式
	const labelCol = ref({
		style: {
			width: '280px'
		}
	})

	// 初始化数据
	const initData = async () => {
		try {
			const data = await configApi.configList({ category })
			if (!data?.length) {
				message.warning('表单项不存在，请初始化数据库')
				return
			}

			const configMap = new Map(data.map((item) => [item.configKey, item.configValue]))

			// 处理LOGO配置
			;[CONFIG_KEYS.LEFT_LOGO, CONFIG_KEYS.RIGHT_LOGO].forEach((key) => {
				const value = configMap.get(key)
				if (value) {
					formData.value[key] = [{ uid: tool.snowyUuid(), name: 'logo.png', status: 'done', url: value }]
				}
			})

			// 处理图片简介
			const imageConfigValue = configMap.get(CONFIG_KEYS.SCREEN_IMAGE)
			if (imageConfigValue) {
				try {
					const imageUrls = JSON.parse(imageConfigValue)
					if (Array.isArray(imageUrls)) {
						formData.value.SNOWY_SCREEN_IMAGE = imageUrls.map((url) => ({
							uid: tool.snowyUuid(),
							name: 'image.png',
							status: 'done',
							url: url
						}))
						imageUrl.value = imageUrls
					}
				} catch (e) {
					// 兼容旧的单图数据
					formData.value.SNOWY_SCREEN_IMAGE = [
						{ uid: tool.snowyUuid(), name: 'image.png', status: 'done', url: imageConfigValue }
					]
					imageUrl.value = [imageConfigValue]
				}
			}

			// 处理其他配置
			;[CONFIG_KEYS.SCREEN_NAME, CONFIG_KEYS.SCREEN_CULTURE].forEach((key) => {
				const value = configMap.get(key)
				if (value) {
					formData.value[key] = value
				}
			})
		} catch (error) {
			message.error('获取配置信息失败')
		} finally {
			loadSpinning.value = false
		}
	}

	// 处理图片上传
	const handleLogoUpload = async (data, isLeft = true) => {
		try {
			const base64 = await getBase64(data.file)
			const key = isLeft ? CONFIG_KEYS.LEFT_LOGO : CONFIG_KEYS.RIGHT_LOGO

			// 确保base64是一个有效的字符串
			if (typeof base64 === 'string' && base64.startsWith('data:image')) {
				const newFile = { uid: data.file.uid, name: data.file.name, status: 'done', url: base64 }
				formData.value[key] = [newFile]
				data.onSuccess(newFile)
			} else {
				throw new Error('无效的图片格式')
			}
		} catch (error) {
			message.error('图片上传失败：' + error.message)
			data.onError(error)
		}
	}

	const handleLeftLogoUpload = (data) => handleLogoUpload(data, true)
	const handleRightLogoUpload = (data) => handleLogoUpload(data, false)

	const handleImageUpload = async ({ file, onSuccess, onError }) => {
		try {
			const base64 = await getBase64(file)
			if (typeof base64 === 'string' && base64.startsWith('data:image')) {
				file.url = base64 // 只赋值，不push
				onSuccess()
			} else {
				throw new Error('无效的图片格式')
			}
		} catch (error) {
			message.error('图片上传失败：' + error.message)
			onError(error)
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
				configValue: (() => {
					if (!Array.isArray(configValue)) {
						return configValue
					}
					if (configKey === CONFIG_KEYS.SCREEN_IMAGE) {
						// 只取有url的
						return JSON.stringify(configValue.filter((f) => f.url).map((file) => file.url))
					}
					return configValue.length > 0 ? configValue[0].url : ''
				})(),
				category: category
			}))

			await configApi.configEditForm(param)
			message.success('保存成功')
		} catch (error) {
			message.error('保存失败')
		} finally {
			submitLoading.value = false
		}
	}

	// 重置表单
	const resetForm = () => {
		formRef.value?.resetFields()
		imageUrl.value = []
		formData.value = {
			SNOWY_SCREEN_IMAGE: [],
			SNOWY_SCREEN_NAME: '数字化平台',
			SNOWY_SCREEN_CULTURE: '[共赢]、[创新]、[高效]、[诚信]'
		}
	}

	// 处理LOGO删除
	const handleLogoRemove = (isLeft = true) => {
		const key = isLeft ? CONFIG_KEYS.LEFT_LOGO : CONFIG_KEYS.RIGHT_LOGO

		formData.value[key] = []
	}

	const handleLeftLogoRemove = () => handleLogoRemove(true)
	const handleRightLogoRemove = () => handleLogoRemove(false)

	const handleImageRemove = (file) => {
		const index = formData.value.SNOWY_SCREEN_IMAGE.findIndex((item) => item.uid === file.uid)
		if (index !== -1) {
			formData.value.SNOWY_SCREEN_IMAGE.splice(index, 1)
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
