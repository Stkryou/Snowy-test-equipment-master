<template>
	<a-tabs v-model:activeKey="activeKey" tab-position="left">
		<a-tab-pane key="aliPay" tab="支付宝">
			<ali-Pay-Form />
		</a-tab-pane>
		<a-tab-pane key="wxPay" tab="微信">
			<wx-Pay-Form />
		</a-tab-pane>
	</a-tabs>
</template>

<script setup name="payConfig">
	import AliPayForm from './aliPayForm.vue'
	import WxPayForm from './wxPayForm.vue'
	const activeKey = ref('aliPay')
</script>
