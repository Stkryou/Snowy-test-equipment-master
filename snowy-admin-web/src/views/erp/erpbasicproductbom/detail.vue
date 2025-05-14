<template>
	<xn-form-container title="详情信息" :width="1200" v-model:open="open" @close="onClose">
		<!--导航按钮-->
		<div class="nav-buttons">
			<a-tabs v-model:activeKey="activeTab" type="card">
				<a-tab-pane key="bom" tab="BOM信息">
					<bomdetail :bomId="formData.id" v-if="activeTab === 'bom'" />
				</a-tab-pane>
				<a-tab-pane key="product" tab="产品信息">
					<productdetail :productId="formData.productId" v-if="activeTab === 'product'" />
				</a-tab-pane>
				<a-tab-pane key="design" tab="方案设计">
					<designdetail :designId="formData.projectDesignId" v-if="activeTab === 'design'" />
				</a-tab-pane>
			</a-tabs>

			<!-- 内容区域 -->
			<!-- 使用新的详情组件 -->
			<component :is="currentComponent" :data="formData" />
		</div>

	</xn-form-container>
</template>

<script setup>
import { ref } from 'vue'
import productdetail from './productdetail.vue' // 产品详情组件
import designdetail from './designdetail.vue' // 方案详情组件
import bomdetail from './bomdetail.vue' //bom详情
import { cloneDeep } from 'lodash-es'

const open = ref(false)
const activeTab = ref('bom') // 默认激活第一个Tab
const formData = ref({}) // 接收主页面传递的数据
const loading = ref(false)

const currentComponent = computed(() => {
	return {
		bom: bomdetail,
		product: productdetail,
		design: designdetail
	}[activeTab.value];
});

// 打开抽屉的方法
const onOpen = (record) => {
	open.value = true
	if (record) {
		let recordData = cloneDeep(record)
		formData.value = Object.assign({}, recordData)
	}
}
// 确保已定义 onClose
const onClose = () => {
	// 关闭逻辑
	open.value = false
}
defineExpose({ onOpen })
</script>
