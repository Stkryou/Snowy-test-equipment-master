<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<tui-list-view unlined="all" background-color="transparent">
			<tui-list-cell :hover="true" :arrow="false" @click="detail" :radius="10" >
				<view class="snowy-text-center"> 详情 </view>
			</tui-list-cell>
			<tui-list-cell v-if="recordRef.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="revoke" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 撤回 </view>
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
	const delPopRef = ref()
	const popRef = ref()
	const recordRef = ref({})
	const open = (data) => {
		recordRef.value = data
		popRef.value.open()
	}
	// 详情
	const detail = () => {
		uni.navigateTo({
			url: `/pages/flw/task/myApply/task-detail?id=${recordRef.value.id}&stateCode=${recordRef.value.stateCode}`
		})
		popRef.value.close()
	}
	// 撤销
	const revoke = () => {
		uni.$snowy.modal.confirm(`确定要撤回【${ recordRef.value.title }】流程吗？`).then(() => {
			processMyApi.processRevoke([{
				id: recordRef.value.id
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