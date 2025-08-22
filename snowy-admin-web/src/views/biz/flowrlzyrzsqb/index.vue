<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="工种" name="gz">
						<a-input v-model:value="searchFormState.gz" placeholder="请输入工种" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="姓名" name="xm">
						<a-input v-model:value="searchFormState.xm" placeholder="请输入姓名" />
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
					<a-button type="primary" @click="rszqFlowSend()">
						<template #icon><plus-outlined /></template>
						发起入职申请流程
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizFlowRlzyRzsqbBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizFlowRlzyRzsqb"
					/>
					<a-button @click="exportBatchRzsqbVerify" v-if="hasPerm('bizFlowRlzyRzsqbBatchExport')">
						<template #icon><export-outlined /></template>
						导出
					</a-button>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('bizFlowRlzyRzsqbEdit')">编辑</a>
						<a-divider type="vertical" v-if="hasPerm(['bizFlowRlzyRzsqbEdit', 'bizFlowRlzyRzsqbDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizFlowRlzyRzsqb(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('bizFlowRlzyRzsqbDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="flowrlzyrzsqb">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import { message } from 'ant-design-vue'
	import { ref } from 'vue'
	import bizFlowRlzyRzsqbApi from '@/api/biz/bizFlowRlzyRzsqbApi'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import processMyApi from '@/api/flw/processMyApi'
	import downloadUtil from '@/utils/downloadUtil'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '姓名',
			dataIndex: 'xm',
			align: 'center'
		},
		{
			title: '性别',
			dataIndex: 'xb',
			align: 'center'
		},
		{
			title: '年龄',
			dataIndex: 'nl',
			align: 'center'
		},
		{
			title: '工种',
			dataIndex: 'gz',
			align: 'center'
		},
		{
			title: '部门',
			dataIndex: 'bm',
			align: 'center'
		},
		{
			title: '入职时间',
			dataIndex: 'rztime',
			align: 'center'
		},
		{
			title: '联系电话',
			dataIndex: 'lxdh',
			align: 'center'
		},
		{
			title: '学历',
			dataIndex: 'xn',
			align: 'center'
		},
		{
			title: '婚姻状态',
			dataIndex: 'hyzt',
			align: 'center'
		},
		{
			title: '备注',
			dataIndex: 'ext_json',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizFlowRlzyRzsqbEdit', 'bizFlowRlzyRzsqbDelete'])) {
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
		return bizFlowRlzyRzsqbApi.bizFlowRlzyRzsqbPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	//发起流程
	const isLoading = ref(false)
	const FLOW_NAME = '入职申请表'
	const myModelList = ref([])
	const startProcessRef = ref()
	const rszqFlowSend = async () => {
		try {
			isLoading.value = true
			const data = await processMyApi.processMyModelList()
			myModelList.value = data

			// 检查返回数据有效性
			if (!myModelList.value || !Array.isArray(myModelList.value)) {
				message.error({
					content: '获取流程模型列表失败，请检查系统配置',
					duration: 3
				})
				return
			}

			// 获取入职申请流程
			const flow = myModelList.value.find((item) => item.name === FLOW_NAME)

			if (!flow) {
				message.warning({
					content: `未找到"${FLOW_NAME}"流程配置，请联系管理员进行配置`,
					duration: 4
				})
				return
			}

			startProcessRef.value.onOpen(flow.id, 'NEW')
		} catch (error) {
			message.error({
				content: '系统异常，获取流程模型失败，请稍后重试',
				duration: 3
			})
		} finally {
			isLoading.value = false
		}
	}

	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteBizFlowRlzyRzsqb = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizFlowRlzyRzsqbApi.bizFlowRlzyRzsqbDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizFlowRlzyRzsqb = (params) => {
		bizFlowRlzyRzsqbApi.bizFlowRlzyRzsqbDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	// 导出入职台账信息
	const exportBatchRzsqbVerify = () => {
		if (searchFormState.value.gz || searchFormState.value.xm ) {
			const params = {
				gz: searchFormState.value.gz,
				xm: searchFormState.value.xm
			}
			exportBatchRzsqb(params)
		}else{
			exportBatchRzsqb()
		}
	}
	// 批量导出
	const exportBatchRzsqb = (params) => {
		bizFlowRlzyRzsqbApi.rzsqbExport(params).then((res) => {
			downloadUtil.resultDownload(res)
			tableRef.value.clearSelected()
		})
	}
</script>
