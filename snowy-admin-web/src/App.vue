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
    <div class="float-button" @click="$router.push('/system/im')" style="border-radius: 10px 0 0 0; ">
		 <CommentOutlined style="font-size:20px;" />
		 <span class="float-text">企讯通</span>
	</div>
	<div class="float-button"  @click="openNewWindow">
		<svg t="1753433423196" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="9020" width="20" height="20">
			<path d="M196.437333 627.456c0 77.226667-34.432 139.818667-76.885333 139.818667S42.666667 704.682667 42.666667 627.456c0-77.184 34.432-139.776 76.885333-139.776s76.885333 62.592 76.885333 139.776z" fill="#0F62FE" p-id="9021"></path>
			<path d="M769.536 627.456c0 77.226667 37.546667 139.818667 83.882667 139.818667 46.336 0 83.882667-62.592 83.882666-139.818667 0-77.184-37.546667-139.776-83.882666-139.776-46.336 0-83.882667 62.592-83.882667 139.776z" fill="#0F62FE" p-id="9022"></path>
			<path d="M881.365333 622.677333c0 198.101333-175.232 358.656-391.381333 358.656-216.192 0-391.424-160.554667-391.424-358.656 0-198.058667 175.232-358.656 391.424-358.656 216.149333 0 391.381333 160.597333 391.381333 358.656z" fill="#E6EEFF" p-id="9023"></path>
			<path d="M210.389333 574.464a170.666667 170.666667 0 0 1 170.666667-170.666667h217.813333a170.666667 170.666667 0 0 1 170.666667 170.666667v105.984a170.666667 170.666667 0 0 1-170.666667 170.666667H381.056a170.666667 170.666667 0 0 1-170.666667-170.666667v-105.984z" fill="#000F25" p-id="9024"></path>
			<path d="M343.04 446.805333c7.850667-3.370667 5.589333-12.16-2.602667-9.898666a140.074667 140.074667 0 0 0-96.938666 96.896c-2.261333 8.234667 6.570667 10.496 9.898666 2.645333a170.666667 170.666667 0 0 1 89.642667-89.6z" fill="#153245" p-id="9025"></path><path d="M397.269333 587.946667a16.128 16.128 0 1 1 32.256 0v80.554666a16.128 16.128 0 1 1-32.256 0V587.946667zM558.506667 587.946667a16.128 16.128 0 0 1 32.256 0v80.554666c-0.042667 8.917333-7.253333 16.128-16.213334 16.128a16.128 16.128 0 0 1-16.085333-16.128V587.946667zM631.04 620.16a16.128 16.128 0 0 1 32.256 0v32.256a16.128 16.128 0 1 1-32.256 0v-32.256zM316.672 620.16a16.128 16.128 0 1 1 32.256 0v32.256a16.128 16.128 0 1 1-32.256 0v-32.256zM477.866667 555.690667a16.128 16.128 0 1 1 32.256 0v145.066666a16.128 16.128 0 1 1-32.256 0v-145.066666z" fill="#96FFFE" p-id="9026"></path>
			<path d="M506.581333 195.498667a56.448 56.448 0 1 0-32.213333 0.64v67.882666h32.213333V195.498667z" fill="#0F62FE" p-id="9027"></path><path d="M327.338667 362.88l45.568-24.32c8.874667-4.693333 3.669333-18.218667-6.101334-15.786667l-44.586666 11.136-28.501334 12.672A271.36 271.36 0 0 0 154.453333 487.68l-7.253333 21.674667c-2.986667 9.045333 9.386667 14.933333 14.506667 6.869333 41.045333-64.512 98.133333-117.333333 165.589333-153.344z" fill="#FFFFFF" fill-opacity=".6" p-id="9028"></path>
		</svg>
		 <span class="float-text">AI客服</span> 
	</div>
	<div class="float-button">
		<a-tooltip placement="leftBottom" color="#4096ff" :title="`销售电话:${tel}`">
     <PhoneOutlined style="font-size:20px;margin-left:15px;"/>
		 <span class="float-text" style="margin-left:2px;">联系销售</span> 
  </a-tooltip>	
	</div>
	<div class="float-button"  @click="$router.push('/biz/aftersalesworkorder')" style="border-radius: 0 0 0 10px; ">
		 <FormOutlined style="font-size:20px;"/>
		 <span class="float-text">反馈</span> 
	</div>
	</div>
	<div class="iframe-modal" v-if="isOpen">
		<div class="modal-header">
			<button class="close-btn" @click="closeModal">×</button>
		</div>
		<iframe :src="url" class="iframe-content" allow="camera;microphone"></iframe>
  </div>
</template>

<script setup name="App">
	import i18n from '@/locales'
	import { globalStore } from '@/store'
  import { theme } from 'ant-design-vue'
	import tool from '@/utils/tool'
  import router from '@/router'
	
  const tel = ref('')
  const isOpen = ref(false);
  tel.value = tool.dictTypeData('FLOATING_ICON', 'TEL')
	const url = ref('')
	const openNewWindow = () => {
		isOpen.value = true;
    url.value = tool.dictTypeData('FLOATING_ICON', 'AI _CUSTOMER_SERVICE')
	}
	// 关闭模态框
	const closeModal = () => {
		isOpen.value = false;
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
	background-color: #1677ff;
  color: white;
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
}

.float-button i {
  font-size: 20px;
  margin-bottom: 3px;
}

/* 浮窗容器 */
.iframe-modal {
  position: fixed;
  bottom: 60px;
  right: 60px;
  width: 30%;
  max-width: 900px;
  height: 70vh;
  background: white;
  border-radius: 8px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
  z-index: 101;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

/* 浮窗头部 */
.modal-header {
  padding: 8px 8px;
  display: flex;
	flex-direction: row-reverse; 
}
.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #6c757d;
  padding: 0 8px;
  line-height: 1;
}

.close-btn:hover {
  color: #495057;
}

/* iframe 内容 */
.iframe-content {
  flex: 1;
  width: 100%;
  border: none;
	margin-top:0px;
}
</style>
