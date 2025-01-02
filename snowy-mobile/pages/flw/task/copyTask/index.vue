<template>
	<view>
		<z-paging ref="dataPagingRef" :fixed="true" use-virtual-list :force-close-inner-list="true" cell-height-mode="dynamic" @virtualListChange="virtualListChange" @query="loadData" :auto="true">
			<template #top>
				<view class="snowy-z-paging-item">
					<tui-tabs :top="0" :isFixed="false" :tabs="[{name:'待阅流程'}, {name: '已阅流程'}]" :currentTab="curView" @change="tabChange"></tui-tabs>
				</view>
				<view class="snowy-z-paging-item">
					<snowy-search placeholder="请输入流程名称" v-model="searchFormData.name" @confirm="$refs.dataPagingRef.reload()" @clear="$refs.dataPagingRef.reload()" :seniorEnable="true" @seniorSearch="$refs.searchRef.open()">
						<template v-slot>
							<text style="color: #5677fc; font-weight: bold; text-shadow: 2px 2px 4px #ccc;">高级\n操作</text>
						</template>
					</snowy-search>
				</view>
			</template>
			<view class="snowy-shadow snowy-z-paging-item snowy-padding snowy-hover" v-for="(item, index) in copyTaskData" :key="index" @tap="moreTapItem(item, index)">
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.title.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">流程标题</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.title }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.sn.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">流水号</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.sn }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.processDefinitionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">定义名称</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.processDefinitionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.processDefinitionVersion.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">定义版本</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.processDefinitionVersion }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.initiatorOrgName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起组织</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorOrgName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.initiatorPositionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起职位</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorPositionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.durationInfo.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">耗时</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.durationInfo }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.currentActivityNames.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">当前节点</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.currentActivityNames }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.stateText.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">状态</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.stateText }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.startTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.startTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="copyTaskListShowField.includes(COPY_TASK_LIST_SHOW_FIELD.endTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">结束时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.endTime }} </view>
					</uni-col>
				</uni-row>
			</view>
		</z-paging>
		<more ref="moreRef" @handleOk="$refs.dataPagingRef.reload()"></more>
		<search ref="searchRef" :searchFormData="searchFormData" @confirm="searchConfirm" @reset="searchReset"></search>
	</view>
</template>
<script setup>
	import more from './more.vue'
	import { nextTick, reactive, ref, computed } from "vue"
	import search from './search.vue'
	import processMyApi from '@/api/flw/process-my-api'
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import { COPY_TASK_LIST_SHOW_FIELD } from '@/enum/flw'
	import store from '@/store'
	const copyTaskListShowField = computed(() => store.getters.flw.copyTaskListShowField)
	const searchFormData = ref({
		showField: copyTaskListShowField.value,
		name: '',
	})
	const searchReset = () => {
		searchFormData.value.showField = [COPY_TASK_LIST_SHOW_FIELD.title.code, COPY_TASK_LIST_SHOW_FIELD.currentActivityNames.code, COPY_TASK_LIST_SHOW_FIELD.stateText.code]
		store.commit('SET_copyTaskListShowField', searchFormData.value.showField)
		searchFormData.value.name = ''
	}
	const searchConfirm = () => {
		store.commit('SET_copyTaskListShowField', searchFormData.value.showField)
		dataPagingRef.value.reload()
	}
	
	const curView = ref(0)
	const dataPagingRef = ref()
	const copyTaskData = ref([])
	const tabChange = (e) => {
		if (curView.value != e.index) {
			curView.value = e.index
			dataPagingRef.value.reload()
		}
	}
	const virtualListChange = (vList) => {
		copyTaskData.value = vList;
	}
	const loadData = async (pageNo, pageSize) => {
		const parameter = {
			current: pageNo,
			size: pageSize
		}
		Object.assign(parameter, searchFormData.value)
		if (curView.value === 0) {
			const data = await processMyApi.processMyCopyUnreadPage(parameter)
			dataPagingRef.value.complete(data?.records)
		}
		if (curView.value === 1) {
			const data = await processMyApi.processMyCopyHasReadPage(parameter)
			dataPagingRef.value.complete(data?.records)
		}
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
	// 更多操作
	const moreRef = ref()
	const moreTapItem = (item, index) => {
		moreRef.value.open(item, curView.value)
	}
</script>
<style lang="scss" scoped>
	@import '@/static/scss/index.scss';
	
	::v-deep .uni-row {
		@extend .snowy-flex-v-center;
		margin: 5rpx;
	}
</style>
