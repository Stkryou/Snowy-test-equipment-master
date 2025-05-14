<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="采购订单编码" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入采购订单编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="采购订单名称" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入采购订单名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpPurchaseOrderAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpPurchaseOrderBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpPurchaseOrder"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
						<a @click="purchaseOrderConform(record)" >确认</a>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpPurchaseOrderEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpPurchaseOrderEdit', 'erpPurchaseOrderDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpPurchaseOrder(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpPurchaseOrderDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erppurchaseorder">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpPurchaseOrderApi from '@/api/erp/erpPurchaseOrderApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '采购订单编码',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '采购订单名称',
            dataIndex: 'name',
            align:'center'
        },
        {
            title: '订单签订日期',
            dataIndex: 'poDate',
            align:'center'
        },
        {
            title: '供应商',
            dataIndex: 'supplierNumber',
            align:'center'
        },
        {
            title: '订单交付日期',
            dataIndex: 'orderDeliveryDate',
            align:'center'
        },
        {
            title: '采购负责人',
            dataIndex: 'purchaePerson',
            align:'center'
        },
        {
            title: '入库仓库',
            dataIndex: 'inWarehouse',
            align:'center'
        },
        {
            title: '采购原价价格总额（含税）',
            dataIndex: 'totalPurchasePrice',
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
            title: '采购定单金额',
            dataIndex: 'purchaseOrderPrice',
            align:'center'
        },
        {
            title: '采购金额合计(不含税)/元',
            dataIndex: 'purchaseOrderNetPrice',
            align:'center'
        },
        {
            title: '到货地址',
            dataIndex: 'address',
            align:'center'
        },
        {
            title: '具体地址',
            dataIndex: 'addressDetail',
            align:'center'
        },
        {
            title: '结算期限',
            dataIndex: 'settlementLimit',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpPurchaseOrderEdit', 'erpPurchaseOrderDelete'])) {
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
        return erpPurchaseOrderApi.erpPurchaseOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpPurchaseOrder = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpPurchaseOrderApi.erpPurchaseOrderDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpPurchaseOrder = (params) => {
        erpPurchaseOrderApi.erpPurchaseOrderDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
	//采购订单确认
	const purchaseOrderConform = (params) =>{
		erpPurchaseOrderApi.erpPurchaseOrderConform(params)
	}
</script>
