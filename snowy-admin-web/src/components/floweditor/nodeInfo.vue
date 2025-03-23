<template>
	<xn-form-container title="工艺参数" :width="1200" :visible="visible" :destroy-on-close="true" @close="onClose">
		<a-tabs v-model:activeKey="activeKey">
			<a-tab-pane key="1" tab="设备">
				<a-card title="">
					<template #extra>
						<a-button type="info" @click="clearAllEquipmentData">
							<template #icon><delete-outlined /></template>
							一键清除</a-button>
					</template>
					<a-table ref="tableRef" :columns="EquipmentColumns" :dataSource="equipmentDataSource" bordered
						:row-key="(record) => record.itemId" :pagination="false" :scroll="{ x: 'max-content' }">
						<template #bodyCell="{ column, record, index }">
							<template v-if="column.dataIndex === 'code'">
								<a-input v-model:value="record.code">
									<template #suffix>
										<a-tooltip title="点击查看设备">
											<SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
												@click="editEquipmentId(index)" />
										</a-tooltip>
									</template>
								</a-input>
							</template>

							<template v-if="column.dataIndex === 'remark'">
								<a-input v-model:value="record.remark" style="margin: -5px 0" />
							</template>
							<template v-if="['qty'].includes(column.dataIndex)">
								<a-input-number v-model:value="record.qty" style="margin: -5px 0"
									@blur="changeQty(record)" :precision="0" :min="0" />
							</template>
							<template v-if="column.dataIndex === 'action'">
								<a-space>
									<a-popconfirm title="确定要删除吗？" @confirm="deleteEquipment(index)">
										<DeleteOutlined />
									</a-popconfirm>
								</a-space>
							</template>
						</template>
					</a-table>
					<a-space>
						<a-button type="text" @click="addEquipmentRow">
							<template #icon><plus-circle-outlined /></template>
							添加一行</a-button>
					</a-space>
				</a-card>
			</a-tab-pane>
			<a-tab-pane key="2" tab="物料">
				<a-card title="">
					<template #extra>
						<a-button type="info" @click="clearAllMaterialData">
							<template #icon><delete-outlined /></template>
							一键清除</a-button>
					</template>
					<a-table ref="tableRef" :columns="materialColumns" :dataSource="materialDataSource" bordered
						:row-key="(record) => record.itemId" :pagination="false" :scroll="{ x: 'max-content' }">
						<template #bodyCell="{ column, record, index }">
							<template v-if="column.dataIndex === 'code'">
								<a-input v-model:value="record.code">
									<template #suffix>
										<a-tooltip title="点击查看物料">
											<SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
												@click="editMaterialId(index)" />
										</a-tooltip>
									</template>
								</a-input>
							</template>

							<template v-if="['qty'].includes(column.dataIndex)">
								<a-input-number v-model:value="record.qty" style="margin: -5px 0"
									@blur="changeQty(record)" :precision="0" :min="0" />
							</template>
							<template v-if="column.dataIndex === 'remark'">
								<a-input v-model:value="record.remark" style="margin: -5px 0" />
							</template>

							<template v-if="column.dataIndex === 'action'">
								<a-space>
									<a-popconfirm title="确定要删除吗？" @confirm="deleteMaterial(index)">
										<DeleteOutlined />
									</a-popconfirm>
								</a-space>
							</template>
						</template>
					</a-table>
					<a-space>
						<a-button type="text" @click="addMaterialRow">
							<template #icon><plus-circle-outlined /></template>
							添加一行</a-button>
					</a-space>
				</a-card>
			</a-tab-pane>
		</a-tabs>
		<template #footer>
			<a-button class="xn-mr8" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
	<equipmentForm ref="equipmentFormRef" @successful="getEquipmentData" />
	<materialForm ref="materialFormRef" @successful="getMaterialData" />
</template>

<script setup name="nodeInfo">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import equipmentForm from './equipmentform.vue'
import materialForm from './materialform.vue'
import { message } from "ant-design-vue"
import processFlowRelationApi from '@/api/mes/processflowrelationApi'
// 定义emit事件
const emit = defineEmits({ successful: null })
// 默认是关闭状态
const visible = ref(false)
const formRef = ref()
// 表单数据
const formData = ref({})
const materialFormRef = ref()
const equipmentFormRef = ref()
const equipmentDataSource = ref([])
const materialDataSource = ref([])
const activeKey = ref('1')
const submitLoading = ref(false)
const cellUid = ref('')
// 定义树元素
const treeData = ref([])
// 默认展开的节点(顶级)
const materialColumns = [
	{
		title: '序号',
		dataIndex: 'index',
		width: 60,
		align: 'center',
		customRender: ({ index }) => {
			return index + 1
		}
	},
	{
		title: '物料代码',
		dataIndex: 'code',
		width: 60,
		align: 'center'
	},
	{
		title: '物料名称',
		dataIndex: 'name',
		width: 60,
		align: 'center'
	},
	{
		title: '规格型号',
		dataIndex: 'spec',
		width: 60,
		align: 'center'
	},
	{
		title: '数量',
		dataIndex: 'qty',
		width: 60,
		align: 'center'
	},
	{
		title: '备注',
		dataIndex: 'remark',
		width: 60,
		align: 'center'
	},
	{
		title: '操作',
		dataIndex: 'action',
		width: 60,
		align: 'center'
	}
]
const EquipmentColumns = [
	{
		title: '序号',
		dataIndex: 'index',
		width: 60,
		align: 'center',
		customRender: ({ index }) => {
			return index + 1
		}
	},
	{
		title: '设备代码',
		dataIndex: 'code',
		width: 60,
		align: 'center'
	},
	{
		title: '设备名称',
		dataIndex: 'name',
		width: 60,
		align: 'center'
	},
	{
		title: '规格型号',
		dataIndex: 'spec',
		width: 60,
		align: 'center'
	},
	{
		title: '数量',
		dataIndex: 'qty',
		width: 60,
		align: 'center'
	},
	{
		title: '备注',
		dataIndex: 'remark',
		width: 60,
		align: 'center'
	},
	{
		title: '操作',
		dataIndex: 'action',
		width: 60,
		align: 'center'
	}
]

// 打开抽屉
const showDiag = async (uid) => {
	activeKey.value = '1'
	visible.value = true
	cellUid.value = uid
	let data = await getDetail(uid)
	if (data) {
		materialDataSource.value = data.filter((item) => item.relationType == 1)
		equipmentDataSource.value = data.filter((item) => item.relationType === 0)
	}

}
const getDetail = (flowCellsId) => {
	return processFlowRelationApi.processFlowRelationList({ flowCellsId })
}
// 关闭抽屉
const onClose = () => {
	visible.value = false
	equipmentDataSource.value = [];
	materialDataSource.value = [];
}

// 表单固定label实现
const labelCol = ref({
	style: {
		width: '100px'
	}
})
// 验证并提交数据
const onSubmit = () => {
	const materialData = cloneDeep(materialDataSource.value)
	const equipmentData = cloneDeep(equipmentDataSource.value)
	// if (materialData.length == 0) {
	// 	return message.error('请选择物料')
	// }
	let hasError = false
	console.log('materialData', materialData)
	hasError = materialData?.every((item) => {
		return item.itemId
	})
	if (!hasError) {
		return message.error('物料信息不能为空')
	}
	let hasQty = false
	hasQty = materialData?.every((item) => {
		return item.qty && item.qty > 0
	})
	if (!hasQty) {
		return message.error('请填写领用数量')
	}
	// if (equipmentData.length == 0) {
	// 	return message.error('请选择物料')
	// }
	let hasEquipmentError = false
	hasEquipmentError = equipmentData?.every((item) => {
		return item.itemId
	})
	if (!hasEquipmentError) {
		return message.error('物料信息不能为空')
	}
	let hasEquipmentQty = false
	hasEquipmentQty = equipmentData?.every((item) => {
		return item.qty && item.qty > 0
	})
	if (!hasEquipmentQty) {
		return message.error('请填写领用数量')
	}
	console.log('cellData', cellUid.value)
	materialData?.forEach((item) => {
		item.relationType = 1
		item.flowCellsId = cellUid.value
	})

	equipmentData?.forEach((item) => {
		item.relationType = 0
		item.flowCellsId = cellUid.value
	})
	const data = [...materialData, ...equipmentData]

	submitLoading.value = true


	processFlowRelationApi.processFlowRelationAdd(data).then(() => {
		onClose()

		emit('successful')
	}).finally(() => {
		submitLoading.value = false
	})

}
//删除物料
const deleteEquipment = (key) => {
	equipmentDataSource.value.splice(key, 1)
}
const clearAllEquipmentData = () => {
	equipmentDataSource.value = []
}
//选择物料
const editEquipmentId = (index) => {
	equipmentFormRef.value.onOpen(true)
}
// 添加一行
const addEquipmentRow = () => {
	let row = {
		code: '',
		name: '',
		spec: '',
		remark: '',
		qty: '',
	}
	equipmentDataSource.value.push(row)
}
const getEquipmentData = (val) => {
	let arr = []
	// 过滤数组重复数据
	val.forEach((item) => {
		if (!equipmentDataSource.value.some((i) => i.itemId === item.itemId)) {
			arr.push(item)
		}
	})
	equipmentDataSource.value.splice(equipmentDataSource.value.length - 1, arr.length, ...arr)
}
//删除
const deleteMaterial = (key) => {
	materialDataSource.value.splice(key, 1)
}
const clearAllMaterialData = () => {
	materialDataSource.value = []
}
//选择物料
const editMaterialId = (index) => {
	materialFormRef.value.onOpen(true)
}
// 添加一行
const addMaterialRow = () => {
	let row = {
		code: '',
		name: '',
		spec: '',
		remark: '',
		qty: '',
	}
	materialDataSource.value.push(row)
}
const getMaterialData = (val) => {
	console.log('val', val)
	let arr = []
	// 过滤数组重复数据
	val.forEach((item) => {
		if (!materialDataSource.value.some((i) => i.itemId === item.itemId)) {
			arr.push(item)
		}
	})
	console.log('arr', arr)
	materialDataSource.value.splice(materialDataSource.value.length - 1, arr.length, ...arr)
}
//更改领用数量
const changeQty = (record) => {
	if (!record.code) {
		record.qty = ''
		return message.error('请先选择物料')
	}
}
// 调用这个函数将子组件的一些数据和方法暴露出去
defineExpose({
	showDiag
})
</script>
