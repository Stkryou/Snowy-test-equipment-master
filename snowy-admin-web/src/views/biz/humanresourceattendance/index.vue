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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('humanresourceAttendanceAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('humanresourceAttendanceBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchHumanresourceAttendance"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('humanresourceAttendanceEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['humanresourceAttendanceEdit', 'humanresourceAttendanceDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteHumanresourceAttendance(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('humanresourceAttendanceDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="humanresourceattendance">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import humanresourceAttendanceApi from '@/api/biz/humanresourceAttendanceApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '员工编号',            
            dataIndex: 'empNo',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['humanresourceAttendanceEdit', 'humanresourceAttendanceDelete'])) {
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
        return humanresourceAttendanceApi.humanresourceAttendancePage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteHumanresourceAttendance = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        humanresourceAttendanceApi.humanresourceAttendanceDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchHumanresourceAttendance = (params) => {
        humanresourceAttendanceApi.humanresourceAttendanceDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
