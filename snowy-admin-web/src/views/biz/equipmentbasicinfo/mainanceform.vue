<template>
    <a-card :bordered="false">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen({ equipmentId: equipmentInfoId })">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <a-button @click="uploadFormRef.onOpen()">导入</a-button>
                    <!-- <xn-batch-button v-if="hasPerm('bizEquipmentMaintenanceContentsBatchDelete')" buttonName="批量删除"
                        icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentMaintenanceContents" /> -->
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentMaintenanceContentsEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizEquipmentMaintenanceContentsEdit', 'bizEquipmentMaintenanceContentsDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentMaintenanceContents(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizEquipmentMaintenanceContentsDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <uploadForm  ref="uploadFormRef" />
</template>

<script setup name="equipmentmaintenance">
import { cloneDeep } from 'lodash-es'
import Form from './addform.vue'
import bizEquipmentMainanceApi from '@/api/biz/bizEquipmentMainanceApi'
import uploadForm from './uploadform.vue'
const tableRef = ref()
const uploadFormRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const props = defineProps({
    equipmentInfoId: {
        type: String,
        default: ''
    }
})
const columns = [
    // {
    //     title: '设备ID',
    //     dataIndex: 'equipmentId'
    // },
    {
        title: '保养项目',
        dataIndex: 'maintenanceProject',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'extJson',
        align: 'center'
    },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizEquipmentMaintenanceContentsEdit', 'bizEquipmentMaintenanceContentsDelete'])) {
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
    let params = {
        equipmentId: props.equipmentInfoId,
        ...parameter
    }
    console.log(params)
    return bizEquipmentMainanceApi.bizEquipmentMaintenanceContentsPage(params).then((data) => {
        return data
    })
}

// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizEquipmentMaintenanceContents = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizEquipmentMainanceApi.bizEquipmentMaintenanceContentsDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizEquipmentMaintenanceContents = (params) => {
    bizEquipmentMainanceApi.bizEquipmentMaintenanceContentsDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
