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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('workwearLedgerAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('workwearLedgerBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchWorkwearLedger"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('workwearLedgerEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['workwearLedgerEdit', 'workwearLedgerDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWorkwearLedger(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('workwearLedgerDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="workwearledger">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import workwearLedgerApi from '@/api/biz/workwearLedgerApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '工装编码',            
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '工装名称',            
            dataIndex: 'name',
            align:'center'
        },
        {
            title: '尺码规格',            
            dataIndex: 'specification',
            align:'center'
        },
        {
            title: '工装数量',            
            dataIndex: 'count',
            align:'center'
        },
        {
            title: '单位',            
            dataIndex: 'unit',
            align:'center'
        },
        {
            title: '生产厂家',            
            dataIndex: 'manufacturer',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['workwearLedgerEdit', 'workwearLedgerDelete'])) {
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
        return workwearLedgerApi.workwearLedgerPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteWorkwearLedger = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        workwearLedgerApi.workwearLedgerDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchWorkwearLedger = (params) => {
        workwearLedgerApi.workwearLedgerDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
