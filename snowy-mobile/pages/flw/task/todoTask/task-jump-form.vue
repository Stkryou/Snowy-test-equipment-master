<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
			</view>
			<uni-forms ref="formRef" :model="formData" label-position="top" labelWidth="auto">
				<uni-forms-item label="节点" name="targetActivityId" :required="true" :rules="[{ required: true, errorMessage: '请选择要跳转的节点' }]">
					<snowy-sel-picker v-model="formData.targetActivityId" @getOptData="getBackNodeInfoList" placeholder="请选择要跳转的节点" />
				</uni-forms-item>
				<uni-forms-item label="意见" name="comment" :required="commentRequired" :rules="[{ required: commentRequired, errorMessage: '请输入跳转意见' }]">
					<uni-easyinput type="textarea" v-model="formData.comment" placeholder="请输入跳转意见"></uni-easyinput>
				</uni-forms-item>
				<uni-forms-item label="附件" name="attachmentList">
					<snowy-file-picker-api idDataType="objArr" v-model="formData.attachmentList" :limit="5"></snowy-file-picker-api>
				</uni-forms-item>
			</uni-forms>
			<tui-button height="90rpx" type="primary" @click="submit">确认</tui-button>
		</view>
	</uni-popup>
</template>
<script setup>
	import { ref, reactive, } from "vue"
	import taskApi from '@/api/flw/task-api'
	import CallbackState from "@/enum/callback-state"
	const emit = defineEmits({ handleOk: null })
	const popRef = ref()
	const formRef = ref()
	const formData = ref({})
	const recordRef = ref({})
	const commentRequired = ref(false)
	const onOpen = (record, dataJson, processEnableCommentRequired) => {
		popRef.value.open()
		formData.value = {
			id: record.taskId,
			dataJson: dataJson
		}
		recordRef.value = record
		if (processEnableCommentRequired) {
			commentRequired.value = true
		}
	}
	const getBackNodeInfoList = async (param, callback) => {
		const params = {
			processInstanceId: recordRef.value.processInstanceId,
			currentActivityId: recordRef.value.taskDefinitionKey
		}
		const data = await taskApi.taskGetCanJumpNodeInfoList(params)
		callback({state: CallbackState.SUCCESS, data: data?.map((m) => {
			return {
				label: m.name,
				key: m.id
			}
		})})
	}
	const submit = () => {
		formRef.value.validate().then(data => {
			const formResultData = uni.$xeu.clone(formData.value, true)
			if (!uni.$xeu.isEmpty(formData.value.attachmentList)) {
				formResultData.attachmentList = []
				formData.value.attachmentList.forEach((item) => {
					formResultData.attachmentList.push({
						attachmentName: item.name,
						attachmentUrl: item.url
					})
				})
			}
			taskApi.taskJump(formResultData).then(() => {
				popRef.value.close()
				emit('handleOk')
			})
		})
	}
	const close = () => {
		popRef.value.close()
	}
	defineExpose({
		onOpen
	})
</script>
<style lang="scss" scoped>
</style>
