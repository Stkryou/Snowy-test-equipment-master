<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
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
    <a-card style="margin-top: 16px;">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('supplierCertificationAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('supplierCertificationBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchSupplierCertification" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'certificationUrl'">
                    <a-image :src="record.certificationUrl" style="width: 60px; height: 60px" />
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('supplierCertificationEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['supplierCertificationEdit', 'supplierCertificationDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteSupplierCertification(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('supplierCertificationDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="suppliercertification">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import srmSupplierApi from '@/api/srm/srmSupplierApi'
import supplierCertificationApi from '@/api/srm/supplierCertificationApi'
import dayjs from 'dayjs'
const supplierList = ref([])
const searchFormState = ref({})
const searchFormRef = ref()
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
        title: '供应商编码',
        dataIndex: 'supplierNumber',
        align: 'center'
    },
    {
        title: '供应商',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '资质名称',
        dataIndex: 'certificationName',
        align: 'center'
    },
    {
        title: '有效期起始',
        dataIndex: 'certificationStartTime',
        align: 'center',
        customRender: ({ text, record, index }) => {
            return dayjs(text).format('YYYY-MM-DD');
        }
    },
    {
        title: '截止时间',
        dataIndex: 'certificationEndTime',
        align: 'center',
        customRender: ({ text, record, index }) => {
            return dayjs(text).format('YYYY-MM-DD');
        }
    },
    {
        title: '证件URL',
        dataIndex: 'certificationUrl',
        align: 'center'
    },
    // {
    //     title: '扩展信息',
    //     dataIndex: 'extJson'
    // },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['supplierCertificationEdit', 'supplierCertificationDelete'])) {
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
    return supplierCertificationApi.supplierCertificationPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
const getSupplierList = () => {
    srmSupplierApi.srmSupplierList().then((res) => {
        supplierList.value = res
    })
}
getSupplierList();
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteSupplierCertification = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    supplierCertificationApi.supplierCertificationDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchSupplierCertification = (params) => {
    supplierCertificationApi.supplierCertificationDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
