<template>
	<div class="header-title">
		<div class="header-left-space"></div>
		<span class="title">OA系统流程分析看板</span>
		<div class="header-title-right">
			<span>{{ dayjs().format('YYYY-MM-DD HH:mm:ss') }}</span>
		</div>
	</div>
</template>
<script setup>
	import dayjs from 'dayjs'
	import tool from '@/utils/tool'
	const userInfo = tool.data.get('USER_INFO')
</script>
<style scoped lang="less">
	.header-title {
		color: #ffffff;
		width: 100%;
		height: 60px;
		background-color: #021722;
		display: flex;
		align-items: center;
		justify-content: space-between;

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
