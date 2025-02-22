<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="客户名称" name="customerName">
                        <a-input v-model:value="searchFormState.customerName" placeholder="请输入客户名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="合同标题" name="contractTitle">
                        <a-input v-model:value="searchFormState.contractTitle" placeholder="请输入合同标题" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('afterSalesOrderAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('afterSalesOrderBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizAfterSalesOrder"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('afterSalesOrderEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['afterSalesOrderEdit', 'afterSalesOrderDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizAfterSalesOrder(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('afterSalesOrderDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="aftersalesorder">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizAfterSalesOrderApi from '@/api/biz/bizAfterSalesOrderApi'
    import dayjs from 'dayjs'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '序号',
            dataIndex: 'code',
            align: 'center',
            width:'60px'
        },
        {
            title: '客户名称',
            dataIndex: 'customerName',
            align: 'center',
        },
        {
            title: '合同标题',
            dataIndex: 'contractTitle',
            align: 'center',
        },
        {
            title: '合同编号',
            dataIndex: 'contractCode',
            align: 'center',
        },
        {
            title: '合同金额',
            dataIndex: 'contractMoney',
            align: 'center',
        },
        {
            title: '产品型号',
            dataIndex: 'productModel',
            align: 'center',
        },
        {
            title: '序列号',
            dataIndex: 'sn',
            align: 'center',
        },
        {
            title: '合同签订日期',
            dataIndex: 'signingDate',
            align: 'center',
        },
        {
            title: '内部负责人',
            dataIndex: 'internalManagerName',
            align: 'center',
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['afterSalesOrderEdit', 'afterSalesOrderDelete'])) {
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
        return bizAfterSalesOrderApi.bizAfterSalesOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizAfterSalesOrder = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizAfterSalesOrderApi.bizAfterSalesOrderDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizAfterSalesOrder = (params) => {
        bizAfterSalesOrderApi.bizAfterSalesOrderDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
