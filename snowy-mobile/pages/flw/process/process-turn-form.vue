<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
			</view>
			<uni-forms ref="formRef" :model="formData" label-position="top" labelWidth="auto">
				<uni-forms-item label="用户" name="userId" required :rules="[{ required: true, errorMessage: '请选择人员' }]">
					<snowy-user-picker v-model="formData.userId" placeholder="请选择人员" :map="{key: 'id', label: 'name'}" @getOptData="selectorFunction.user.getOptData" :isPage="true" @getSelData="selectorFunction.user.getSelData">
					</snowy-user-picker>
				</uni-forms-item>
			</uni-forms>
			<tui-button height="90rpx" type="primary" @click="submit">确认</tui-button>
		</view>
	</uni-popup>
</template>
<script setup>
	import { ref } from "vue"
	import processApi from '@/api/flw/process-api'
	import userCenterApi from '@/api/sys/user-center-api'
	import CallbackState from "@/enum/callback-state"
	const popRef = ref()
	const formRef = ref()
	// 传递用户选择器需要的API
	const selectorFunction = {
		// 用户
		user: {
			getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
				const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
				const data = await processApi.processUserSelector(parameter)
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
		}
	}
	// 定义emit事件
	const emit = defineEmits({
		successful: null
	})
	// 表单数据
	const formData = ref({})
	const onOpen = (record) => {
		formData.value.id = record.id
		popRef.value.open()
	}
	const submit = () => {
		formRef.value.validate().then(res => {
			processApi.processTurn(formData.value).then(() => {
				popRef.value.close()
				emit('successful')
			}).finally(() => {})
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