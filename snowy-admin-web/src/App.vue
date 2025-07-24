<template>
	<a-config-provider
		:locale="locale"
		:theme="{
			algorithm: store.theme === 'realDark' ? theme.darkAlgorithm : theme.defaultAlgorithm,
			token: {
				colorPrimary: `${store.themeColor}`,
				borderRadius: roundedCornerStyleOpen ? 6 : 2
			}
		}"
	>
		<a-watermark
			:content="loginUserWatermarkOpen && userInfo ? [userInfo.name, userInfo.account] : undefined"
			class="admin-ui-main"
		>
			<router-view />
		</a-watermark>
	</a-config-provider>
	<div class="admin-dialog" @click="$router.push('/im')">
		<!-- <a-button class="admin-im" type="link">客服助手</a-button> -->
		 <CommentOutlined />
	</div>
	<div class="admin-dialog2" @click="openServiceModal">
		 <AndroidOutlined/> 
	</div>
	<a-modal
			v-model:visible="serviceVisible"
			width="540px"
			:footer="null"
			@cancel="handleCancel">
			<iframe 
				:src="externalUrl"
				frameborder="0"
				allowfullscreen
				class="iframe-content"
			></iframe>
		</a-modal>
	
</template>

<script setup name="App">
	import i18n from '@/locales'
	import { globalStore } from '@/store'
	import { theme } from 'ant-design-vue'
  import router from '@/router'
	const serviceVisible = ref(false);
  const externalUrl = ref('http://1.95.83.9:48168/ai/app/guest/AI001'); // 替换为你的外链

	const openServiceModal = () => {
		serviceVisible.value = true;
	};
	
	const store = globalStore()
	store.initTheme()
	const locale = i18n.global.messages.value[i18n.global.locale.value].lang
	// 获取用户信息
	const userInfo = computed(() => {
		return store.userInfo
	})
	// 水印开关
	const loginUserWatermarkOpen = computed(() => {
		return store.loginUserWatermarkOpen
	})
	// 圆角风格
	const roundedCornerStyleOpen = computed(() => {
		return store.roundedCornerStyleOpen
	})
</script>
<style lang="less" scoped>
// .admin-im{
// 	position: fixed;
// 	right: -20px;
// 	bottom: 50%;
// }

.admin-dialog{
	position: fixed;
	right: 20px;
	bottom: 80px;
	z-index: 9999;
	display: flex;
	align-items: center;
	justify-content: center;
	width: 50px;
	height: 50px;
	border-radius: 50%;
	background-color: #fff;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
	cursor: pointer;
	transition: background-color 0.3s ease;
	font-size:30px;

	&:hover {
		background-color: #f0f0f0;
	}
}
 .admin-dialog2{
	position: fixed;
	right: 20px;
	bottom: 20px;
	z-index: 9999;
	display: flex;
	align-items: center;
	justify-content: center;
	width: 50px;
	height: 50px;
	border-radius: 50%;
	background-color: #fff;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
	cursor: pointer;
	transition: background-color 0.3s ease;
	font-size:30px;

	&:hover {
		background-color: #f0f0f0;
	}
}
.iframe-content {
		width: 500px;
		height: 600px;
		border: 1px solid #f0f0f0;
		border-radius: 4px;
		margin-top:20px;
	}
</style>
