<template>
<<<<<<< HEAD
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="生产工单ID" name="processOrderId">
						<a-input v-model:value="searchFormState.processOrderId" placeholder="请输入生产工单ID" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="产品名称" name="productName">
						<a-input v-model:value="searchFormState.productName" placeholder="请输入产品名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="质检定义模板ID" name="modelId">
						<a-input v-model:value="searchFormState.modelId" placeholder="请输入质检定义模板ID" />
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
			<template #operator>
				<a-space class="table-operator">
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizQualityManagmentInspectionTaskAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('bizQualityManagmentInspectionTaskBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchBizQualityManagmentInspectionTask"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('bizQualityManagmentInspectionTaskEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="
								hasPerm(['bizQualityManagmentInspectionTaskEdit', 'bizQualityManagmentInspectionTaskDelete'], 'and')
							"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizQualityManagmentInspectionTask(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('bizQualityManagmentInspectionTaskDelete')"
								>删除</a-button
							>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualitymanagmentinspectiontask">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import qmsQualityManagmentInspectionTaskApi from '@/api/qms/qmsQualityManagmentInspectionTaskApi'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '生产工单ID',
			dataIndex: 'processOrderId',
			align: 'center'
		},
		{
			title: '产品编码',
			dataIndex: 'productNumber',
			align: 'center'
		},
		{
			title: '产品名称',
			dataIndex: 'productName',
			align: 'center'
		},
		{
			title: '产品规格',
			dataIndex: 'productSpecification',
			align: 'center'
		},
		{
			title: '质检定义模板ID',
			dataIndex: 'modelId',
			align: 'center'
		},
		{
			title: '工序名称',
			dataIndex: 'processName',
			align: 'center'
		},
		{
			title: '质检计划名称',
			dataIndex: 'inspectionName',
			align: 'center'
		},
		{
			title: '质检项目名称',
			dataIndex: 'projectName',
			align: 'center'
		},
		{
			title: '上控制限',
			dataIndex: 'limitUp',
			align: 'center'
		},
		{
			title: '下控制限',
			dataIndex: 'limitDown',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'abbreviation',
			align: 'center'
		},
		{
			title: '判定结果',
			dataIndex: 'judgmentResult',
			align: 'center'
		},
		{
			title: '图片是否上传',
			dataIndex: 'isImageUpload',
			align: 'center'
		},
		{
			title: '检测工具',
			dataIndex: 'checkTool',
			align: 'center'
		},
		{
			title: '显示SPC',
			dataIndex: 'showSpc',
			align: 'center'
		},
		{
			title: '质检类型1(首检)',
			dataIndex: 'qualityCheckTypeFirst',
			align: 'center'
		},
		{
			title: '是否必须1',
			dataIndex: 'isRequiredFirst',
			align: 'center'
		},
		{
			title: '样本数量1',
			dataIndex: 'sampleQuanityFirst',
			align: 'center'
		},
		{
			title: '触发类型1',
			dataIndex: 'triggerTypeFirst',
			align: 'center'
		},
		{
			title: '间隔时间1',
			dataIndex: 'intervalTimeFirst',
			align: 'center'
		},
		{
			title: '质检类型2(巡检)',
			dataIndex: 'qualityCheckTypePatrol',
			align: 'center'
		},
		{
			title: '是否必须2',
			dataIndex: 'isRequiredPatrol',
			align: 'center'
		},
		{
			title: '样本数量2',
			dataIndex: 'sampleQuanityPatrol',
			align: 'center'
		},
		{
			title: '触发类型2',
			dataIndex: 'triggerTypePatrol',
			align: 'center'
		},
		{
			title: '间隔时间2',
			dataIndex: 'intervalTimePatrol',
			align: 'center'
		},
		{
			title: '质检类型3(自检)',
			dataIndex: 'qualityCheckTypeSelf',
			align: 'center'
		},
		{
			title: '是否必须3',
			dataIndex: 'isRequiredSelf',
			align: 'center'
		},
		{
			title: '样本数量3',
			dataIndex: 'sampleQuanitySelf',
			align: 'center'
		},
		{
			title: '触发类型3',
			dataIndex: 'triggerTypeSelf',
			align: 'center'
		},
		{
			title: '间隔时间3',
			dataIndex: 'intervalTimeSelf',
			align: 'center'
		},
		{
			title: '质检类型4(末检)',
			dataIndex: 'qualityCheckTypeFinal',
			align: 'center'
		},
		{
			title: '是否必须4',
			dataIndex: 'isRequiredFinal',
			align: 'center'
		},
		{
			title: '样本数量4',
			dataIndex: 'sampleQuanityFinal',
			align: 'center'
		},
		{
			title: '触发类型4',
			dataIndex: 'triggerTypeFinal',
			align: 'center'
		},
		{
			title: '间隔时间4',
			dataIndex: 'intervalTimeFinal',
			align: 'center'
		},
		{
			title: '扩展信息',
			dataIndex: 'extJson',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizQualityManagmentInspectionTaskEdit', 'bizQualityManagmentInspectionTaskDelete'])) {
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
		return qmsQualityManagmentInspectionTaskApi
			.bizQualityManagmentInspectionTaskPage(Object.assign(parameter, searchFormParam))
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
	const deleteBizQualityManagmentInspectionTask = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizQualityManagmentInspectionTask = (params) => {
		qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
=======
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="生产工单ID" name="processOrderId">
                        <a-input v-model:value="searchFormState.processOrderId" placeholder="请输入生产工单ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="产品名称" name="productName">
                        <a-input v-model:value="searchFormState.productName" placeholder="请输入产品名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="质检定义模板ID" name="modelId">
                        <a-input v-model:value="searchFormState.modelId" placeholder="请输入质检定义模板ID" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizQualityManagmentInspectionTaskAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizQualityManagmentInspectionTaskBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizQualityManagmentInspectionTask"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizQualityManagmentInspectionTaskEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizQualityManagmentInspectionTaskEdit', 'bizQualityManagmentInspectionTaskDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizQualityManagmentInspectionTask(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizQualityManagmentInspectionTaskDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualitymanagmentinspectiontask">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizQualityManagmentInspectionTaskApi from '@/api/qms/bizQualityManagmentInspectionTaskApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '生产工单ID',
            dataIndex: 'processOrderId',
            align:'center'
        },
        {
            title: '产品编码',
            dataIndex: 'productNumber',
            align:'center'
        },
        {
            title: '产品名称',
            dataIndex: 'productName',
            align:'center'
        },
        {
            title: '产品规格',
            dataIndex: 'productSpecification',
            align:'center'
        },
        {
            title: '质检定义模板ID',
            dataIndex: 'modelId',
            align:'center'
        },
        {
            title: '工序名称',
            dataIndex: 'processName',
            align:'center'
        },
        {
            title: '质检计划名称',
            dataIndex: 'inspectionName',
            align:'center'
        },
        {
            title: '质检项目名称',
            dataIndex: 'projectName',
            align:'center'
        },
        {
            title: '上控制限',
            dataIndex: 'limitUp',
            align:'center'
        },
        {
            title: '下控制限',
            dataIndex: 'limitDown',
            align:'center'
        },
        {
            title: '单位',
            dataIndex: 'abbreviation',
            align:'center'
        },
        {
            title: '判定结果',
            dataIndex: 'judgmentResult',
            align:'center'
        },
        {
            title: '图片是否上传',
            dataIndex: 'isImageUpload',
            align:'center'
        },
        {
            title: '检测工具',
            dataIndex: 'checkTool',
            align:'center'
        },
        {
            title: '显示SPC',
            dataIndex: 'showSpc',
            align:'center'
        },
        {
            title: '质检类型1(首检)',
            dataIndex: 'qualityCheckTypeFirst',
            align:'center'
        },
        {
            title: '是否必须1',
            dataIndex: 'isRequiredFirst',
            align:'center'
        },
        {
            title: '样本数量1',
            dataIndex: 'sampleQuanityFirst',
            align:'center'
        },
        {
            title: '触发类型1',
            dataIndex: 'triggerTypeFirst',
            align:'center'
        },
        {
            title: '间隔时间1',
            dataIndex: 'intervalTimeFirst',
            align:'center'
        },
        {
            title: '质检类型2(巡检)',
            dataIndex: 'qualityCheckTypePatrol',
            align:'center'
        },
        {
            title: '是否必须2',
            dataIndex: 'isRequiredPatrol',
            align:'center'
        },
        {
            title: '样本数量2',
            dataIndex: 'sampleQuanityPatrol',
            align:'center'
        },
        {
            title: '触发类型2',
            dataIndex: 'triggerTypePatrol',
            align:'center'
        },
        {
            title: '间隔时间2',
            dataIndex: 'intervalTimePatrol',
            align:'center'
        },
        {
            title: '质检类型3(自检)',
            dataIndex: 'qualityCheckTypeSelf',
            align:'center'
        },
        {
            title: '是否必须3',
            dataIndex: 'isRequiredSelf',
            align:'center'
        },
        {
            title: '样本数量3',
            dataIndex: 'sampleQuanitySelf',
            align:'center'
        },
        {
            title: '触发类型3',
            dataIndex: 'triggerTypeSelf',
            align:'center'
        },
        {
            title: '间隔时间3',
            dataIndex: 'intervalTimeSelf',
            align:'center'
        },
        {
            title: '质检类型4(末检)',
            dataIndex: 'qualityCheckTypeFinal',
            align:'center'
        },
        {
            title: '是否必须4',
            dataIndex: 'isRequiredFinal',
            align:'center'
        },
        {
            title: '样本数量4',
            dataIndex: 'sampleQuanityFinal',
            align:'center'
        },
        {
            title: '触发类型4',
            dataIndex: 'triggerTypeFinal',
            align:'center'
        },
        {
            title: '间隔时间4',
            dataIndex: 'intervalTimeFinal',
            align:'center'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizQualityManagmentInspectionTaskEdit', 'bizQualityManagmentInspectionTaskDelete'])) {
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
        return bizQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizQualityManagmentInspectionTask = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizQualityManagmentInspectionTask = (params) => {
        bizQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
>>>>>>> 4ef007cb7918a41d0ac58943ead764454b050dae
</script>
