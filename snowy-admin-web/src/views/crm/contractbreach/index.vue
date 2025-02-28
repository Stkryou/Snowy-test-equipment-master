<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="合同名称" name="contractName">
                        <a-input v-model:value="searchFormState.contractName" placeholder="请输入合同名称" />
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
    import bizContractBreachApi from '@/api/crm/bizContractBreachApi'
    import dayjs from 'dayjs'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px',
            customRender:({index})=>{
                return index+1
            }
        },
        {
            title: '合同名称',
            dataIndex: 'contractName',
            align:'center',
        },
        {
            title: '合同价（单位元）',
            dataIndex: 'contractPrice',
            align:'center',
        },
        {
            title: '违约方',
            dataIndex: 'breachingParty',
            align:'center',
        },
        {
            title: '违约金额（单位元）',
            dataIndex: 'breachAmount',
            align:'center',
            sorter:(a,b)=>a.breachAmount-b.breachAmount
        },
        {
            title: '违约开始时间',
            dataIndex: 'breachStartDate',
            align:'center',
            customRender:({text})=>{
                return dayjs(text).format('YYYY-MM-DD')
            }
        },
        {
            title: '违约结束时间',
            dataIndex: 'breachEndDate',
            align:'center',
            customRender:({text})=>{
                return dayjs(text).format('YYYY-MM-DD')
            }
        },
        {
            title: '违约原因',
            dataIndex: 'breachReason',
            align:'center',
        },
        {
            title: '处理程序',
            dataIndex: 'handlingProcedure',
            align:'center',
        },
        {
            title: '处理结果',
            dataIndex: 'handlingResult',
            align:'center',
        },
        {
            title: '备注',
            dataIndex: 'notes',
            align:'center',
        },
        {
            title: '附件路径',
            dataIndex: 'attachment',
            align:'center',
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
