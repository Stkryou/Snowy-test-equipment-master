<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="生产任务" name="productTask">
                        <a-input v-model:value="searchFormState.productTask" placeholder="请输入生产任务" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="产品编码" name="productNubmer">
                        <a-input v-model:value="searchFormState.productNubmer" placeholder="请输入产品编码" />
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
            style="width: 100%"
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qmsCommonProcessInspectionAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('qmsCommonProcessInspectionBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchQmsCommonProcessInspection"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('qmsCommonProcessInspectionEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['qmsCommonProcessInspectionEdit', 'qmsCommonProcessInspectionDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteQmsCommonProcessInspection(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('qmsCommonProcessInspectionDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qmscommonprocessinspection">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import qmsCommonProcessInspectionApi from '@/api/qms/qmsCommonProcessInspectionApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '生产任务',
            dataIndex: 'productTask',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "100px",
            }
          })
        },
        {
            title: '生产线',
            dataIndex: 'line',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "100px",
            }
          })
        },
        {
            title: '工序',
            dataIndex: 'process',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "100px",
            }
          })
        },
        {
            title: '班次',
            dataIndex: 'workShift',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "80px",
            }
          })
        },
        {
            title: '产品编码',
            dataIndex: 'productNubmer',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "180px",
            }
          })
        },
        {
            title: '产品名称',
            dataIndex: 'productName',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "80px",
            }
          })
        },
        {
            title: '规格型号',
            dataIndex: 'specifications',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "80px",
            }
          })
        },
        {
            title: '单据编号',
            dataIndex: 'documentNubmer',
            align: 'center',
           customCell: () => ({
            style: { 
              minWidth: "180px",
            }
          })
        },
        {
            title: '检验数量',
            dataIndex: 'checkQuanitty',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "80px",
            }
          })
        },
        {
            title: '不良数量',
            dataIndex: 'defectiveQuantity',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "80px",
            }
          })
        },
        {
            title: '检验日期',
            dataIndex: 'checkDate',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "180px",
            }
          })
        },
        {
            title: '检验方式',
            dataIndex: 'checkType',
            align: 'center',
            customCell: () => ({
            style: { 
              minWidth: "80px",
            }
          })
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['qmsCommonProcessInspectionEdit', 'qmsCommonProcessInspectionDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '100px',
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
        return qmsCommonProcessInspectionApi.qmsCommonProcessInspectionPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteQmsCommonProcessInspection = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        qmsCommonProcessInspectionApi.qmsCommonProcessInspectionDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchQmsCommonProcessInspection = (params) => {
        qmsCommonProcessInspectionApi.qmsCommonProcessInspectionDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
