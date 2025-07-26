<template>
    <a-card :bordered="false">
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizAfterSalesReturnVisitRecordAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <!-- <a-button type="primary" @click="CustomersatisfactionformRef.onOpen()" >顾客满意度调查</a-button> -->
                    <xn-batch-button
                        v-if="hasPerm('bizAfterSalesReturnVisitRecordBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizAfterSalesReturnVisitRecord"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'satisfaction'">
                    <a @click="customersatisfactionformDetailRef.onOpen(record)">详情</a>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizAfterSalesReturnVisitRecordEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizAfterSalesReturnVisitRecordEdit', 'bizAfterSalesReturnVisitRecordDelete'], 'and')" />
                         <a @click="CustomersatisfactionformRef.onOpen(record)">生成调查表</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizAfterSalesReturnVisitRecordEdit', 'bizAfterSalesReturnVisitRecordDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizAfterSalesReturnVisitRecord(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizAfterSalesReturnVisitRecordDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <Customersatisfactionform ref="CustomersatisfactionformRef" @successful="tableRef.refresh(true)" />
    <customersatisfactionformDetail ref="customersatisfactionformDetailRef" />
</template>

<script setup name="aftersalesreturnvisitrecord">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import Customersatisfactionform from './customersatisfactionform.vue'
    import bizAfterSalesReturnVisitRecordApi from '@/api/biz/bizAfterSalesReturnVisitRecordApi'
    import customersatisfactionformDetail from './customersatisfactionformDetail.vue'
    const tableRef = ref()
    const formRef = ref()
    const CustomersatisfactionformRef = ref()
    const customersatisfactionformDetailRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '计划编号',            
            dataIndex: 'planNo',
            align:'center'
        },
        {
            title: '回访时间',            
            dataIndex: 'visitTime',
            align:'center'
        },
        {
            title: '联系方式',            
            dataIndex: 'contactWay',
            align:'center'
        },
        {
            title: '反馈内容',            
            dataIndex: 'customerFeedback',
            align:'center'
        },
        {
            title: '满意度',            
            dataIndex: 'satisfaction',
            align:'center'
        },
        {
            title: '问题描述',            
            dataIndex: 'problemDesc',
            align:'center'
        },
        {
            title: '处理建议',            
            dataIndex: 'handlingSuggestion',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizAfterSalesReturnVisitRecordEdit', 'bizAfterSalesReturnVisitRecordDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '250px'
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
        return bizAfterSalesReturnVisitRecordApi.bizAfterSalesReturnVisitRecordPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizAfterSalesReturnVisitRecord = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizAfterSalesReturnVisitRecordApi.bizAfterSalesReturnVisitRecordDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizAfterSalesReturnVisitRecord = (params) => {
        bizAfterSalesReturnVisitRecordApi.bizAfterSalesReturnVisitRecordDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
