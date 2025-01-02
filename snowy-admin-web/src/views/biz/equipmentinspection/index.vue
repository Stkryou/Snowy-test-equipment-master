<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                
                <a-col :span="6">
                    <a-form-item label="计划类型" name="scheduleType">
                        <a-select v-model:value="searchFormState.scheduleType" placeholder="请选择计划类型">
                            <a-select-option :value="0">巡检</a-select-option>
                            <a-select-option :value="1">点检</a-select-option>
                            <a-select-option :value="2">保养</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="计划名称" name="scheduleName">
                        <a-input v-model:value="searchFormState.scheduleName" placeholder="请输入计划名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentInspectionAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentInspectionBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentInspection"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record,index }">
                <template v-if="column.dataIndex === 'code'">{{ index+1 }}</template>
                <template v-if="column.dataIndex ==='scheduleType'">
                    <a-tag v-if="record.scheduleType === 0">巡检</a-tag>
                    <a-tag v-if="record.scheduleType === 1">点检</a-tag>
                    <a-tag v-if="record.scheduleType === 2">保养</a-tag>
                </template>
                <template v-if="column.dataIndex === 'scheduleDeadline'">
                    {{ record.scheduleDeadline ? record.scheduleDeadline : '永久' }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentInspectionEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentInspectionEdit', 'bizEquipmentInspectionDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentInspection(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentInspectionDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentinspection">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentInspectionScheduleApi from '@/api/biz/bizEquipmentInspectionScheduleApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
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
            title: '设备计划编号',
            dataIndex: 'scheduleNumber',
            align:'center'
        },
        {
            title: '计划名称',
            dataIndex: 'scheduleName',
            align:'center'
        },
        {
            title: '计划类型',
            dataIndex: 'scheduleType',
            align:'center'
        },
        {
            title: '计划截止时间',
            dataIndex: 'scheduleDeadline',
            align:'center'
        },
        {
            title: '执行周期（天）',
            dataIndex: 'executionCycle',
            align:'center'
        },
        {
            title: '巡检班组',
            dataIndex: 'inspectionClass',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentInspectionEdit', 'bizEquipmentInspectionDelete'])) {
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
        const searchFormParam = cloneDeep(searchFormState.value)
        searchFormParam.scheduleType = searchFormState.value.scheduleType ? searchFormState.value.scheduleType : '0,1'
        return bizEquipmentInspectionScheduleApi.bizEquipmentInspectionSchedulePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentInspection = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentInspectionApi.bizEquipmentInspectionDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentInspection = (params) => {
        bizEquipmentInspectionApi.bizEquipmentInspectionDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
