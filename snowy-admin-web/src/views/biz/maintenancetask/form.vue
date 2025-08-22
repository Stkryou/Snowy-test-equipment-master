<template>
	<xn-form-container title="保养执行" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<div class="form-title">计划名称：{{ formData.scheduleName }}</div>
		<a-table ref="tableRef" :columns="columns" :dataSource="pointList" bordered>
			<template #bodyCell="{ column, record, index, text }">
				<template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
				<template v-if="column.dataIndex === 'inspectionTime'">
					<a-tag :color="text ? 'blue' : 'red'">{{ text ? '已检' : '未检' }}</a-tag>
				</template>
				<template v-if="column.dataIndex === 'pointResult'">
					<span v-if="record.pointResult === 0">正常</span>
					<span v-if="record.pointResult > 1">异常项{{ record.pointResult }}</span>
				</template>
				<template v-if="column.dataIndex === 'operation'">
					<a-popconfirm title="确定要保养该设备吗？" @confirm="maintain(record)">
						<a-button type="link" size="small">保养</a-button>
					</a-popconfirm>
					<!-- <a-button type="link" @click="taskRef.onOpen(record)">保养</a-button> -->
				</template>
			</template>
		</a-table>
		<taskForm ref="taskRef" @successful="getResultList(formData.id)" />
	</xn-form-container>
</template>

<script setup name="bizEquipmentInspectionTaskForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
	import taskForm from './taskform.vue'
	import bizEquipmentResultApi from '@/api/biz/bizEquipmentResultApi'
	import { message } from 'ant-design-vue'
    import dayjs from 'dayjs'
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
			title: '序号',
			dataIndex: 'code',
			align: 'center'
		},
		{
			title: '设备名称',
			dataIndex: 'equipmentIdName',
			align: 'center'
		},
		{
			title: '状态',
			dataIndex: 'inspectionTime',
			align: 'center'
		},

		//  {
		//     title:'保养人',
		//     dataIndex:'updateUserName',
		//     align:'center',
		//        customRender:({record,text})=>{
		//         let recordData = cloneDeep(record)
		//         let value=recordData.updateUserName||recordData.createUserName

		//         return value
		//     }
		// },
		// {
		//     title:'保养时间',
		//     dataIndex:'updateTime',
		//     align:'center',
		//     customRender:({record,text})=>{
		//         let recordData = cloneDeep(record)
		//         let value=recordData.updateTime||recordData.createTime

		//         return value
		//     }
		// },
		// {
		//     title:'保养结果',
		//     dataIndex:'pointResult',
		//     align:'center',
		// },
		// {
		//     title:'巡检方式',
		//     dataIndex:'inspectionMethod',
		//     align:'center',
		// },
		{
			title: '操作',
			dataIndex: 'operation',
			align: 'center'
		}
	]

	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
			console.log(formData.value)
			if (formData.value.id) {
				getResultList(formData.value.id)
			}
		}
	}
	// 关闭抽屉
	const onClose = () => {
		// formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 默认要校验的
	const formRules = {}
	// 通过任务获取设备点
	const getResultList = (value) => {
		bizEquipmentResultApi.bizEquipmentResultList({ taskId: value }).then((res) => {
			console.log(res, 'res')
			pointList.value = res
		})
	}
	const maintain = (record) => {
		console.log(record)
		if (record.inspectionTime) {
			return message.error('该设备已经完成保养')
		} else {
			const parameter = {
				id: record.id,
				inspectionTime: dayjs().format('YYYY-MM-DD HH:mm:ss'),
				pointResult: 1
			}
			bizEquipmentResultApi.bizEquipmentResultSubmitForm(parameter, true).then((res) => {
				getResultList(formData.value.id)
			})
		}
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
