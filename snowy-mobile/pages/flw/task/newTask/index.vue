<template>
	<view class="snowy-page">
		<tui-tabs :top="0" :isFixed="true" :tabs="[{name:'发起流程'}, {name: '草稿箱'}]" :currentTab="curView" @change="tabChange"></tui-tabs>
		<view style="margin-top: 80rpx;">
			<view v-show="curView === 0">
				<view v-for="(item,index) in modelCategory" :key="index" style="margin-bottom: 10rpx;">
					<view v-if="myModelListFilter(item)?.length > 0">
						<uni-section :title="item.text" type="line" padding :border="false">
							<uni-grid :column="4" :show-border="false">
								<uni-grid-item v-for="(model, index) in myModelListFilter(item)" :key="index" :index="index" @tap="startProcess(model, 'NEW')">
									<view class="snowy-grid-center">
										<snowy-icon :backgroundColor="model.color" custom-prefix="snowy" :type="model.iconMobile" size="20" color="#FFFFFF"></snowy-icon>
										<text class="snowy-text-center" style="margin-top: 10rpx">{{ model.name }}</text>
									</view>
								</uni-grid-item>
							</uni-grid>
							<snowy-empty v-show="$snowy.tool.isEmpty(myModelListFilter(item))" />
						</uni-section>
					</view>
				</view>
			</view>
			<view v-show="curView === 1" class="data-list">
				<z-paging ref="dataPagingRef" :fixed="false" use-virtual-list :force-close-inner-list="true" cell-height-mode="dynamic" @virtualListChange="virtualListChange" @query="loadData" :auto="true">
					<template #top>
						<view class="snowy-item">
							<snowy-search placeholder="请输入流程名称" v-model="searchFormData.name" @confirm="$refs.dataPagingRef.reload()" @clear="$refs.dataPagingRef.reload()"></snowy-search>
						</view>
					</template>
					<view class="snowy-shadow snowy-item snowy-padding snowy-hover" v-for="(item, index) in myDraftData" :key="index" @tap="$refs.moreRef.open(item)">
						<uni-row>
							<uni-col :span="2">
								<uni-icons size="18" type="flag-filled" color="#5677fc"></uni-icons>
							</uni-col>
							<uni-col :span="10">
								<view class="snowy-sub-title">流程名称</view>
							</uni-col>
							<uni-col :span="12">
								<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.title }} </view>
							</uni-col>
						</uni-row>
						<uni-row>
							<uni-col :span="2">
								<uni-icons size="16" type="calendar-filled" color="#5677fc"></uni-icons>
							</uni-col>
							<uni-col :span="10">
								<view class="snowy-sub-title">创建时间</view>
							</uni-col>
							<uni-col :span="12">
								<view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.createTime }} </view>
							</uni-col>
						</uni-row>
					</view>
				</z-paging>
				<more ref="moreRef" @handleOk="$refs.dataPagingRef.reload()"></more>
			</view>
		</view>
	</view>
</template>
<script setup>
	import processMyApi from '@/api/flw/process-my-api'
	import { nextTick, reactive, ref, getCurrentInstance } from "vue"
	import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
	import more from './more.vue'
	const curView = ref(0)
	// 默认展开的
	const activeKey = ref([])
	// 我的流程列表
	const myModelList = ref([])
	// 流程分类的字典
	const modelCategory = uni.$snowy.tool.dictList('MODEL_CATEGORY')
	const dataPagingRef = ref()
	const searchFormData = ref({})
	const myDraftData = ref([])
	// tab切换
	const tabChange = (e) => {
		if (curView.value != e.index) {
			curView.value = e.index
		}
		if (curView.value === 0) {
			getProcessMyModelList()
		}
		if (curView.value === 1) {
			dataPagingRef.value.reload()
		}
	}
	// 获取我可以发起的流程模型列表
	const getProcessMyModelList = async () => {
		myModelList.value = await processMyApi.processMyModelList({ clientType: "MOBILE" })
		myModelList.value.forEach((item) => {
			activeKey.value.push(item.category)
		})
	}
	getProcessMyModelList()
	const myModelListFilter = (item) => {
		return myModelList.value?.filter((model) => {
			return model.category == item.value
		})
	}
	const startProcess = (model, openType) => {
		uni.navigateTo({
			url: `/pages/flw/task/newTask/start-process?id=${model.id}&openType=${openType}`,
		})
	}
	const virtualListChange = (vList) => {
		myDraftData.value = vList;
	}
	const loadData = async (pageNo, pageSize) => {
		const parameter = {
			current: pageNo,
			size: pageSize
		}
		Object.assign(parameter, searchFormData.value)
		const data = await processMyApi.processMyDraftPage(parameter)
		dataPagingRef.value.complete(data?.records)
	}
	// 展示
	onShow(() => {
		uni.$snowy.tool.refresh(() => {
			nextTick(() => {
				getProcessMyModelList()
				dataPagingRef.value.reload()
			})
		}, {
			key: "formBack"
		})
	})
</script>
<style lang="scss" scoped>
	.data-list {
		height: 91vh;
	}

	::v-deep .uni-row {
		margin: 5rpx;
	}
</style>