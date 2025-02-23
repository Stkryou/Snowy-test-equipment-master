<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="供应商编码" name="supplierCode">
                        <a-input v-model:value="searchFormState.supplierCode" placeholder="请输入供应商编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商名称" name="supplierName">
                        <a-input v-model:value="searchFormState.supplierName" placeholder="请输入供应商名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="手机号码" name="supplierSmartphone">
                        <a-input v-model:value="searchFormState.supplierSmartphone" placeholder="请输入手机号码" />
                    </a-form-item>
                </a-col>

                <a-col :span="6" v-show="advanced">
                    <a-form-item label="启用标志" name="enabled">
                        <a-select v-model:value="searchFormState.enabled">
                            <a-select-option :value="true">启用</a-select-option>
                            <a-select-option :value="false">未启用</a-select-option>
                        </a-select>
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
    <a-card :style="{ marginTop: '16px' }">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('wmsSupplierAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('wmsSupplierBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchWmsSupplier" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'enabled'">
                    <a-switch checked-children="启用" un-checked-children="禁用" :checked="record.enabled"
                        @change="handelStatusChange(record)" />
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('wmsSupplierEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['wmsSupplierEdit', 'wmsSupplierDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWmsSupplier(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('wmsSupplierDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="wmsSupplier">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import wmsSupplierApi from '@/api/wms/wmsSupplierApi'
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
        title: '供应商编码',
        dataIndex: 'supplierCode',
        align: 'center'
    },
    {
        title: '供应商名称',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '手机号码',
        dataIndex: 'supplierSmartphone',
        align: 'center'
    },
    {
        title: '联系人',
        dataIndex: 'supplierContact',
        align: 'center'
    },
    {
        title: '统一社会信用代码',
        dataIndex: 'supplierUsci',
        align: 'center'
    },
    {
        title: '联系地址',
        dataIndex: 'supplierAddress',
        align: 'center'
    },
    {
        title: '启用标志:',
        dataIndex: 'enabled',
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
if (hasPerm(['wmsSupplierEdit', 'wmsSupplierDelete'])) {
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
    return wmsSupplierApi.wmsSupplierPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteWmsSupplier = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    wmsSupplierApi.wmsSupplierDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchWmsSupplier = (params) => {
    wmsSupplierApi.wmsSupplierDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
const handelStatusChange = (record) => {
    record.enabled = !record.enabled;
    wmsSupplierApi
        .wmsSupplierSubmitForm(record, record.id).then(() => {
            tableRef.value.refresh(true);
        });
};
</script>
