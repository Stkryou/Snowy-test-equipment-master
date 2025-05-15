<template>
	<xn-form-container title="详情信息" :width="1200" v-model:open="open" @close="onClose">
		<!--导航按钮-->
		<!-- 添加顶部按钮组 -->
		<div class="tab-switch-buttons">
			<a-button v-for="(tab, index) in tabs" :key="index" @click="switchTab(tab.key)"
				:class="{ 'active': activeTab === tab.key }">
				{{ tab.name }}
			</a-button>
		</div>
		<!--内容区域-->
		<div>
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

// 定义标签页数据
const tabs = [
	{ key: 'bom', name: 'BOM信息' },
	{ key: 'product', name: '产品信息' },
	{ key: 'design', name: '方案设计' }
];

// 切换标签页方法
const switchTab = (tabKey) => {
	activeTab.value = tabKey;
};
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
