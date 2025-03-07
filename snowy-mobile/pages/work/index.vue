<template>
	<view class="snowy-page">
		<!-- 轮播图 -->
		<uni-swiper-dot :info="data" :current="current" field="content">
			<swiper :current="swiperDotIndex" :autoplay="true" :interval="3000" :duration="1000" @change="changeSwiper">
				<!-- <swiper-item v-for="(item, index) in data" :key="index">
					<view @click="clickBannerItem(item)">
						<image class="local-img" :src="item.image" mode="widthFix" :draggable="false" />
					</view>
				</swiper-item> -->
				<swiper-item>
					<view>
						<image class="local-img" src="/static/images/swiper/1.png" mode="widthFix" :draggable="false" />
					</view>
				</swiper-item>
				<swiper-item>
					<view>
						<image class="local-img" src="/static/images/swiper/2.png" mode="widthFix" :draggable="false" />
					</view>
				</swiper-item>
			</swiper>
		</uni-swiper-dot>
		<!-- 待办中心 -->
		<!-- <view class="snowy-page">
			<item v-for="(it, i) in homeConfigs" :index="i" :key="i" :code="it.code" :isShow="it.isShow"></item>
		</view> -->
		<!-- 宫格组件 -->
		<view class="snowy-item snowy-shadow" v-for="(userMenu, i) in userMobileMenus" :index="i" :key="userMenu.id">
			<uni-section :title="userMenu.name">
				<!-- <template v-slot:decoration>
					<view style="margin-right: 5rpx;">
						<uni-icons custom-prefix="snowy" :type="userMenu.icon" size="16" :color="userMenu.color">
						</uni-icons>
					</view>
				</template> -->
				<!-- <template v-slot:right>
					<snowy-crumb :crumbData="allSelData[userMenu.id]"
						@clickCruItem="({ item, index })=>clickText(item,index, userMenu.id)"></snowy-crumb>
				</template> -->
			</uni-section>
			<view>
				<uni-grid :column="4" :showBorder="false">
					<uni-grid-item v-for="(item, j) in handleData(userMenu.id, userMenu.children)" :index="j"
						:key="handleKey(item,j)" @tap="gridItemClick(userMenu.id, item, j)">
						<view class="snowy-grid-center">
							<snowy-icon :backgroundColor="item.color" custom-prefix="snowy" :type="item.icon" size="30"
								color="#FFFFFF"></snowy-icon>
							<text class="snowy-text-center" style="margin-top: 10rpx;color:#7f7f7f;">{{item.title}}</text>
						</view>
					</uni-grid-item>
				</uni-grid>
			</view>
		</view>
		<view class="snowy-item snowy-shadow">
			<uni-section title="流程中心">
			
			</uni-section>
			<uni-grid :column="4" :show-border="false">
				<uni-grid-item v-for="(model, index) in myModelList" :key="index" :index="index" @tap="startProcess(model, 'NEW')">
					<view class="snowy-grid-center">
						<snowy-icon :backgroundColor="model.color" custom-prefix="snowy" :type="model.iconMobile" size="20" color="#FFFFFF"></snowy-icon>
						<text class="snowy-text-center" style="margin-top: 10rpx">{{ model.name }}</text>
					</view>
				</uni-grid-item>
			</uni-grid>
		</view>
	
	</view>
</template>
<script setup>
	import store from '@/store'
	import config from '@/config'
	import processMyApi from '@/api/flw/process-my-api'
	import {
		reactive,
		ref,
		getCurrentInstance
	} from "vue"
	import {
		prefixUrl
	} from "@/utils/api-adaptive"
	import Item from "./item.vue"
	const {
		proxy
	} = getCurrentInstance()
	const current = ref(0)
	const swiperDotIndex = ref(0)
	const activeKey = ref([])
	// 我的流程列表
	const myModelList = ref([])
	const data = reactive([{
		image: `${store.getters.allEnv[store.getters.envKey].baseUrl}${prefixUrl('/mobile/')}swiper/swiper1.jpg`
	}, {
		image: `${store.getters.allEnv[store.getters.envKey].baseUrl}${prefixUrl('/mobile/')}swiper/swiper2.jpg`
	}])
	// 快捷用户菜单
	const homeConfigs = ref([{
		name: "待办",
		code: "todo",
		isShow: true,
	}])

	const changeSwiper = (e) => {
		current.value = e.detail.current
	}
	const clickBannerItem = (item) => {
		console.log(item)
	}
	const userMobileMenus = store.getters.userMobileMenus
	// 当前选中的数据
	let selData = reactive({})
	// 所有选中的数据
	let allSelData = reactive({})
	if (userMobileMenus && userMobileMenus.length > 0) {
		userMobileMenus.forEach(item => {
			allSelData[item.id] = []
			allSelData[item.id].push(item)
			selData[item.id] = []
		})
	}
	// 获取我可以发起的流程模型列表
	const getProcessMyModelList = async () => {
		let data= await processMyApi.processMyModelList({ clientType: "MOBILE" })
		data.forEach((item) => {
			myModelList.value.push(item)
		})
		console.log('activeKey',myModelList.value)
	}
	getProcessMyModelList()
	const clickText = (item, index, userMenuId) => {
		// 菜单进行更新
		handleData(item.id, item.children).forEach(itemData => {
			itemData.key = itemData.key + 1
		})
		selData[userMenuId] = item.children
		// 已选中的部分数据进行删除
		allSelData[userMenuId].splice(index + 1, allSelData[userMenuId].length - index);
	}
	const handleData = (userMenuId, userMenuChildren) => {
		return selData[userMenuId] && selData[userMenuId].length > 0 ? selData[userMenuId] : userMenuChildren
	}
	const handleKey = (item, j) => {
		item.key = j
		return item.key
	}
	const gridItemClick = (userMenuId, item, j) => {
		if (item.children && item.children.length > 0) {
			// 菜单进行更新
			item.key = item.key + 1
			selData[userMenuId] = item.children
			// 向已选中的数据中添加新的数据
			allSelData[userMenuId].push(item)
		} else if (item.menuType == 'MENU') {
			uni.navigateTo({
				url: item.path,
				fail(error) {
					uni.$snowy.modal.alert('请将【' + item.title + '】的移动端路由地址(' + item.path +
						')与uniapp的page.json的path路径对应！')
					console.error(error)
				}
			})
		} else if (item.menuType == 'IFRAME') {
			uni.navigateTo({
				url: `/pages/common/webview/index?url=${item.path}`,
			})
		} else if (item.menuType == 'LINK') {
			// #ifdef H5
			self.location.href = item.path
			// #endif
			// #ifndef H5
			uni.navigateTo({
				url: `/pages/common/webview/index?url=${item.path}`,
			})
			// #endif
		}
	}
	const startProcess = (model, openType) => {
		uni.navigateTo({
			url: `/pages/flw/task/newTask/start-process?id=${model.id}&openType=${openType}`,
		})
	}
</script>
<style lang="scss" scoped>
	.local-img {
		width: 100%;

		@if $snowy-style =='circular' {
			border-radius: 10rpx;
		}
	}
	:deep(.container-icon){
		width:110rpx !important;
		height:110rpx !important;
		box-shadow: none !important;
	}
	:deep(.snowy-shadow){
		box-shadow: none !important;
	}
	:deep(.uni-badge){
		width:50rpx !important;
		height:50rpx;
		line-height: 45rpx;
		background-color: #ec808d;
		font-size:24rpx;
	}
	:deep(.distraction){
		font-size:32rpx !important;
	}
</style>