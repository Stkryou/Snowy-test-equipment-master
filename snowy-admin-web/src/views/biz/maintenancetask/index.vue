<template>
    <a-card :bordered="false">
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
            <!-- <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentInspectionTaskAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentInspectionTaskBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentInspectionTask"
                    />
                </a-space>
            </template> -->
            <template #bodyCell="{ column, record,index }">
                <template v-if="column.dataIndex === 'code'">{{ index+1 }}</template>
                <template v-if="column.dataIndex === 'taskStatus'">
                    <span v-if="record.taskStatus === 0">待开始</span>
                    <span v-if="record.taskStatus === 1">进行中</span>
                    <span v-if="record.taskStatus === 2">完成</span>
                    <span v-if="record.taskStatus === 3">作废</span>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-popconfirm title="确定要开始吗？" @confirm="changeTaskStatus (record,1)">
                            <a-button type="link"  size="small" v-if="hasPerm('bizEquipmentInspectionTaskDelete')">开始</a-button>
                        </a-popconfirm>
                        
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'], 'and')" />
                        <a-popconfirm title="确定要开始吗？" @confirm="changeTaskStatus (record,2)">
                            <a-button type="link" size="small" v-if="hasPerm('bizEquipmentInspectionTaskDelete')">完成</a-button>
                        </a-popconfirm>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'], 'and')" />
                        <a-popconfirm title="确定要开始吗？" @confirm="changeTaskStatus (record,3)">
                            <a-button type="link"  size="small" v-if="hasPerm('bizEquipmentInspectionTaskDelete')">作废</a-button>
                        </a-popconfirm>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentInspectionTask(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentInspectionTaskDelete')">删除</a-button>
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
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:80
        },
        {
            title: '任务编号',
            dataIndex: 'taskNumber',
            align:'center'
        },
        // {
        //     title: '计划ID',
        //     dataIndex: 'scheduleId'
        // },
        {
            title: '计划名称',
            dataIndex: 'scheduleName',
            align:'center'
        },
        {
            title: '任务状态',
            dataIndex: 'taskStatus',
            align:'center'
        },
        {
            title: '开始时间',
            dataIndex: 'startTime',
            align:'center'
        },
        {
            title: '结束时间',
            dataIndex: 'endTime',
            align:'center'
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
            taskType:'2',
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
</script>
