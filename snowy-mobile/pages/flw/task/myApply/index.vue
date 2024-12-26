<template>
	<view>
		<z-paging ref="dataPagingRef" :fixed="true" use-virtual-list :force-close-inner-list="true" cell-height-mode="dynamic" @virtualListChange="virtualListChange" @query="loadData" :auto="true">
			<template #top>
				<view class="snowy-z-paging-item">
					<snowy-search placeholder="请输入流程名称" v-model="searchFormData.name" @confirm="$refs.dataPagingRef.reload()" @clear="$refs.dataPagingRef.reload()" :seniorEnable="true" @seniorSearch="$refs.searchRef.open()">
						<template v-slot>
							<text style="color: #5677fc; font-weight: bold; text-shadow: 2px 2px 4px #ccc;">高级\n操作</text>
						</template>
					</snowy-search>
				</view>
			</template>
			<view class="snowy-shadow snowy-z-paging-item snowy-padding snowy-hover" v-for="(item, index) in myApplyData" :key="index" @tap="$refs.moreRef.open(item)">
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.title.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">流程标题</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.title }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.sn.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">流水号</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.sn }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.processDefinitionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">定义名称</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.processDefinitionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.processDefinitionVersion.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">定义版本</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.processDefinitionVersion }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.initiatorOrgName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起组织</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorOrgName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.initiatorPositionName.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起职位</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.initiatorPositionName }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.startTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">发起时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.startTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.endTime.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">结束时间</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.endTime }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.durationInfo.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">耗时</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.durationInfo }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.currentActivityNames.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">当前节点</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.currentActivityNames }} </view>
					</uni-col>
				</uni-row>
				<uni-row v-if="myApplyListShowField.includes(MY_APPLY_LIST_SHOW_FIELD.stateText.code)">
					<uni-col :span="5">
						<view class="snowy-sub-title">状态</view>
					</uni-col>
					<uni-col :span="19">
						<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis" :style="{'color':getStateColor(item.stateCode)}">{{ item.stateText }}</view>
					</uni-col>
				</uni-row>
			</view>
		</z-paging>
		<search ref="searchRef" v-model:searchFormData="searchFormData" @confirm="searchConfirm" @reset="searchReset"></search>
		<more ref="moreRef" @handleOk="$refs.dataPagingRef.reload()"></more>
	</view>
</template>
<script setup>
	import search from './search.vue'
	import more from './more.vue'
	import { reactive, ref, getCurrentInstance, computed } from "vue"
	import processMyApi from '@/api/flw/process-my-api'
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import { MY_APPLY_LIST_SHOW_FIELD } from '@/enum/flw'
	import store from '@/store'
	const myApplyListShowField = computed(() => store.getters.flw.myApplyListShowField)
	const searchFormData = ref({
		showField: myApplyListShowField.value,
		name: '',
	})
	const searchReset = () => {
		searchFormData.value.showField = [MY_APPLY_LIST_SHOW_FIELD.title.code, MY_APPLY_LIST_SHOW_FIELD.stateText.code]
		store.commit('SET_myApplyListShowField', searchFormData.value.showField)
		searchFormData.value.name = ''
	}
	const searchConfirm = () => {
		store.commit('SET_myApplyListShowField', searchFormData.value.showField)
		dataPagingRef.value.reload()
	}
	const dataPagingRef = ref()
	const myApplyData = ref([])
	const virtualListChange = (vList) => {
		myApplyData.value = vList
	}
	const loadData = async (pageNo, pageSize) => {
		const parameter = {
			current: pageNo,
			size: pageSize
		}
		Object.assign(parameter, searchFormData.value)
		const data = await processMyApi.processMyPage(parameter)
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
	// 更多操作
	const moreRef = ref()
	const moreTapItem = (item, index) => {
		moreRef.value.open(item)
	}
</script>
<style lang="scss" scoped>
	@import '@/static/scss/index.scss';

	::v-deep .uni-row {
		@extend .snowy-flex-v-center;
		margin: 5rpx;
	}
</style>