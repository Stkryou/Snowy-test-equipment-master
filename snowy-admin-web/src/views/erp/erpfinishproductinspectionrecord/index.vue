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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizErpFinishProductInspectionRecordAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizErpFinishProductInspectionRecordBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizErpFinishProductInspectionRecord"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizErpFinishProductInspectionRecordEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizErpFinishProductInspectionRecordEdit', 'bizErpFinishProductInspectionRecordDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizErpFinishProductInspectionRecord(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizErpFinishProductInspectionRecordDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpfinishproductinspectionrecord">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizErpFinishProductInspectionRecordApi from '@/api/erp/bizErpFinishProductInspectionRecordApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '生产工单编号',            
            dataIndex: 'productOrderNumber',
            align:'center'
        },
        {
            title: '备注',            
            dataIndex: 'remark',
            align:'center'
        },
        {
            title: '检验完成日期',            
            dataIndex: '检验完成日期',
            align:'center'
        },
        {
            title: '检验员',            
            dataIndex: 'inspector',
            align:'center'
        },
        {
            title: '检验值',            
            dataIndex: 'testValue',
            align:'center'
        },
        {
            title: '检验设备',            
            dataIndex: 'inspectionEquipment',
            align:'center'
        },
        {
            title: '处理结论',            
            dataIndex: 'processingConclusion',
            align:'center'
        },
        {
            title: '判定',            
            dataIndex: 'decide',
            align:'center'
        },
        {
            title: '不良原因',            
            dataIndex: 'defectCause',
            align:'center'
        },
        {
            title: '不良数',            
            dataIndex: 'defectQuantity',
            align:'center'
        },
        {
            title: '抽检数',            
            dataIndex: 'inspectionNumber',
            align:'center'
        },
        {
            title: '检验项目',            
            dataIndex: 'inspectionItem',
            align:'center'
        },
        {
            title: '检验单号',            
            dataIndex: 'inspectionOrderNumber',
            align:'center'
        },
        {
            title: '检验方式',            
            dataIndex: 'inspectionMethod',
            align:'center'
        },
        {
            title: '送检数量',            
            dataIndex: 'quantityInspection',
            align:'center'
        },
        {
            title: '订单数量',            
            dataIndex: 'orderQuantity',
            align:'center'
        },
        {
            title: '规格型号',            
            dataIndex: 'specificationsMouduels',
            align:'center'
        },
        {
            title: '产品名称',            
            dataIndex: 'productName',
            align:'center'
        },
        {
            title: '产品编码',            
            dataIndex: 'productCode',
            align:'center'
        },
        {
            title: '送检日期',            
            dataIndex: 'submissionDate',
            align:'center'
        },
        {
            title: '扩展信息',            
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizErpFinishProductInspectionRecordEdit', 'bizErpFinishProductInspectionRecordDelete'])) {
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
        return bizErpFinishProductInspectionRecordApi.bizErpFinishProductInspectionRecordPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizErpFinishProductInspectionRecord = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizErpFinishProductInspectionRecordApi.bizErpFinishProductInspectionRecordDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizErpFinishProductInspectionRecord = (params) => {
        bizErpFinishProductInspectionRecordApi.bizErpFinishProductInspectionRecordDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
