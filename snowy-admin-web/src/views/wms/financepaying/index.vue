<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="订单名称" name="orderName">
                        <a-input v-model:value="searchFormState.orderName" placeholder="请输入订单名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="物料名称" name="materialName">
                        <a-input v-model:value="searchFormState.materialName" placeholder="请输入物料名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('financePayingAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('financePayingBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchFinancePaying"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex ==='total'">
                    {{record.qty * record.price}}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('financePayingEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['financePayingEdit', 'financePayingDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteFinancePaying(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('financePayingDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="financepaying">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import financePayingApi from '@/api/wms/financePayingApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '序号',
            dataIndex: 'code',
            align:'center',
            width: '80px',
            customRender: ({ index }) => index + 1,
        },
        {
            title: '订单名称',            
            dataIndex: 'orderName',
            align:'center'
        },
        {
            title: '供应商编码',            
            dataIndex: 'supplierNumber',
            align:'center'
        },
        {
            title: '供应商名称',            
            dataIndex: 'supplierName',
            align:'center'
        },
        {
            title: '物料名称',            
            dataIndex: 'materialName',
            align:'center'
        },
        {
            title:'规格型号',
            dataIndex:'materialSpecification',
            align:'center'
        },
        {
            title: '数量',            
            dataIndex: 'qty',
            align:'center'
        },
        {
            title: '单价',            
            dataIndex: 'price',
            align:'center'
        },
        {
            title: '总价',            
            dataIndex: 'total',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['financePayingEdit', 'financePayingDelete'])) {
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
        return financePayingApi.financePayingPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteFinancePaying = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        financePayingApi.financePayingDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchFinancePaying = (params) => {
        financePayingApi.financePayingDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
