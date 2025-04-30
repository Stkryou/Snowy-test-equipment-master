<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="采购申请编号" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入采购申请编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="需求来源" name="requiredSource">
                        <a-input v-model:value="searchFormState.requiredSource" placeholder="请输入需求来源" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpPurchaseRequisitionAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpPurchaseRequisitionBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpPurchaseRequisition"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpPurchaseRequisitionEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpPurchaseRequisitionEdit', 'erpPurchaseRequisitionDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpPurchaseRequisition(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpPurchaseRequisitionDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erppurchaserequisition">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpPurchaseRequisitionApi from '@/api/erp/erpPurchaseRequisitionApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '采购申请编号',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '申请人',
            dataIndex: 'requisition',
            align:'center'
        },
        {
            title: '申请日期',
            dataIndex: 'requisitionDate',
            align:'center'
        },
        {
            title: '到货需求日期',
            dataIndex: 'requiedArrivalDate',
            align:'center'
        },
        {
            title: '需求来源',
            dataIndex: 'requiredSource',
            align:'center'
        },
        {
            title: '入库仓库',
            dataIndex: 'inWarehouse',
            align:'center'
        },
        {
            title: '到货地址',
            dataIndex: 'address',
            align:'center'
        },
        {
            title: '到货具体地址',
            dataIndex: 'addressDetail',
            align:'center'
        },
        {
            title: '采购价格总额（含税）',
            dataIndex: 'purchaseTotalPrice',
            align:'center'
        },
        {
            title: '备注',
            dataIndex: 'remark',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpPurchaseRequisitionEdit', 'erpPurchaseRequisitionDelete'])) {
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
        return erpPurchaseRequisitionApi.erpPurchaseRequisitionPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpPurchaseRequisition = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpPurchaseRequisitionApi.erpPurchaseRequisitionDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpPurchaseRequisition = (params) => {
        erpPurchaseRequisitionApi.erpPurchaseRequisitionDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
