<template>
    <a-card :bordered="false">
        <a-tabs v-model:activeKey="activeKey">
            <a-tab-pane key="1" tab="个人计划">
                <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState"
                    class="ant-advanced-search-form">
                    <a-row :gutter="24">
                        <a-col :span="6">
                            <a-form-item label="计划类型" name="planType">
                                <a-select v-model:value="searchFormState.planType" placeholder="请选择计划类型">
                                    <a-select-option value="个人周计划">个人周计划</a-select-option>
                                    <a-select-option value="个人月计划">个人月计划</a-select-option>
                                    <a-select-option value="小组周计划">小组周计划</a-select-option>
                                    <a-select-option value="小组月计划">小组月计划</a-select-option>
                                    <a-select-option value="部门周计划">部门周计划</a-select-option>
                                    <a-select-option value="部门月计划">部门月计划</a-select-option>
                                    <a-select-option value="公司年计划">公司年计划</a-select-option>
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
                            <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizPlanTaskAdd_')">
                                <template #icon><plus-outlined /></template>
                                新增
                            </a-button>
                            <xn-batch-button v-if="hasPerm('bizPlanTaskBatchDelete_')" buttonName="批量删除"
                                icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                                @batchCallBack="deleteBatchBizPlanTask" />
                        </a-space>
                    </template>
                    <template #bodyCell="{ column, record, index }">
                        <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                        <template v-if="column.dataIndex === 'action'">
                            <a-space>
                                <a @click="formRef.onOpen(record)" v-if="hasPerm('bizPlanTaskEdit_')">编辑</a>
                                <a-divider type="vertical"
                                    v-if="hasPerm(['bizPlanTaskEdit_', 'bizPlanTaskDelete_'], 'and')" />
                                <a-popconfirm title="确定要删除吗？" @confirm="deleteBizPlanTask(record)">
                                    <a-button type="link" danger size="small"
                                        v-if="hasPerm('bizPlanTaskDelete_')">删除</a-button>
                                </a-popconfirm>
                            </a-space>
                        </template>
                    </template>
                </s-table>
            </a-tab-pane>
            <a-tab-pane key="2" tab="计划汇总">
                <a-form ref="searchFormRef1" name="advanced_search" :model="searchFormState1"
                    class="ant-advanced-search-form">
                    <a-row :gutter="24">
                        <a-col :span="6">
                            <a-tree-select v-model:value="searchFormState1.orgId" show-search style="width: 100%" @change="getOrd"
                                :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请选择部门"
                                allow-clear tree-default-expand-all :tree-data="treeData" tree-node-filter-prop="label"
                                :field-names="{
                                    children: 'children',
                                    label: 'name',
                                    value: 'id'
                                }">
                            </a-tree-select>
                        </a-col>
                        <a-col :span="6">
                            <a-form-item label="月份" name="planTime">
                                <a-date-picker style="width: 100%" v-model:value="searchFormState1.planTime" picker="month" />
                            </a-form-item>
                        </a-col>

                        <a-col :span="6">
                            <a-button type="primary" @click="tableRef1.refresh(true)">查询</a-button>
                            <a-button style="margin: 0 8px" @click="reset1">重置</a-button>
                        </a-col>
                    </a-row>
                </a-form>
                <s-table ref="tableRef1" :columns="columns1" :data="loadData1"  bordered
                    :row-key="(record) => record.id" :tool-config="toolConfig">
                    <template #bodyCell="{ column, record, index }">
                        <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                    </template>
                </s-table>
            </a-tab-pane>
        </a-tabs>

    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="plantask">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizPlanTaskApi from '@/api/biz/bizPlanTaskApi'
import bizUserApi from '@/api/biz/bizUserApi'
import dayjs from 'dayjs'
const tableRef = ref()
const tableRef1 = ref()
const searchFormRef = ref()
const searchFormRef1 = ref()
const searchFormState = ref({})
const searchFormState1 = ref({planTime:dayjs()})
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const activeKey = ref('1')
const treeData = ref([])
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center'
    },
    {
        title: '计划年月',
        dataIndex: 'planTime',
        align: 'center'
    },
    {
        title: '计划类型',
        dataIndex: 'planType',
        align: 'center'
    },
    {
        title: '计划内容',
        dataIndex: 'planContent',
        align: 'center'
    },
    {
        title: '总结',
        dataIndex: 'sumUp',
        align: 'center'
    },
]

const columns1 = [
    {
        title:'序号',
        dataIndex: 'code',
        align: 'center'
    },
    {
        title:'姓名',
        dataIndex: 'createUserName',
        align: 'center'
    },
    {
        title:'部门',
        dataIndex: 'orgName',
        align: 'center'
    },
    {
        title:'计划',
        dataIndex: 'planContent',
        align: 'center'
    },
    {
        title:'总结',
        dataIndex:'sumUp',
        align: 'center'
    }
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizPlanTaskEdit_', 'bizPlanTaskDelete_'])) {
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
    return bizPlanTaskApi.bizPlanTaskPage(Object.assign(searchFormParam, parameter)).then((data) => {
        return data
    })
}

const loadData1 = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState1.value)
    searchFormParam.planTime = searchFormParam.planTime ? dayjs(searchFormParam.planTime).format('YYYY-MM') : ''
    return bizPlanTaskApi.bizPlanTaskSummary(Object.assign(searchFormParam, parameter)).then((data) => {
        return data
    })
}

// 获取部门列表
const getOrdList = () => {
    bizUserApi.userOrgTreeSelector().then((res) => {
        if (res) {
            treeData.value = res
            searchFormState1.value.orgId = treeData.value[0].id
        }
    })
}

// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}

const reset1 = () => {
    searchFormRef1.value.resetFields();
    searchFormState1.value.orgId = treeData.value[0].id
    tableRef1.value.refresh(true)
}
// 删除
const deleteBizPlanTask = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizPlanTaskApi.bizPlanTaskDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizPlanTask = (params) => {
    bizPlanTaskApi.bizPlanTaskDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}

onMounted(() => {
    getOrdList()
})
</script>
