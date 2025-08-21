<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="采购单号" name="purchaseOrderNubmer">
                        <a-input v-model:value="searchFormState.purchaseOrderNubmer" placeholder="请输入采购单号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="物料编码" name="materialCode">
                        <a-input v-model:value="searchFormState.materialCode" placeholder="请输入物料编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="物料名称" name="materialName">
                        <a-input v-model:value="searchFormState.materialName" placeholder="请输入物料名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qmsCommonIqcInspectionAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('qmsCommonIqcInspectionBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchQmsCommonIqcInspection"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('qmsCommonIqcInspectionEdit')">编辑</a>
                        <a @click="testrecordformRef.onOpen(record)"> 检验记录 </a>
                        <a-divider type="vertical" v-if="hasPerm(['qmsCommonIqcInspectionEdit', 'qmsCommonIqcInspectionDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteQmsCommonIqcInspection(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('qmsCommonIqcInspectionDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <TestRecordForm ref="testrecordformRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qmscommoniqcinspection">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import qmsCommonIqcInspectionApi from '@/api/qms/qmsCommonIqcInspectionApi'
    import TestRecordForm from './components/testRecordForm.vue'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const testrecordformRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '采购单号',
            dataIndex: 'purchaseOrderNubmer',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "180px",
				}
			})
        },
        {
            title: '物料编码',
            dataIndex: 'materialCode',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "180px",
				}
			})
        },
        {
            title: '物料名称',
            dataIndex: 'materialName',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '规格型号',
            dataIndex: 'specifications',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '批号',
            dataIndex: 'pch',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '供应商',
            dataIndex: 'supplier',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '检验结果',
            dataIndex: 'checkResult',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '单位',
            dataIndex: 'unit',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '来料数量',
            dataIndex: 'materialCount',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '检验数量',
            dataIndex: 'checkQuantity',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '合格数量',
            dataIndex: 'passQuantity',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
        {
            title: '不合格数量',
            dataIndex: 'denyQauntity',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },{
            title: '检验员',
            dataIndex: 'inspector',
            align: 'center',
            customCell: () => ({
				style: { 
					minWidth: "100px",
				}
			})
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['qmsCommonIqcInspectionEdit', 'qmsCommonIqcInspectionDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '120px',
            fixed: 'right',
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
         if (searchFormParam) {
        tool.trim(searchFormParam)
       }
        return qmsCommonIqcInspectionApi.qmsCommonIqcInspectionPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteQmsCommonIqcInspection = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        qmsCommonIqcInspectionApi.qmsCommonIqcInspectionDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchQmsCommonIqcInspection = (params) => {
        qmsCommonIqcInspectionApi.qmsCommonIqcInspectionDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
