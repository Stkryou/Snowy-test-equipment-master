<template>
	<div class="header-title">
		<div class="header-left-space">
			<img
				style="width: 180px; height: auto; border: none; outline: none; box-shadow: none"
				class="header-title-left"
				src="../../../../assets/images/flw/ltlogo.jpg"
				alt="logo"
			/>
		</div>
		<span class="title"
			>榆林市府谷县宇超煤电化有限责任公司 <br />
			数字化转型平台</span
		>
		<div class="header-title-right">
			<img style="width: 64px; height: auto" src="../../../../assets/images/flw/yclogo.png" alt="logo" />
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
		justify-content: space-between;
		align-items: center;
		padding: 0 60px 0 20px;
		box-sizing: border-box;
		background-image: url('/img/top1.png');
		background-size: 100% 120%;

		.header-left-space {
			width: 150px; /* 设置宽度与右侧时间显示区域相近 */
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
			text-align: center;
			display: block;
		}

		.header-title-right {
			width: 260px;
			text-align: right;
		}
	}
</style>
