<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="检验项目" name="checkProject">
                        <a-input v-model:value="searchFormState.checkProject" placeholder="请输入检验项目" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qmsCommonRegistrationDetailsAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('qmsCommonRegistrationDetailsBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchQmsCommonRegistrationDetails"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('qmsCommonRegistrationDetailsEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['qmsCommonRegistrationDetailsEdit', 'qmsCommonRegistrationDetailsDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteQmsCommonRegistrationDetails(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('qmsCommonRegistrationDetailsDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qmscommonregistrationdetails">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import qmsCommonRegistrationDetailsApi from '@/api/qms/qmsCommonRegistrationDetailsApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '检验项目',
            dataIndex: 'checkProject',
            align:'center'
        },
        {
            title: '标准要求',
            dataIndex: 'standard',
            align:'center'
        },
        {
            title: '规格上线',
            dataIndex: 'specificationOn',
            align:'center'
        },
        {
            title: '规格下线',
            dataIndex: 'specificationDown',
            align:'center'
        },
        {
            title: '检验工具',
            dataIndex: 'checkTool',
            align:'center'
        },
        {
            title: '缺陷判断',
            dataIndex: 'judgment',
            align:'center'
        },
        {
            title: '结果',
            dataIndex: 'result',
            align:'center'
        },
        {
            title: '结论',
            dataIndex: 'conclusion',
            align:'center'
        },
        {
            title: '备注',
            dataIndex: 'remarks',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['qmsCommonRegistrationDetailsEdit', 'qmsCommonRegistrationDetailsDelete'])) {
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
        return qmsCommonRegistrationDetailsApi.qmsCommonRegistrationDetailsPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteQmsCommonRegistrationDetails = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        qmsCommonRegistrationDetailsApi.qmsCommonRegistrationDetailsDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchQmsCommonRegistrationDetails = (params) => {
        qmsCommonRegistrationDetailsApi.qmsCommonRegistrationDetailsDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
