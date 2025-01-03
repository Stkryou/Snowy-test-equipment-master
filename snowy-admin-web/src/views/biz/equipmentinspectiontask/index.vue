<template>
    <a-card :bordered="false">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <!-- <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentInspectionTaskAdd')">
                        <template #icon><plus-outlined /></template>
新增
</a-button>
<xn-batch-button v-if="hasPerm('bizEquipmentInspectionTaskBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
    :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchBizEquipmentInspectionTask" />
</a-space>
</template> -->
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'taskNumber'">
                    <a @click="formRef.onOpen(record)">{{ record.taskNumber }}</a>
                </template>
                <template v-if="column.dataIndex === 'taskType'">{{ record.taskType == '0' ? '巡检' : '点检' }}</template>
                <template v-if="column.dataIndex === 'taskStatus'">

                    <a-tag color="#f50" v-if="record.taskStatus == '0'">待开始</a-tag>
                    <a-tag color="#2db7f5" v-if="record.taskStatus == '1'">进行中</a-tag>
                    <a-tag color="#87d068" v-if="record.taskStatus == '2'">完成</a-tag>
                    <a-tag color="#108ee9" v-if="record.taskStatus == '3'">作废</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <!-- <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentInspectionTaskEdit')">编辑</a> -->
                        <!-- <a-divider type="vertical"
                            v-if="hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'], 'and')" /> -->
                        
                        <!-- <a-divider type="vertical"
                            v-if="hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'], 'and')" /> -->

                        <!-- <a-dropdown>
                            <a class="ant-dropdown-link" @click.prevent>
                                操作
                                <DownOutlined />
                            </a>
                            <template #overlay>
                                <a-menu>
                                    <a-menu-item>
                                        <a href="javascript:;" @click="changeTaskStatus(record, 1)">开始</a>
                                    </a-menu-item>
                                    <a-menu-item>
                                        <a href="javascript:;" @click="changeTaskStatus(record, 2)">关闭</a>
                                    </a-menu-item>
                                    <a-menu-item>
                                        <a href="javascript:;" @click="changeTaskStatus(record, 3)">作废</a>
                                    </a-menu-item>
                                </a-menu>
                            </template>
                        </a-dropdown> -->
                        <a href="javascript:;" @click="changeTaskStatus(record, 1)">开始</a>
                        <a href="javascript:;" @click="changeTaskStatus(record, 2)">关闭</a>
                        <a href="javascript:;" @click="changeTaskStatus(record, 3)">作废</a>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentInspectionTask(record)">
                            <a-button type="link" danger size="small"
                                v-if="hasPerm('bizEquipmentInspectionTaskDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentinspectiontask">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 80
    },

    {
        title: '任务编号',
        dataIndex: 'taskNumber',
        align: 'center',
    },
    // {
    //     title: '计划ID',
    //     dataIndex: 'scheduleId'
    // },
    {
        title: '计划名称',
        dataIndex: 'scheduleName',
        align: 'center',
    },
    {
        title: '任务类型',
        dataIndex: 'taskType',
        align: 'center',
    },
    {
        title: '任务状态',
        dataIndex: 'taskStatus',
        align: 'center',
    },
    {
        title: '开始时间',
        dataIndex: 'startTime',
        align: 'center',
    },
    {
        title: '结束时间',
        dataIndex: 'endTime',
        align: 'center',
    },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '250px'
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
        taskType: '0,1',
        ...parameter
    }
    return bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskPage(params).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 修改任务状态
const changeTaskStatus = (record, status) => {
    let params = {
        ids: [record.id],
        taskStatus: status
    }
    bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskUpdateStatus(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 删除
const deleteBizEquipmentInspectionTask = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizEquipmentInspectionTask = (params) => {
    bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
