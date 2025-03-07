<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="分类ID" name="categoryId">
                        <a-input v-model:value="searchFormState.categoryId" placeholder="请输入分类ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="报表名称" name="reportName">
                        <a-input v-model:value="searchFormState.reportName" placeholder="请输入报表名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="周期" name="reportCycle">
                        <a-select v-model:value="searchFormState.reportCycle" placeholder="请选择周期" :options="reportCycleOptions" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizReportAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizReportBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizReport"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'reportCycle'">
                    {{ $TOOL.dictTypeData('STATISTICAL_PERIOD', record.reportCycle) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizReportEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizReportEdit', 'bizReportDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizReport(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizReportDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="report">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizReportApi from '@/api/mes/bizReportApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '分类ID',            
            dataIndex: 'categoryId',
            align:'center'
        },
        {
            title: '报表名称',            
            dataIndex: 'reportName',
            align:'center'
        },
        {
            title: '周期',            
            dataIndex: 'reportCycle',
            align:'center'
        },
        {
            title: '扩展信息',            
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizReportEdit', 'bizReportDelete'])) {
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
         if (searchFormParam) {
        tool.trim(searchFormParam)
       }
        return bizReportApi.bizReportPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizReport = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizReportApi.bizReportDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizReport = (params) => {
        bizReportApi.bizReportDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
    const reportCycleOptions = tool.dictList('STATISTICAL_PERIOD')
</script>
