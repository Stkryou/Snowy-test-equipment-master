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
	<div class="admin-float-buttons">
    <div class="float-button" @click="$router.push('/im')" style="border-radius: 10px 0 0 0; ">
		 <CommentOutlined style="font-size:20px;" />
		 <span class="float-text">企讯通</span>
	</div>
	<div class="float-button" @click="openServiceModal">
		 <AndroidOutlined style="font-size:20px;" />
		 <span class="float-text">AI客服</span> 
	</div>
	<div class="float-button">
		<a-tooltip placement="leftBottom" color="#4096ff" title="销售电话:13568260788">
     <PhoneOutlined style="font-size:20px;margin-left:15px;"/>
		 <span class="float-text" style="margin-left:2px;">联系销售</span> 
  </a-tooltip>	
	</div>
	<div class="float-button"  @click="$router.push('/biz/aftersalesworkorder')" style="border-radius: 0 0 0 10px; ">
		 <FormOutlined style="font-size:20px;"/>
		 <span class="float-text">反馈</span> 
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
	</div>
	
	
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
.admin-float-buttons{
	position: fixed;
  right: 0px;
  bottom: 20px;
  display: flex;
  flex-direction: column;
  z-index: 1000;
  transition: all 0.3s ease;
}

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
.iframe-content {
		width: 500px;
		height: 600px;
		border: 1px solid #f0f0f0;
		border-radius: 4px;
		margin-top:20px;
	}
	.float-button {
  width: 50px;
  height: 70px;
	color: #333;
	background-color: #fff;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
	cursor: pointer;
	transition: background-color 0.3s ease;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;

	.float-text{
		font-size:11px;
		display: inline-block;
		margin-top:4px;
	}
}

.float-button:hover {
  //background: #e43130;
	background-color: #1677ff;
  color: white;
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
}

.float-button i {
  font-size: 20px;
  margin-bottom: 3px;
}

</style>
