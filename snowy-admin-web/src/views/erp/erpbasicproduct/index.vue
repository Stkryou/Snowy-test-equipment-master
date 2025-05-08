<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="产品编码" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入产品编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="产品类型" name="type">
                        <a-input v-model:value="searchFormState.type" placeholder="请输入产品类型" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="产品名称" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入产品名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpBasicProductAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpBasicProductBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpBasicProduct"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpBasicProductEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpBasicProductEdit', 'erpBasicProductDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpBasicProduct(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpBasicProductDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpbasicproduct">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpBasicProductApi from '@/api/erp/erpBasicProductApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '产品编码',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '产品属性',
            dataIndex: 'attribute',
            align:'center'
        },
        {
            title: '产品类型',
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '产品名称',
            dataIndex: 'name',
            align:'center'
        },
        {
            title: '品牌',
            dataIndex: 'brand',
            align:'center'
        },
        {
            title: '规格型号',
            dataIndex: 'specification',
            align:'center'
        },
        {
            title: '单位',
            dataIndex: 'unit',
            align:'center'
        },
        {
            title: '方案设计',
            dataIndex: 'projectDesignName',
            align:'center'
        },
        {
            title: '获取方式',
            dataIndex: 'gainWay',
            align:'center'
        },
        {
            title: '成本（单价/元）',
            dataIndex: 'cost',
            align:'center'
        },
        {
            title: '标准售价（含税）',
            dataIndex: 'price',
            align:'center'
        },
        {
            title: '产品权限',
            dataIndex: 'productPermission',
            align:'center'
        },
        {
            title: '当前库存数',
            dataIndex: 'quantity',
            align:'center'
        },
        {
            title: '可用库存数',
            dataIndex: 'enableQuantity',
            align:'center'
        },
        {
            title: '产品备注',
            dataIndex: 'remark',
            align:'center'
        },
        {
            title: '产品图片',
            dataIndex: 'productImg',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpBasicProductEdit', 'erpBasicProductDelete'])) {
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
        return erpBasicProductApi.erpBasicProductPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpBasicProduct = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpBasicProductApi.erpBasicProductDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpBasicProduct = (params) => {
        erpBasicProductApi.erpBasicProductDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
