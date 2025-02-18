<template>
    <a-card :bordered="false" class="default-card">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="车辆名称" name="carName">
                        <a-input v-model:value="searchFormState.carName" placeholder="请输入车辆名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="车辆类型" name="carType">
                        <a-input v-model:value="searchFormState.carType" placeholder="请输入车辆类型" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="车牌" name="carLicensePlate">
                        <a-input v-model:value="searchFormState.carLicensePlate" placeholder="请输入车牌" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizCarAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizCarBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchBizCar" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'index'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'carStatus'">
                    {{ record.carStatus === 1 ? '启用' : '未启用' }}
                </template>
                <template v-if="column.dataIndex === 'carUseStatus'">
                    <a-tag color="#f50" v-if="record.carUseStatus === 0">闲置</a-tag>
                    <a-tag color="#2db7f5" v-if="record.carUseStatus === 1">使用中</a-tag>
                    <a-tag color="#87d068" v-if="record.carUseStatus === 2">维修</a-tag>
                    <a-tag color="#108ee9" v-if="record.carUseStatus === 3">报废</a-tag>
                </template>
                <template v-if="column.dataIndex === 'carAnnualInspectionTime'">
                    {{dayjs(record.carAnnualInspectionTime).diff(new Date(),"day") > 0 ? dayjs(record.carAnnualInspectionTime).diff(new Date(),"day") : '已到期'}}
                </template>
                <template v-if="column.dataIndex === 'insuranceExpireTime'">
                    {{dayjs(record.insuranceExpireTime).diff(new Date(),"day") >0 ?dayjs(record.insuranceExpireTime).diff(new Date(),"day") :'已到期'}}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizCarEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizCarEdit', 'bizCarDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCar(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizCarDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="car">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizCarApi from '@/api/biz/bizCarApi'
import dayjs from 'dayjs'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        align: 'center',
        width: '60px'
    },
    {
        title: '车辆名称',
        dataIndex: 'carName',
        align: 'center',
    },
    {
        title: '车辆类型',
        dataIndex: 'carType',
        align: 'center',
    },
    {
        title: '车辆型号',
        dataIndex: 'carModelNumber',
        align: 'center',
    },
    {
        title: '车牌',
        dataIndex: 'carLicensePlate',
        align: 'center',
    },
    {
        title: '车牌识别代码',
        dataIndex: 'carIdentificationNumber',
        align: 'center',
    },
    {
        title: '购置价格',
        dataIndex: 'carPrice',
        align: 'center',
    },
    {
        title: '下一次年检时间(天)',
        dataIndex: 'carAnnualInspectionTime',
        align: 'center',
    },
    {
        title: '下一次保险过期时间(天)',
        dataIndex: 'insuranceExpireTime',
        align: 'center',
    },
    {
        title: '是否启用',
        dataIndex: 'carStatus',
        align: 'center',
    },
    {
        title: '使用状态',
        dataIndex: 'carUseStatus',
        align: 'center',
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizCarEdit', 'bizCarDelete'])) {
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
    return bizCarApi.bizCarPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizCar = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizCarApi.bizCarDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizCar = (params) => {
    bizCarApi.bizCarDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
<style lang="less" scoped>
.default-card {
    margin-bottom: 10px;
    :deep(.ant-card-body){
        padding-bottom:0 !important;
    }
}
</style>
