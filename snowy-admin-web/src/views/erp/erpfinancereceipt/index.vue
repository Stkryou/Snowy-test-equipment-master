<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="类型（销售收款/退货收款）" name="type">
                        <a-input v-model:value="searchFormState.type" placeholder="请输入类型（销售收款/退货收款）" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="产品ID" name="productId">
                        <a-input v-model:value="searchFormState.productId" placeholder="请输入产品ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="收款状态" name="receiptStatus">
                        <a-input v-model:value="searchFormState.receiptStatus" placeholder="请输入收款状态" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpFinanceReceiptAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpFinanceReceiptBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpFinanceReceipt"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
						<a @click="check(record)" >对账</a>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpFinanceReceiptEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpFinanceReceiptEdit', 'erpFinanceReceiptDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpFinanceReceipt(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpFinanceReceiptDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpfinancereceipt">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpFinanceReceiptApi from '@/api/erp/erpFinanceReceiptApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '类型（销售收款/退货收款）',
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '销售/退货单ID',
            dataIndex: 'outReturnId',
            align:'center'
        },
        {
            title: '产品ID',
            dataIndex: 'productId',
            align:'center'
        },
        {
            title: '销售数量',
            dataIndex: 'saleCount',
            align:'center'
        },
        {
            title: '出库(出库-退货)数量',
            dataIndex: 'outReturnCount',
            align:'center'
        },
        {
            title: '实际售价(含税)/元',
            dataIndex: 'finalSalePriceIncludinTax',
            align:'center'
        },
        {
            title: '实际售价（不含税）',
            dataIndex: 'finalSaleNetPrice',
            align:'center'
        },
        {
            title: '应收状态',
            dataIndex: 'receivableStatus',
            align:'center'
        },
        {
            title: '应收金额',
            dataIndex: 'receivableAmount',
            align:'center'
        },
        {
            title: '应收对账时间',
            dataIndex: 'receivableDate',
            align:'center'
        },
        {
            title: '收款状态',
            dataIndex: 'receiptStatus',
            align:'center'
        },
        {
            title: '收款金额',
            dataIndex: 'receiptAmount',
            align:'center'
        },
        {
            title: '收款时间',
            dataIndex: 'receiptDate',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpFinanceReceiptEdit', 'erpFinanceReceiptDelete'])) {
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
        return erpFinanceReceiptApi.erpFinanceReceiptPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpFinanceReceipt = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpFinanceReceiptApi.erpFinanceReceiptDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpFinanceReceipt = (params) => {
        erpFinanceReceiptApi.erpFinanceReceiptDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
	const check = (params) =>{
		erpFinanceReceiptApi.erpFinanceReceiptCheck(params)
	}
</script>
