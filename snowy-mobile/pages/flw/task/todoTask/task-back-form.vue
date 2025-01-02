<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
			</view>
			<uni-notice-bar v-if="userTaskRejectTypeLabel !== '自选节点'" single :text="'本次将退回至：' + userTaskRejectTypeLabel"></uni-notice-bar>
			<uni-forms ref="formRef" :model="formData" label-position="top" labelWidth="auto">
				<uni-forms-item v-if="userTaskReject" label="节点" name="targetActivityId" :required="targetActivityIdRequired" :rules="[{ required: targetActivityIdRequired, errorMessage: '请选择要退回的节点' }]">
					<snowy-sel-picker v-model="formData.targetActivityId" @getOptData="getBackNodeInfoList" placeholder="请选择要退回的节点" />
				</uni-forms-item>
				<uni-forms-item label="意见" name="comment" :required="commentRequired" :rules="[{ required: commentRequired, errorMessage: '请输入退回意见' }]">
					<uni-easyinput type="textarea" v-model="formData.comment" placeholder="请输入退回意见"></uni-easyinput>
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
	const popRef = ref()
	const formRef = ref()
	const formData = ref({})
	const recordRef = ref({})
	// 节点必填
	const targetActivityIdRequired = ref(false)
	const commentRequired = ref(false)
	const userTaskRejectTypeList = [{
		label: '开始节点',
		key: 'TO_START'
	}, {
		label: '自选节点',
		key: 'USER_SELECT'
	}, {
		label: '自动结束',
		key: 'AUTO_END'
	}]
	const userTaskReject = ref(false)
	const userTaskRejectTypeLabel = ref('')
	const emit = defineEmits({ handleOk: null })
	const onOpen = (record, dataJson, processEnableCommentRequired, childNode) => {
		popRef.value.open()
		formData.value = {
			id: record.taskId,
			dataJson: dataJson
		}
		recordRef.value = record
		const userTaskRejectType = childNode.properties.configInfo.userTaskRejectType
		if (!userTaskRejectType) {
			return uni.$snowy.modal.alert('当前节点未正确配置退回类型')
		}
		userTaskRejectTypeLabel.value = userTaskRejectTypeList.find((f) => f.key === userTaskRejectType).label
		if (userTaskRejectType === 'USER_SELECT') {
			userTaskReject.value = true
			targetActivityIdRequired.value = true
		} else {
			userTaskReject.value = false
		}
		if (processEnableCommentRequired) {
			commentRequired.value = true
		}
	}
	const getBackNodeInfoList = async (param, callback) => {
		const params = {
			processInstanceId: recordRef.value.processInstanceId,
			currentActivityId: recordRef.value.taskDefinitionKey
		}
		const data = await taskApi.taskGetCanBackNodeInfoList(params)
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
			formResultData.attachmentList = []
			if (uni.$snowy.tool.isNotEmpty(formData.value.attachmentList)) {
				formData.value.attachmentList.forEach((item) => {
					formResultData.attachmentList.push({
						attachmentName: item.name,
						attachmentUrl: item.url
					})
				})
			}
			taskApi.taskBack(formResultData).then(() => {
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
