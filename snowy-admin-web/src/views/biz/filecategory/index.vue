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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizFileCategoryAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizFileCategoryBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizFileCategory"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizFileCategoryEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizFileCategoryEdit', 'bizFileCategoryDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizFileCategory(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizFileCategoryDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="filecategory">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizFileCategoryApi from '@/api/biz/bizFileCategoryApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '类型名称',
            dataIndex: 'categoryName'
        },
        {
            title: '父ID',
            dataIndex: 'parentId'
        },
        {
            title: '排序',
            dataIndex: 'sort'
        },
        {
            title: '备注 ',
            dataIndex: 'notes'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizFileCategoryEdit', 'bizFileCategoryDelete'])) {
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
        return bizFileCategoryApi.bizFileCategoryPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizFileCategory = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizFileCategoryApi.bizFileCategoryDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizFileCategory = (params) => {
        bizFileCategoryApi.bizFileCategoryDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
