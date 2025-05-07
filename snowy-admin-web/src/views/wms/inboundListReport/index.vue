<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="5">
                    <a-form-item label="入库单据" name="billId">
                        <a-input v-model:value="searchFormState.billId" placeholder="请输入入库单据" />
                    </a-form-item>
                </a-col>
                <a-col :span="5">
                    <a-form-item label="单据日期" name="billDate">
                        <a-range-picker v-model:value="searchFormState.billDate" value-format="YYYY-MM-DD HH:mm:ss"
                            show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="5">
                    <a-form-item label="供应商" name="supplierId">
                        <!-- supplierList -->
                        <a-select v-model:value="searchFormState.supplierId" placeholder="请选择供应商" show-search
                            optionFilterProp="label">
                            <a-select-option :value="item.id" :key="item.id" v-for="item in supplierList"
                                :label="item.supplierName">{{
                                    item.supplierName }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="searchFormState.supplierId" placeholder="请输入供应商id" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="5" v-show="advanced">
                    <a-form-item label="单据类型" name="billType">
                        <a-select v-model:value="searchFormState.billType" placeholder="请选择单据类型"
                            :options="billTypeOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="5" >
                    <a-form-item label="审核人" name="auditUser">
                        <a-input v-model:value="searchFormState.auditUser" placeholder="请输入审核人"/>
                    </a-form-item>
                </a-col>
                
                <a-col :span="4">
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
            :row-key="(record) => record.id" :tool-config="toolConfig" :customRow="rowClick" :rowClassName="rowClassName">
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'billType'">
                    {{ $TOOL.dictTypeData('BILL_TYPE', record.billType) }}
                </template>
                <template v-if="column.dataIndex==='paymentAmount'">
                    <span class="color1">{{record.paymentAmount}}</span>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>

                        <a-button type="link" size="small" @click="formRef.onOpen(record)">打印</a-button>

                    </a-space>
                </template>
            </template>

        </s-table>
    </a-card>
    <a-card style="margin-top: 16px;"  title="入库明细">
        <a-table ref="tableRef" :columns="detailColumns" :dataSource="detailDataSource" bordered
            :row-key="(record) => record.materialCode" :pagination="false">
            <template #bodyCell="{ column, record, index }">

            </template>
            <template #summary>
                <a-table-summary-row style="font-weight:bold;font-size:18px;">
                    <a-table-summary-cell><span >合计</span></a-table-summary-cell>
                    <a-table-summary-cell style="color:red;font-size:16px" :col-span="7">{{ amount?amount.toFixed(2):'0.00' }}</a-table-summary-cell>
                </a-table-summary-row>
            </template>
        </a-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="inboundListReport">
import tool from '@/utils/tool'
import srmSupplierApi from '@/api/srm/srmSupplierApi'
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import wmsWarehouseReceiptApi from '@/api/wms/wmsWarehouseReceiptApi'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const supplierList = ref([])
const disabledFlag = ref(false);//可删除/審核标志位
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const detailDataSource = ref([])
const amount = ref(0)
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}
const billTypeOptions = tool.dictList('BILL_TYPE')
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '入库单据',
        dataIndex: 'billId',
        align: 'center'
    },
    {
        title: '单据日期',
        dataIndex: 'billDate',
        align: 'center'
    },
    {
        title: '供应商',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '单据类型',
        dataIndex: 'billType',
        align: 'center'
    },
    {
        title:'审核人',
        dataIndex:'auditUserName',
        align: 'center'
    },
    {
        title:'折扣(%)',
        dataIndex:'rate',
        align: 'center'
    },
    {
        title:'单据应付金额',
        dataIndex:'paymentAmount',
        align:'center'
    }

]
const detailColumns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1
    },
    {
        title: '物料编码',
        dataIndex: 'materialCode'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName'
    },
    {
        title: '规格型号',
        dataIndex: 'materialSpecification'
    },
    {
        title: '单位',
        dataIndex: 'materialUnit'
    },
    {
        title: '数量',
        dataIndex: 'qty'
    },
    {
        title: '单价(元)',
        dataIndex: 'price'
    },
    {
        title: '金额(元)',
        dataIndex: 'amount',
        customRender: ({ text, record }) => {
            let money = 0;
            let recordData = cloneDeep(record);
            if (recordData.qty && recordData.price) {
                money = Math.round(recordData.qty * recordData.price * 100) / 100
            }
            return money
        }
    }
]
// 操作栏通过权限判断是否显示
if (hasPerm(['wmsWarehouseReceiptEdit', 'wmsWarehouseReceiptDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '150px'
    })
}

// 行点击
const currentTableId = ref("")
const rowClick = (record) => {
    return {
        onClick: () => {
            currentTableId.value = record.id
            toDetail(record.id)
        }
    }
}
const rowClassName = (record, index) => {
	return record.id === currentTableId.value ? 'red' : 'blue'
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
            if (selectedRows.length > 0) {
                disabledFlag.value = selectedRows.some((item) => item.ifAudit === true)

            } else {
                disabledFlag.value = false
            }
        }
    }
}

// 获取明细
const toDetail = (billId) => {
    wmsWarehouseReceiptApi.wmsWarehouseReceiptGetListByBillIdl(({ billId })).then((res) => {
        detailDataSource.value = cloneDeep(res)
        changeTotalPrice(detailDataSource.value)
    })
}

// 计算总金额
const changeTotalPrice = (arr) => {
    let sum = 0;

    sum = arr?.filter((item) => item.qty && item.price)?.reduce((a, c) => {
        let total = 0
        if (c.qty && c.price) {
            total = a + c.qty * c.price
        }
        return total
    }, 0)
    console.log('sum', sum)
    amount.value = sum
}
const getSupplierList = () => {
    srmSupplierApi.srmSupplierList().then((res) => {
        supplierList.value = res
    })
}
getSupplierList();
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    // billDate范围查询条件重载
    if (searchFormParam.billDate) {
        searchFormParam.startBillDate = searchFormParam.billDate[0]
        searchFormParam.endBillDate = searchFormParam.billDate[1]
        delete searchFormParam.billDate
    }
    return wmsWarehouseReceiptApi.wmsWarehouseReceiptPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}



</script>
<style lang="less" scoped>
.color1{
    font-size:16px;
    font-weight:700;
    color:red;
}
:deep(.ant-table-tbody .red) {
	background-color: #bae7ff !important;
}
.blue{
    background-color:blue !important;
}
</style>