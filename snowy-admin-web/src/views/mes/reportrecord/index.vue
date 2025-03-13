<template>
    <a-card :bordered="false">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizReportRecordAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizReportRecordBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizReportRecord" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizReportRecordEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizReportRecordEdit', 'bizReportRecordDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizReportRecord(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizReportRecordDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="reportrecord">

import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizReportRecordApi from '@/api/mes/mesReportRecordApi'
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '报表ID',
        dataIndex: 'reportId',
        align: 'center'
    },
    {
        title: '记录日期',
        dataIndex: 'recodrDate',
        align: 'center'
    },
    {
        title: '扩展信息',
        dataIndex: 'extJson',
        align: 'center'
    },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizReportRecordEdit', 'bizReportRecordDelete'])) {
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
    return bizReportRecordApi.bizReportRecordPage(parameter).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizReportRecord = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizReportRecordApi.bizReportRecordDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizReportRecord = (params) => {
    bizReportRecordApi.bizReportRecordDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
