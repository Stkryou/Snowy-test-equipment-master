<template>
	<div class="header-title">
		<div class="header-left-space" v-if="hasPerm('LOGOSHOW')">
			<img
				v-if="leftLogo"
				style="max-height: 50px; max-width: 180px; height: auto; width: auto"
				class="header-title-left"
				:src="leftLogo"
				alt="logo"
			/>
		</div>
		<div class="title" v-html="screenName"></div>
		<div class="header-title-right" v-if="hasPerm('LOGOSHOW')">
			<img
				v-if="rightLogo"
				style="max-height: 50px; max-width: 180px; height: auto; width: auto"
				class="header-title-right"
				:src="rightLogo"
				alt="logo"
			/>
			<span>{{ currentTime }}</span>
		</div>
	</div>
</template>
<script setup>
	import { ref, onMounted, onUnmounted } from 'vue'
	import dayjs from 'dayjs'
	import tool from '@/utils/tool'
	import configApi from '@/api/dev/configApi'

	const userInfo = tool.data.get('USER_INFO')
	const currentTime = ref(dayjs().format('YYYY-MM-DD HH:mm:ss'))
	const leftLogo = ref('')
	const rightLogo = ref('')
	const screenName = ref('数字化平台')

	let timer = null

	const updateTime = () => {
		currentTime.value = dayjs().format('YYYY-MM-DD HH:mm:ss')
	}

	// 获取大屏配置
	const getScreenConfig = async () => {
		try {
			const data = await configApi.configList({ category: 'SYS_SCREEN' })
			if (data?.length) {
				const configMap = new Map(data.map((item) => [item.configKey, item.configValue]))
				leftLogo.value = configMap.get('SNOWY_SCREENLEFT_LOGO') || ''
				rightLogo.value = configMap.get('SNOWY_SCREENRIGHT_LOGO') || ''
				screenName.value = configMap.get('SNOWY_SCREEN_NAME') || '数字化平台'
			}
		} catch (error) {
			console.error('获取大屏配置失败:', error)
		}
	}

	onMounted(() => {
		timer = setInterval(updateTime, 1000)
		getScreenConfig()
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
		}

		.title {
			font-size: 24px;
			position: absolute;
			left: 50%;
			transform: translateX(-50%);
			text-align: center;
			width: 100%;
		}

		.header-title-right {
			width: 300px;
			text-align: right;
		}
	}
</style>
