<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="供应商ID" name="supplieroId">
                        <a-input v-model:value="searchFormState.supplieroId" placeholder="请输入供应商ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="采购退货编号" name="nubmer">
                        <a-input v-model:value="searchFormState.nubmer" placeholder="请输入采购退货编号" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpPurchaseReturnAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpPurchaseReturnBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpPurchaseReturn"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpPurchaseReturnEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpPurchaseReturnEdit', 'erpPurchaseReturnDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpPurchaseReturn(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpPurchaseReturnDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erppurchasereturn">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpPurchaseReturnApi from '@/api/erp/erpPurchaseReturnApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '供应商ID',
            dataIndex: 'supplieroId',
            align:'center'
        },
        {
            title: '采购退货编号',
            dataIndex: 'nubmer',
            align:'center'
        },
        {
            title: '退货状态',
            dataIndex: 'state',
            align:'center'
        },
        {
            title: '退货时间',
            dataIndex: 'returnDate',
            align:'center'
        },
        {
            title: '采购订单ID',
            dataIndex: 'purchaseOrderId',
            align:'center'
        },
        {
            title: '采购订单名称',
            dataIndex: 'purchaerOrderName',
            align:'center'
        },
        {
            title: '退货原因',
            dataIndex: 'returnReason',
            align:'center'
        },
        {
            title: '退货仓库',
            dataIndex: 'returnWarehouse',
            align:'center'
        },
        {
            title: '经办人',
            dataIndex: 'returnPurchasePerson',
            align:'center'
        },
        {
            title: '已入库-退货数量',
            dataIndex: 'inReturnCount',
            align:'center'
        },
        {
            title: '未入库-退货数量',
            dataIndex: 'uninReturnCount',
            align:'center'
        },
        {
            title: '退货产品总数',
            dataIndex: 'totalCount',
            align:'center'
        },
        {
            title: '退货产品采购价总额(含税)/元',
            dataIndex: 'returnPurchaseTotalPrice',
            align:'center'
        },
        {
            title: '产品退回确认',
            dataIndex: 'isReturn',
            align:'center'
        },
        {
            title: '已退款金额',
            dataIndex: 'refundPrice',
            align:'center'
        },
        {
            title: '退货处理时间',
            dataIndex: 'dealReturnDate',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpPurchaseReturnEdit', 'erpPurchaseReturnDelete'])) {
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
        return erpPurchaseReturnApi.erpPurchaseReturnPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpPurchaseReturn = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpPurchaseReturnApi.erpPurchaseReturnDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpPurchaseReturn = (params) => {
        erpPurchaseReturnApi.erpPurchaseReturnDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
