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
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen({equipmentInfoId: props.equipmentInfoId})">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <!-- <xn-batch-button
                        v-if="hasPerm('bizEquipmentParameterBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentParameter"
                    /> -->
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentParameterEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentParameterEdit', 'bizEquipmentParameterDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentParameter(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentParameterDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentparameter">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentParameterApi from '@/api/biz/bizEquipmentParameterApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const props = defineProps({
        equipmentInfoId: {
            type: String,
            default: ''
        }
    })
    const columns = [
        // {
        //     title: '设备基本信息ID',
        //     dataIndex: 'equipmentInfoId'
        // },
        {
            title: '参数名称',
            dataIndex: 'parameterName',
            align: 'center',
        },
        {
            title: '参数标准',
            dataIndex: 'parameterStandard',
            align: 'center',
        },
        {
            title: '参数单位',
            dataIndex: 'parameterUnit',
            align: 'center',
        },
        {
            title: '参数上限值',
            dataIndex: 'parameterMax',
            align: 'center',
        },
        {
            title: '参数下限值',
            dataIndex: 'parameterMin',
            align: 'center',
        },
        // {
        //     title: '扩展信息',
        //     dataIndex: 'extJson'
        // },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentParameterEdit', 'bizEquipmentParameterDelete'])) {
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
            show: false,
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
        let obj = {
            equipmentInfoId: props.equipmentInfoId,
            ...parameter
        }
        return bizEquipmentParameterApi.bizEquipmentParameterPage(obj).then((data) => {
            // emit('change',data.records)
            if(data.records.length === 0){
                emit('change',data)
            }
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentParameter = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentParameterApi.bizEquipmentParameterDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentParameter = (params) => {
        bizEquipmentParameterApi.bizEquipmentParameterDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
