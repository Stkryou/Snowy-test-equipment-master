<template>
	<a-modal
		:title="buttonType === 'PASS' ? '同意意见' : '拒绝意见'"
		v-model:open="visible"
		:destroy-on-close="true"
		:width="800"
		@ok="onOk"
		@cancel="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<div v-if="passSelectNodeUserFormDataSource.length">
				<pass-select-node-user-form ref="passSelectNodeUserFormRef" :data-source="passSelectNodeUserFormDataSource" />
			</div>
			<a-form-item label="意见：" name="comment">
				<a-textarea
					v-model:value="formData.comment"
					:placeholder="buttonType === 'PASS' ? '请输入同意意见' : '请输入拒绝意见'"
					:auto-size="{ minRows: 3, maxRows: 6 }"
				/>
			</a-form-item>
			<a-form-item label="附件：" name="attachment">
				<XnUpload ref="uploadRef" :uploadNumber="5" />
			</a-form-item>
		</a-form>
	</a-modal>
</template>

<script setup name="passRejectForm">
	import { required } from '@/utils/formRules'
	import taskApi from '@/api/flw/taskApi'
	import { isEmpty } from 'lodash-es'
	import PassSelectNodeUserForm from '@/views/flw/task/todoTask/passSelectNodeUserForm.vue'
	const emit = defineEmits({ ok: null })
	// 填写意见
	const visible = ref(false)
	const formRef = ref({})
	const formData = ref({})
	const buttonType = ref()
	const formRules = {}
	const uploadRef = ref()
	const userTaskPassAppointApprove = ref(false)
	const passSelectNodeUserFormRef = ref()
	const passSelectNodeUserFormDataSource = ref([])
	const onOpen = (type, processEnableCommentRequired, childNode, currentActivityId, formData) => {
		buttonType.value = type
		visible.value = true
		if (processEnableCommentRequired) {
			formRules.comment = [required(buttonType.value === 'PASS' ? '请输入同意意见' : '请输入拒绝意见')]
		}
		// 如果是同意框，且在全局开启了同意指定审批人
		userTaskPassAppointApprove.value =
			buttonType.value === 'PASS' &&
			childNode &&
			childNode.properties.configInfo.userTaskPassAppointApprove &&
			childNode.properties.configInfo.userTaskPassAppointApprove === 'APPOINT'
		// 判断是否开启了允许指定下一节点审批人
		if (userTaskPassAppointApprove.value) {
			const param = {
				id: currentActivityId,
				dataJson: JSON.stringify(formData)
			}
			taskApi.taskGetNextNodeInfo(param).then((data) => {
				passSelectNodeUserFormDataSource.value = data
			})
		}
	}
	const onOk = () => {
		formRef.value.validate().then(() => {
			// 验证完主表单，此时获得上传的文件
			const fileList = uploadRef.value.uploadFileList()
			if (fileList) {
				const attachmentList = []
				fileList.forEach((item) => {
					const fileObj = {
						attachmentName: item.name,
						attachmentUrl: item.url
					}
					attachmentList.push(fileObj)
				})
				formData.value.attachmentList = attachmentList
			}
			// 判断是否开启了允许指定下一节点审批人，并且有下一个节点，才走里面逻辑
			if (userTaskPassAppointApprove.value && !isEmpty(passSelectNodeUserFormDataSource.value)) {
				passSelectNodeUserFormRef.value.validate().then(() => {
					const nodeUserData = passSelectNodeUserFormRef.value.getData()
					if (!isEmpty(nodeUserData)) {
						let nodeUserIdArray = []
						nodeUserData.forEach((item) => {
							if (!isEmpty(item.nodeUserIdList)) {
								delete item.nodeName
								nodeUserIdArray.push(item)
							}
						})
						if (!isEmpty(nodeUserIdArray)) {
							formData.value.nextNodeUserInfoList = nodeUserIdArray
						}
					}
					emit('ok', formData.value)
					onClose()
				})
			} else {
				emit('ok', formData.value)
				onClose()
			}
		})
	}
	// 关闭小抽屉
	const onClose = () => {
		formData.value = {}
		visible.value = false
		passSelectNodeUserFormDataSource.value = []
	}
	// 调用这个函数将子组件的一些数据和方法暴露出去
	defineExpose({
		onOpen
	})
</script>
