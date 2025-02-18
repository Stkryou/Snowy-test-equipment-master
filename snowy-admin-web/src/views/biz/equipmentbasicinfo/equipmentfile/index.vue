<template>
    <a-card :bordered="false">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen({id:equipmentInfoId})">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button buttonName="批量删除" icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentFile" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">

                <template v-if="column.dataIndex === 'fileType'">{{ record.fileType === 1 ? '照片' : '文件' }}</template>
                <template v-if="column.dataIndex === 'fileUrl'">
                    <a-image v-if="record.fileType==1" :src="record.fileUrl" width="100" height="100" />
                    <span v-else>{{ record.fileUrl }}</span>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentFileEdit')">编辑</a>
                        <a-divider type="vertical"
                            v-if="hasPerm(['bizEquipmentFileEdit', 'bizEquipmentFileDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentFile(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizEquipmentFileDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentfile">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizEquipmentFileApi from '@/api/biz/bizEquipmentFileApi'
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const props = defineProps({
    equipmentInfoId:{
        type:String,
        default:''
    }
})
console.log(props.pointId,'pointid')
const columns = [

   
    {
        title: '资料目录',
        dataIndex: 'fileTitle',
        align: 'center'
    },
    {
        title: '文件类型',
        dataIndex: 'fileType',
        align: 'center'
    },
    {
        title: '文件地址',
        dataIndex: 'fileUrl',
        align: 'center',
        width:'200px'
    },
    {
        title: '文件后缀',
        dataIndex: 'fileSuffix',
        align: 'center'
    },

]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizEquipmentFileEdit', 'bizEquipmentFileDelete'])) {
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
    let params  = {
        parentId:props.equipmentInfoId,
        ...parameter
    }
    return bizEquipmentFileApi.bizEquipmentFilePage(params).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizEquipmentFile = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizEquipmentFileApi.bizEquipmentFileDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizEquipmentFile = (params) => {
    bizEquipmentFileApi.bizEquipmentFileDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
