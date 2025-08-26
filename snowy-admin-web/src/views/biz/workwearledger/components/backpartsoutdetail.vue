<template>
	<div v-if="backpartsout && backpartsout.length > 0">
		<a-table :dataSource="backpartsout" :columns="backpartsoutColumns" :loading="loading" rowKey="id">
			<!-- 自定义单元格渲染 -->
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'specification'">
					{{ record.backParts?.specification }}
				</template>
				<template v-if="column.dataIndex === 'count'">
					{{ record.backParts?.count }}
				</template>
				<template v-if="column.dataIndex === 'outTarget'">
					{{ outTargetMap[record.outTarget] || record.outTarget }}
				</template>
			</template>
		</a-table>
	</div>
</template>

<script setup>
import bizEquipmentBackPartsOutApi from "@/api/biz/bizEquipmentBackPartsOutApi";
//定义映射关系
const outTargetMap = {
  'hidden_trouble': '隐患排除',
  'inspection_repair': '检维修',
  'maintenance': '保养',
  'normal_use': '正常使用',
  'other': '其他用途'
  // 添加其他可能的映射值
}
//列表项
const backpartsoutColumns = [
	{
		title: '出库单编码',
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
		title: '出库目的',
		dataIndex: 'outTarget',
		align: 'center'
	},
	{
		title: '出库数量',
		dataIndex: 'outCount', // 直接使用外层属性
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
		title: '出库人',
		dataIndex: 'outClerkName',
		align: 'center'
	},
	{
		title: '出库时间',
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
