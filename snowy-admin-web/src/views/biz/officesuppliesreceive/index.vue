<template>
    <a-card :bordered="false">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <!-- <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOfficeSuppliesReceiveAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizOfficeSuppliesReceiveBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizOfficeSuppliesReceive" />
                </a-space>
            </template> -->
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'receiveStatus'">
                    <a-tag v-if="record.receiveStatus === 0" color="#f50">待审核</a-tag>
                    <a-tag v-if="record.receiveStatus === 1" color="#2db7f5">审核通过</a-tag>
                    <a-tag v-if="record.receiveStatus === 2" color="#108ee9">审核未通过</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizOfficeSuppliesReceiveEdit') && record.receiveStatus == 0">审核</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizOfficeSuppliesReceiveEdit', 'bizOfficeSuppliesReceiveDelete'], 'and') && record.receiveStatus ==0" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficeSuppliesReceive(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizOfficeSuppliesReceiveDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="officesuppliesreceive">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizOfficeSuppliesReceiveApi from '@/api/biz/bizOfficeSuppliesReceiveApi'
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: '60px'
    },
    {
        title: '办公用品名称',
        dataIndex: 'officeSuppliesName',
        align: 'center',
    },
    {
        title: '领用数量',
        dataIndex: 'receiveNum',
        align: 'center',
    },

    {
        title: '领用审核状态',
        dataIndex: 'receiveStatus',
        align: 'center',
    },
    {
        title: '审核意见',
        dataIndex: 'auditOpinion',
        align: 'center',
    },
    {
        title: '审核人',
        dataIndex: 'auditName',
        align: 'center',
    },
    {
        title: '备注',
        dataIndex: 'remark',
        align: 'center',
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizOfficeSuppliesReceiveEdit', 'bizOfficeSuppliesReceiveDelete'])) {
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
    return bizOfficeSuppliesReceiveApi.bizOfficeSuppliesReceivePage(parameter).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizOfficeSuppliesReceive = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizOfficeSuppliesReceiveApi.bizOfficeSuppliesReceiveDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizOfficeSuppliesReceive = (params) => {
    bizOfficeSuppliesReceiveApi.bizOfficeSuppliesReceiveDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
