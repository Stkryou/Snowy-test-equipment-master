<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="工序编码" name="number">
                        <a-input v-model:value="searchFormState.number" placeholder="请输入工序编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="工序名称" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入工序名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpBasicProcessAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpBasicProcessBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpBasicProcess"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpBasicProcessEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpBasicProcessEdit', 'erpBasicProcessDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpBasicProcess(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpBasicProcessDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpbasicprocess">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpBasicProcessApi from '@/api/erp/erpBasicProcessApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '工序编码',
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '工序名称',
            dataIndex: 'name',
            align:'center'
        },
        {
            title: '生产班组',
            dataIndex: 'team',
            align:'center'
        },
        {
            title: '班组长ID',
            dataIndex: 'teamLeaderId',
            align:'center'
        },
        {
            title: '班组人数',
            dataIndex: 'teamCount',
            align:'center'
        },
        {
            title: '质检员ID',
            dataIndex: 'qualityInspectorId',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpBasicProcessEdit', 'erpBasicProcessDelete'])) {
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
        return erpBasicProcessApi.erpBasicProcessPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpBasicProcess = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpBasicProcessApi.erpBasicProcessDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpBasicProcess = (params) => {
        erpBasicProcessApi.erpBasicProcessDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
