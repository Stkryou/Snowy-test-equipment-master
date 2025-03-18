<template>
    <!-- 工装信息 -->
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="工装编码" name="toolCode">
                        <a-input v-model:value="searchFormState.toolCode" placeholder="请输入工装编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="工装名称" name="toolName">
                        <a-input v-model:value="searchFormState.toolName" placeholder="请输入工装名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('mesToolInfoAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('mesToolInfoBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchMesToolInfo" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'enabled'">
                    <a-switch checked-children="启用" un-checked-children="禁用"
                        :checked="record.enabled == 1 ? true : false" @change="handelStatusChange(record)" />
                </template>
                <template v-if="column.dataIndex === 'toolUnit'">
                    {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.toolUnit) }}
                </template>

                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('mesToolInfoEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['mesToolInfoEdit', 'mesToolInfoDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteMesToolInfo(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('mesToolInfoDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="mestoolinfo">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import tool from '@/utils/tool'
import mesToolInfoApi from '@/api/biz/mesToolInfoApi'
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
        customRender: ({ index }) => index + 1
    },
    {
        title: '工装编码',
        dataIndex: 'toolCode',
        align: 'center',
    },
    {
        title: '工装名称',
        dataIndex: 'toolName',
        align: 'center',
    },
    {
        title: '规格型号',
        dataIndex: 'toolSpec',
        align: 'center',
    },
    {
        title: '单位',
        dataIndex: 'toolUnit',
        align: 'center',
    },
    {
        title: '状态',
        dataIndex: 'enabled',
        align: 'center',
    },
    {
        title: '创建人',
        dataIndex: 'createUserName',
        align: 'center',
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
    },
    // {
    //     title: '排序码',
    //     dataIndex: 'sortCode'
    // },
    // {
    //     title: '扩展信息',
    //     dataIndex: 'extJson'
    // },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['mesToolInfoEdit', 'mesToolInfoDelete'])) {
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
    if (searchFormParam) {
        tool.trim(searchFormParam)
    }
    return mesToolInfoApi.mesToolInfoPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteMesToolInfo = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    mesToolInfoApi.mesToolInfoDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchMesToolInfo = (params) => {
    mesToolInfoApi.mesToolInfoDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
//切换启用禁用
const handelStatusChange = (record) => {
    record.enabled = record.enabled == 1 ? 0 : 1
    console.log(record, 'record')
    mesToolInfoApi.mesToolInfoSubmitForm(record, record.id).then(() => {
        tableRef.value.refresh(true)
    })
}
</script>
