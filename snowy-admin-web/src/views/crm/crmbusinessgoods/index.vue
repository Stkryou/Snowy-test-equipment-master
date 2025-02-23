<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="商机Id" name="bussinessId">
                        <a-input v-model:value="searchFormState.bussinessId" placeholder="请输入商机Id" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('crmBusinessGoodsAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('crmBusinessGoodsBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchCrmBusinessGoods"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('crmBusinessGoodsEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['crmBusinessGoodsEdit', 'crmBusinessGoodsDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteCrmBusinessGoods(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('crmBusinessGoodsDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="crmbusinessgoods">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import crmBusinessGoodsApi from '@/api/crm/crmBusinessGoodsApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '商机Id',
            dataIndex: 'bussinessId'
        },
        {
            title: '产品名称',
            dataIndex: 'goodsName'
        },
        {
            title: '产品编号',
            dataIndex: 'goodsNumber'
        },
        {
            title: '规格型号',
            dataIndex: 'specification'
        },
        {
            title: '产品Id',
            dataIndex: 'goodsId'
        },
        {
            title: '商品单位',
            dataIndex: 'goodsUnit'
        },
        {
            title: '标准单价',
            dataIndex: 'standardUnitPrice'
        },
        {
            title: '售价',
            dataIndex: 'sellPrice'
        },
        {
            title: '数量',
            dataIndex: 'goodsNum'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['crmBusinessGoodsEdit', 'crmBusinessGoodsDelete'])) {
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
        return crmBusinessGoodsApi.crmBusinessGoodsPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteCrmBusinessGoods = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        crmBusinessGoodsApi.crmBusinessGoodsDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchCrmBusinessGoods = (params) => {
        crmBusinessGoodsApi.crmBusinessGoodsDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
