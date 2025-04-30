<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="调拨单编号" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入调拨单编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="调拨类型" name="stockMoveType">
                        <a-input v-model:value="searchFormState.stockMoveType" placeholder="请输入调拨类型" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpStockMoveAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpStockMoveBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpStockMove"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpStockMoveEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpStockMoveEdit', 'erpStockMoveDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpStockMove(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpStockMoveDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpstockmove">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpStockMoveApi from '@/api/erp/erpStockMoveApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '调拨单编号',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '调拨类型',
            dataIndex: 'stockMoveType',
            align:'center'
        },
        {
            title: '调出仓库',
            dataIndex: 'moveFrom',
            align:'center'
        },
        {
            title: '调入仓库',
            dataIndex: 'moveTo',
            align:'center'
        },
        {
            title: '拨调申请日期',
            dataIndex: 'moveRequestDate',
            align:'center'
        },
        {
            title: '期望到货日期',
            dataIndex: 'expectedArrivelDate',
            align:'center'
        },
        {
            title: '申请人',
            dataIndex: 'applicant',
            align:'center'
        },
        {
            title: '调拨产品售价总额(含税)/元',
            dataIndex: 'moveSaleTotalPrice',
            align:'center'
        },
        {
            title: '调拨产品成本总额/元',
            dataIndex: 'moveCoastPrice',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpStockMoveEdit', 'erpStockMoveDelete'])) {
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
        return erpStockMoveApi.erpStockMovePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpStockMove = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpStockMoveApi.erpStockMoveDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpStockMove = (params) => {
        erpStockMoveApi.erpStockMoveDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
