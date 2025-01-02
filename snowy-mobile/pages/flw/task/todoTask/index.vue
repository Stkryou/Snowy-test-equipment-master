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
			<view class="snowy-shadow snowy-z-paging-item snowy-padding snowy-hover" v-for="(item, index) in todoTaskData" :key="index" @tap="todoProcess(item, index)">
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.title.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">流程标题</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.title }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.abstractTitle.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">摘要</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.abstractTitle }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.assignees.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">办理人</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.assignees }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.initiatorName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.initiatorTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.initiatorOrgName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人组织</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorOrgName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.initiatorPositionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人职位</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorPositionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="todoTaskListShowField.includes(TODO_TASK_LIST_SHOW_FIELD.currentActivityName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">当前节点</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right">
							<uni-tag size="small" type="warning" :text="item.currentActivityName"></uni-tag>
						</view>
					</uni-col>
				</uni-row>
			</view>
		</z-paging>
		<search ref="searchRef" v-model:searchFormData="searchFormData" @confirm="searchConfirm" @reset="searchReset"></search>
	</view>
</template>
<script setup>
	import { reactive, ref, getCurrentInstance, nextTick, computed } from "vue"
	import taskApi from '@/api/flw/task-api'
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import search from './search.vue'
	import { TODO_TASK_LIST_SHOW_FIELD } from '@/enum/flw'
	import store from '@/store'
	const todoTaskListShowField = computed(() => store.getters.flw.todoTaskListShowField)
	const searchFormData = ref({
		showField: todoTaskListShowField.value,
		searchKey: '',
		name: '',
	})
	const searchReset = () => {
		searchFormData.value.showField = [TODO_TASK_LIST_SHOW_FIELD.title.code, TODO_TASK_LIST_SHOW_FIELD.currentActivityName.code]
		store.commit('SET_todoTaskListShowField', searchFormData.value.showField)
		searchFormData.value.searchKey = ''
		searchFormData.value.name = ''
	}
	const searchConfirm = () => {
		store.commit('SET_todoTaskListShowField', searchFormData.value.showField)
		dataPagingRef.value.reload()
	}
	const dataPagingRef = ref()
	const todoTaskData = ref([])
	const virtualListChange = (vList) => {
		todoTaskData.value = vList;
	}
	const loadData = async (pageNo, pageSize) => {
		const parameter = {
			current: pageNo,
			size: pageSize
		}
		Object.assign(parameter, searchFormData.value)
		const data = await taskApi.taskTodoPage(parameter)
		dataPagingRef.value.complete(data?.records)
	}
	// 展示
	onShow(() => {
		uni.$snowy.tool.refresh(() => {
			nextTick(() => {
				dataPagingRef.value.reload()
			})
		}, {
			key: "formBack"
		})
	})
	const todoProcess = (item, index) => {
		uni.navigateTo({
			url: '/pages/flw/task/todoTask/todo-process?id=' + item.id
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
