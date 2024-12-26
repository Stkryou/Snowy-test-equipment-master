<template>
	<page-meta :page-style="'overflow:'+(overflowShow?'hidden':'visible')"></page-meta>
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
			<view class="snowy-shadow snowy-z-paging-item snowy-padding snowy-hover" v-for="(item, index) in processData" :key="index" @tap="tapItem(item, index)">
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.title.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">标题</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.title }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.abstractTitle.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">摘要</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.abstractTitle }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.processDefinitionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">定义名称</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.processDefinitionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.processDefinitionVersion.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">定义版本</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.processDefinitionVersion }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.initiatorName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.initiatorOrgName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人组织</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorOrgName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.initiatorPositionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起人职位</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorPositionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.startTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.startTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.endTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">结束时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.endTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.currentActivityNames.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">当前节点</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.currentActivityNames }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.assignees.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">当前办理人</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.assignees }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="processListShowField.includes(PROCESS_LIST_SHOW_FIELD.stateText.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">状态</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis" :style="{'color':getStateColor(item.stateCode)}"> {{ item.stateText }} </view>
					</uni-col>
				</uni-row>
			</view>
		</z-paging>
		<search ref="searchRef" :searchFormData="searchFormData" @confirm="searchConfirm" @reset="searchReset"></search>
		<more ref="moreRef" @handleOk="$refs.dataPagingRef.reload()" @morePopChange="morePopChange"></more>
	</view>
</template>
<script setup>
	import { reactive, ref, getCurrentInstance, nextTick, computed } from "vue"
	import processApi from '@/api/flw/process-api'
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import more from './more.vue'
	import search from './search.vue'
	import { PROCESS_LIST_SHOW_FIELD } from '@/enum/flw'
	import store from '@/store'
	const processListShowField = computed(() => store.getters.flw.processListShowField)
	const searchFormData = ref({
		showField: processListShowField.value,
		searchKey: '',
		name: '',
	})
	const searchReset = () => {
		searchFormData.value.showField = [PROCESS_LIST_SHOW_FIELD.title.code, PROCESS_LIST_SHOW_FIELD.currentActivityNames.code, PROCESS_LIST_SHOW_FIELD.stateText.code]
		store.commit('SET_processListShowField', searchFormData.value.showField)
		searchFormData.value.name = ''
	}
	const searchConfirm = () => {
		store.commit('SET_processListShowField', searchFormData.value.showField)
		dataPagingRef.value.reload()
	}
	const dataPagingRef = ref()
	const processData = ref([])
	const virtualListChange = (vList) => {
		processData.value = vList;
	}
	const loadData = async (pageNo, pageSize) => {
		const parameter = {
			current: pageNo,
			size: pageSize
		}
		Object.assign(parameter, searchFormData.value)
		const data = await processApi.processMonitorPage(parameter)
		dataPagingRef.value.complete(data?.records)
	}
	const getStateColor = (stateCode) => {
		if (stateCode === 'ACTIVE') {
			return '#1890FF'
		}
		if (stateCode === 'SUSPENDED') {
			return '#FCC02E'
		}
		if (stateCode === 'COMPLETED') {
			return '#52C41A'
		}
		if (stateCode === 'END') {
			return '#FF5A5A'
		}
		if (stateCode === 'REVOKE') {
			return '#BFBFBF'
		}
		if (stateCode === 'REJECT') {
			return '#FF4D4F'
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
	const tapItem = (item, index) => {
		moreRef.value.open(item)
	}
	const overflowShow = ref(false)
	const morePopChange = (e) => {
		overflowShow.value = e.show
	}
</script>
<style lang="scss" scoped>
	@import '@/static/scss/index.scss';
	
	::v-deep .uni-row {
		@extend .snowy-flex-v-center;
		margin: 5rpx;
	}
</style>
