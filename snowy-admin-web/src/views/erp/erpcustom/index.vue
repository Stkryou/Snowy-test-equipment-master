<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="客户名称" name="customName">
                        <a-input v-model:value="searchFormState.customName" placeholder="请输入客户名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户分类" name="type">
                        <a-input v-model:value="searchFormState.type" placeholder="请输入客户分类" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户来源" name="customResource">
                        <a-input v-model:value="searchFormState.customResource" placeholder="请输入客户来源" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpCustomAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpCustomBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpCustom"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpCustomEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpCustomEdit', 'erpCustomDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpCustom(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpCustomDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpcustom">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpCustomApi from '@/api/erp/erpCustomApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '客户编码',
            dataIndex: 'customNumber',
            align:'center'
        },
        {
            title: '客户名称',
            dataIndex: 'customName',
            align:'center'
        },
        {
            title: '客户分类',
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '客户来源',
            dataIndex: 'customResource',
            align:'center'
        },
        {
            title: '价格等级',
            dataIndex: 'priveLevel',
            align:'center'
        },
        {
            title: '结算周期',
            dataIndex: 'settlementCycle',
            align:'center'
        },
        {
            title: '客户标签',
            dataIndex: 'customLable',
            align:'center'
        },
        {
            title: '客户所在地区',
            dataIndex: 'location',
            align:'center'
        },
        {
            title: '具体地址',
            dataIndex: 'locarionDetail',
            align:'center'
        },
		{
            title: '发票抬头',
            dataIndex: 'invoiceHeader',
            align:'center'
        },
		{
            title: '发票税号',
            dataIndex: 'taxpayerIdentificationNumber',
            align:'center'
        },
		{
            title: '税种',
            dataIndex: 'dutyType',
            align:'center'
        },
		{
            title: '增值税率',
            dataIndex: 'vatRate',
            align:'center'
        },
        {
            title: '开户电话',
            dataIndex: 'bankPhone',
            align:'center'
        },
        {
            title: '开户行名称',
            dataIndex: 'bankName',
            align:'center'
        },
        {
            title: '开户账号',
            dataIndex: 'bankCount',
            align:'center'
        },
        {
            title: '收票邮箱',
            dataIndex: 'email',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpCustomEdit', 'erpCustomDelete'])) {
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
        return erpCustomApi.erpCustomPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpCustom = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpCustomApi.erpCustomDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpCustom = (params) => {
        erpCustomApi.erpCustomDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
