<template>
	<xn-form-container :title="formData.id ? '编辑质检IPQC模版表' : '增加质检IPQC模版表'" :width="900" v-model:open="open"
		:destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="模版名称：" name="name">
						<a-input v-model:value="formData.name" placeholder="请输入模版名称" allow-clear />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row >
				<a-col :span="24">
					<a-form-item label="模版内容：" name="content">
						<a-textarea v-model:value="formData.content" placeholder="请输入模版内容" allow-clear :rows="10"
                  style="font-family: monospace; font-size: 14px; width: 100%;" />
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="qualityIpqcModelForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import qualityIpqcModelApi from '@/api/qms/qualityIpqcModelApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

// 打开抽屉
const onOpen = (record) => {
	open.value = true
	if (record) {
		let recordData = cloneDeep(record)
		formData.value = Object.assign({}, recordData)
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
}
// 验证并提交数据
const onSubmit = () => {
	formRef.value.validate().then(() => {
		submitLoading.value = true
		const formDataParam = cloneDeep(formData.value)
		qualityIpqcModelApi
			.qualityIpqcModelSubmitForm(formDataParam, formDataParam.id)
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
