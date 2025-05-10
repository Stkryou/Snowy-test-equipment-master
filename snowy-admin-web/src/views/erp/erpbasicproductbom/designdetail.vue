<template>
	<xn-form-container
		title="方案设计"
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

<script setup name="erpBasicDesignForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import erpBasicProjectDesignApi from '@/api/erp/erpBasicProjectDesignApi'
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
			title: '方案名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '选择报价单ID',
			dataIndex: 'quotationId',
			align: 'center'
		},
		{
			title: '设计完工需求日期',
			dataIndex: 'designCompletionDate',
			align: 'center'
		},
		{
			title: '所属部门ID',
			dataIndex: 'department',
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
	const getResultList = (designId) => {
		erpBasicProjectDesignApi
			.erpBasicProjectDesignDetail({ id: designId }) // 调用产品详情接口
			.then((res) => {
				pointList.value = [res] // 注意：这里返回的是单个产品，用数组包裹以适配表格
			})
			.catch((err) => {
				console.error('获取方案详情失败:', err)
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
