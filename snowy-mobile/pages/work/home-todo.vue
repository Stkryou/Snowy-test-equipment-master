<template>
	<view>
		<uni-section :title="`待办`"></uni-section>
		<uni-grid :column="4" :showBorder="false">
			<uni-grid-item v-for="item in dataSource" :key="item.key" @tap="leaveFor(item.router)">
				<view class="snowy-grid-center">
					<uni-badge :text="item.number" absolute="rightTop">
						<snowy-icon :backgroundColor="item.color" :type="item.icon" size="30" color="#FFFFFF">
						</snowy-icon>
					</uni-badge>
					<text style="margin-top: 10rpx;color:#7f7f7f">{{item.title}}</text>
				</view>
			</uni-grid-item>
		</uni-grid>
	</view>
</template>
<script setup>
	import { ref } from 'vue'
	import indexApi from '@/api/flw/index-api'
	const dataSource = ref([{
		key: 'draftNum',
		icon: 'compose',
		color: '#2fc997',
		number: 0,
		title: '发起申请',
		router: '/pages/flw/task/newTask/index'
	}, {
		key: 'applyNum',
		icon: 'flag-filled',
		color: '#9b70fd',
		number: 0,
		title: '已发申请',
		router: '/pages/flw/task/myApply/index'
	}, {
		key: 'todoNum',
		icon: 'help-filled',
		color: '#20d5d0',
		number: 0,
		title: '待办事宜',
		router: '/pages/flw/task/todoTask/index'
	}, {
		key: 'doneNum',
		icon: 'mail-open-filled',
		color: '#c59e73',
		number: 0,
		title: '已办事宜',
		router: '/pages/flw/task/doneTask/index'
	}, {
		key: 'copyNum',
		icon: 'paperplane-filled',
		color: '#669ef4',
		number: 0,
		title: '抄送事宜',
		router: '/pages/flw/task/copyTask/index'
	}])
	indexApi.indexFlwIndicator().then((data) => {
		dataSource.value.forEach((item) => {
			item.number = data[item.key]
		})
	})
	// 跳转，用于点击
	const leaveFor = (url = 'pages/home/index') => {
		uni.$snowy.tab.navigateTo(url)
	}
</script>
<style lang="scss" scoped>
	:deep(.container-icon){
		width:100rpx !important;
		height:100rpx !important;
	}
	
</style>