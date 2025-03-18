<template>
    <!-- 工艺内容 -->
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="工艺流程名称" name="flowName">
                        <a-input v-model:value="searchFormState.flowName" placeholder="请输入工艺流程名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="生产类别" name="produceCategory">
                        <a-select v-model:value="searchFormState.produceCategory" placeholder="请选择生产类别">
                            <a-select-option v-for="item in productionTypeOptions" :key="item.value"
                                :value="item.label"></a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="工艺类型" name="processType">
                        <a-select v-model:value="searchFormState.processType" placeholder="请选择工艺类型">
                            <a-select-option v-for="item in technologyTypeOptions" :key="item.value"
                                :value="item.label"></a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="启用/禁用" name="enabled">
                        <a-select v-model:value="searchFormState.enabled" placeholder="请选择启用/禁用状态">
                            <a-select-option value="">全部</a-select-option>
                            <a-select-option :value="1">启用</a-select-option>
                            <a-select-option :value="0">禁用</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <a @click="toggleAdvanced" style="margin-left: 8px">
                        {{ advanced ? '收起' : '展开' }}
                        <component :is="advanced ? 'up-outlined' : 'down-outlined'" />
                    </a>
                </a-col>
            </a-row>
        </a-form>
    </a-card>
    <a-card :bordered="false" style="margin-top: 16px">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizMesProcessFlowAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizMesProcessFlowBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizMesProcessFlow" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'enabled'">
                    <a-switch :checked="record.enabled" :loading="submitLoading" @change="handelStatusChange(record)" />
                </template>
                <template v-else-if="column.dataIndex === 'productionType'">
                    {{ $TOOL.dictTypeData('PRODUCTION_TYPE', record.productionType) }}
                </template>
                <template v-else-if="column.dataIndex === 'processType'">
                    {{ $TOOL.dictTypeData('TECHNOLOGY_TYPE', record.processType) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>

                        <a @click="toFlow(record)" v-if="hasPerm('processFlow')">流程</a>
                        <a-divider type="vertical" v-if="hasPerm(['processFlow', 'processParameter'], 'and')" />
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('processParameter')">参数</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['processParameter', 'bizMesProcessFlowEdit'], 'and')" />
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizMesProcessFlowEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizMesProcessFlowEdit', 'bizMesProcessFlowDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizMesProcessFlow(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizMesProcessFlowDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="mesprocessflow">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import tool from '@/utils/tool'
import bizMesProcessFlowApi from '@/api/biz/bizMesProcessFlowApi'
import { useRouter } from 'vue-router'
const router = useRouter()
const searchFormState = ref({})
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const productionTypeOptions = ref(tool.dictList('PRODUCTION_TYPE'))
console.log(productionTypeOptions.value, 'productionTypeOptions')
const technologyTypeOptions = ref(tool.dictList('TECHNOLOGY_TYPE'))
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
        title: '工艺流程编码',
        dataIndex: 'flowCode',
        align: 'center'
    },
    {
        title: '工艺流程名称',
        dataIndex: 'flowName',
        align: 'center'
    },
    {
        title: '描述',
        dataIndex: 'description',
        align: 'center',
        ellipsis: true
    },
    {
        title: '生产类别',
        dataIndex: 'produceCategory',
        align: 'center',
    },
    {
        title: '工艺类型',
        dataIndex: 'processType',
        align: 'center',
    },
    {
        title: '启用/禁用',
        dataIndex: 'enabled',
        align: 'center'
    },
    {
        title: '创建人',
        dataIndex: 'createUserName',
        align: 'center'
    },
    {
        title: '创建时间',
        dataIndex: 'createTime',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'notes',
        align: 'center',
        ellipsis: true
    }

]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizMesProcessFlowEdit', 'bizMesProcessFlowDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '250px'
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
    return bizMesProcessFlowApi.bizMesProcessFlowPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizMesProcessFlow = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizMesProcessFlowApi.bizMesProcessFlowDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizMesProcessFlow = (params) => {
    bizMesProcessFlowApi.bizMesProcessFlowDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
const handelStatusChange = (record) => {
    record.enabled = record.enabled == 1 ? 0 : 1
    console.log(record, 'record')
    bizMesProcessFlowApi.bizMesProcessFlowSubmitForm(record, record.id).then(() => {
        tableRef.value.refresh(true)
    })
}
//跳转工艺流程
const toFlow = (record) => {
    router.push({
        name: "flow",
        params: {
            id: record.id,
        },
    })
};
</script>
