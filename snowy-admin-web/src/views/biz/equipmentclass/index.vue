<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="人员姓名" name="classType">
                        <a-select v-model:value="searchFormState.classType" placeholder="请选择班组类型">
                            <a-select-option value="0">巡检</a-select-option>
                            <a-select-option value="1">保养</a-select-option>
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentClassAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizEquipmentClassBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentClass" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <!-- <template v-if="column.dataIndex === 'classStatus'">
                    <a-tag :color="record.classStatus === 0 ? 'blue' : 'green'"
                        v-if="hasPerm('bizEquipmentClassEdit')">{{ record.classStatus === 0 ? '未启用' : '启用' }}</a-tag>
                </template> -->
                
                <template v-if="column.dataIndex === 'classStatus'">
                    <a-switch :checked="record.classStatus === 1" @change="editStatus(record)" />
                </template>
                <template v-if="column.dataIndex === 'classType'">
                    <!-- {{ record.classType === 0 ? '巡检' : '点检' }} -->
                    <a-tag color="blue" v-if="record.classType === 0">巡检</a-tag>
                    <a-tag color="#c23531" v-if="record.classType === 1">点检</a-tag>
                    <a-tag color="#b897f3" v-if="record.classType === 2">保养</a-tag>
                    <a-tag color="#a0d911" v-if="record.classType === 3">维修</a-tag>
                </template>
                <template v-if="column.dataIndex === 'userList'">
                    <span v-if="record.userList.length > 0">
                        {{ record.userList.map(item => item.name).join(',') }}
                    </span>
                    <span v-else>-</span>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentClassEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizEquipmentClassEdit', 'bizEquipmentClassDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentClass(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizEquipmentClassDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentclass">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'

import bizEquipmentClassApi from '@/api/biz/bizEquipmentClassApi'
const tableRef = ref()
const formRef = ref()
const searchFormState = ref({})
const searchFormRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        type: 'index',
        width: 60,
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '班组名称',
        dataIndex: 'className',
        align: 'center'
    },
    {
        title: '班组人员',
        dataIndex: 'userList',
        align: 'center'
    },
    {
        title: '班组类型',
        dataIndex: 'classType',
        align: 'center'
    },
    {
        title: '班组状态',
        dataIndex: 'classStatus',
        align: 'center'
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizEquipmentClassEdit', 'bizEquipmentClassDelete'])) {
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
    // searchFormParam.classType =  searchFormState.value.classType ? searchFormState.value.classType : '0,1';
    return bizEquipmentClassApi.bizEquipmentClassPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizEquipmentClass = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizEquipmentClassApi.bizEquipmentClassDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizEquipmentClass = (params) => {
    bizEquipmentClassApi.bizEquipmentClassDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
// 修改状态
const editStatus = (record) => {
    const formDataParam = cloneDeep(record)
    formDataParam.classStatus = formDataParam.classStatus === 1 ? 0 : 1
    
    bizEquipmentClassApi
        .bizEquipmentClassSubmitForm(formDataParam, formDataParam.id).then((res) => {
            tableRef.value.refresh()
        })

}
</script>
