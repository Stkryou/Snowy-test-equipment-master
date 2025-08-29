<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="计划" name="schemeId">
                        <a-select v-model:value="searchFormState.schemeId" placeholder="请选择计划">
                            <a-select-option v-for="item in trainingSchemeList" :key="item.id" :value="item.id">{{ item.schemeName }}</a-select-option>
                        </a-select>
                       
                    </a-form-item>
                </a-col>
                 <a-col :span="6">
                    <a-form-item label="用户名" name="userName">
                       <a-input v-model:value="searchFormState.userName" placeholder="请输入用户名" />
                   
                       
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizTrainingUserRecordAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizTrainingUserRecordBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizTrainingUserRecord"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'result'">
                    <a-tag v-if="record.result === 1" color="success">通过</a-tag>
                    <a-tag v-if="record.result === 0" color="error">未通过</a-tag>
               

                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizTrainingUserRecordEdit')">补考</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizTrainingUserRecordEdit', 'bizTrainingUserRecordDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizTrainingUserRecord(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizTrainingUserRecordDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="traininguserrecord">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizTrainingSchemeApi from '@/api/biz/bizTrainingSchemeApi'
    import bizTrainingUserRecordApi from '@/api/biz/bizTrainingUserRecordApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '序号',
            dataIndex: 'index',
            align: 'center',
            width: 60,
            customRender: ({text, record, index}) => index + 1
        },
       
        {
            title: '用户',            
            dataIndex: 'trainingUserName',
            align:'center'
        },
        {
            title: '计划',            
            dataIndex: 'trainingSchemeName',
            align:'center'
        },
        {
            title: '分数',            
            dataIndex: 'scores',
            align:'center'
        },
        {
            title: '是否通过',            
            dataIndex: 'result',
            align:'center'
        },
        {
            title: '重考分数',            
            dataIndex: 'makeUpScores',
            align:'center'
        },
        {
            title: '补考结果',            
            dataIndex: 'makeUpResult',
            align:'center'
        },
         {
            title: '培训方式',            
            dataIndex: 'trainingSchemeType',
            align:'center'
        },
        
        {
            title: '审核员',            
            dataIndex: 'auditorName',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizTrainingUserRecordEdit', 'bizTrainingUserRecordDelete'])) {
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
    const trainingSchemeList = ref([])
      const getTrainingSchemeList = () => {
		bizTrainingSchemeApi.bizTrainingSchemeList().then((res) => {
			trainingSchemeList.value = res
		})
	}
    getTrainingSchemeList()
    const loadData = (parameter) => {
        const searchFormParam = cloneDeep(searchFormState.value)
         if (searchFormParam) {
        tool.trim(searchFormParam)
       }
        return bizTrainingUserRecordApi.bizTrainingUserRecordPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizTrainingUserRecord = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizTrainingUserRecordApi.bizTrainingUserRecordDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizTrainingUserRecord = (params) => {
        bizTrainingUserRecordApi.bizTrainingUserRecordDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
