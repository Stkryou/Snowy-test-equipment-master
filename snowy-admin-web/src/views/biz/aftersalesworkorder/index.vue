<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="关键字" name="searchKey">
                        <a-input v-model:value="searchFormState.searchKey" placeholder="请输入合同订单编号或名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('afterSalesWorkOrderAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('afterSalesWorkOrderBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizAfterSalesWorkOrder"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record,index }">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'maintenanceTime'">
                    <span v-if="record.maintenanceTime">{{dayjs(record.maintenanceTime).format('YYYY-MM-DD')}}</span>
                </template>
                <template v-if="column.dataIndex==='serviceType'">
                    {{ $TOOL.dictTypeData('SERVICE_TYPE', record.serviceType) }}
                </template>
                
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('afterSalesWorkOrderEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['afterSalesWorkOrderEdit', 'afterSalesWorkOrderDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizAfterSalesWorkOrder(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('afterSalesWorkOrderDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="aftersalesworkorder">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizAfterSalesWorkOrderApi from '@/api/biz/bizAfterSalesWorkOrderApi'
    import dayjs from 'dayjs'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
        {
            title: '合同订单',
            dataIndex: 'contractTitle',
            align:'center',
        },
        {
            title: '故障现象',
            dataIndex: 'faultPhenomenon',
            align:'center',
        },
        {
            title: '影响程度',
            dataIndex: 'degreeOfImpact',
            align:'center',
        },
        {
            title: '服务类型',
            dataIndex: 'serviceType',
            align:'center',
        },
        {
            title: '服务地点',
            dataIndex: 'serviceLocation',
            align:'center',
        },
        {
            title: '更换零部件',
            dataIndex: 'replaceParts',
            align:'center',
        },
        {
            title: '维修时间',
            dataIndex: 'maintenanceTime',
            align:'center',
        },
        {
            title: '维修结果',
            dataIndex: 'repairResults',
            align:'center',
        },
        {
            title: '客户反馈',
            dataIndex: 'customerFeedback',
            align:'center',
        },
        {
            title: '备注',
            dataIndex: 'notes',
            align:'center',
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['afterSalesWorkOrderEdit', 'afterSalesWorkOrderDelete'])) {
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
        return bizAfterSalesWorkOrderApi.bizAfterSalesWorkOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizAfterSalesWorkOrder = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizAfterSalesWorkOrderApi.bizAfterSalesWorkOrderDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizAfterSalesWorkOrder = (params) => {
        bizAfterSalesWorkOrderApi.bizAfterSalesWorkOrderDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
