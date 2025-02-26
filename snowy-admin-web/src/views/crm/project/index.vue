<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="项目编码" name="projectCode">
                        <a-input v-model:value="searchFormState.projectCode" placeholder="请输入项目编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="项目名称" name="projectName">
                        <a-input v-model:value="searchFormState.projectName" placeholder="请输入项目名称"
                           />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('oaProjectAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('oaProjectBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchOaProject"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('oaProjectEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['oaProjectEdit', 'oaProjectDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteOaProject(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('oaProjectDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="project">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import oaProjectApi from '@/api/crm/oaProjectApi'
    import tool from '@/utils/tool'
    const searchFormRef = ref()
    const searchFormState = ref({})
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px',
            customRender: ({index}) => {
                return index + 1
            }
        },
        {
            title: '项目名称',
            dataIndex: 'projectName',
            align:'center',
        },
        {
            title: '项目编码',
            dataIndex: 'projectCode',
            align:'center',
            sorter: (a, b) => a.projectCode - b.projectCode,
        },
        {
            title: '项目类型',
            dataIndex: 'projectType',
            align:'center',
            customRender: ({text}) => {
                return  tool.dictTypeData('CLUB_NAME', String(text)) 
            }
        },
        {
            title: '项目来源',
            dataIndex: 'projectSource',
            align:'center',
            customRender: ({text}) => {
                return  tool.dictTypeData('PROJECT_SOURCE', String(text)) 
            }
        },
        {
            title: '重要程度',
            dataIndex: 'importanceLevel',
            align:'center',
            customRender: ({text}) => {
                return  tool.dictTypeData('IMPORTANCE_LEVEL', String(text)) 
            }
        },
        {
            title: '项目状态',
            dataIndex: 'projectStatus',
            align:'center',
            customRender: ({text}) => {
                return  tool.dictTypeData('PROJECT_STATUS', String(text)) 
            }
        },
        {
            title: '项目负责人',
            dataIndex: 'projectLeaderName',
            align:'center',
        },
        {
            title: '备注',
            dataIndex: 'notes',
            align:'center',
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['oaProjectEdit', 'oaProjectDelete'])) {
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
        return oaProjectApi.oaProjectPage(Object.assign(searchFormParam, parameter)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteOaProject = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        oaProjectApi.oaProjectDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchOaProject = (params) => {
        oaProjectApi.oaProjectDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
