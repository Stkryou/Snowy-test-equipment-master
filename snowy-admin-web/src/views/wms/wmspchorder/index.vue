<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="订单编号" name="billId">
                        <a-input v-model:value="searchFormState.billId" placeholder="请输入订单编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商名称" name="supplierName">
                        <a-input v-model:value="searchFormState.supplierName" placeholder="请输入供应商名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" >
                    <a-form-item label="订单名称" name="orderName">
                        <a-input v-model:value="searchFormState.orderName" placeholder="请输入订单名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="合同签订日期" name="signDate">
                        <a-range-picker v-model:value="searchFormState.signDate" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="交付日期" name="deliveryDate">
                        <a-range-picker v-model:value="searchFormState.deliveryDate" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <a @click="toggleAdvanced" style="margin-left: 8px">
                        {{ advanced ? '收起' : '展开' }}
                        <component :is="advanced ? 'up-outlined' : 'down-outlined'" />
                    </a>
                </a-col>
            </a-row>
        </a-form>
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('wmsPchOrderAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('wmsPchOrderBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchWmsPchOrder" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'status'">
                    <!-- {{ record.status === 0 ? '未审核' : '已审核' }} -->
                    <a-tag :color="record.status === 0 ? 'red' : 'green'">
                        {{ record.status === 0 ? '未审核' : '已审核' }}
                    </a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-popconfirm title="是否审核" @confirm="changePchStatus(record)" v-if="record.status==0">
                            <a-button type="link" danger size="small" :disabled="record.status == 1"
                                >审核</a-button>
                        </a-popconfirm>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('wmsPchOrderEdit') && record.status == 0">编辑</a>
                        <!-- <a-divider type="vertical" v-if="hasPerm(['wmsPchOrderEdit', 'wmsPchOrderDelete'], 'and')" /> -->
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWmsPchOrder(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('wmsPchOrderDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="wmspchorder">

import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import wmsPchOrderApi from '@/api/wms/wmsPchOrderApi'
import dayjs from 'dayjs'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: '80px',
        customRender: ({ index }) => index + 1
    },
    {
        title: '订单编号',
        dataIndex: 'billId',
        align: 'center'
    },
    {
        title: '供应商名称',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '订单名称',
        dataIndex: 'orderName',
        align: 'center'
    },
    {
        title: '合同签订日期',
        dataIndex: 'signDate',
        align: 'center'
    },
    {
        title: '交付日期',
        dataIndex: 'deliveryDate',
        align: 'center'
    },
    {
        title: '采购负责人',
        dataIndex: 'procurementManagerName',
        align: 'center'
    },
    {
        title: '是否审核',
        dataIndex: 'status',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'notes',
        align: 'center'
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['wmsPchOrderEdit', 'wmsPchOrderDelete'])) {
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
    // signDate范围查询条件重载
    if (searchFormParam.signDate) {
        searchFormParam.startSignDate = dayjs(searchFormParam.signDate[0]).format('YYYY-MM-DD')
        searchFormParam.endSignDate = dayjs(searchFormParam.signDate[1]).format('YYYY-MM-DD')
        delete searchFormParam.signDate
    }
    // deliveryDate范围查询条件重载
    if (searchFormParam.deliveryDate) {
        searchFormParam.startDeliveryDate = dayjs(searchFormParam.deliveryDate[0]).format('YYYY-MM-DD')
        searchFormParam.endDeliveryDate = dayjs(searchFormParam.deliveryDate[1]).format('YYYY-MM-DD')
        delete searchFormParam.deliveryDate
    }
    return wmsPchOrderApi.wmsPchOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 审核
const changePchStatus = (record) => {
    let params = 
        {
            ...record,
            status:1
        }
    
    wmsPchOrderApi
        .wmsPchOrderSubmitForm(params, record.id).then(() => {
            tableRef.value.refresh(true)
        })
    }
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    searchFormState.value = {}
    tableRef.value.refresh(true)
}
// 删除
const deleteWmsPchOrder = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    wmsPchOrderApi.wmsPchOrderDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchWmsPchOrder = (params) => {
    wmsPchOrderApi.wmsPchOrderDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
