<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="报价单编码" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入报价单编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="出库仓库" name="outboundWarehouse">
                        <a-input v-model:value="searchFormState.outboundWarehouse" placeholder="请输入出库仓库" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpFinanceQuotationAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpFinanceQuotationBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpFinanceQuotation"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpFinanceQuotationEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpFinanceQuotationEdit', 'erpFinanceQuotationDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpFinanceQuotation(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpFinanceQuotationDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpfinancequotation">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpFinanceQuotationApi from '@/api/erp/erpFinanceQuotationApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '报价单编码',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '客户编码',
            dataIndex: 'customNumber',
            align:'center'
        },
        {
            title: '出库仓库',
            dataIndex: 'outboundWarehouse',
            align:'center'
        },
        {
            title: '报价日期',
            dataIndex: 'quatationDate',
            align:'center'
        },
        {
            title: '销售原价总额',
            dataIndex: 'totalOriginalPrice',
            align:'center'
        },
        {
            title: '优惠金额',
            dataIndex: 'discountAmount',
            align:'center'
        },
        {
            title: '整单折扣率',
            dataIndex: 'discountRate',
            align:'center'
        },
        {
            title: '销售订单金额（含税）',
            dataIndex: 'agreedTotalPrice',
            align:'center'
        },
        {
            title: '报价毛利率',
            dataIndex: 'quotationGrossMargin',
            align:'center'
        },
        {
            title: '成本总价',
            dataIndex: 'totalCost',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpFinanceQuotationEdit', 'erpFinanceQuotationDelete'])) {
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
        return erpFinanceQuotationApi.erpFinanceQuotationPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpFinanceQuotation = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpFinanceQuotationApi.erpFinanceQuotationDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpFinanceQuotation = (params) => {
        erpFinanceQuotationApi.erpFinanceQuotationDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
