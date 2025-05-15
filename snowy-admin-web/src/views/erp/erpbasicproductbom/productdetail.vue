<template v-if="product && product.length > 0">
	<a-table :dataSource="product" :columns="productColumns" />
  </template>

<script setup>
import erpBasicProductApi from "@/api/erp/erpBasicProductApi";

//列表项
const productColumns = [
  { title: '产品ID', dataIndex: 'id' },
  { title: '产品名称', dataIndex: 'name' },
  { title: '产品编码', dataIndex: 'number' }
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
const product = ref(null)
const loading = ref(false)
const error = ref({})

// 监听数据变化自动获取产品信息
watchEffect(async () => {
	const productNumber = props.data.productNumber
	const params = {
		"number": productNumber
	}

	if (productNumber && !product.value) {
		loading.value = true
		try {
			const response = await erpBasicProductApi.erpBasicProductPage(params).then(data => {
				return data
			})
			product.value = response.records
		} catch (err) {
			error.value = '产品信息加载失败'
			console.error('API Error:', err)
		} finally {
			loading.value = false
		}
	}
})
</script>
