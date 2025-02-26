<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="用户名称" name="userName">
                        <a-input v-model:value="searchFormState.userName" placeholder="请输入用户名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="工资发放日期" name="salaryDate">
                        <a-range-picker v-model:value="searchFormState.salaryDate" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizSalaryAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizSalaryBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchBizSalary" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizSalaryEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizSalaryEdit', 'bizSalaryDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizSalary(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizSalaryDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="salary">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizSalaryApi from '@/api/biz/bizSalaryApi'
import dayjs from 'dayjs'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        align: 'center',
        dataIndex: 'index',
        customRender: ({ text, record, index }) => index + 1
    },
    {
        title: '用户名称',
        align: 'center',
        dataIndex: 'userName'
    },
    {
        title: '基本工资(元)',
        align: 'center',
        dataIndex: 'baseSalary'
    },
    {
        title: '绩效工资(元)',
        align: 'center',
        dataIndex: 'performancePay'
    },
    {
        title: '加班工资(元)',
        align: 'center',
        dataIndex: 'overtimePay'
    },
    {
        title: '津贴补贴(元)',
        align: 'center',
        dataIndex: 'allowance'
    },
    {
        title: '社保(元)',
        align: 'center',
        dataIndex: 'socialInsurance'
    },
    {
        title: '公积金(元)',
        align: 'center',
        dataIndex: 'housingFund'
    },
    {
        title: '个人所得税(元)',
        align: 'center',
        dataIndex: 'incomeTax'
    },
    {
        title: '其他扣款(元)',
        align: 'center',
        dataIndex: 'otherDeduction'
    },
    {
        title: '工资发放日期',
        align: 'center',
        dataIndex: 'paymentDate',
        customRender: ({ text, record }) => {
            let date = record.paymentDate ? dayjs(record.paymentDate).format('YYYY-MM-DD') : ''
            return date
        }
    },
    // {
    //     title: '扩展信息',
    //     align: 'center',
    //     dataIndex: 'extJson'
    // },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizSalaryEdit', 'bizSalaryDelete'])) {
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
    if (searchFormParam.salaryDate) {
        searchFormParam.startTime =searchFormParam.salaryDate[0]
        searchFormParam.endTime =  searchFormParam.salaryDate[1]
        // searchFormParam.startTime =dayjs(searchFormParam.salaryDate[0]).format('YYYY-MM-DD HH:mm:ss')
        // searchFormParam.endTime =  dayjs(searchFormParam.salaryDate[1]).format('YYYY-MM-DD HH:mm:ss')
        delete searchFormParam.salaryDate
    }

    return bizSalaryApi.bizSalaryPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizSalary = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizSalaryApi.bizSalaryDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizSalary = (params) => {
    bizSalaryApi.bizSalaryDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
