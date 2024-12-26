<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
			</view>
			<uni-forms ref="formRef" :model="formData" label-position="top" labelWidth="auto">
				<uni-forms-item label="意见" name="comment" :required="commentRequired" :rules="[{ required: commentRequired, errorMessage: '请输入意见' }]">
					<uni-easyinput type="textarea" v-model="formData.comment" :placeholder="buttonType === 'PASS' ? '填写意见' : '驳回意见'"></uni-easyinput>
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
	import { ref } from "vue"
	const popRef = ref()
	const buttonType = ref()
	const formRef = ref()
	const formData = ref({})
	const commentRequired = ref(false)
	const emit = defineEmits({ handleOk: null })
	const onOpen = (type, processEnableCommentRequired) => {
		buttonType.value = type
		popRef.value.open()
		commentRequired.value = processEnableCommentRequired
	}
	const submit = () => {
		formRef.value.validate().then(data => {
			const formResultData = uni.$xeu.clone(formData.value, true)
			formResultData.attachmentList = []
			if (!uni.$xeu.isEmpty(formData.value.attachmentList)) {
				formData.value.attachmentList.forEach((item) => {
					formResultData.attachmentList.push({
						attachmentName: item.name,
						attachmentUrl: item.url
					})
				})
			}
			emit('handleOk', formResultData)
			popRef.value.close()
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