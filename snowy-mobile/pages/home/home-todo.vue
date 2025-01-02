<template>
	<view>
		<uni-section :title="`我的待办`" type="square"></uni-section>
		<uni-grid :column="5" :showBorder="false">
			<uni-grid-item v-for="item in dataSource" :key="item.key" @tap="leaveFor(item.router)">
				<view class="snowy-grid-center">
					<uni-badge :text="item.number" absolute="rightTop">
						<snowy-icon :backgroundColor="item.color" :type="item.icon" size="20" color="#FFFFFF">
						</snowy-icon>
					</uni-badge>
					<text style="margin-top: 10rpx">{{item.title}}</text>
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
		color: '#5677fc',
		number: 0,
		title: '发起申请',
		router: '/pages/flw/task/newTask/index'
	}, {
		key: 'applyNum',
		icon: 'flag-filled',
		color: '#9c26b0',
		number: 0,
		title: '已发申请',
		router: '/pages/flw/task/myApply/index'
	}, {
		key: 'todoNum',
		icon: 'help-filled',
		color: '#f0ad4e',
		number: 0,
		title: '待办事宜',
		router: '/pages/flw/task/todoTask/index'
	}, {
		key: 'doneNum',
		icon: 'mail-open-filled',
		color: '#39b54a',
		number: 0,
		title: '已办事宜',
		router: '/pages/flw/task/doneTask/index'
	}, {
		key: 'copyNum',
		icon: 'paperplane-filled',
		color: '#dd524d',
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
</style>