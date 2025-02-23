<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="合同名称" name="contractName">
                        <a-input v-model:value="searchFormState.contractName" placeholder="请输入合同名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="合同编号" name="contractNumber">
                        <a-input v-model:value="searchFormState.contractNumber" placeholder="请输入合同编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="签约时间" name="signingTime">
                        <a-range-picker v-model:value="searchFormState.signingTime" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="合同开始时间" name="startTime">
                        <a-range-picker v-model:value="searchFormState.startTime" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="合同结束时间" name="endTime">
                        <a-range-picker v-model:value="searchFormState.endTime" show-time />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('crmContractAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('crmContractBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchCrmContract"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record,index }">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('crmContractEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['crmContractEdit', 'crmContractDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteCrmContract(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('crmContractDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="crmcontract">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import crmContractApi from '@/api/crm/crmContractApi'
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
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
        {
            title: '合同名称',
            dataIndex: 'contractName',
            align:'center',
        },
        {
            title: '合同编号',
            dataIndex: 'contractNumber',
            align:'center',
        },
        {
            title: '合同类型',
            dataIndex: 'contractType',
            align:'center',
        },
        {
            title: '客户名称',
            dataIndex: 'customerName',
            align:'center',
        },
        {
            title: '总金额',
            dataIndex: 'totalAmount',
            align:'center',
        },
        {
            title: '签约时间',
            dataIndex: 'signingTime',
            align:'center',
        },
        {
            title: '合同开始时间',
            dataIndex: 'startTime',
            align:'center',
        },
        {
            title: '合同结束时间',
            dataIndex: 'endTime',
            align:'center',
        },
        {
            title: '甲方',
            dataIndex: 'firstParty',
            align:'center',
        },
        {
            title: '乙方',
            dataIndex: 'secondParty',
            align:'center',
        },
        
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['crmContractEdit', 'crmContractDelete'])) {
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
        // signingTime范围查询条件重载
        if (searchFormParam.signingTime) {
            searchFormParam.startSigningTime = searchFormParam.signingTime[0]
            searchFormParam.endSigningTime = searchFormParam.signingTime[1]
            delete searchFormParam.signingTime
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
        return crmContractApi.crmContractPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteCrmContract = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        crmContractApi.crmContractDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchCrmContract = (params) => {
        crmContractApi.crmContractDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
