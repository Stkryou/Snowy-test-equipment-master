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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentInfoAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentInfoBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentInfo"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentInfoEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentInfoEdit', 'bizEquipmentInfoDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentInfo(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentInfoDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentinfo">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentInfoApi from '@/api/biz/bizEquipmentInfoApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '设备名称',
            dataIndex: 'equipmentName',
            align: 'center',
        },
        {
            title: '设备编号',
            dataIndex: 'equipmentNumber',
            align: 'center',
        },
        {
            title: '设备分类ID',
            dataIndex: 'equipmentCategoryId',
            align: 'center',
        },
        {
            title: '管理等级',
            dataIndex: 'managementLevel'
        },
        {
            title: '归属组织',
            dataIndex: 'ascription'
        },
        {
            title: '设备规格',
            dataIndex: 'equipmentSpecification'
        },
        {
            title: '设备状态',
            dataIndex: 'status'
        },
        {
            title: '设备制造商',
            dataIndex: 'equipmentManufacturer'
        },
        {
            title: '出厂编号',
            dataIndex: 'outFactoryNumber'
        },
        {
            title: '出厂时间',
            dataIndex: 'outFactoryTime'
        },
        {
            title: '设备供应商',
            dataIndex: 'equipmentSupplier'
        },
        {
            title: '购买时间',
            dataIndex: 'buyTime'
        },
        {
            title: '启用时间',
            dataIndex: 'enableTime'
        },
        {
            title: '使用年限',
            dataIndex: 'usefulLife'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentInfoEdit', 'bizEquipmentInfoDelete'])) {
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
        return bizEquipmentInfoApi.bizEquipmentInfoPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentInfo = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentInfoApi.bizEquipmentInfoDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentInfo = (params) => {
        bizEquipmentInfoApi.bizEquipmentInfoDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
