<template>
	<xn-form-container
		title="产品信息"
		:width="1200"
		:body-style="{ height: '350px', padding: '16px', overflow: 'auto' }"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<!-- <div class="form-title">计划名称：{{ formData.scheduleName }}</div> -->
		<a-table ref="tableRef" :columns="columns" :dataSource="pointList" bordered>
			<template #bodyCell="{ column, record }">
				<!-- <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template> -->
				<template v-if="column.dataIndex === 'pointResult'">
					<span v-if="record.pointResult === 0">正常</span>
					<span v-if="record.pointResult > 1">异常项{{ record.pointResult }}</span>
				</template>
				<template v-if="column.dataIndex === 'operation'">
					<a-button type="link" @click="taskRef.onOpen(record)">查看巡检明细</a-button>
				</template>
			</template>
		</a-table>
		<taskForm ref="taskRef" @successful="getResultList(formData.id)" />
	</xn-form-container>
</template>

<script setup name="erpBasicProductForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import erpBasicProductApi from '@/api/erp/erpBasicProductApi'
	import taskForm from './productdetail.vue'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const taskRef = ref()
	const tableRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const pointList = ref([])
	const columns = [
		{
			title: '产品编码',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '产品属性',
			dataIndex: 'attribute',
			align: 'center'
		},
		{
			title: '产品类型',
			dataIndex: 'type',
			align: 'center'
		},
		{
			title: '产品名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '品牌',
			dataIndex: 'brand',
			align: 'center'
		},
		{
			title: '规格型号',
			dataIndex: 'specification',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'unit',
			align: 'center'
		},
		{
			title: '方案设计',
			dataIndex: 'projectDesignName',
			align: 'center'
		},
		{
			title: '获取方式',
			dataIndex: 'gainWay',
			align: 'center'
		},
		{
			title: '成本（单价/元）',
			dataIndex: 'cost',
			align: 'center'
		},
		{
			title: '标准售价（含税）',
			dataIndex: 'price',
			align: 'center'
		},
		{
			title: '产品权限',
			dataIndex: 'productPermission',
			align: 'center'
		},
		{
			title: '当前库存数',
			dataIndex: 'quantity',
			align: 'center'
		},
		{
			title: '可用库存数',
			dataIndex: 'enableQuantity',
			align: 'center'
		},
		{
			title: '产品备注',
			dataIndex: 'remark',
			align: 'center'
		},
		{
			title: '产品图片',
			dataIndex: 'productImg',
			align: 'center'
		}
	]

	// 打开抽屉
	// const onOpen = (record) => {
	// 	open.value = true
	// 	if (record) {
	// 		let recordData = cloneDeep(record)
	// 		formData.value = Object.assign({}, recordData)
	// 		console.log(formData.value)
	// 		if (formData.value.id) {
	// 			getResultList(formData.value.id)
	// 		}
	// 	}
	// }
	const onOpen = (id) => {
		open.value = true
		if (id) {
			getResultList(id)
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 默认要校验的
	const formRules = {}
	// 通过接口获取产品信息
	// const getResultList = (value) => {
	// 	erpBasicProductBomApi.erpBasicProductBomDetail({ id: value }).then((res) => {
	// 		console.log(res, 'res')
	// 		pointList.value = res
	// 	})
	// }
	const getResultList = (productId) => {
		erpBasicProductApi
			.erpBasicProductDetail({ id: productId }) // 调用产品详情接口
			.then((res) => {
				pointList.value = [res] // 注意：这里返回的是单个产品，用数组包裹以适配表格
			})
			.catch((err) => {
				console.error('获取产品详情失败:', err)
			})
	}
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>

<style lang="less" scoped>
	.form-title {
		margin-bottom: 20px;
	}
</style>
