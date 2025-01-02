<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="container">
			<view class="action">
				<view class="cal" @click="cancel"> 取消 </view>
				<view class="conf" @click="confirm"> 确定 </view>
			</view>
			<picker-view class="picker-view" v-if="picVisRef" :indicator-style="indicatorStyle" :value="value" @change="bindChange">
				<picker-view-column>
					<view class="item" v-for="(item,index) in userPosList" :key="index">{{item.positionName}}</view>
				</picker-view-column>
			</picker-view>
		</view>
	</uni-popup>
</template>
<script setup>
	import store from '@/store'
	import { ref } from "vue"
	import userCenterApi from '@/api/sys/user-center-api'
	import processMyApi from '@/api/flw/process-my-api'
	const emits = defineEmits(['startProcess'])
	// posPicker
	const userPosList = ref([])
	const curPosIndex = ref(0)
	const value = ref([curPosIndex.value])
	const picVisRef = ref(false)
	const indicatorStyle = ref(`height: 100rpx;`)
	const bindChange = (e) => {
		curPosIndex.value = e.detail.value[0]
	}
	const popRef = ref()
	const subFormRef = ref()
	// 打开
	const open = (subForm, userPosData) => {
		subFormRef.value = subForm
		userPosList.value = userPosData
		// 开启picker
		picVisRef.value = true
		// 打开pop
		popRef.value.open()
	}
	// 取消
	const cancel = () => {
		popRef.value.close()
	}
	// 确定
	const confirm = () => {
		emits(
			'confirm',
			{subForm: subFormRef.value, posInfo: userPosList.value[curPosIndex.value] },
			() => {
				// 关闭pop
				popRef.value.close()
				// 销毁picker
				picVisRef.value = false
			}
		)
	}
	
	defineExpose({
		open
	})
</script>
<style lang="scss" scoped>
	.container {
		margin: 10rpx;
		border-radius: 10rpx;
		box-sizing: border-box;
		padding: 15rpx;
		background-color: white;

		.action {
			display: flex;
			justify-content: space-between;
			margin: 20rpx;
			font-size: 30rpx;

			.cal {
				color: #6a6a6a;
				font-weight: bold;
			}

			.conf {
				color: #5677fc;
				font-weight: bold;
			}
		}

		.picker-view {
			height: 400rpx;
			margin-top: 20rpx;

			.item {
				line-height: 100rpx;
				text-align: center;
			}
		}
	}
</style>