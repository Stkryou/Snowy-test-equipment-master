<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="工序名称" name="processName">
                        <a-input v-model:value="searchFormState.processName" placeholder="请输入工序名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="启用/禁用" name="enabled">
                        <a-select v-model:value="searchFormState.enabled">
                            <a-select-option value="">全部</a-select-option>
                            <a-select-option :value="true">启用</a-select-option>
                            <a-select-option :value="false">禁用</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>

                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizMesProcessAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizMesProcessBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchBizMesProcess" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'enabled'">
                    <a-switch checked-children="启用" un-checked-children="禁用"
                        :checked="record.enabled == 1 ? true : false" @change="handelStatusChange(record)" />
                </template>
                <template v-if="column.dataIndex === 'processCheck'">
                    <a-tag color="blue" v-if="record.processCheck == true">是</a-tag>
                    <a-tag color="red" v-if="record.processCheck == false">否</a-tag>
                </template>

                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizMesProcessEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizMesProcessEdit', 'bizMesProcessDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizMesProcess(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizMesProcessDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="mesprocess">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'

import bizMesProcessApi from '@/api/mes/bizMesProcessApi'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        align: 'center',
        customRender: ({ index }) => {
            return index + 1
        }
    },
    {
        title: '工序编码',
        dataIndex: 'processCode',
        align: 'center'
    },
    {
        title: '工序名称',
        dataIndex: 'processName',
        align: 'center'
    },
    {
        title: '工序描述',
        dataIndex: 'processDesc',
        align: 'center',
        ellipsis: true,
    },
    {
        title: '是否工序检',
        dataIndex: 'processCheck',
        align: 'center',
    },
    {
        title: '创建人',
        dataIndex: 'createUserName',
        align: 'center'
    },
    {
        title: '创建时间',
        dataIndex: 'createTime',
        align: 'center',

    },


    {
        title: '备注',
        dataIndex: 'notes',
        align: 'center',
        ellipsis: true,
    },
    {
        title: '启用/禁用',
        dataIndex: 'enabled'
    },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizMesProcessEdit', 'bizMesProcessDelete'])) {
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
    const searchFormParam = cloneDeep(searchFormState.value)
    return bizMesProcessApi.bizMesProcessPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizMesProcess = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizMesProcessApi.bizMesProcessDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizMesProcess = (params) => {
    bizMesProcessApi.bizMesProcessDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
const handelStatusChange = (record) => {
    record.enabled = !record.enabled
    console.log(record, 'record')
    bizMesProcessApi.bizMesProcessSubmitForm(record, record.id).then(() => {
        tableRef.value.refresh(true)
    })
}
</script>
