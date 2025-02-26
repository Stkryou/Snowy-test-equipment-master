<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">

                    <a-form-item label="合同编号" name="contractNumber">
                        <a-input v-model:value="searchFormState.contractNumber" placeholder="请输入合同编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">

                    <a-form-item label="合同名称" name="contractName">
                        <a-input v-model:value="searchFormState.contractName" placeholder="请输入合同名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="交货方" name="deliveryParty">
                        <a-input v-model:value="searchFormState.deliveryParty" placeholder="请输入交货方/" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="收货方" name="receivingParty">
                        <a-input v-model:value="searchFormState.receivingParty" placeholder="请输入收货方" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="产品名称" name="productName">
                        <a-input v-model:value="searchFormState.productName" placeholder="请输入产品名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="交货状态" name="deliveryStatus">
                        <a-select v-model:value="searchFormState.deliveryStatus" placeholder="请选择收款状态"
                            :options="deliveryStatusList"></a-select>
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
        <!-- </a-card>
    <a-card :bordered="false" style="margin-top: 16px"> -->
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">

                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizDeliveryPlanAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizDeliveryPlanBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizDeliveryPlan" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'deliveryStatus'">
                    {{ $TOOL.dictTypeData('DELIVERY_STATUS', record.deliveryStatus) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizDeliveryPlanEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizDeliveryPlanEdit', 'bizDeliveryPlanDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizDeliveryPlan(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizDeliveryPlanDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="deliveryplan">
import tool from "@/utils/tool"
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizDeliveryPlanApi from '@/api/crm/bizDeliveryPlanApi'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}
const formRef = ref()
const deliveryStatusList = tool.dictList("DELIVERY_STATUS")
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: '60px',
        customRender: ({ index }) => {
            return index + 1
        },
    },

    {
        title: '合同编号',
        dataIndex: 'contractNumber',
        align: 'center',
    },
    {
        title: '合同名称',
        dataIndex: 'contractName',
        align: 'center',
    },
    {
        title: '合同价（元）',
        dataIndex: 'contractPrice',
        align: 'center',
    },
    {
        title: '交货日期',
        dataIndex: 'deliveryDate',
        align: 'center',
    },
    {
        title: '交货地点',
        dataIndex: 'deliveryAddress',
        align: 'center',
    },
    {
        title: '产品名称',
        dataIndex: 'productName',
        align: 'center',
    },
    {
        title: '产品规格',
        dataIndex: 'productSpec',
        align: 'center',
    },
    {
        title: '产品数量',
        dataIndex: 'productQuantity',
        align: 'center',
    },
    {
        title: '产品批次',
        dataIndex: 'productBatch',
        align: 'center',
    },
    {
        title: '交货状态',
        dataIndex: 'deliveryStatus',
        align: 'center',
    },
    {
        title: '物流单号',
        dataIndex: 'logisticsNumber',
        align: 'center',
    },
    {
        title: '交货方',
        dataIndex: 'deliveryParty',
        align: 'center',
    },
    {
        title: '收货方',
        dataIndex: 'receivingParty',
        align: 'center',
    },
    {
        title: '备注',
        dataIndex: 'notes'
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizDeliveryPlanEdit', 'bizDeliveryPlanDelete'])) {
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
    return bizDeliveryPlanApi.bizDeliveryPlanPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizDeliveryPlan = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizDeliveryPlanApi.bizDeliveryPlanDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizDeliveryPlan = (params) => {
    bizDeliveryPlanApi.bizDeliveryPlanDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
const getUserInfo = (value, option) => {
    console.log('value, option', value, option)
}
</script>
