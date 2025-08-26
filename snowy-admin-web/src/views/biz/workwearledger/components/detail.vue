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
import backpartsdetail from './backpartsdetail.vue' // 备品备件详情
import backpartsindetail from './backpartsindetail.vue' // 入库记录
import backpartsoutdetail from './backpartsoutdetail.vue' //出口记录
import { cloneDeep } from 'lodash-es'

const open = ref(false)
const activeTab = ref('backparts') // 默认激活第一个Tab
const formData = ref({}) // 接收主页面传递的数据
const loading = ref(false)

// 定义标签页数据
const tabs = [
	{ key: 'backparts', name: '备品备件信息' },
	{ key: 'backpartsin', name: '入库记录' },
	{ key: 'backpartsout', name: '出库记录' }
];

// 切换标签页方法
const switchTab = (tabKey) => {
	activeTab.value = tabKey;
};
const currentComponent = computed(() => {
	return {
		backparts: backpartsdetail,
		backpartsin: backpartsindetail,
		backpartsout: backpartsoutdetail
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
