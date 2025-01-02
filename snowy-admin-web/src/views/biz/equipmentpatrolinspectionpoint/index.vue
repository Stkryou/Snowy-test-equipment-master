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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentPatrolInspectionPointAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentPatrolInspectionPointBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentPatrolInspectionPoint"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'pointStatus'">
                    <a-badge :color="record.pointStatus === 1?'success' : 'error'">{{ record.pointStatus === 1? '启用' : '停用' }}</a-badge>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentPatrolInspectionPointEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentPatrolInspectionPointEdit', 'bizEquipmentPatrolInspectionPointDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentPatrolInspectionPoint(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentPatrolInspectionPointDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentpatrolinspectionpoint">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentPatrolInspectionPointApi from '@/api/biz/bizEquipmentPatrolInspectionPointApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '巡检点编号',
            dataIndex: 'patrolInspectionPointNumber',
            align: 'center'
        },
        {
            title: '巡检点名称',
            dataIndex: 'patrolInspectionPointName',
            align: 'center'
        },
        {
            title: '巡检点状态',
            dataIndex: 'pointStatus',
            align: 'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentPatrolInspectionPointEdit', 'bizEquipmentPatrolInspectionPointDelete'])) {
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
        return bizEquipmentPatrolInspectionPointApi.bizEquipmentPatrolInspectionPointPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentPatrolInspectionPoint = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentPatrolInspectionPointApi.bizEquipmentPatrolInspectionPointDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentPatrolInspectionPoint = (params) => {
        bizEquipmentPatrolInspectionPointApi.bizEquipmentPatrolInspectionPointDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
