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
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('equipmentSpotInspectionTaskAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('equipmentSpotInspectionTaskBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchEquipmentSpotInspectionTask"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('equipmentSpotInspectionTaskEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['equipmentSpotInspectionTaskEdit', 'equipmentSpotInspectionTaskDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteEquipmentSpotInspectionTask(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('equipmentSpotInspectionTaskDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentspotinspectiontask">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import equipmentSpotInspectionTaskApi from '@/api/equipment/equipmentSpotInspectionTaskApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '任务编号',            
            dataIndex: 'taskNumber',
            align:'center'
        },
        {
            title: '计划ID',            
            dataIndex: 'scheduleId',
            align:'center'
        },
        {
            title: '计划名称',            
            dataIndex: 'scheduleName',
            align:'center'
        },
        {
            title: '任务状态(0:待开始 1:进行中 2:完成 3:作废)',            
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
        {
            title: '扩展信息',            
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['equipmentSpotInspectionTaskEdit', 'equipmentSpotInspectionTaskDelete'])) {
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
        return equipmentSpotInspectionTaskApi.equipmentSpotInspectionTaskPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteEquipmentSpotInspectionTask = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        equipmentSpotInspectionTaskApi.equipmentSpotInspectionTaskDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchEquipmentSpotInspectionTask = (params) => {
        equipmentSpotInspectionTaskApi.equipmentSpotInspectionTaskDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
