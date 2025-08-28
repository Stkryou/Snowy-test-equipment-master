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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizSystemManagementAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizSystemManagementBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizSystemManagement"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizSystemManagementEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizSystemManagementEdit', 'bizSystemManagementDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizSystemManagement(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizSystemManagementDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="systemmanagement">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizSystemManagementApi from '@/api/biz/bizSystemManagementApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '标题',            
            dataIndex: 'title',
            align:'center'
        },
        {
            title: '封面图',            
            dataIndex: 'image',
            align:'center'
        },
        {
            title: '内容',            
            dataIndex: 'content',
            align:'center'
        },
        {
            title: '用户名称',            
            dataIndex: 'userName',
            align:'center'
        },
        {
            title: '当前状态',            
            dataIndex: 'currentState',
            align:'center'
        },
        {
            title: '新增/审查',            
            dataIndex: 'additionOrReview',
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
    if (hasPerm(['bizSystemManagementEdit', 'bizSystemManagementDelete'])) {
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
        return bizSystemManagementApi.bizSystemManagementPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizSystemManagement = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizSystemManagementApi.bizSystemManagementDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizSystemManagement = (params) => {
        bizSystemManagementApi.bizSystemManagementDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
