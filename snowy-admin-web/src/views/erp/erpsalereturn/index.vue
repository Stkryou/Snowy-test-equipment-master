<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="销售退货编码" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入销售退货编码" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpSaleReturnAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpSaleReturnBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpSaleReturn"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpSaleReturnEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpSaleReturnEdit', 'erpSaleReturnDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpSaleReturn(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpSaleReturnDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpsalereturn">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpSaleReturnApi from '@/api/erp/erpSaleReturnApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '销售退货编码',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '销售订单ID',
            dataIndex: 'orderId',
            align:'center'
        },
        {
            title: '客户编码',
            dataIndex: 'customNumber',
            align:'center'
        },
        {
            title: '退货申请日期',
            dataIndex: 'returnRequestDate',
            align:'center'
        },
        {
            title: '退货原因',
            dataIndex: 'reason',
            align:'center'
        },
        {
            title: '退货仓库',
            dataIndex: 'returnWarehouse',
            align:'center'
        },
        {
            title: '未出库-退货数量',
            dataIndex: 'unoutReturnCount',
            align:'center'
        },
        {
            title: '已出库-退货产品总数',
            dataIndex: 'outReturnCount',
            align:'center'
        },
        {
            title: '退货总数',
            dataIndex: 'returnCout',
            align:'center'
        },
        {
            title: '退货产品售价总额',
            dataIndex: 'returnTotalPrice',
            align:'center'
        },
        {
            title: '经办人',
            dataIndex: 'handler',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpSaleReturnEdit', 'erpSaleReturnDelete'])) {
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
        return erpSaleReturnApi.erpSaleReturnPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpSaleReturn = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpSaleReturnApi.erpSaleReturnDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpSaleReturn = (params) => {
        erpSaleReturnApi.erpSaleReturnDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
