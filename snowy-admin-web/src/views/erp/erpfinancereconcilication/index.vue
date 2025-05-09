<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="收付对账类型" name="type">
                        <a-input v-model:value="searchFormState.type" placeholder="请输入收付对账类型" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="对账确认" name="reconcilicationConfirmation">
                        <a-input v-model:value="searchFormState.reconcilicationConfirmation" placeholder="请输入对账确认" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpFinanceReconcilicationAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpFinanceReconcilicationBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpFinanceReconcilication"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpFinanceReconcilicationEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpFinanceReconcilicationEdit', 'erpFinanceReconcilicationDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpFinanceReconcilication(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpFinanceReconcilicationDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpfinancereconcilication">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpFinanceReconcilicationApi from '@/api/erp/erpFinanceReconcilicationApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
		{
			title: '对账单编码',
            dataIndex: 'number',
            align:'center'
		},
        {
            title: '客户/供应商编码',
            dataIndex: 'counterpartyNumber',
            align:'center'
        },
        {
            title: '收付对账类型',
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '对账开始日期',
            dataIndex: 'startDate',
            align:'center'
        },
        {
            title: '对账结束日期',
            dataIndex: 'endDate',
            align:'center'
        },
        {
            title: '（应收/付）账单编码',
            dataIndex: 'paymentId',
            align:'center'
        },
        {
            title: '应收/付款金额(含税)',
            dataIndex: 'priceIncludinTax',
            align:'center'
        },
        {
            title: '应收/付金额(含税)',
            dataIndex: 'netPrice',
            align:'center'
        },
        {
            title: '预计(收/付)款方式',
            dataIndex: 'expectedPaymentMethod',
            align:'center'
        },
        {
            title: '预计(收/付)款日期',
            dataIndex: 'exceptedDate',
            align:'center'
        },
        {
            title: '对账确认',
            dataIndex: 'reconcilicationConfirmation',
            align:'center'
        },
        {
            title: '对账时间',
            dataIndex: 'confirmationDate',
            align:'center'
        },
        {
            title: '对账人员',
            dataIndex: 'reconcilicationPersonal',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpFinanceReconcilicationEdit', 'erpFinanceReconcilicationDelete'])) {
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
        return erpFinanceReconcilicationApi.erpFinanceReconcilicationPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpFinanceReconcilication = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpFinanceReconcilicationApi.erpFinanceReconcilicationDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpFinanceReconcilication = (params) => {
        erpFinanceReconcilicationApi.erpFinanceReconcilicationDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
