<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="物料名称" name="materialName">
                        <a-input v-model:value="searchFormState.materialName" placeholder="请输入物料名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商" name="supplierId">
                        <a-select v-model:value="searchFormState.supplierId" placeholder="请选择供应商" show-search
                            optionFilterProp="label">
                            <a-select-option :value="item.id" :key="item.id" v-for="item in supplierList"
                                :label="item.supplierName">{{
                                    item.supplierName }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>
    </a-card>
    <a-card :style="{ marginTop: '16px' }">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <!-- <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('stockRemainAdd')">
                        <template #icon><plus-outlined /></template>
新增
</a-button>
<xn-batch-button v-if="hasPerm('stockRemainBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
    :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchStockRemain" />
</a-space> -->
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'materialUnit'">
                    {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
                </template>
                <template v-if="column.dataIndex === 'inventoryAlerts'">
                    <a-tag color="blue" v-if="record.qty>=record.maxStock">超出最大库存</a-tag>
                    <a-tag color="red" v-else-if="record.qty<=record.minStock">库存不足</a-tag>
                    <a-tag v-else-if="record.qty>record.minStock && record.qty < record.maxStock" color="green">库存正常</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('stockRemainEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['stockRemainEdit', 'stockRemainDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteStockRemain(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('stockRemainDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="stockremain">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import srmSupplierApi from '@/api/srm/srmSupplierApi'
import stockRemainApi from '@/api/wms/stockRemainApi'
const searchFormState = ref({})
const searchFormRef = ref()
const supplierList = ref([])
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '物料编码',
        dataIndex: 'materialCode',
        align: 'center'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName',
        align: 'center'
    },
    {
        title: '规格',
        dataIndex: 'materialSpecification',
        align: 'center'
    },
    {
        title: '单位',
        dataIndex: 'materialUnit',
        align: 'center'
    },
    {
        title: '供应商编码',
        dataIndex: 'supplierNumber',
        align: 'center'
    },
    {
        title: '供应商名称',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title:'库存预警',
        dataIndex:'inventoryAlerts',
        align: 'center',
    },
    {
        title: '数量',
        dataIndex: 'qty',
        align: 'center'
    },
    {
        title: '单价',
        dataIndex: 'price',
        align: 'center'
    },
    {
        title: '入库日期',
        dataIndex: 'strInDate',
        align: 'center'
    },
    // {
    //     title: '入库单ID',
    //     dataIndex: 'billId',
    //     align: 'center'
    // },
    // {
    //     title: '扩展信息',
    //     dataIndex: 'extJson'
    // },
]
// 操作栏通过权限判断是否显示
// if (hasPerm(['stockRemainEdit', 'stockRemainDelete'])) {
//     columns.push({
//         title: '操作',
//         dataIndex: 'action',
//         align: 'center',
//         width: '150px'
//     })
// }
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
const getSupplierList = () => {
    srmSupplierApi.srmSupplierList().then((res) => {
        supplierList.value = res
    })
}
getSupplierList();
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    return stockRemainApi.stockRemainPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteStockRemain = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    stockRemainApi.stockRemainDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchStockRemain = (params) => {
    stockRemainApi.stockRemainDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
