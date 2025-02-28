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
                    <a-form-item label="开票方名称" name="issuerName">
                        <a-input v-model:value="searchFormState.issuerName" placeholder="请输入开票方名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('contractInvoiceAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('contractInvoiceBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchContractInvoice"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('contractInvoiceEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['contractInvoiceEdit', 'contractInvoiceDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteContractInvoice(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('contractInvoiceDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="contractinvoice">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import contractInvoiceApi from '@/api/crm/contractInvoiceApi'
    import dayjs from 'dayjs'
    const tableRef = ref()
    const searchFormState = ref({})
    const searchFormRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '序号',
            align:'center',
            dataIndex: 'code',
            width:'60px',
            customRender: ({index}) => index + 1
        },
        {
            title: '合同名称',
            align:'center',
            dataIndex: 'contractName'
        },
        {
            title: '合同价（单位元）',
            align:'center',
            dataIndex: 'contractPrice'
        },
        {
            title: '发票编号',
            align:'center',
            dataIndex: 'invoiceNumber'
        },
        {
            title: '发票类型',
            align:'center',
            dataIndex: 'invoiceType'
        },
        {
            title: '开票日期',
            align:'center',
            dataIndex: 'invoiceDate',
            customRender: ({ text }) => dayjs(text).format('YYYY-MM-DD')
        },
        {
            title: '发票金额（单位元）',
            align:'center',
            dataIndex: 'invoiceAmount'
        },
        {
            title: '开票方名称',
            align:'center',
            dataIndex: 'issuerName'
        },
        {
            title: '纳税人识别号',
            align:'center',
            dataIndex: 'taxpayerId'
        },
        {
            title: '开票方地址',
            align:'center',
            dataIndex: 'issuerAddress'
        },
        {
            title: '开票方电话',
            align:'center',
            dataIndex: 'issuerPhone'
        },
        {
            title: '开户行及行号',
            align:'center',
            dataIndex: 'bankInfo'
        },
        {
            title: '备注',
            align:'center',
            dataIndex: 'remark'
        },
        {
            title: '附件路径',
            align:'center',
            dataIndex: 'attachment'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['contractInvoiceEdit', 'contractInvoiceDelete'])) {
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
        return contractInvoiceApi.contractInvoicePage(Object.assign(searchFormParam, parameter)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteContractInvoice = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        contractInvoiceApi.contractInvoiceDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchContractInvoice = (params) => {
        contractInvoiceApi.contractInvoiceDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
