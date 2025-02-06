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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOfficeSuppliesAddAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizOfficeSuppliesAddBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizOfficeSuppliesAdd"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizOfficeSuppliesAddEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizOfficeSuppliesAddEdit', 'bizOfficeSuppliesAddDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficeSuppliesAdd(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizOfficeSuppliesAddDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="officesuppliesadd">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizOfficeSuppliesAddApi from '@/api/biz/bizOfficeSuppliesAddApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
        
        {
            title: '办公用品名称',
            dataIndex: 'officeSuppliesName',
            align:'center',
        },
        {
            title: '单位',
            dataIndex: 'unit',
            align:'center',
        },
        {
            title: '入库数量',
            dataIndex: 'addNum',
            align:'center',
        },
        {
            title: '入库人',
            dataIndex: 'createUserName',
            align:'center',
        },
        {
            title: '入库时间',
            dataIndex: 'createTime',
            align:'center',
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizOfficeSuppliesAddEdit', 'bizOfficeSuppliesAddDelete'])) {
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
        return bizOfficeSuppliesAddApi.bizOfficeSuppliesAddPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizOfficeSuppliesAdd = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizOfficeSuppliesAddApi.bizOfficeSuppliesAddDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizOfficeSuppliesAdd = (params) => {
        bizOfficeSuppliesAddApi.bizOfficeSuppliesAddDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
