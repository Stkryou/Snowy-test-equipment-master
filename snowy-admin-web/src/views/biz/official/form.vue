<template>
	<xn-form-container
		:title="formData.id ? '编辑公文' : '增加公文'"
		:width="1000"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-row :gutter="16">
				<a-col :span="19">
					<a-form-item label="标题：" name="title">
						<a-input v-model:value="formData.title" placeholder="请输入标题" allow-clear  />
					</a-form-item>
				</a-col>
				<a-col :span="5">
					<a-form-item label="封面图：" name="image">
						<xn-upload v-model:value="formData.image" uploadMode="image" />
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="内容：" name="content">
						<xn-editor v-model:value="formData.content" placeholder="请输入内容" />
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="备注：" name="remark">
						<a-textarea
							v-model:value="formData.remark"
							placeholder="请输入备注"
							:auto-size="{ minRows: 3, maxRows: 5 }"
						/>
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">{{formData.additionOrReview == '新增' ? '保存' : '审核'}}</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizNoticeForm">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	 import bizOfficialApi from '@/api/biz/bizOfficialApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const typeOptions = ref([])
	const placeOptions = ref([])
	const statusOptions = ref([])
	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			formData.value = cloneDeep(record)
		} else {
            formData.value = {
                additionOrReview:'新增'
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
		title: [required('请输入标题')],
		content: [required('请输入内容')]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
			bizOfficialApi
				.bizOfficialSubmitForm(formDataParam, formDataParam.id)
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
