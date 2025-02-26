<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="合同ID" name="contractId">
                        <a-input v-model:value="searchFormState.contractId" placeholder="请输入合同ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizDeliveryPlanAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizDeliveryPlanBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizDeliveryPlan"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizDeliveryPlanEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizDeliveryPlanEdit', 'bizDeliveryPlanDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizDeliveryPlan(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizDeliveryPlanDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="deliveryplan">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizDeliveryPlanApi from '@/api/biz/bizDeliveryPlanApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '合同ID',
            dataIndex: 'contractId'
        },
        {
            title: '合同价（单位元）',
            dataIndex: 'contractPrice'
        },
        {
            title: '交货日期',
            dataIndex: 'deliveryDate'
        },
        {
            title: '交货地点',
            dataIndex: 'deliveryAddress'
        },
        {
            title: '产品名称',
            dataIndex: 'productName'
        },
        {
            title: '产品规格',
            dataIndex: 'productSpec'
        },
        {
            title: '产品数量',
            dataIndex: 'productQuantity'
        },
        {
            title: '产品批次',
            dataIndex: 'productBatch'
        },
        {
            title: '交货状态',
            dataIndex: 'deliveryStatus'
        },
        {
            title: '物流单号',
            dataIndex: 'logisticsNumber'
        },
        {
            title: '交货方',
            dataIndex: 'deliveryParty'
        },
        {
            title: '收货方',
            dataIndex: 'receivingParty'
        },
        {
            title: '备注',
            dataIndex: 'notes'
        },
        {
            title: '附件路径',
            dataIndex: 'attachment'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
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
</script>
