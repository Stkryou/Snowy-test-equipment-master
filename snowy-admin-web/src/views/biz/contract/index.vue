<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                
                
                <a-col :span="6">
                    <a-form-item label="姓名" name="userName">
                        <a-input v-model:value="searchFormState.userName" placeholder="请输入人员名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="人员类型" name="userType">
                        <a-select v-model:value="searchFormState.userType" placeholder="请选择人员类型" allow-clear>
                            <a-select-option :value="item.value" v-for="(item, index) in userTypeOptions">{{ item.label
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="合同类型：" name="contractType">
                        <a-select v-model:value="searchFormState.contractType" placeholder="请选择合同类型" allow-clear>
                            <a-select-option :value="item.value" v-for="(item, index) in contractTypeOptions">{{
                                item.label }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                
                <a-col :span="6">
                    <a-form-item label="签订时间：" name="signTime">
                        <a-date-picker v-model:value="searchFormState.signTime" value-format="YYYY-MM-DD HH:mm:ss" show-time
                            placeholder="请选择签订时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="合同结束时间：" name="contractEndTime">
                        <a-date-picker v-model:value="searchFormState.contractEndTime" value-format="YYYY-MM-DD HH:mm:ss"
                            show-time placeholder="请选择合同结束时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>

        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizContractAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button v-if="hasPerm('bizContractBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchBizContract" />
                </a-space>
            </template>
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'userType'">
                    {{ $TOOL.dictTypeData('CONTRACT_USER_TYPE', record.userType) }}
                </template>
                <template v-if="column.dataIndex === 'contractType'">
                    {{ $TOOL.dictTypeData('CONTRACT_TYPE', record.contractType) }}
                </template>
                <template v-if="column.dataIndex === 'expirationReminder'">
                    <!-- {{ record.expirationReminder ? '开启' : '关闭' }} -->
                    <a-tag v-if="record.expirationReminder" color="green">开启</a-tag>
                    <a-tag v-else color="red">关闭</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizContractEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizContractEdit', 'bizContractDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizContract(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizContractDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="contract">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizContractApi from '@/api/biz/bizContractApi'
import tool from '@/utils/tool'
import dayjs from 'dayjs'
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const searchFormRef = ref();
const searchFormState = ref({})
const userTypeOptions = tool.dictList("CONTRACT_USER_TYPE")
const contractTypeOptions = tool.dictList("CONTRACT_TYPE")
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 60
    },
    {
        title: '人员名称',
        dataIndex: 'userName',
        align: 'center'
    },
    {
        title: '人员类型',
        dataIndex: 'userType',
        align: 'center'
    },
    {
        title: '合同类型',
        dataIndex: 'contractType',
        align: 'center',
        
    },
    {
        title: '签订时间',
        dataIndex: 'signTime',
        align: 'center',
        customRender: ({text}) => {
            return dayjs(text).format('YYYY-MM-DD')
        }
    },
    {
        title: '合同生效时间',
        dataIndex: 'contractStartTime',
        align: 'center',
        customRender: ({text}) => {
            return dayjs(text).format('YYYY-MM-DD')
        }
    },
    {
        title: '合同结束时间',
        dataIndex: 'contractEndTime',
        align: 'center',
        customRender: ({text}) => {
            return dayjs(text).format('YYYY-MM-DD')
        }
    },
    {
        title: '到期是否提醒',
        dataIndex: 'expirationReminder',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'remark',
        align: 'center'
    }
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizContractEdit', 'bizContractDelete'])) {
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
    return bizContractApi.bizContractPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizContract = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizContractApi.bizContractDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizContract = (params) => {
    bizContractApi.bizContractDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
</script>
