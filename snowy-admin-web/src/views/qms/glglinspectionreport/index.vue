<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="检验结论" name="conclusion">
						<a-input v-model:value="searchFormState.conclusion" placeholder="请输入检验结论" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="结果" name="testResults">
						<a-input v-model:value="searchFormState.testResults" placeholder="请输入结果" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="检测项目" name="testItems">
						<a-input v-model:value="searchFormState.testItems" placeholder="请输入检测项目" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
			<a-dropdown :trigger="['click']">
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
			</a-dropdown>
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
						发起顶古山红薯粉质量检测申请流程
					</a-button>
					<xn-batch-button
						v-if="hasPerm('qmsGlglInspectionReportBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchQmsGlglInspectionReport"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('qmsGlglInspectionReportEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['qmsGlglInspectionReportEdit', 'qmsGlglInspectionReportDelete'], 'and')"
						/>
						<a @click="printReport(record)" v-if="hasPerm('qmsGlglInspectionReportPrint')">打印</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['qmsGlglInspectionReportEdit', 'qmsGlglInspectionReportDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteQmsGlglInspectionReport(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('qmsGlglInspectionReportDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
		<!-- 添加PDF预览模态框 -->
		<a-modal
			v-model:open="previewVisible"
			title="检验报告预览"
			width="80%"
			:footer="null"
			@cancel="handlePreviewCancel"
		>
			<iframe v-if="pdfUrl" :src="pdfUrl" style="width: 100%; height: 70vh; border: none"></iframe>
			<div style="text-align: center; margin-top: 16px">
				<!--<a-button type="primary" @click="printPdf">打印</a-button>-->
				<a-button style="margin-left: 8px" @click="handlePreviewCancel">关闭</a-button>
			</div>
		</a-modal>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="glglinspectionreport">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import { message } from 'ant-design-vue'
	import { ref } from 'vue'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import qmsGlglInspectionReportApi from '@/api/qms/qmsGlglInspectionReportApi'
	import {
		MenuOutlined,
		DownOutlined,
		EditOutlined,
		SearchOutlined,
		BarChartOutlined,
		SettingOutlined
	} from '@ant-design/icons-vue'
	import processMyApi from '@/api/flw/processMyApi'

	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const menuItems = [
		{ key: '/qms/qualitymanagementinspectiondefmodeldgsdf', icon: EditOutlined, label: '淀粉台账' }
		//   { key: '/query', icon: SearchOutlined, label: '台账查询' },
		//   { key: '/statistics', icon: BarChartOutlined, label: '统计分析' },
		//   { key: '/settings', icon: SettingOutlined, label: '系统设置' }
	]
	//发起流程
	const isLoading = ref(false)
	const FLOW_NAME = '顶古山红薯粉质量检测'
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

	//pdf预览
	const previewVisible = ref(false)
	const pdfUrl = ref('')
	// 添加打印方法
	const printReport = async (record) => {
		try {
			// 显示加载中
			const hide = message.loading('正在生成报告...', 0)

			// 测试PDF生成接口
			const testResponse = await qmsGlglInspectionReportApi.qmsGlglInspectionReportExportPdf({id: record.id})
			if (!testResponse.status === '200') {
				throw new Error('生成PDF失败')
			}

			// 将响应数据转换为Blob对象
			const pdfBlob = new Blob([testResponse.data], { type: 'application/pdf' })

			// 设置PDF URL并显示预览
			const blobUrl = URL.createObjectURL(pdfBlob)
			pdfUrl.value = blobUrl
			previewVisible.value = true

			hide() // 关闭加载中
			message.success('报告生成成功')
		} catch (error) {
			console.error('打印出错:', error)
			message.error('生成打印预览失败: ' + error.message)
		}
	}

	const printPdf = () => {
		const iframe = document.createElement('iframe')
		iframe.style.display = 'none'
		iframe.src = pdfUrl.value

		document.body.appendChild(iframe)

		iframe.onload = () => {
			setTimeout(() => {
				iframe.contentWindow.print()
				document.body.removeChild(iframe)
			}, 500)
		}
	}

	const handlePreviewCancel = () => {
		previewVisible.value = false
		pdfUrl.value = ''
	}
	const columns = [
		{
			title: '样品编号',
			dataIndex: 'sampleNumber',
			align: 'center'
		},
		{
			title: '检验结论',
			dataIndex: 'conclusion',
			align: 'center'
		},
		// {
		//     title: '丝径备注',
		//     dataIndex: 'sjBz',
		//     align:'center'
		// },
		// {
		//     title: '丝径判断',
		//     dataIndex: 'sjPd',
		//     align:'center'
		// },
		{
			title: '丝径结果',
			dataIndex: 'sjJg',
			align: 'center'
		},
		// {
		//     title: '断条备注',
		//     dataIndex: 'dtBz',
		//     align:'center'
		// },
		// {
		//     title: '断条判断',
		//     dataIndex: 'dtPd',
		//     align:'center'
		// },
		{
			title: '断条结果',
			dataIndex: 'dtJg',
			align: 'center'
		},
		// {
		//     title: '水分备注',
		//     dataIndex: 'sfBz',
		//     align:'center'
		// },
		// {
		//     title: '水分判断',
		//     dataIndex: 'sfPd',
		//     align:'center'
		// },
		{
			title: '水分结果',
			dataIndex: 'sfJg',
			align: 'center'
		},
		// {
		//     title: '杂质备注',
		//     dataIndex: 'zzBz',
		//     align:'center'
		// },
		// {
		//     title: '杂质判断',
		//     dataIndex: 'zzPd',
		//     align:'center'
		// },
		{
			title: '杂质结果',
			dataIndex: 'zzJg',
			align: 'center'
		},
		// {
		//     title: '气味备注',
		//     dataIndex: 'qwBz',
		//     align:'center'
		// },
		// {
		//     title: '气味判断',
		//     dataIndex: 'qwPd',
		//     align:'center'
		// },
		{
			title: '气味结果',
			dataIndex: 'qwJg',
			align: 'center'
		},
		// {
		//     title: '色泽备注',
		//     dataIndex: 'szBz',
		//     align:'center'
		// },
		// {
		//     title: '色泽判断',
		//     dataIndex: 'szPd',
		//     align:'center'
		// },
		{
			title: '色泽结果',
			dataIndex: 'szJg',
			align: 'center'
		},
		// {
		//     title: '形态备注',
		//     dataIndex: 'xtBz',
		//     align:'center'
		// },
		// {
		//     title: '形态判断',
		//     dataIndex: 'xtPd',
		//     align:'center'
		// },
		{
			title: '形态结果',
			dataIndex: 'xtOutcome',
			align: 'center'
		},
		{
			title: '结果',
			dataIndex: 'testResults',
			align: 'center'
		},
		{
			title: '检测项目',
			dataIndex: 'testItems',
			align: 'center'
		},
		{
			title: '检验方式',
			dataIndex: 'inspectionMethod',
			align: 'center'
		},
		// {
		//     title: '检验员证号',
		//     dataIndex: 'inspectorId',
		//     align:'center'
		// },
		// {
		//     title: '检验员级别',
		//     dataIndex: 'inspectorLevel',
		//     align:'center'
		// },
		{
			title: '检验人',
			dataIndex: 'clerkName',
			align: 'center'
		},
		{
			title: '产品类别',
			dataIndex: 'productCategory',
			align: 'center'
		},
		// {
		//     title: '生产地址',
		//     dataIndex: 'productionAddress',
		//     align:'center'
		// },
		// {
		//     title: '生产许可证',
		//     dataIndex: 'productionLicenseNumber',
		//     align:'center'
		// },
		{
			title: '生产商',
			dataIndex: 'manufacturers',
			align: 'center'
		},
		{
			title: '批次产量',
			dataIndex: 'batchYield',
			align: 'center'
		},
		{
			title: '样品数量',
			dataIndex: 'samplesNumber',
			align: 'center'
		},
		// {
		//     title: '样品来源',
		//     dataIndex: 'source',
		//     align:'center'
		// },
		{
			title: '检验标准',
			dataIndex: 'inspectionStandards',
			align: 'center'
		},
		// {
		//     title: '加工工艺',
		//     dataIndex: 'process',
		//     align:'center'
		// },
		// {
		//     title: '物料',
		//     dataIndex: 'material',
		//     align:'center'
		// },
		{
			title: '样品名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '生产日期',
			dataIndex: 'productionDate',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['qmsGlglInspectionReportEdit', 'qmsGlglInspectionReportDelete', 'qmsGlglInspectionReportPrint'])) {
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
		return qmsGlglInspectionReportApi
			.qmsGlglInspectionReportPage(Object.assign(parameter, searchFormParam))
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
	const deleteQmsGlglInspectionReport = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		qmsGlglInspectionReportApi.qmsGlglInspectionReportDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchQmsGlglInspectionReport = (params) => {
		qmsGlglInspectionReportApi.qmsGlglInspectionReportDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
