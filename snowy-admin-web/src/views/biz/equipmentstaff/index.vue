<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="人员姓名" name="staffName">
                        <a-input v-model:value="searchFormState.staffName" placeholder="请输入人员姓名" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="手机号" name="staffPhone">
                        <a-input v-model:value="searchFormState.staffPhone" placeholder="请输入手机号" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentStaffAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizEquipmentStaffBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentStaff" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'position'">
                    <span v-if="record.position!==null">
                        {{ $TOOL.dictTypeData('PERSONNEL_POSITION', String(record.position)) }}
                    </span>
                    
                </template>
                <template v-if="column.dataIndex === 'equipmentIds'">
                    <span v-for="(item,index) in record.equipmentList">{{item.equipmentName}}<span v-if="index!== record.equipmentList.length-1">,</span></span>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentStaffEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizEquipmentStaffEdit', 'bizEquipmentStaffDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentStaff(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizEquipmentStaffDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentstaff">

import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizEquipmentStaffApi from '@/api/biz/bizEquipmentStaffApi'
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        width: 60,
        align: 'center',
        customRender: ({ index }) => index + 1
    },
    {
        title: '人员账号',
        dataIndex: 'account',
        align: 'center'
    },
    {
        title: '人员姓名',
        dataIndex: 'staffName',
        align: 'center',
    },

    {
        title: '职位',
        dataIndex: 'position',
        align: 'center',
    },
    {
        title: '手机号',
        dataIndex: 'staffPhone',
        align: 'center',
    },
    // {
    //     title: '证书地址',
    //     dataIndex: 'certificateUrl',
    //     align: 'center',
    // },
    {
        title:'管理设备',
        dataIndex: 'equipmentIds',
        align: 'center',
    }
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizEquipmentStaffEdit', 'bizEquipmentStaffDelete'])) {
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
    return bizEquipmentStaffApi.bizEquipmentStaffPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizEquipmentStaff = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizEquipmentStaffApi.bizEquipmentStaffDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizEquipmentStaff = (params) => {
    bizEquipmentStaffApi.bizEquipmentStaffDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
