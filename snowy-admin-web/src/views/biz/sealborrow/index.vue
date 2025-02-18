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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizSealBorrowAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizSealBorrowBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizSealBorrow"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizSealBorrowEdit') && !record.returnTime" >归还</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizSealBorrowEdit', 'bizSealBorrowDelete'],'and') && !record.returnTime" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizSealBorrow(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizSealBorrowDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="sealborrow">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizSealBorrowApi from '@/api/biz/bizSealBorrowApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:60
        },
        {
            title: '印章',
            dataIndex: 'sealName',
            align:'center'
        },
        {
            title: '借用人',
            dataIndex: 'borrowName',
            align:'center'
        },
        {
            title: '借用时间',
            dataIndex: 'borrowTime',
            align:'center'
        },
        {
            title: '归还时间',
            dataIndex: 'returnTime',
            align:'center'
        },
        {
            title: '备注',
            dataIndex: 'remark',
            align:'center'
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizSealBorrowEdit', 'bizSealBorrowDelete'])) {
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
        return bizSealBorrowApi.bizSealBorrowPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizSealBorrow = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizSealBorrowApi.bizSealBorrowDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizSealBorrow = (params) => {
        bizSealBorrowApi.bizSealBorrowDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
