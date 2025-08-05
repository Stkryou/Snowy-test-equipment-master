<template>
	<!-- 放在根组件或任意需要IM功能的页面 -->
	<div style="display: flex; align-items: center; gap: 8px">
		<span style="font-size: 14px; color: #333">通讯录：</span>
		<snowy-im :baseRequest="baseRequest" :config="config" />
	</div>
</template>

<script setup name="im">
	// 必须提供的参数
	import { baseRequest } from '@/utils/request'
		import config from '@/config/index'
		import { SnowyIm } from '@/components/XnIm/index'

	// IM专用配置（合并全局配置）
	// const imConfig = {
	// 	...config,
	// 	im: {
	// 		wsUrl: 'wss://localhost:82/im', // WebSocket地址
	// 		showNotification: true, // 是否显示桌面通知
	// 		messageHistoryCount: 100, // 历史消息加载数量
	// 		uploadUrl: '/api/upload' // 文件上传接口
	// 	}
	// }
</script>
