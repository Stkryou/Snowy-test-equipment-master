<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<tui-list-view unlined="all" background-color="transparent">
			<tui-list-cell :hover="true" :arrow="false" @click="detail" :radius="10" >
				<view class="snowy-text-center"> 详情 </view>
			</tui-list-cell>
			<tui-list-cell  v-if="!isRead" :hover="true" :arrow="false" @click="hasReadMyCopy" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 已阅 </view>
			</tui-list-cell>
			<tui-list-cell  v-if="isRead" :hover="true" :arrow="false" @click="del" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 刪除 </view>
			</tui-list-cell>
			<tui-list-cell :hover="true" :arrow="false" @click="cancel" :margin-top="10" :radius="10">
				<view class="snowy-text-center"> 取消 </view>
			</tui-list-cell>
		</tui-list-view>
	</uni-popup>
</template>
<script setup>
	import { reactive, ref, getCurrentInstance } from "vue"
	import processMyApi from '@/api/flw/process-my-api'
	const emits = defineEmits(['handleOk'])
	const popRef = ref()
	const record = ref({})
	const isRead = ref(0)
	const open = (data, code) => {
		record.value = data
		isRead.value = code
		popRef.value.open()
	}
	// 详情
	const detail = () => {
		uni.navigateTo({
			url: `/pages/flw/task/copyTask/task-detail?id=${record.value.id}&stateCode=${record.value.stateCode}`
		})
		popRef.value.close()
	}
	// 设为已阅
	const hasReadMyCopy = () => {
		processMyApi.processReadMyCopyProcess([{
			id: record.value.id
		}]).then(() => {
			emits('handleOk')
			popRef.value.close()
		})
	}
	// 删除
	const del = () => {
		uni.$snowy.modal.confirm(`是否确认删除【${ record.value.title }】已阅流程？`).then(data => {
			processMyApi.processDeleteMyHasReadProcess([{
				id: record.value.id
			}]).then(data => {
				emits('handleOk')
				popRef.value.close()
			})
		})
	}
	// 取消
	const cancel = () => {
		popRef.value.close()
	}
	defineExpose({
		open
	})
</script>
<style lang="scss" scoped>
</style>