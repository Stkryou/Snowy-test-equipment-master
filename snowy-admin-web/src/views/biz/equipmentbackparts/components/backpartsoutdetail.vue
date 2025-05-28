<template v-if="backpartsout && backpartsout.length > 0">
	<a-table :dataSource="backpartsout" :columns="backpartsoutColumns" />
</template>

<script setup>
import bizEquipmentBackPartsOutApi from "@/api/biz/bizEquipmentBackPartsOutApi";
//列表项
const backpartsoutColumns = [
	{
		title: '备件编码',
		dataIndex: 'number',
		align: 'center'
	},
	{
		title: '备件名称',
		dataIndex: 'name',
		align: 'center'
	},
	{
		title: '型号规格',
		dataIndex: 'specification',
		align: 'center'
	},
	{
		title: '备件数量',
		dataIndex: 'count',
		align: 'center'
	},
	{
		title: '单位',
		dataIndex: 'unit',
		align: 'center'
	},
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
const backpartsout = ref(null)
const loading = ref(false)
const error = ref({})

// 监听数据变化自动获取产品信息
watchEffect(async () => {
	const backId = props.data.id
	const params = {
		"backId": backId
	}

	if (backId && !backpartsout.value) {
		loading.value = true
		try {
			const response = await bizEquipmentBackPartsOutApi.equipmentBackPartsOutPage(params).then(data => {
				return data
			})
			backpartsout.value = response.records
		} catch (err) {
			error.value = '出库记录加载失败'
			console.error('API Error:', err)
		} finally {
			loading.value = false
		}
	}
})
</script>
