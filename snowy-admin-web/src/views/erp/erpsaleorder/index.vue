<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="销售订单编码" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入销售订单编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="销售订单名称" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入销售订单名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpSaleOrderAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpSaleOrderBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpSaleOrder"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="saleOrderConform(record)" v-if="hasPerm('erpSaleOrderEdit')">确认</a>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpSaleOrderEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpSaleOrderEdit', 'erpSaleOrderDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpSaleOrder(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpSaleOrderDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpsaleorder">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpSaleOrderApi from '@/api/erp/erpSaleOrderApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '销售订单编码',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '销售订单名称',
            dataIndex: 'name',
            align:'center'
        },
		{
            title: '方案设计名称',
            dataIndex: 'designName',
            align:'center'
        },
        {
            title: '客户编号',
            dataIndex: 'customNumber',
            align:'center'
        },
        {
            title: '出口仓库',
            dataIndex: 'outboundWarehouseName',
            align:'center'
        },
        {
            title: '订单签订日期',
            dataIndex: 'orderSigningDate',
            align:'center'
        },
        {
            title: '定案交付日期',
            dataIndex: 'delivertyDate',
            align:'center'
        },
        {
            title: '产品成本总价',
            dataIndex: 'productTotalCost',
            align:'center'
        },
        {
            title: '销售原价总额（含税）',
            dataIndex: 'totalOriginalPrice',
            align:'center'
        },
        {
            title: '优化金额',
            dataIndex: 'discountAmount',
            align:'center'
        },
        {
            title: '整单折扣率',
            dataIndex: 'discountRate',
            align:'center'
        },
        {
            title: '订单毛利率',
            dataIndex: 'orderGrossProfitMargin',
            align:'center'
        },
        {
            title: '销售订单金额',
            dataIndex: 'agreedTotalPrice',
            align:'center'
        },
        {
            title: '销售归属部门',
            dataIndex: 'department',
            align:'center'
        },
        {
            title: '送货地区',
            dataIndex: 'location',
            align:'center'
        },
        {
            title: '具体地址',
            dataIndex: 'locationDetail',
            align:'center'
        },
        {
            title: '结算期限',
            dataIndex: 'settlementLimit',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpSaleOrderEdit', 'erpSaleOrderDelete'])) {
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
        return erpSaleOrderApi.erpSaleOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
	const saleOrderConform = (record) =>{
		erpSaleOrderApi.erpSaleOrderConform(record)
	}
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpSaleOrder = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpSaleOrderApi.erpSaleOrderDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpSaleOrder = (params) => {
        erpSaleOrderApi.erpSaleOrderDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
