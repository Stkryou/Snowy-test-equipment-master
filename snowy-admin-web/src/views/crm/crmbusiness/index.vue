<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="商机名称" name="businessName">
                        <a-input v-model:value="searchFormState.businessName" placeholder="请输入商机名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="商机状态" name="businessStatus">
                        <!-- <a-input v-model:value="searchFormState.businessStatus"
                            placeholder="请输入商机状态(0：需求确认 1:方案确认 2:价格确认  3:赢单 4:输单)" /> -->
                        <a-select v-model:value="searchFormState.businessStatus" placeholder="请选择商机状态">
                            <a-select-option :value="0">需求确认</a-select-option>
                            <a-select-option :value="1">方案确认</a-select-option>
                            <a-select-option :value="2">价格确认</a-select-option>
                            <a-select-option :value="3">赢单</a-select-option>
                            <a-select-option :value="4">输单</a-select-option>
                        </a-select>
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('crmBusinessAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <a-button type="primary" @click="createContract" v-if="hasPerm('createContract')" style="background-color: #f5a623">
                        <template #icon><plus-outlined /></template>
                        创建合同
                    </a-button>
                    <xn-batch-button v-if="hasPerm('crmBusinessBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchCrmBusiness" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'businessStatus'">
                    <a-tag v-if="record.businessStatus === 0" color="blue">需求确认</a-tag>
                    <a-tag v-if="record.businessStatus === 1" color="green">方案确认</a-tag>
                    <a-tag v-if="record.businessStatus === 2" color="gold">价格确认</a-tag>
                    <a-tag v-if="record.businessStatus === 3" color="red">赢单</a-tag>
                    <a-tag v-if="record.businessStatus === 4" color="volcano">输单</a-tag>
                </template>
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('crmBusinessEdit')">编辑</a>
                        <a @click="productRef.onOpen(record)" v-if="hasPerm('addProduct')">产品</a>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteCrmBusiness(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('crmBusinessDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <ProductForm ref="productRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="crmbusiness">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import crmBusinessApi from '@/api/crm/crmBusinessApi'
import ProductForm from './productform.vue'
import {message} from 'ant-design-vue'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const productRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: '60px'
    },
    {
        title: '客户名称',
        dataIndex: 'customerName',
        align: 'center',
    },
    {
        title: '商机名称',
        dataIndex: 'businessName',
        align: 'center',
    },
    {
        title: '商机状态',
        dataIndex: 'businessStatus',
        align: 'center',
    },

    {
        title: '下次跟进时间',
        dataIndex: 'nextFollowUpTime',
        align: 'center',
    },
    {
        title: '备注',
        dataIndex: 'remark',
        align: 'center',
    },


]
// 操作栏通过权限判断是否显示
if (hasPerm(['crmBusinessEdit', 'crmBusinessDelete'])) {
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
    return crmBusinessApi.crmBusinessPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteCrmBusiness = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    crmBusinessApi.crmBusinessDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchCrmBusiness = (params) => {
    crmBusinessApi.crmBusinessDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
// 创建合同
const createContract = () => {
    const selectedRowKeysValue = selectedRowKeys.value
    if (selectedRowKeysValue.length === 0) {
        message.warning('请选择要创建的商机')
        return
    } else if (selectedRowKeysValue.length > 1) {
        message.warning('只能选择一条商机')
        return
    } else {
        const params = {
            id: selectedRowKeysValue[0]
        }
        crmBusinessApi.crmBusinessCreateContract(params).then(() => {
            message.success('创建合同成功')
            tableRef.value.clearRefreshSelected(true)
        })
    }

}
</script>
