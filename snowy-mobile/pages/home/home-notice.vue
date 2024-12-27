<template>
	<view style="background: #ffffff;">
		<uni-row>
			<uni-col :span="2">
				<view style="flex: 1; height: 80rpx; margin-left: 10rpx;" class="snowy-flex-v-center">
					<uni-icons type="sound-filled" size="22" color="#2d93f9"></uni-icons>
				</view>
			</uni-col>
			<uni-col :span="20">
				<swiper :vertical="true" :autoplay="true" :circular="true" :interval="4000" style="flex: 1; height: 80rpx">
					<swiper-item class="snowy-flex-v-center" v-for="(item,index) in notice" :key="index">
						<view class="snowy-text-ellipsis" style="color: #02a7f0;">{{ item.title || ''}}</view>
					</swiper-item>
				</swiper>
			</uni-col>
			<uni-col :span="2">
				<view style="flex: 1; height: 80rpx" class="snowy-flex-v-center" @tap.stop="getMore">
					<uni-icons type="right" size="20" color="#2d93f9"></uni-icons>
				</view>
			</uni-col>
		</uni-row>
	</view>
</template>
<script setup>
	import { ref } from 'vue'
	import bizIndexApi from '@/api/biz/biz-index-api'
	const notice = ref([])
	const loadData = async () => {
		notice.value = await bizIndexApi.bizIndexNoticeList() || []
	}
	loadData()
	const getMore = () => {
		uni.$snowy.tab.navigateTo("/pages/biz/notice/index")
	}
</script>
<style lang="scss" scoped>
	
</style>