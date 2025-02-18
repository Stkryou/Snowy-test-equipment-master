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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizWorkLogAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizWorkLogBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizWorkLog"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizWorkLogEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizWorkLogEdit', 'bizWorkLogDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizWorkLog(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizWorkLogDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="worklog">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizWorkLogApi from '@/api/biz/bizWorkLogApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '工作时间',
            dataIndex: 'workTime'
        },
        {
            title: '工作内容',
            dataIndex: 'workContent'
        },
        {
            title: '当天时间段(AM:上午 PM:下午)',
            dataIndex: 'dayType'
        },
        {
            title: '星期',
            dataIndex: 'week'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizWorkLogEdit', 'bizWorkLogDelete'])) {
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
        return bizWorkLogApi.bizWorkLogPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizWorkLog = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizWorkLogApi.bizWorkLogDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizWorkLog = (params) => {
        bizWorkLogApi.bizWorkLogDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
