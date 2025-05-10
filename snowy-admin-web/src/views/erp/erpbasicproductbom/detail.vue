<template>
	<xn-form-container title="详情信息" :width="1200" v-model:open="open" @close="onClose">
		<a-tabs v-model:activeKey="activeTab" type="card">
			<a-tab-pane key="product" tab="产品信息">
				<productdetail :productId="record.productId" v-if="activeTab === 'product'" />
			</a-tab-pane>
			<a-tab-pane key="design" tab="方案设计">
				<designdetail :designId="record.designId" v-if="activeTab === 'design'" />
			</a-tab-pane>
			<!-- <a-tab-pane key="bom" tab="BOM产品信息">
				<bomdetail :bomId="record.bomId" v-if="activeTab === 'bom'" />
			</a-tab-pane> -->
		</a-tabs>
	</xn-form-container>
</template>

<script setup>
	import { ref } from 'vue'
	import productdetail from './productdetail.vue' // 产品详情组件
	import designdetail from './designdetail.vue' // 方案详情组件

	const open = ref(false)
	const activeTab = ref('product') // 默认激活第一个Tab
	const record = ref({}) // 接收主页面传递的数据

	// 打开抽屉的方法
	const onOpen = (data) => {
		record.value = data
		open.value = true
	}
	// 确保已定义 onClose
	const onClose = () => {
		// 关闭逻辑
		open.value = false
	}
	defineExpose({ onOpen })
</script>
