<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="物料编码" name="materialCode">
                        <a-input v-model:value="searchFormState.materialCode" placeholder="请输入物料编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="物料名称" name="materialName">
                        <a-input v-model:value="searchFormState.materialName" placeholder="请输入物料名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="服务范围" name="serviceArea">
                        <a-select v-model:value="searchFormState.serviceArea" placeholder="请选择服务范围"
                            :options="serviceAreaOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="物料类别" name="materialType">
                        <a-select v-model:value="searchFormState.materialType" placeholder="请选择物料类别"
                            :options="materialTypeOptions" />
                    </a-form-item>
                </a-col>

                <!-- <a-col :span="6" v-show="advanced">
                    <a-form-item label="物料条码" name="materialBarCode">
                        <a-input v-model:value="searchFormState.materialBarCode" placeholder="请输入物料条码" />
                    </a-form-item>
                </a-col> -->
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="企业性质" name="enterpriseProperty">
                        <a-select v-model:value="searchFormState.enterpriseProperty" placeholder="请选择企业性质"
                            :options="enterprisePropertyOptions" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('wmsMaterialAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('wmsMaterialBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchWmsMaterial" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'serviceArea'">
                    {{ $TOOL.dictTypeData('SERVICE_AREA', record.serviceArea) }}
                </template>
                <template v-if="column.dataIndex === 'materialType'">
                    {{ $TOOL.dictTypeData('MATERIAL_TYPE', record.materialType) }}
                </template>
                <template v-if="column.dataIndex === 'materialUnit'">
                    {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
                </template>
                <template v-if="column.dataIndex === 'supplierLevel'">
                    {{ $TOOL.dictTypeData('SUPPLIER_LEVEL', record.supplierLevel) }}
                </template>
                <template v-if="column.dataIndex === 'enterpriseProperty'">
                    {{ $TOOL.dictTypeData('ENTERPRISE_PROPERTY', record.enterpriseProperty) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('wmsMaterialEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['wmsMaterialEdit', 'wmsMaterialDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWmsMaterial(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('wmsMaterialDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="material">
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import wmsMaterialApi from '@/api/wms/wmsMaterialApi'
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
        title: '物料类别',
        dataIndex: 'materialType',
        align: 'center'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName',
        align: 'center'
    },
    // {
    //     title: '物料条码',
    //     dataIndex: 'materialBarCode',
    //     align: 'center'
    // },
    {
        title: '物料单位',
        dataIndex: 'materialUnit',
        align: 'center'
    },
    {
        title: '规格型号',
        dataIndex: 'materialSpecification',
        align: 'center'
    },
    {
        title: '供应商级别',
        dataIndex: 'supplierLevel',
        align: 'center'
    },
    {
        title: '服务范围',
        dataIndex: 'serviceArea',
        align: 'center'
    },
    {
        title: '企业性质',
        dataIndex: 'enterpriseProperty',
        align: 'center'
    },

    {
        title: '最近进价',
        dataIndex: 'latestPurchasePrice',
        align: 'center'
    },
    {
        title: '最近出价',
        dataIndex: 'latestBid',
        align: 'center'
    },
    {
        title:'最大库存',
        dataIndex: 'maxStock',
        align: 'center'
    },
    {
        title:'最小库存',
        dataIndex:'minStock',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'note',
        align: 'center'
    },
    // {
    //     title: '扩展信息',
    //     dataIndex: 'extJson'
    // },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['wmsMaterialEdit', 'wmsMaterialDelete'])) {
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
    return wmsMaterialApi.wmsMaterialPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteWmsMaterial = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    wmsMaterialApi.wmsMaterialDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchWmsMaterial = (params) => {
    wmsMaterialApi.wmsMaterialDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
const serviceAreaOptions = tool.dictList('SERVICE_AREA')
const materialTypeOptions = tool.dictList('MATERIAL_TYPE')
const enterprisePropertyOptions = tool.dictList('ENTERPRISE_PROPERTY')
</script>
