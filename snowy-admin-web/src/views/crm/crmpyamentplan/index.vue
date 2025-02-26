<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="合同ID" name="contractId">
                        <a-input v-model:value="searchFormState.contractId" placeholder="请输入合同ID" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizCrmPyamentPlanAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizCrmPyamentPlanBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizCrmPyamentPlan"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizCrmPyamentPlanEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizCrmPyamentPlanEdit', 'bizCrmPyamentPlanDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCrmPyamentPlan(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizCrmPyamentPlanDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="crmpyamentplan">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizCrmPyamentPlanApi from '@/api/biz/bizCrmPyamentPlanApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '合同ID',
            dataIndex: 'contractId'
        },
        {
            title: '合同价（单位元）',
            dataIndex: 'contractPrice'
        },
        {
            title: '计划收款金额（单位元）',
            dataIndex: 'plannedAmount'
        },
        {
            title: '收款方式',
            dataIndex: 'paymentMethod'
        },
        {
            title: '收款状态',
            dataIndex: 'paymentStatus'
        },
        {
            title: '备注',
            dataIndex: 'notes'
        },
        {
            title: '附件路径',
            dataIndex: 'attachment'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizCrmPyamentPlanEdit', 'bizCrmPyamentPlanDelete'])) {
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
        return bizCrmPyamentPlanApi.bizCrmPyamentPlanPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizCrmPyamentPlan = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizCrmPyamentPlanApi.bizCrmPyamentPlanDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizCrmPyamentPlan = (params) => {
        bizCrmPyamentPlanApi.bizCrmPyamentPlanDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
