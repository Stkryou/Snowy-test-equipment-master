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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentRectificationRegisterAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentRectificationRegisterBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentRectificationRegister"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex==='code'">{{index+1}}</template>
                <template v-if="column.dataIndex==='rectificationStatus'">
                    <a-tag v-if="record.rectificationStatus==0" color="#f50">待整改</a-tag>
                    <a-tag v-if="record.rectificationStatus==1" color="#87d068">已整改</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentRectificationRegisterEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentRectificationRegisterEdit', 'bizEquipmentRectificationRegisterDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentRectificationRegister(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentRectificationRegisterDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentrectificationregister">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentRectificationRegisterApi from '@/api/biz/bizEquipmentRectificationRegisterApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
		{
			title: '标题',
            dataIndex: 'title',
            align:'center'
		},
		{
			title: '整改点类型',
            dataIndex: 'type',
            align:'center'
		},
        {
            title: '点检结果',
            dataIndex: 'equipmentResultId',
            align:'center'
        },
        {
            title: '整改状态',
            dataIndex: 'rectificationStatus',
            align:'center'
        },
		{
			title:'整改等级',
			dataIndex:'level',
			align:'center'
		},
		{
			title:'登记时间',
			dataIndex:'createTime',
			align:'center'
		},
		{
			title:'登记人',
			dataIndex:'createUserName',
			align:'center'
		}
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentRectificationRegisterEdit', 'bizEquipmentRectificationRegisterDelete'])) {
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
        return bizEquipmentRectificationRegisterApi.bizEquipmentRectificationRegisterPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentRectificationRegister = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentRectificationRegisterApi.bizEquipmentRectificationRegisterDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentRectificationRegister = (params) => {
        bizEquipmentRectificationRegisterApi.bizEquipmentRectificationRegisterDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
