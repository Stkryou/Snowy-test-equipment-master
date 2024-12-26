<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
			</view>
			<uni-notice-bar show-icon text="迁移到节点后，将自动迁移到本模型最新版本" />
			<uni-forms ref="formRef" :model="formData" label-position="top" labelWidth="auto">
				<uni-forms-item label="迁移到节点后" name="targetActivityId" :required="true" :rules="[{ required: true, errorMessage: '请选择要迁移的节点后' }]">
					<snowy-sel-picker v-model="formData.targetActivityId" @getOptData="getTargetActivityIdList" placeholder="请选择要迁移的节点后" />
				</uni-forms-item>
			</uni-forms>
			<tui-button height="90rpx" type="primary" @click="submit">确认</tui-button>
		</view>
	</uni-popup>
</template>
<script setup>
	import { ref } from "vue"
	import processApi from '@/api/flw/process-api'
	import CallbackState from "@/enum/callback-state"
	const popRef = ref()
	const formRef = ref()
	const emit = defineEmits({
		successful: null
	})
	const formData = ref({})
	const onOpen = (record) => {
		popRef.value.open()
		formData.value.id = record.id
	}
	const getTargetActivityIdList = async (param, callback) => {
		const parameter = {
			id: formData.value.id
		}
		const data = await processApi.processGetCanMigrateNodeInfoList(parameter)
		callback({state: CallbackState.SUCCESS, data: data?.map((m) => {
			return {
				label: m.name,
				key: m.id
			}
		})})
	}
	const submit = () => {
		formRef.value.validate().then(res => {
			processApi.processMigrate(formData.value).then(() => {
				popRef.value.close()
				emit('successful')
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