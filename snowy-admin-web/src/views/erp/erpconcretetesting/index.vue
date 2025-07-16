<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="取样日期" name="samplingDate">
                        <a-range-picker v-model:value="searchFormState.samplingDate" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="工程名称" name="projectName">
                        <a-input v-model:value="searchFormState.projectName" placeholder="请输入工程名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('erpConcreteTestingAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('erpConcreteTestingBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchErpConcreteTesting"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('erpConcreteTestingEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['erpConcreteTestingEdit', 'erpConcreteTestingDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteErpConcreteTesting(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('erpConcreteTestingDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="erpconcretetesting">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import erpConcreteTestingApi from '@/api/erp/erpConcreteTestingApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '取样日期',            
            dataIndex: 'samplingDate',
            align:'center'
        },
        {
            title: '工程名称',            
            dataIndex: 'projectName',
            align:'center'
        },
        {
            title: '结构部位',            
            dataIndex: 'component',
            align:'center'
        },
        {
            title: '施工方式',            
            dataIndex: 'constructionMethod',
            align:'center'
        },
        {
            title: '强度等级',            
            dataIndex: 'strengthGrade',
            align:'center'
        },
        {
            title: '生产线',            
            dataIndex: 'productionLine',
            align:'center'
        },
        {
            title: '组数',            
            dataIndex: 'numberOfSamples',
            align:'center'
        },
        {
            title: '设计坍落度(mm)',            
            dataIndex: 'designedSlumpMm',
            align:'center'
        },
        {
            title: '实测坍落度(mm)',            
            dataIndex: 'measuredSlumpMm',
            align:'center'
        },
        {
            title: '和易性',            
            dataIndex: 'workability',
            align:'center'
        },
        {
            title: '龄期(d)',            
            dataIndex: 'curingAgeDays',
            align:'center'
        },
        {
            title: '单个强度(MPa)',            
            dataIndex: 'individualStrengthMpa',
            align:'center'
        },
        {
            title: '代表值(MPa)',            
            dataIndex: 'representativeStrengthMpa',
            align:'center'
        },
        {
            title: '实验人',            
            dataIndex: 'testedBy',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['erpConcreteTestingEdit', 'erpConcreteTestingDelete'])) {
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
        // samplingDate范围查询条件重载
        if (searchFormParam.samplingDate) {
            searchFormParam.startSamplingDate = searchFormParam.samplingDate[0]
            searchFormParam.endSamplingDate = searchFormParam.samplingDate[1]
            delete searchFormParam.samplingDate
        }
        return erpConcreteTestingApi.erpConcreteTestingPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteErpConcreteTesting = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        erpConcreteTestingApi.erpConcreteTestingDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchErpConcreteTesting = (params) => {
        erpConcreteTestingApi.erpConcreteTestingDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
