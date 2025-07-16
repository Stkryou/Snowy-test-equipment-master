<template>
	<a-card :bordered="false">
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
			:row-selection="options.rowSelection"
		>
			<template #operator class="table-operator">
				<a-space>
					<a-button type="primary" @click="formRef.onOpen(addTransfer)">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchEquipmentTransfer"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('equipmentTransferEdit')">编辑</a>
						<a-divider type="vertical" v-if="hasPerm(['equipmentTransferEdit', 'equipmentTransferDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteEquipmentTransfer(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('equipmentTransferDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="transferform">
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import equipmentTransferApi from '@/api/biz/equipmentTransferApi'

	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }

	const props = defineProps({
		equipmentInfo: {
			type: Object,
			default: () => ({})
		}
	})

	const addTransfer = ref({
		equipmentId: props.equipmentInfo.id,
		equipmentNumber: props.equipmentInfo.equipmentNumber,
		equipmentName: props.equipmentInfo.equipmentName,
		laibelDeptFrom: props.equipmentInfo.equipmentLaibelDept
	})

	const columns = [
		{
			title: '设备编码',
			dataIndex: 'equipmentNumber',
			align: 'center'
		},
		{
			title: '设备名称',
			dataIndex: 'equipmentName',
			align: 'center'
		},
		{
			title: '设备原责任部门',
			dataIndex: 'laibelDeptFrom',
			align: 'center'
		},
		{
			title: '设备现责任部门',
			dataIndex: 'laibelDeptTo',
			align: 'center'
		},
		{
			title: '设备调拨时间',
			dataIndex: 'transferTime',
			align: 'center'
		}
	]

	// 操作栏通过权限判断是否显示
	if (hasPerm(['equipmentTransferEdit', 'equipmentTransferDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '150px'
		})
	}

	const selectedRowKeys = ref([])

	// 列表选择配置
	const options = {
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		},
		rowSelection: {
			onChange: (selectedRowKey, selectedRows) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}

	const loadData = (parameter) => {
		let params = {
			equipmentId: props.equipmentInfo.id,
			...parameter
		}
		return equipmentTransferApi.equipmentTransferPage(params).then((data) => {
			return data
		})
	}

	// 删除
	const deleteEquipmentTransfer = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		equipmentTransferApi.equipmentTransferDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}

	// 批量删除
	const deleteBatchEquipmentTransfer = (params) => {
		equipmentTransferApi.equipmentTransferDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
