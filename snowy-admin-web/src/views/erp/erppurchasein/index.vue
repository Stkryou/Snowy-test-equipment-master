<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="采购入库单编号" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入采购入库单编号" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpPurchaseInAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpPurchaseInBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpPurchaseIn"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpPurchaseInEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpPurchaseInEdit', 'erpPurchaseInDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpPurchaseIn(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpPurchaseInDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erppurchasein">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpPurchaseInApi from '@/api/erp/erpPurchaseInApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '采购入库单编号',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '入库仓库',
            dataIndex: 'inWarehouse',
            align:'center'
        },
        {
            title: '是否存在不合格产品',
            dataIndex: 'existFailProduct',
            align:'center'
        },
        {
            title: '合格品入库确实',
            dataIndex: 'isCheckPassProduct',
            align:'center'
        },
        {
            title: '入库产品采购价总额(含税)/元',
            dataIndex: 'inPurchaerTotalPrice',
            align:'center'
        },
        {
            title: '质检时间',
            dataIndex: 'qmsDate',
            align:'center'
        },
        {
            title: '质检员',
            dataIndex: 'qmsPerson',
            align:'center'
        },
        {
            title: '入库时间',
            dataIndex: 'inDate',
            align:'center'
        },
        {
            title: '入库员',
            dataIndex: 'inPerson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpPurchaseInEdit', 'erpPurchaseInDelete'])) {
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
        return erpPurchaseInApi.erpPurchaseInPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpPurchaseIn = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpPurchaseInApi.erpPurchaseInDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpPurchaseIn = (params) => {
        erpPurchaseInApi.erpPurchaseInDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
