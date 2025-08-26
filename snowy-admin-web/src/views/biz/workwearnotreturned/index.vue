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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('workwearNotReturnedAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('workwearNotReturnedBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchWorkwearNotReturned"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('workwearNotReturnedEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['workwearNotReturnedEdit', 'workwearNotReturnedDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWorkwearNotReturned(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('workwearNotReturnedDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="workwearnotreturned">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import workwearNotReturnedApi from '@/api/biz/workwearNotReturnedApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '出库单编码',            
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '工装ID',            
            dataIndex: 'workwearId',
            align:'center'
        },
        {
            title: '出库目的',            
            dataIndex: 'outTarget',
            align:'center'
        },
        {
            title: '出库数量',            
            dataIndex: 'outCount',
            align:'center'
        },
        {
            title: '单位',            
            dataIndex: 'unit',
            align:'center'
        },
        {
            title: '出库人ID',            
            dataIndex: 'outClerkId',
            align:'center'
        },
        {
            title: '出库人姓名',            
            dataIndex: 'outClerkName',
            align:'center'
        },
        {
            title: '备注',            
            dataIndex: 'remark',
            align:'center'
        },
        {
            title: '扩展信息',            
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['workwearNotReturnedEdit', 'workwearNotReturnedDelete'])) {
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
        return workwearNotReturnedApi.workwearNotReturnedPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteWorkwearNotReturned = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        workwearNotReturnedApi.workwearNotReturnedDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchWorkwearNotReturned = (params) => {
        workwearNotReturnedApi.workwearNotReturnedDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
