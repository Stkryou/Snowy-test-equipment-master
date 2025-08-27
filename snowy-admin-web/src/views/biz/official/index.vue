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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOfficialAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizOfficialBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizOfficial"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizOfficialEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizOfficialEdit', 'bizOfficialDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficial(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizOfficialDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="official">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizOfficialApi from '@/api/biz/bizOfficialApi'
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
            title: '摘要',            
            dataIndex: 'digest',
            align:'center'
        },
        {
            title: '类型',            
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '发布位置',            
            dataIndex: 'place',
            align:'center'
        },
        {
            title: '状态',            
            dataIndex: 'status',
            align:'center'
        },
        {
            title: '排序',            
            dataIndex: 'sortCode',
            align:'center'
        },
        {
            title: '当前状态',            
            dataIndex: 'currentState',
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
    if (hasPerm(['bizOfficialEdit', 'bizOfficialDelete'])) {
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
        return bizOfficialApi.bizOfficialPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizOfficial = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizOfficialApi.bizOfficialDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizOfficial = (params) => {
        bizOfficialApi.bizOfficialDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
