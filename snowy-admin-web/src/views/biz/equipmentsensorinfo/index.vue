<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="传感器编号" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入传感器编号" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="传感器名称" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入传感器名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="采集时间" name="collectionTime">
						<a-range-picker
							v-model:value="searchFormState.collectionTime"
							value-format="YYYY-MM-DD HH:mm:ss"
							show-time
						/>
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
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
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentSensorInfoAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizEquipmentSensorInfoBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizEquipmentSensorInfo"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentSensorInfoEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['bizEquipmentSensorInfoEdit', 'bizEquipmentSensorInfoDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentSensorInfo(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentSensorInfoDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentsensorinfo">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import bizEquipmentSensorInfoApi from '@/api/biz/bizEquipmentSensorInfoApi'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '传感器编号',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '传感器名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '运行状态',
			dataIndex: 'status',
			align: 'center'
		},
		{
			title: '数值',
			dataIndex: 'value',
			align: 'center'
		},
		{
			title: '数值范围',
			dataIndex: 'valueRange',
			align: 'center'
		},
		{
			title: '采集时间',
			dataIndex: 'collectionTime',
			align: 'center'
		},
		{
			title: '传感器类型',
			dataIndex: 'type',
			align: 'center'
		},
		{
			title: '数据是否异常',
			dataIndex: 'isExcpetion',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizEquipmentSensorInfoEdit', 'bizEquipmentSensorInfoDelete'])) {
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
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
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
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		// collectionTime范围查询条件重载
		if (searchFormParam.collectionTime) {
			searchFormParam.startCollectionTime = searchFormParam.collectionTime[0]
			searchFormParam.endCollectionTime = searchFormParam.collectionTime[1]
			delete searchFormParam.collectionTime
		}
		return bizEquipmentSensorInfoApi
			.bizEquipmentSensorInfoPage(Object.assign(parameter, searchFormParam))
			.then((data) => {
				return data
			})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteBizEquipmentSensorInfo = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizEquipmentSensorInfoApi.bizEquipmentSensorInfoDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizEquipmentSensorInfo = (params) => {
		bizEquipmentSensorInfoApi.bizEquipmentSensorInfoDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
