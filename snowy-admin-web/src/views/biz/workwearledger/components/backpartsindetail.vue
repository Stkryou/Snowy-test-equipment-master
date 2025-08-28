<template>
	<div v-if="backpartsin && backpartsin.length > 0">
		<a-table :dataSource="backpartsin" :columns="backpartsinColumns" :loading="loading" rowKey="id">
			<!-- 自定义单元格渲染 -->
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'specification'">
					{{ record.backParts?.specification }}
				</template>
				<template v-if="column.dataIndex === 'count'">
					{{ record.backParts?.count }}
				</template>
			</template>
		</a-table>
	</div>
</template>

<script setup>
import bizEquipmentBackPartsInApi from "@/api/biz/bizEquipmentBackPartsInApi";

//列表项
const backpartsinColumns = [
	{
		title: '入库单编码',
		dataIndex: 'number',
		align: 'center'
	},
	{
		title: '备件编码',
		dataIndex: ['backParts', 'number'], // 使用数组格式访问嵌套属性
		align: 'center'
	},
	{
		title: '备件名称',
		dataIndex: ['backParts', 'name'],
		align: 'center'
	},
	{
		title: '型号规格',
		dataIndex: ['backParts', 'specification'], // 通过插槽自定义渲染
		align: 'center'
	},
	{
		title: '入库数量',
		dataIndex: 'inCount',
		align: 'center'
	},
	// {
	// 	title: '出库后库存数量',
	// 	dataIndex: ['backParts', 'count'], // 通过插槽自定义渲染
	// 	align: 'center'
	// },
	{
		title: '单位',
		dataIndex: ['backParts', 'unit'],
		align: 'center'
	},
	{
		title: '入库人',
		dataIndex: 'receivingClerkName',
		align: 'center'
	},
	{
		title: '入库时间',
		dataIndex: 'createTime',
		align: 'center'
	},
	{
		title: '备注',
		dataIndex: 'remark',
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
const backpartsin = ref(null)
const loading = ref(false)
const error = ref({})

// 监听数据变化自动获取产品信息
watchEffect(async () => {
	const backId = props.data.id
	const params = {
		"backId": backId
	}

	if (backId && !backpartsin.value) {
		loading.value = true
		try {
			const response = await bizEquipmentBackPartsInApi.equipmentBackPartsInPage(params).then(data => {
				return data
			})
			backpartsin.value = response.records
		} catch (err) {
			error.value = '入库记录加载失败'
			console.error('API Error:', err)
		} finally {
			loading.value = false
		}
	}
})
</script>
