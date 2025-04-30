<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="供应商名称" name="supplierName">
                        <a-input v-model:value="searchFormState.supplierName" placeholder="请输入供应商名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商分类" name="category">
                        <a-input v-model:value="searchFormState.category" placeholder="请输入供应商分类" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpSupplierAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpSupplierBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpSupplier"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpSupplierEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpSupplierEdit', 'erpSupplierDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpSupplier(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpSupplierDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpsupplier">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpSupplierApi from '@/api/erp/erpSupplierApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '供应商名称',
            dataIndex: 'supplierName',
            align:'center'
        },
        {
            title: '供应商分类',
            dataIndex: 'category',
            align:'center'
        },
        {
            title: '供应商等级',
            dataIndex: 'supplierLevel',
            align:'center'
        },
        {
            title: '签约开始日期',
            dataIndex: 'startDate',
            align:'center'
        },
        {
            title: '结算期限',
            dataIndex: 'settlementPeriod',
            align:'center'
        },
        {
            title: '采购负责人',
            dataIndex: 'supplierChainManager',
            align:'center'
        },
        {
            title: '签约结束日期',
            dataIndex: 'endDate',
            align:'center'
        },
        {
            title: '信用额度',
            dataIndex: 'creditLimit',
            align:'center'
        },
        {
            title: '供应商地区',
            dataIndex: 'address',
            align:'center'
        },
        {
            title: '具体地址',
            dataIndex: 'addressDetail',
            align:'center'
        },
        {
            title: '合同附件',
            dataIndex: 'contract',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpSupplierEdit', 'erpSupplierDelete'])) {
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
        return erpSupplierApi.erpSupplierPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpSupplier = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpSupplierApi.erpSupplierDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpSupplier = (params) => {
        erpSupplierApi.erpSupplierDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
