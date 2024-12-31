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
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentInspectionTaskEdit')">编辑</a>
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
            title: '任务类型(0:巡检 1:保养)',
            dataIndex: 'taskType'
        },
        {
            title: '任务编号',
            dataIndex: 'taskNumber'
        },
        {
            title: '计划ID',
            dataIndex: 'scheduleId'
        },
        {
            title: '计划名称',
            dataIndex: 'scheduleName'
        },
        {
            title: '任务状态(0:待开始 1:进行中 2:完成 3:作废)',
            dataIndex: 'taskStatus'
        },
        {
            title: '开始时间',
            dataIndex: 'startTime'
        },
        {
            title: '结束时间',
            dataIndex: 'endTime'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentInspectionTaskEdit', 'bizEquipmentInspectionTaskDelete'])) {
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
        return bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskPage(parameter).then((data) => {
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
</script>
