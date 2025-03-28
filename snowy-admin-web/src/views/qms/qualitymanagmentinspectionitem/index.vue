<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="工序名称" name="processName">
                        <a-input v-model:value="searchFormState.processName" placeholder="请输入工序名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="质检计划名称" name="inspectionName">
                        <a-input v-model:value="searchFormState.inspectionName" placeholder="请输入质检计划名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="质检项目名称" name="projectName">
                        <a-input v-model:value="searchFormState.projectName" placeholder="请输入质检项目名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="判定结果" name="judgmentResult">
                        <a-input v-model:value="searchFormState.judgmentResult" placeholder="请输入判定结果" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="图片是否上传" name="isImageUpload">
                        <a-input v-model:value="searchFormState.isImageUpload" placeholder="请输入图片是否上传" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="模板ID" name="modelId">
                        <a-input v-model:value="searchFormState.modelId" placeholder="请输入模板ID" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <a @click="toggleAdvanced" style="margin-left: 8px">
                        {{ advanced ? '收起' : '展开' }}
                        <component :is="advanced ? 'up-outlined' : 'down-outlined'"/>
                    </a>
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qualityManagmentInspectionItemAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('qualityManagmentInspectionItemBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchQualityManagmentInspectionItem"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('qualityManagmentInspectionItemEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['qualityManagmentInspectionItemEdit', 'qualityManagmentInspectionItemDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteQualityManagmentInspectionItem(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('qualityManagmentInspectionItemDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualitymanagmentinspectionitem">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    // 查询区域显示更多控制
    const advanced = ref(false)
    const toggleAdvanced = () => {
        advanced.value = !advanced.value
    }
    const columns = [
        {
            title: '工序名称',
            dataIndex: 'processName',
            align:'center'
        },
        {
            title: '质检计划名称',
            dataIndex: 'inspectionName',
            align:'center'
        },
        {
            title: '质检项目名称',
            dataIndex: 'projectName',
            align:'center'
        },
        {
            title: '上控制限',
            dataIndex: 'limitUp',
            align:'center'
        },
        {
            title: '下控制限',
            dataIndex: 'limitDown',
            align:'center'
        },
        {
            title: '单位',
            dataIndex: 'abbreviation',
            align:'center'
        },
        {
            title: '判定结果',
            dataIndex: 'judgmentResult',
            align:'center'
        },
        {
            title: '图片是否上传',
            dataIndex: 'isImageUpload',
            align:'center'
        },
        {
            title: '检测工具',
            dataIndex: 'checkTool',
            align:'center'
        },
        {
            title: '是否显示SPC',
            dataIndex: 'showSpc',
            align:'center'
        },
        {
            title: '模板ID',
            dataIndex: 'modelId',
            align:'center'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['qualityManagmentInspectionItemEdit', 'qualityManagmentInspectionItemDelete'])) {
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
        return qualityManagmentInspectionItemApi.qualityManagmentInspectionItemPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteQualityManagmentInspectionItem = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        qualityManagmentInspectionItemApi.qualityManagmentInspectionItemDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchQualityManagmentInspectionItem = (params) => {
        qualityManagmentInspectionItemApi.qualityManagmentInspectionItemDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
