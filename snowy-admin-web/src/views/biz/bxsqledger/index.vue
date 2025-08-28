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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizBxsqLedgerAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizBxsqLedgerBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizBxsqLedger"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizBxsqLedgerEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizBxsqLedgerEdit', 'bizBxsqLedgerDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizBxsqLedger(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizBxsqLedgerDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="bxsqledger">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizBxsqLedgerApi from '@/api/biz/bizBxsqLedgerApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '报销人',            
            dataIndex: 'bxr',
            align:'center'
        },
        {
            title: '报销部门',            
            dataIndex: 'bxbm',
            align:'center'
        },
        {
            title: '费用所属部门',            
            dataIndex: 'fyssbm',
            align:'center'
        },
        {
            title: '费用类型',            
            dataIndex: 'fylx',
            align:'center'
        },
        {
            title: '报销金额',            
            dataIndex: 'bxje',
            align:'center'
        },
        {
            title: '冲借款金额',            
            dataIndex: 'cjkje',
            align:'center'
        },
        {
            title: '实际报销金额',            
            dataIndex: 'sjje',
            align:'center'
        },
        {
            title: '报销时间',            
            dataIndex: 'bxsj',
            align:'center'
        },
        {
            title: '扩展信息',            
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizBxsqLedgerEdit', 'bizBxsqLedgerDelete'])) {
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
        return bizBxsqLedgerApi.bizBxsqLedgerPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizBxsqLedger = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizBxsqLedgerApi.bizBxsqLedgerDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizBxsqLedger = (params) => {
        bizBxsqLedgerApi.bizBxsqLedgerDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
