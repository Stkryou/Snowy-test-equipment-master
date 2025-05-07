<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="账款账单ID" name="paymentId">
                        <a-input v-model:value="searchFormState.paymentId" placeholder="请输入账款账单ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="收付款类型" name="type">
                        <a-input v-model:value="searchFormState.type" placeholder="请输入收付款类型" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpFinanceInvoiceAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpFinanceInvoiceBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpFinanceInvoice"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpFinanceInvoiceEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpFinanceInvoiceEdit', 'erpFinanceInvoiceDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpFinanceInvoice(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpFinanceInvoiceDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpfinanceinvoice">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpFinanceInvoiceApi from '@/api/erp/erpFinanceInvoiceApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
		{
			title: '发票编码',
            dataIndex: 'number',
            align:'center'
		},
        {
            title: '账款账单ID',
            dataIndex: 'paymentId',
            align:'center'
        },
        {
            title: '客户/供应商编码',
            dataIndex: 'counterpartyNumber',
            align:'center'
        },
        {
            title: '发票金额',
            dataIndex: 'invoiceAmount',
            align:'center'
        },
        {
            title: '发票类型',
            dataIndex: 'invoiceType',
            align:'center'
        },
        {
            title: '发票抬头',
            dataIndex: 'invoiceHeader',
            align:'center'
        },
        {
            title: '发票税号',
            dataIndex: 'taxpayerIdentificationNumber',
            align:'center'
        },
        {
            title: '税种',
            dataIndex: 'dutyType',
            align:'center'
        },
        {
            title: '增值税税率',
            dataIndex: 'vatRate',
            align:'center'
        },
        {
            title: '收付款类型',
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '收票邮箱',
            dataIndex: 'email',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpFinanceInvoiceEdit', 'erpFinanceInvoiceDelete'])) {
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
        return erpFinanceInvoiceApi.erpFinanceInvoicePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpFinanceInvoice = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpFinanceInvoiceApi.erpFinanceInvoiceDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpFinanceInvoice = (params) => {
        erpFinanceInvoiceApi.erpFinanceInvoiceDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
