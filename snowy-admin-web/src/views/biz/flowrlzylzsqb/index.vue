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
					<a-button type="primary" @click="lszqFlowSend()">
						<template #icon><plus-outlined /></template>
						发起离职流程
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizFlowRlzyLzsqbBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizFlowRlzyLzsqb"
					/>
					<a-button @click="exportBatchLzsqbVerify" v-if="hasPerm('bizFlowRlzyLzsqbBatchExport')">
						<template #icon><export-outlined /></template>
						导出
					</a-button>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('bizFlowRlzyLzsqbEdit')">编辑</a>
						<a-divider type="vertical" v-if="hasPerm(['bizFlowRlzyLzsqbEdit', 'bizFlowRlzyLzsqbDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizFlowRlzyLzsqb(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('bizFlowRlzyLzsqbDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="flowrlzylzsqb">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import { message } from 'ant-design-vue'
	import { ref } from 'vue'
	import Form from './form.vue'
	import bizFlowRlzyLzsqbApi from '@/api/biz/bizFlowRlzyLzsqbApi'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import processMyApi from '@/api/flw/processMyApi'
	import downloadUtil from '@/utils/downloadUtil'
	const searchFormState = ref({})
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '开户行',
			dataIndex: 'khh',
			align: 'center'
		},
		{
			title: '卡号',
			dataIndex: 'kh',
			align: 'center'
		},
		{
			title: '预计离职时间',
			dataIndex: 'yjtime',
			align: 'center'
		},
		{
			title: '申请离职时间',
			dataIndex: 'sqtime',
			align: 'center'
		},
		{
			title: '离职原因',
			dataIndex: 'yy',
			align: 'center'
		},
		{
			title: '联系电话',
			dataIndex: 'dh',
			align: 'center'
		},
		{
			title: '工种',
			dataIndex: 'gz',
			align: 'center'
		},
		{
			title: '车间',
			dataIndex: 'cj',
			align: 'center'
		},
		{
			title: '进厂时间',
			dataIndex: 'jcsj',
			align: 'center'
		},
		{
			title: '年龄',
			dataIndex: 'nn',
			align: 'center'
		},
		{
			title: '性别',
			dataIndex: 'xb',
			align: 'center'
		},
		{
			title: '姓名',
			dataIndex: 'xm',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizFlowRlzyLzsqbEdit', 'bizFlowRlzyLzsqbDelete'])) {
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
		return bizFlowRlzyLzsqbApi.bizFlowRlzyLzsqbPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteBizFlowRlzyLzsqb = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizFlowRlzyLzsqbApi.bizFlowRlzyLzsqbDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizFlowRlzyLzsqb = (params) => {
		bizFlowRlzyLzsqbApi.bizFlowRlzyLzsqbDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	//发起流程
	const isLoading = ref(false)
	const FLOW_NAME = '离职申请表'
	const myModelList = ref([])
	const startProcessRef = ref()
	const lszqFlowSend = async () => {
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
	// 导出入职台账信息
	const exportBatchLzsqbVerify = () => {
		if (searchFormState.value.gz || searchFormState.value.xm ) {
			const params = {
				gz: searchFormState.value.gz,
				xm: searchFormState.value.xm
			}
			exportBatchLzsqb(params)
		}else{
			exportBatchLzsqb()
		}
	}
	// 批量导出
	const exportBatchLzsqb = (params) => {
		bizFlowRlzyLzsqbApi.lzsqbExport(params).then((res) => {
			downloadUtil.resultDownload(res)
			tableRef.value.clearSelected()
		})
	}
</script>
