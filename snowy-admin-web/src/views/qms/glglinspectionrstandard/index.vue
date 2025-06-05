<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="产品批次" name="batch">
						<a-input v-model:value="searchFormState.batch" placeholder="请输入产品批次" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="产品名称" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入产品名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="检测时间" name="date">
						<a-range-picker v-model:value="searchFormState.date" value-format="YYYY-MM-DD HH:mm:ss" show-time />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
			<!-- <a-dropdown :trigger="['click']">
				<a-button type="primary">
					<MenuOutlined /> 导航菜单
					<DownOutlined />
				</a-button>
				<template #overlay>
					<a-menu @click="({ key }) => $router.push(key)">
						<a-menu-item v-for="item in menuItems" :key="item.key">
							<component :is="item.icon" /> {{ item.label }}
						</a-menu-item>
					</a-menu>
				</template>
			</a-dropdown> -->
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
					<a-button type="primary" @click="glglinFlwSend()">
						<template #icon><plus-outlined /></template>
						发起质量检测申请流程
					</a-button>
					<xn-batch-button
						v-if="hasPerm('glglInspectionstandardReportBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchGlglInspectionstandardReport"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('glglInspectionstandardReportEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['glglInspectionstandardReportEdit', 'glglInspectionstandardReportDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteGlglInspectionstandardReport(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('glglInspectionstandardReportDelete')"
								>删除</a-button
							>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="glglinspectionrstandard">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import glglInspectionstandardReportApi from '@/api/qms/glglInspectionstandardReportApi'
	import { ref } from 'vue'
	import {
		MenuOutlined,
		DownOutlined,
		EditOutlined,
		SearchOutlined,
		BarChartOutlined,
		SettingOutlined
	} from '@ant-design/icons-vue'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import { message } from 'ant-design-vue'
	import processMyApi from '@/api/flw/processMyApi'

	//发起流程
	const isLoading = ref(false)
	const FLOW_NAME = '质检检测报告'
	const myModelList = ref([])
	const startProcessRef = ref()

	const glglinFlwSend = async (record) => {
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

			// 获取报价单审批流程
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

	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const menuItems = [
		{ key: '/qms/glglinspectionreport', icon: EditOutlined, label: '红薯粉台账' }
		//   { key: '/query', icon: SearchOutlined, label: '台账查询' },
		//   { key: '/statistics', icon: BarChartOutlined, label: '统计分析' },
		//   { key: '/settings', icon: SettingOutlined, label: '系统设置' }
	]

	const columns = [
		{
			title: '上传附件',
			dataIndex: 'file',
			align: 'center'
		},
		{
			title: '抽检结果',
			dataIndex: 'outcome',
			align: 'center'
		},
		{
			title: '检验人',
			dataIndex: 'inspectors',
			align: 'center'
		},
		{
			title: '分析方法',
			dataIndex: 'analyticalMethods',
			align: 'center'
		},
		{
			title: '不合格原因',
			dataIndex: 'cause',
			align: 'center'
		},
		{
			title: '不合格数量',
			dataIndex: 'unqualifiedQuantity',
			align: 'center'
		},
		{
			title: '合格数量',
			dataIndex: 'qualifiedQuantity',
			align: 'center'
		},
		{
			title: '抽检数量',
			dataIndex: 'quantity',
			align: 'center'
		},
		{
			title: '产品批次',
			dataIndex: 'batch',
			align: 'center'
		},
		{
			title: '产品名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '检测时间',
			dataIndex: 'date',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['glglInspectionstandardReportEdit', 'glglInspectionstandardReportDelete'])) {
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
		// date范围查询条件重载
		if (searchFormParam.date) {
			searchFormParam.startDate = searchFormParam.date[0]
			searchFormParam.endDate = searchFormParam.date[1]
			delete searchFormParam.date
		}
		return glglInspectionstandardReportApi
			.glglInspectionstandardReportPage(Object.assign(parameter, searchFormParam))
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
	const deleteGlglInspectionstandardReport = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		glglInspectionstandardReportApi.glglInspectionstandardReportDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchGlglInspectionstandardReport = (params) => {
		glglInspectionstandardReportApi.glglInspectionstandardReportDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>

<style scoped>
	.dropdown-container {
		display: inline-block;
	}

	.dropdown-button {
		display: flex;
		align-items: center;
		gap: 8px;
	}
</style>
