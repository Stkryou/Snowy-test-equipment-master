<template>
	<div class="header-title">
		<div class="header-left-space">
			<img
				style="width: 180px; height: auto"
				class="header-title-left"
				src="../../../../assets/images/flw/ltlogo.jpg"
				alt="logo"
			/>
		</div>
		<span class="title">数字化平台</span>
		<div class="header-title-right">
			<span>{{ currentTime }}</span>
		</div>
	</div>
</template>
<script setup>
	import { ref, onMounted, onUnmounted } from 'vue'
	import dayjs from 'dayjs'
	import tool from '@/utils/tool'

	const userInfo = tool.data.get('USER_INFO')
	const currentTime = ref(dayjs().format('YYYY-MM-DD HH:mm:ss'))

	let timer = null

	const updateTime = () => {
		currentTime.value = dayjs().format('YYYY-MM-DD HH:mm:ss')
	}

	onMounted(() => {
		timer = setInterval(updateTime, 1000)
	})

	onUnmounted(() => {
		if (timer) {
			clearInterval(timer)
		}
	})
</script>
<style scoped lang="less">
	.header-title {
		color: #ffffff;
		width: 100%;
		height: 60px;
		background-color: #021722;
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 0 60px 0 20px;
		box-sizing: border-box;
		background-image: url('/img/top1.png');
		background-size: 100% 120%;

		.header-left-space {
			width: 150px; /* 设置宽度与右侧时间显示区域相近 */
		}

		.header-title-left {
			color: #10ffe2;
			box-shadow: 0px 0px 2px 3px rgba(24, 8, 217, 1);
		}

		.title {
			font-size: 24px;
			position: absolute;
			left: 50%;
			transform: translateX(-50%);
		}

		.header-title-right {
			width: 150px;
			text-align: right;
		}
	}
</style>
