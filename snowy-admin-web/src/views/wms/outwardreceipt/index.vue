<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="出库单据" name="billId">
                        <a-input v-model:value="searchFormState.billId" placeholder="请输入出库单据" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户" name="customerId">
                        <a-select v-model:value="searchFormState.customerId" placeholder="请选客户" show-search
                            optionFilterProp="label">
                            <a-select-option :value="item.id" :key="item.id" v-for="item in customerList"
                                :label="item.customerName">{{
                                    item.customerName }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="单据类型" name="billType">
                        <a-select v-model:value="searchFormState.billType" placeholder="请选择单据类型"
                            :options="billTypeOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="单据日期" name="billDate">
                        <a-range-picker v-model:value="searchFormState.billDate" show-time />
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
    </a-card>
    <a-card style="margin-top: 16px;">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('wmsOutwardReceiptAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('wmsOutwardReceiptBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchWmsOutwardReceipt" />
                    <!-- <xn-batch-button v-if="hasPerm('wmsOutwardReceiptBatchOutPut')" buttonName="批量审核"
                        icon="ClockCircleOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="wmsOutwardReceiptBatchOutPut" /> -->
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'billType'">
                    {{ $TOOL.dictTypeData('BILL_TYPE', record.billType) }}
                </template>

                <template v-if="column.dataIndex === 'billId'">
                    <a @click="formDetailRef.onOpen(record)">{{ record.billId }}</a>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-popconfirm title="确定审核通过吗？" @confirm="wmsWarehouseReceiptOutput(record)">
                            <a-button type="link" v-if="hasPerm('wmsWarehouseReceiptInput')"
                                :disabled="record.ifAudit == true">审核</a-button>
                        </a-popconfirm>

                        <a-divider type="vertical"
                            v-if="hasPerm(['wmsWarehouseReceiptInput', 'wmsWarehouseReceiptEdit'], 'and')" />
                        <a-button type="link" size="small" @click="formRef.onOpen(record)"
                            v-if="hasPerm('wmsOutwardReceiptEdit')" :disabled="record.ifAudit == true">编辑</a-button>
                        <a-divider type="vertical"
                            v-if="hasPerm(['wmsOutwardReceiptEdit', 'wmsOutwardReceiptDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWmsOutwardReceipt(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('wmsOutwardReceiptDelete')"
                                :disabled="record.ifAudit == true">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <formDetail ref="formDetailRef" />
</template>

<script setup name="outwardreceipt">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizCrmCustomerApi from "@/api/crm/bizCrmCustomerApi"
import wmsSupplierApi from '@/api/wms/wmsSupplierApi'
import wmsOutwardReceiptApi from '@/api/wms/wmsOutwardReceiptApi'
import formDetail from "./formdetail.vue"
import tool from '@/utils/tool'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const formDetailRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}
const billTypeOptions = tool.dictList('BILL_TYPE')
const customerList = ref([])
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '出库单据',
        dataIndex: 'billId',
        align: 'center'
    },
    {
        title: '客户',
        dataIndex: 'customerName',
        align: 'center'
    },
    {
        title: '单据类型',
        dataIndex: 'billType',
        align: 'center'
    },
    {
        title: '单据日期',
        dataIndex: 'billDate',
        align: 'center'
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['wmsOutwardReceiptEdit', 'wmsOutwardReceiptDelete'])) {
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
const getCustomerList = () => {
    bizCrmCustomerApi.crmCustomerList().then((res) => {
        customerList.value = res
    })
}
getCustomerList();
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    // billDate范围查询条件重载
    if (searchFormParam.billDate) {
        searchFormParam.startBillDate = searchFormParam.billDate[0]
        searchFormParam.endBillDate = searchFormParam.billDate[1]
        delete searchFormParam.billDate
    }
    return wmsOutwardReceiptApi.wmsOutwardReceiptPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteWmsOutwardReceipt = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    wmsOutwardReceiptApi.wmsOutwardReceiptDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 出库
const wmsWarehouseReceiptOutput = (record) => {

    wmsOutwardReceiptApi.wmsOutwardReceiptAudit({ id: record.id }).then(() => {
        tableRef.value.refresh(true)
    })
}

// 批量删除
const deleteBatchWmsOutwardReceipt = (params) => {
    // const ids = params.map((item) => item.id).join(",")
    wmsOutwardReceiptApi.wmsOutwardReceiptDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>