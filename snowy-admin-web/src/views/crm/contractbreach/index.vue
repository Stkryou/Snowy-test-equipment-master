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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizContractBreachAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizContractBreachBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizContractBreach"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizContractBreachEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizContractBreachEdit', 'bizContractBreachDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizContractBreach(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizContractBreachDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="contractbreach">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizContractBreachApi from '@/api/biz/bizContractBreachApi'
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
            title: '违约方',
            dataIndex: 'breachingParty'
        },
        {
            title: '违约金额（单位元）',
            dataIndex: 'breachAmount'
        },
        {
            title: '违约开始时间',
            dataIndex: 'breachStartDate'
        },
        {
            title: '违约结束时间',
            dataIndex: 'breachEndDate'
        },
        {
            title: '违约原因',
            dataIndex: 'breachReason'
        },
        {
            title: '处理程序',
            dataIndex: 'handlingProcedure'
        },
        {
            title: '处理结果',
            dataIndex: 'handlingResult'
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
    if (hasPerm(['bizContractBreachEdit', 'bizContractBreachDelete'])) {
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
        return bizContractBreachApi.bizContractBreachPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizContractBreach = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizContractBreachApi.bizContractBreachDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizContractBreach = (params) => {
        bizContractBreachApi.bizContractBreachDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
