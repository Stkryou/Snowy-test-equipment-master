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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('workwearInAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('workwearInBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchWorkwearIn"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('workwearInEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['workwearInEdit', 'workwearInDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWorkwearIn(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('workwearInDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="workwearin">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import workwearInApi from '@/api/biz/workwearInApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '入库单编码',            
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '工装ID',            
            dataIndex: 'workwearId',
            align:'center'
        },
        {
            title: '入库人ID',            
            dataIndex: 'receivingClerkId',
            align:'center'
        },
        {
            title: '入库人姓名',            
            dataIndex: 'receivingClerkName',
            align:'center'
        },
        {
            title: '入库数量',            
            dataIndex: 'inCount',
            align:'center'
        },
        {
            title: '单位',            
            dataIndex: 'unit',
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
    if (hasPerm(['workwearInEdit', 'workwearInDelete'])) {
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
        return workwearInApi.workwearInPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteWorkwearIn = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        workwearInApi.workwearInDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchWorkwearIn = (params) => {
        workwearInApi.workwearInDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
