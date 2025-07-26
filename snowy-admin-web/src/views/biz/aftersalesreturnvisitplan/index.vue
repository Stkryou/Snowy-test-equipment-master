<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="计划编号" name="planNo">
						<a-input v-model:value="searchFormState.planNo" placeholder="请输入计划编号" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
    </a-card>
    <a-card :bordered="false">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()"
                        v-if="hasPerm('bizAfterSalesReturnVisitPlanAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizAfterSalesReturnVisitPlanBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizAfterSalesReturnVisitPlan" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'status'">
                    <a-tag v-if="record.status == 0">未开始</a-tag>
                    <a-tag color="blue" v-if="record.status == 1">进行中</a-tag>
                    <a-tag color="green" v-if="record.status == 2">已完成</a-tag>
                    <a-tag color="red" v-if="record.status == 3">已取消</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizAfterSalesReturnVisitPlanBatchDelete')">编辑</a>
                        <a @click="changestatus(record,1)" v-if="hasPerm('bizAfterSalesReturnVisitPlanBatchDelete')">执行</a>
                        <a @click="changestatus(record,2)" v-if="hasPerm('bizAfterSalesReturnVisitPlanBatchDelete')">完成</a>
                        <a @click="changestatus(record,3)" v-if="hasPerm('bizAfterSalesReturnVisitPlanBatchDelete')">取消</a>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizAfterSalesReturnVisitPlan(record)">
                            <a-button type="link" danger size="small">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>

            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="aftersalesreturnvisitplan">

import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizAfterSalesReturnVisitPlanApi from '@/api/biz/bizAfterSalesReturnVisitPlanApi'
const searchFormState = ref({})
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '客户名称',
        dataIndex: 'customerName',
        align: 'center'
    },
    {
        title: '计划编号',
        dataIndex: 'planNo',
        align: 'center'
    },
    {
        title: '订单编号',
        dataIndex: 'orderId',
        align: 'center'
    },
    {
        title: '产品型号',
        dataIndex: 'productId',
        align: 'center'
    },
    {
        title: '回访类型',
        dataIndex: 'visitType',
        align: 'center'
    },
    {
        title: '回访目的',
        dataIndex: 'visitPurpose',
        align: 'center'
    },
    {
        title: '计划开始时间',
        dataIndex: 'planStartTime',
        align: 'center'
    },
    {
        title: '计划结束时间',
        dataIndex: 'planEndTime',
        align: 'center'
    },
    {
        title: '优先级',
        dataIndex: 'priority',
        align: 'center'
    },
    {
        title: '计划状态',
        dataIndex: 'status',
        align: 'center'
    },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizAfterSalesReturnVisitPlanAdd', 'bizAfterSalesReturnVisitPlanBatchDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '240px'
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
    return bizAfterSalesReturnVisitPlanApi.bizAfterSalesReturnVisitPlanPage(parameter).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizAfterSalesReturnVisitPlan = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizAfterSalesReturnVisitPlanApi.bizAfterSalesReturnVisitPlanDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizAfterSalesReturnVisitPlan = (params) => {
    bizAfterSalesReturnVisitPlanApi.bizAfterSalesReturnVisitPlanDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}

const changestatus = (record,status) => {
    let params = {
        ...record,
        status: status
    }
    bizAfterSalesReturnVisitPlanApi.bizAfterSalesReturnVisitPlanSubmitForm(params,record.id).then(() => {
        tableRef.value.refresh(true)
    })
}
</script>
