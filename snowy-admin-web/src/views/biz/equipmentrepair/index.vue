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
            dataIndex: 'repairStatus'
        },
        {
            title: '维修优先级',
            dataIndex: 'repair priority'
        },
        {
            title: '报修人',
            dataIndex: 'repairPersionId'
        },
        {
            title: '手机号',
            dataIndex: 'phoneNumber'
        },
        {
            title: '约定时间',
            dataIndex: 'appointeTime'
        },
        {
            title: '维修类型',
            dataIndex: 'repairType'
        },
        {
            title: '问题描述',
            dataIndex: 'breakDownDescription'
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
