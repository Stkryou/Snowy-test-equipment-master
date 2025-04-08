<template>
	<xn-form-container
		:title="formData.id ? '审核' : '批量审核'"
		:width="600"
		:visible="visible"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="layout" label-width="120px">
			<a-form-item label="是否通过：" name="auditStatus">
				<a-radio-group v-model:value="formData.auditStatus">
					<a-radio :value="2">是</a-radio>
					<a-radio :value="3">否</a-radio>
				</a-radio-group>
			</a-form-item>

			<a-form-item label="审核意见：" name="auditOpinion" v-if="formData.auditStatus == 3">
				<a-textarea
					v-model:value="formData.auditOpinion"
					placeholder="请输入不同意的原因"
					:maxlength="60"
					:auto-size="{ minRows: 2, maxRows: 5 }"
				/>
			</a-form-item>
		</a-form>

		<template #footer>
			<a-space>
				<a-button type="primary" @click="onSubmit(type)" :loading="submitLoading">保存</a-button>
				<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			</a-space>
		</template>
	</xn-form-container>
</template>

<script setup name="pchPlanForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizProjectOrderApi from '@/api/wms/bizProjectOrderApi'
	// 抽屉状态
	const visible = ref(false)
	const formRef = ref()
	const emit = defineEmits({ successful: null })
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	// 校验规则
	const formRules = {}
	const type = ref(0)

	// 打开抽屉
	const onOpen = (record, data) => {
		visible.value = true

		if (record) {
			if (typeof record == 'object' && record.id) {
				let recordData = cloneDeep(record)
				formData.value = Object.assign({}, recordData)
				formData.value.bizProjectOrderIdList = []
				formData.value.bizProjectOrderIdList.push(record.id)
			} else {
				formData.value.bizProjectOrderIdList = record
			}
			type.value = data
			formData.value.status = 2
			formData.value.purchaseType = 0
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		visible.value = false
	}

	// 验证并提交数据
	const onSubmit = (val) => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			let obj = {}
			if (formDataParam.status == 2) {
				obj = {
					bizProjectOrderIdList: formDataParam.bizProjectOrderIdList,
					auditStatus: formDataParam.auditStatus,
					auditOpinion: formDataParam.auditOpinion
				}
			} else {
				obj = {
					bizProjectOrderIdList: formDataParam.bizProjectOrderIdList,
					auditStatus: formDataParam.auditStatus,
					auditOpinion: formDataParam.auditOpinion
				}
			}

			bizProjectOrderApi
				.bizProjectOrderAudit(obj)
				.then((res) => {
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
