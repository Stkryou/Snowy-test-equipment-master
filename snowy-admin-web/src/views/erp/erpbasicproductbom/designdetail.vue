<template v-if="design && design.length > 0">
	<a-table :dataSource="design" :columns="designColumns" />
</template>

<script setup>
import erpBasicProjectDesignApi from "@/api/erp/erpBasicProjectDesignApi";

//列表项
const designColumns = [
	{ title: '方案设计ID', dataIndex: 'id' },
	{ title: '方案设计名称', dataIndex: 'name' },
	{ title: '报价单', dataIndex: 'quotationId' }
]

const props = defineProps({
	data: {
		type: Object,
		default: () => ({})
	},
	title: {
		type: String,
		default: '详情'
	},
	minHeight: {
		type: String,
		default: '400px'
	},
	shouldRender: {
		type: Boolean,
		default: true
	}
});

// 响应式数据
const design = ref(null)
const loading = ref(false)
const error = ref({})

// 监听数据变化自动获取产品信息
watchEffect(async () => {
	const projectDesignName = props.data.projectDesignName
	const params = {
		"name": projectDesignName
	}

	if (projectDesignName && !design.value) {
		loading.value = true
		try {
			const response = await erpBasicProjectDesignApi.erpBasicProjectDesignPage(params).then(data => {
				return data
			})
			design.value = response.records
		} catch (err) {
			error.value = '方案设计信息加载失败'
			console.error('API Error:', err)
		} finally {
			loading.value = false
		}
	}
})
</script>
