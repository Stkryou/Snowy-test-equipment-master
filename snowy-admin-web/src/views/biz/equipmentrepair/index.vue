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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentRepairAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentRepairBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentRepair"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'repairStatus'">
                   <span v-if="record.repairStatus === 0">待维修</span>
                   <span v-if="record.repairStatus === 1">维修中</span>
                   <span v-if="record.repairStatus === 2">已验收</span>
                   <span v-if="record.repairStatus === 3">暂停</span>
                    <!-- {{ $TOOL.dictTypeData('REPAIR_STATUS', record.repairStatus) }} -->
                </template>
                <template v-if="column.dataIndex === 'repairPriority'">
                    <span v-if="record.repairPriority === 1">一级</span>
                    <span v-if="record.repairPriority === 2">二级</span>
                    <span v-if="record.repairPriority === 3">三级</span>
                    <!-- <span>{{ $TOOL.dictTypeData('WORK_ORDER_PRIORITY', record.priority) }}</span> -->
                </template>
                <template v-if="column.dataIndex === 'repairType'">
                       {{ $TOOL.dictTypeData('REPAIR_TYPE', record.repairType) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentRepairEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentRepairEdit', 'bizEquipmentRepairDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentRepair(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentRepairDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentrepair">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentRepairApi from '@/api/biz/bizEquipmentRepairApi'
    import tool from '@/utils/tool'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'维修单号',
            dataIndex:'repairNo',
            align: 'center',
        },
        {
            title: '状态',
            dataIndex: 'repairStatus',
            align: 'center',
        },
        {
            title: '维修优先级',
            dataIndex: 'repairPriority',
            align: 'center',
        },
        {
            title: '报修人',
            dataIndex: 'repairPersonName',
            align: 'center',
        },
        {
            title: '手机号',
            dataIndex: 'phoneNumber',
            align: 'center',
        },
        {
            title: '约定时间',
            dataIndex: 'appointeTime',
            align: 'center',
        },
        {
            title: '维修类型',
            dataIndex: 'repairType',
            align: 'center',
        },
        {
            title: '问题描述',
            dataIndex: 'breakDownDescription',
            align: 'center',
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentRepairEdit', 'bizEquipmentRepairDelete'])) {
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
        return bizEquipmentRepairApi.bizEquipmentRepairPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentRepair = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentRepairApi.bizEquipmentRepairDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentRepair = (params) => {
        bizEquipmentRepairApi.bizEquipmentRepairDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
