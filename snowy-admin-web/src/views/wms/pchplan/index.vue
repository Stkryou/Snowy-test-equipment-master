<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="计划编号" name="billId">
                        <a-input v-model:value="searchFormState.billId" placeholder="请输入计划编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="申请日期" name="applyDate">
                        <a-range-picker v-model:value="searchFormState.applyDate" value-format="YYYY-MM-DD HH:mm:ss"
                            show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="采购类型" name="planType">
                        <!-- <a-input v-model:value="searchFormState.planType" placeholder="请输入采购类型" /> -->
                        <a-select v-model:value="searchFormState.planType" placeholder="请选择采购类型" :options="pchPlanTypeList" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('pchPlanAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('pchPlanBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchPchPlan" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'planType'">
                    {{ $TOOL.dictTypeData('PCHPLAN_TYPE', record.planType) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('pchPlanEdit')">编辑</a>
                        <a-popconfirm title="确认审核当前计划？" @confirm="auditPchPlan(record)">
                            <a-button type="link" size="small" v-if="hasPerm('pchPlanDelete')">审核</a-button>
                        </a-popconfirm>
                        <a-popconfirm title="确定要删除吗？" @confirm="deletePchPlan(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('pchPlanDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="pchplan">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import pchPlanApi from '@/api/wms/pchPlanApi'
import tool from '@/utils/tool'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const pchPlanTypeList = tool.dictList('PCHPLAN_TYPE')
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 60,
        customRender: ({ index }) => {
            return index + 1
        }
    },
    {
        title: '计划编号',
        dataIndex: 'billId',
        align: 'center',
        sorter: (a, b) => a.billId - b.billId,
    },
    {
        title: '申请日期',
        dataIndex: 'applyDate',
        align: 'center',
        sorter: (a, b) => a.applyDate - b.applyDate,
    },
    {
        title: '计划到货日期',
        dataIndex: 'arrivalDate',
        sorter: (a, b) => a.arrivalDate - b.arrivalDate,
        align: 'center',
    },
    {
        title: '采购类型',
        dataIndex: 'planType',
        align: 'center'
    },
    {
        title: '是否审核',
        dataIndex: 'ifAudit',
        customRender: ({ text }) => {
            return text ? '已审核' : '未审核'
        },
        align: 'center',
    },
    {
        title: '制单人',
        dataIndex: 'storeId',
        align: 'center',
    },
    {
        title: '备注',
        dataIndex: 'notes',
        align: 'center',
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['pchPlanEdit', 'pchPlanDelete'])) {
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
    // applyDate范围查询条件重载
    if (searchFormParam.applyDate) {
        searchFormParam.startApplyDate = searchFormParam.applyDate[0]
        searchFormParam.endApplyDate = searchFormParam.applyDate[1]
        delete searchFormParam.applyDate
    }
    return pchPlanApi.pchPlanPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deletePchPlan = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    pchPlanApi.pchPlanDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchPchPlan = (params) => {
    pchPlanApi.pchPlanDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
// 审核计划
const auditPchPlan = (record) => {
    pchPlanApi.pchPlanAudit({ id: record.id }).then(() => {
        message.success('计划审核成功')
        tableRef.value.refresh(true)
    })
}
</script>
