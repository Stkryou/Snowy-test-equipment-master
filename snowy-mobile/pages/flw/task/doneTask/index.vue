<template>
	<view>
		<z-paging ref="dataPagingRef" :fixed="true" use-virtual-list :force-close-inner-list="true" cell-height-mode="dynamic" @virtualListChange="virtualListChange" @query="loadData" :auto="true">
			<template #top>
				<view class="snowy-z-paging-item">
					<snowy-search placeholder="请输入发起人姓名关键词" v-model="searchFormData.searchKey" @confirm="$refs.dataPagingRef.reload()" @clear="$refs.dataPagingRef.reload()" :seniorEnable="true" @seniorSearch="$refs.searchRef.open()">
						<template v-slot>
							<text style="color: #5677fc; font-weight: bold; text-shadow: 2px 2px 4px #ccc;">高级\n操作</text>
						</template>
					</snowy-search>
				</view>
			</template>
			<view class="snowy-shadow snowy-z-paging-item snowy-padding snowy-hover" v-for="(item, index) in doneTaskData" :key="index" @tap="detailProcess(item, index)">
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.title.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">标题</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.title }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.abstractTitle.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">摘要</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.abstractTitle }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.doneActivityName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">办理节点</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right">
							<uni-tag size="small" type="success" :text="item.doneActivityName"></uni-tag>
						</view>
					</uni-col>
				</uni-row>
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.initiatorName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.initiatorOrgName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人组织</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorOrgName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.initiatorTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="doneTaskListShowField.includes(DONE_TASK_LIST_SHOW_FIELD.doneTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">办理时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.doneTime }} </view>
					</uni-col>
				</uni-row>
			</view>
		</z-paging>
		<search ref="searchRef" :searchFormData="searchFormData" @confirm="searchConfirm" @reset="searchReset"></search>
	</view>
</template>
<script setup>
	import { reactive, ref, getCurrentInstance, computed } from "vue"
	import taskApi from '@/api/flw/task-api'
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import search from './search.vue'
	import { DONE_TASK_LIST_SHOW_FIELD } from '@/enum/flw'
	import store from '@/store'
	const doneTaskListShowField = computed(() => store.getters.flw.doneTaskListShowField)
	const searchFormData = ref({
		showField: doneTaskListShowField.value,
		searchKey: '',
		name: '',
	})
	const searchReset = () => {
		searchFormData.value.showField = [DONE_TASK_LIST_SHOW_FIELD.title.code, DONE_TASK_LIST_SHOW_FIELD.doneActivityName.code, DONE_TASK_LIST_SHOW_FIELD.doneTime.code]
		store.commit('SET_doneTaskListShowField', searchFormData.value.showField)
		searchFormData.value.searchKey = ''
		searchFormData.value.name = ''
	}
	const searchConfirm = () => {
		store.commit('SET_doneTaskListShowField', searchFormData.value.showField)
		dataPagingRef.value.reload()
	}
	const dataPagingRef = ref()
	const doneTaskData = ref([])
	const virtualListChange = (vList) => {
		doneTaskData.value = vList;
	}
	const loadData = async (pageNo, pageSize) => {
		const parameter = {
			current: pageNo,
			size: pageSize
		}
		Object.assign(parameter, searchFormData.value)
		const data = await taskApi.taskDonePage(parameter)
		dataPagingRef.value.complete(data?.records)
	}
	const detailProcess = (item, index) => {
		uni.navigateTo({
			url: `/pages/flw/task/doneTask/task-detail?id=${item.id}&stateCode=${item.stateCode}&doneActivityId=${item.doneActivityId}`
		})
	}
</script>
<style lang="scss" scoped>
	@import '@/static/scss/index.scss';
	
	::v-deep .uni-row {
		@extend .snowy-flex-v-center;
		margin: 5rpx;
	}
</style>
