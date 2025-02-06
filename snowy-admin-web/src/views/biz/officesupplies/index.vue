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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOfficeSuppliesAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <a-button type="primary" @click="receiveFormRef.onOpen()" v-if="hasPerm('bizOfficeSuppliesAdd')">
                        <template #icon><plus-outlined /></template>
                        领用
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizOfficeSuppliesBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizOfficeSupplies"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'status'">
                    <a-switch :checked="record.status===1" @change="handleStatusChange(record)" checked-children="开" un-checked-children="关" />
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizOfficeSuppliesEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizOfficeSuppliesEdit', 'bizOfficeSuppliesDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficeSupplies(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizOfficeSuppliesDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <ReceiveForm ref="receiveFormRef" />
</template>

<script setup name="officesupplies">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import ReceiveForm from './receiveform.vue'
    import bizOfficeSuppliesApi from '@/api/biz/bizOfficeSuppliesApi'
    const tableRef = ref()
    const formRef = ref()
    const receiveFormRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
    {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
        {
            title: '用品名称',
            dataIndex: 'suppliesName',
            align:'center',
        },
        {
            title: '单位',
            dataIndex: 'suppliesUnit',
            align:'center',
        },
        {
            title: '状态',
            dataIndex: 'status',
            align:'center',
        },
        {
            title:'库存',
            dataIndex:'num',
            align:'center',
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizOfficeSuppliesEdit', 'bizOfficeSuppliesDelete'])) {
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
        return bizOfficeSuppliesApi.bizOfficeSuppliesPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizOfficeSupplies = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizOfficeSuppliesApi.bizOfficeSuppliesDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizOfficeSupplies = (params) => {
        bizOfficeSuppliesApi.bizOfficeSuppliesDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
    // 启用禁用
    const handleStatusChange = (record) => {
        let params = {  
            id: record.id,
            status: record.status === 1 ? 0 : 1
        }
        bizOfficeSuppliesApi.bizOfficeSuppliesSubmitForm(params,true).then(() => {
            tableRef.value.refresh(true)
        })
    }
</script>
