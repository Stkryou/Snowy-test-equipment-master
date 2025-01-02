<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close" />
			</view>
			<uni-forms ref="formRef" :model="formData" label-position="top" labelWidth="auto">
				<uni-forms-item label="用户" name="assigneeList" required :rules="[{ required: true, errorMessage: '请选择人员' }]">
					<snowy-user-picker v-model="formData.assigneeList" placeholder="请选择人员" :isMultiple="true" :map="{key: 'id', label: 'name'}" @getOptData="selectorFunction.user.getOptData" :isPage="true" @getSelData="selectorFunction.user.getSelData">
					</snowy-user-picker>
				</uni-forms-item>
				<uni-forms-item label="意见" name="comment" :required="commentRequired" :rules="[{ required: commentRequired, errorMessage: '请输入加签意见' }]">
					<uni-easyinput type="textarea" v-model="formData.comment" placeholder="请输入加签意见"/>
				</uni-forms-item>
				<uni-forms-item label="附件" name="attachmentList">
					<snowy-file-picker-api idDataType="objArr" v-model="formData.attachmentList" :limit="5" />
				</uni-forms-item>
			</uni-forms>
			<tui-button height="90rpx" type="primary" @click="submit">确认</tui-button>
		</view>
	</uni-popup>
</template>
<script setup>
	import { ref, reactive, } from "vue"
	import taskApi from '@/api/flw/task-api'
	import userCenterApi from '@/api/sys/user-center-api'

	const emit = defineEmits({ handleOk: null })
	const popRef = ref()
	const formRef = ref()
	const formData = ref({})
	const commentRequired = ref(false)

	// 传递用户选择器需要的API
	const selectorFunction = {
		// 用户
		user: {
			getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
				const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
				const data = await taskApi.taskUserSelector(parameter)
				callback({ state: CallbackState.SUCCESS, data: data?.records })
			},
			getSelData: async (curSelDataKey, callback) => {
				if (uni.$snowy.tool.isNotEmpty(curSelDataKey)) {
					const data = await userCenterApi.userCenterGetUserListByIdList({
						idList: [curSelDataKey]
					})
					callback({ state: CallbackState.SUCCESS, data: data[0] })
				}
			}
		},
	}
	const onOpen = (record, processEnableCommentRequired) => {
		popRef.value.open()
		formData.value.id = record.taskId
		formData.value.currentActivityId = record.taskDefinitionKey
		if (processEnableCommentRequired) {
			commentRequired.value = true
		}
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
			// 提交
			taskApi.taskAddSign(formResultData).then(() => {
				popRef.value.close()
				emit('handleOk')
			})
		})
	}
	const close = () => {
		popRef.value.close()
		enableCommentRequired.value = false
	}
	defineExpose({
		onOpen
	})
</script>
