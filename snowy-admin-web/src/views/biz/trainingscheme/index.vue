<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="培训开始时间" name="startTime">
                        <a-range-picker v-model:value="searchFormState.startTime" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="培训结束时间" name="endTime">
                        <a-range-picker v-model:value="searchFormState.endTime" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="计划名称" name="schemeName">
                        <a-input v-model:value="searchFormState.schemeName" placeholder="请输入计划名称" />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="6" v-show="advanced">
                    <a-form-item label="教师Id" name="teacherName">
                        <a-input v-model:value="searchFormState.teacherName" placeholder="请输入教师Id" />
                    </a-form-item>
                </a-col> -->
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <!-- <a @click="toggleAdvanced" style="margin-left: 8px">
                        {{ advanced ? '收起' : '展开' }}
                        <component :is="advanced ? 'up-outlined' : 'down-outlined'"/>
                    </a> -->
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizTrainingSchemeAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizTrainingSchemeBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizTrainingScheme"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizTrainingSchemeEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizTrainingSchemeEdit', 'bizTrainingSchemeDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizTrainingScheme(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizTrainingSchemeDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="trainingscheme">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizTrainingSchemeApi from '@/api/biz/bizTrainingSchemeApi'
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
            title: '序号',
            dataIndex: 'index',
            align: 'center',
            width: '60px',
            customRender: ({text, record, index}) => index + 1
        },
        {
            title: '计划名称',            
            dataIndex: 'schemeName',
            align:'center'
        },
        {
            title: '培训时间(h)',            
            dataIndex: 'trainingDuration',
            align:'center'
        },
        {
            title: '培训开始时间',            
            dataIndex: 'startTime',
            align:'center'
        },
        {
            title: '培训结束时间',            
            dataIndex: 'endTime',
            align:'center'
        },
        {
            title: '组织',            
            dataIndex: 'orgName',
            align:'center'
        },
        {
            title: '教师',            
            dataIndex: 'teacherName',
            align:'center'
        },
      
        {
            title: '培训对象',            
            dataIndex: 'trainingObject',
            align:'center'
        },
        {
            title: '培训地址',            
            dataIndex: 'address',
            align:'center'
        },
        
        {
            title: '培训方式',            
            dataIndex: 'trainingType',
            align:'center'
        },
       
        {
            title: '考核方式',            
            dataIndex: 'assessType',
            align:'center'
        },
        {
            title: '合格分数',            
            dataIndex: 'passScore',
            align:'center'
        },
         {
            title: '备注',            
            dataIndex: 'remark',
            align:'center',
              ellipsis: true,
        },
          {
            title: '培训内容',            
            dataIndex: 'trainingContext',
            align:'center',
            ellipsis: true,
        },
        // {
        //     title: '扩展信息',            
        //     dataIndex: 'extJson',
        //     align:'center'
        // },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizTrainingSchemeEdit', 'bizTrainingSchemeDelete'])) {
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
        // startTime范围查询条件重载
        if (searchFormParam.startTime) {
            searchFormParam.startStartTime = searchFormParam.startTime[0]
            searchFormParam.endStartTime = searchFormParam.startTime[1]
            delete searchFormParam.startTime
        }
        // endTime范围查询条件重载
        if (searchFormParam.endTime) {
            searchFormParam.startEndTime = searchFormParam.endTime[0]
            searchFormParam.endEndTime = searchFormParam.endTime[1]
            delete searchFormParam.endTime
        }
        return bizTrainingSchemeApi.bizTrainingSchemePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizTrainingScheme = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizTrainingSchemeApi.bizTrainingSchemeDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizTrainingScheme = (params) => {
        bizTrainingSchemeApi.bizTrainingSchemeDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
