<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)" @change="popChange">
		<tui-list-view unlined="all" background-color="transparent">
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessDetail')" :hover="true" :arrow="false" @click="detail" :radius="10">
				<view class="snowy-text-center"> 详情 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessActiveSuspend') && record.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="editActiveSuspendStatus" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 挂起 </view>
			</tui-list-cell>
			<tui-list-cell v-else-if="$snowy.hasPerm('mobileFlwProcessActiveSuspend') && record.stateCode === 'SUSPENDED'" :hover="true" :arrow="false" @click="editActiveSuspendStatus" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 激活 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessRevoke') && record.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="processRecordRevoke" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 撤回 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessEnd') && record.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="processRecordEnd" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 终止 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessTurn') && record.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="$refs.processTurnFormRef.onOpen(record)" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 转办 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessJump') && record.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="$refs.processJumpFormRef.onOpen(record)" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 跳转 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessRestart') && (record.stateCode === 'COMPLETED' || record.stateCode === 'END' || record.stateCode === 'REJECT' || record.stateCode === 'REVOKE')" :hover="true" :arrow="false" @click="$refs.processResetFormRef.onOpen(record)" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 复活 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessMigrate') && record.stateCode === 'ACTIVE'" :hover="true" :arrow="false" @click="$refs.processMigrateFormRef.onOpen(record)" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 迁移 </view>
			</tui-list-cell>
			<tui-list-cell v-if="$snowy.hasPerm('mobileFlwProcessDelete')" :hover="true" :arrow="false" @click="del" :radius="10" :margin-top="2">
				<view class="snowy-text-center"> 刪除 </view>
			</tui-list-cell>
			<tui-list-cell :hover="true" :arrow="false" @click="cancel" :margin-top="10" :radius="10">
				<view class="snowy-text-center"> 取消 </view>
			</tui-list-cell>
		</tui-list-view>
	</uni-popup>
	<process-turn-form ref="processTurnFormRef" @successful="handleSuccessful" />
	<process-jump-form ref="processJumpFormRef" @successful="handleSuccessful" />
	<process-reset-form ref="processResetFormRef" @successful="handleSuccessful" />
	<process-migrate-form ref="processMigrateFormRef" @successful="handleSuccessful" />
</template>
<script setup>
	import { reactive, ref, getCurrentInstance } from "vue"
	import processApi from '@/api/flw/process-api'
	import processTurnForm from './process-turn-form.vue'
	import processJumpForm from './process-jump-form.vue'
	import processResetForm from './process-reset-form.vue'
	import processMigrateForm from './process-migrate-form.vue'
	const emits = defineEmits(['handleOk', 'morePopChange'])
	const popRef = ref()
	const record = ref({})
	const open = (data) => {
		record.value = data
		popRef.value.open()
	}
	const popChange = (e) => {
		emits('morePopChange', e)
	}
	// 详情
	const detail = () => {
		popRef.value.close()
		setTimeout(()=>{
			uni.navigateTo({
				url: `/pages/flw/process/detail-process?id=${record.value.id}&stateCode=${record.value.stateCode}`
			})
		}, 1)
	}
	// 激活挂起
	const editActiveSuspendStatus = () => {
		const params = [{
			id: record.value.id
		}]
		if (record.value.stateCode === 'ACTIVE') {
			processApi.processSuspend(params).then(() => {
				popRef.value.close()
				emits('handleOk')
			})
		}
		if (record.value.stateCode === 'SUSPENDED') {
			processApi.processActive(params).then(() => {
				popRef.value.close()
				emits('handleOk')
			})
		}
	}
	// 撤回
	const processRecordRevoke = () => {
		uni.$snowy.modal.confirm(`确定要撤回【${ record.value.title }】流程吗？`).then(() => {
			processApi.processRevoke([{
				id: record.value.id
			}]).then(data => {
				emits('handleOk')
				popRef.value.close()
			})
		})
	}
	// 终止
	const processRecordEnd = () => {
		uni.$snowy.modal.confirm(`确定要终止【${ record.value.title }】流程吗？`).then(() => {
			processApi.processEnd([{
				id: record.value.id
			}]).then(data => {
				popRef.value.close()
				emits('handleOk')
			})
		})
	}
	const handleSuccessful = () => {
		popRef.value.close()
		emits('handleOk')
	}
	// 删除
	const del = () => {
		uni.$snowy.modal.confirm(`确定要删除【${ record.value.title }】流程吗？`).then(() => {
			processApi.processDelete([{
				id: record.value.id
			}]).then(data => {
				popRef.value.close()
				emits('handleOk')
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