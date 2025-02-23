<template>
    <xn-form-container :title="formData.id ? '编辑商机管理' : '增加商机管理'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="10">
                    <a-form-item label="客户名称：" name="customerId">
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" allow-clear /> -->
                        <a-select v-model:value="formData.customerId" placeholder="请选择客户">
                            <a-select-option v-for="item in customerList" :key="item.id"
                                :value="item.id">{{ item.customerName }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="14">
                    <a-form-item label="商机名称：" name="businessName">
                        <a-input v-model:value="formData.businessName" placeholder="请输入商机名称" allow-clear />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="10">
                    <a-form-item label="商机状态：" name="businessStatus">
                        <!-- <a-input v-model:value="formData.businessStatus"
                            placeholder="请输入商机状态(0：需求确认 1:方案确认 2:价格确认  3:赢单 4:输单)" allow-clear /> -->
                        <a-select v-model:value="formData.businessStatus" placeholder="请选择商机状态">
                            <a-select-option :value="0">需求确认</a-select-option>
                            <a-select-option :value="1">方案确认</a-select-option>
                            <a-select-option :value="2">价格确认</a-select-option>
                            <a-select-option :value="3">赢单</a-select-option>
                            <a-select-option :value="4">输单</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="14">
                    <a-form-item label="下次跟进时间：" name="nextFollowUpTime">
                        <a-date-picker v-model:value="formData.nextFollowUpTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择下次跟进时间" style="width: 100%" />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="备注：" name="remark">
                        <a-textarea v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <template v-if="formData.id">
            <a-divider>跟进记录</a-divider>
            <a-space style="margin-bottom: 16px">
                <a-button type="primary" @click="addRow">
                    <template #icon><plus-outlined /></template>
                    添加
                </a-button>
            </a-space>
            <a-table ref="tableRef" :columns="columns" :data-source="tableData" bordered
                :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
                <template #bodyCell="{ column, record }">
                    <template v-if="['contactPersion'].includes(column.dataIndex)">
                        <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear />
                    </template>
                    <template v-if="['followUpTime', 'nextContactTime'].includes(column.dataIndex)">
                        <!-- <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear /> -->
                        <a-date-picker v-model:value="record[column.dataIndex]" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择" style="width: 100%" />
                    </template>
                    <template v-if="['followContent'].includes(column.dataIndex)">
                        <a-textarea v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear />
                    </template>
                    <template v-if="column.dataIndex === 'action'">
                        <a-space>
                            <a-button type="link" size="small" @click="saveBizCrmClueRecord(record)">保存</a-button>
                            <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCrmClueRecord(record)">
                                <a-button type="link" danger size="small">删除</a-button>
                            </a-popconfirm>
                        </a-space>
                    </template>
                </template>
            </a-table>
        </template>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="crmBusinessForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import crmBusinessApi from '@/api/crm/crmBusinessApi'
import crmBusinessGoodsApi from '@/api/crm/crmBusinessGoodsApi'
import crmBusinessFollowRecordApi from '@/api/crm/crmBusinessFollowRecordApi'
import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

const customerList = ref([])
// 获取客户列表
const getCustomerList = () => {
    bizCrmCustomerApi.crmCustomerList().then(res => {
        customerList.value = res
    })
}

// 表格数据
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const tableRef = ref()
const columns = [
    {
        title: '联系人',
        dataIndex: 'contactPersion'
    },
    {
        title: '跟进时间',
        dataIndex: 'followUpTime'
    },
    {
        title: '下次联系时间',
        dataIndex: 'nextContactTime'
    },
    {
        title: '跟进记录',
        dataIndex: 'followContent'
    },
    {
        title: '操作',
        dataIndex: 'action',
        align: 'center',
    }
]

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
const tableData = ref([])
const pagination = ref({
    current: 1,
    pageSize: 10,
    total: 0
})


const loadData = (parameter) => {
    const params = {
        businessId: formData.value.id,
        ...parameter
    }
    crmBusinessFollowRecordApi.bizCrmBusinessFollowRecordPage(params).then((data) => {
        tableData.value = data.records;
    })
}

const addRow = () => {
    tableData.value.push({
        contactPersion: '',
        followUpTime: '',
        nextContactTime: '',
        followContent: '',
        extJson: '',
        action: ''
    })
}



// 删除
const deleteBizCrmClueRecord = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    crmBusinessFollowRecordApi.bizCrmBusinessFollowRecordDelete(params).then(() => {
        loadData();
    })
}



// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        // formData.value.customerId = recordData.id;
        loadData(pagination.value);
    }
    
    getCustomerList()
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        crmBusinessApi
            .crmBusinessSubmitForm(formDataParam, formData.value.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// 抛出函数
defineExpose({
    onOpen
})

// 保存当前商机跟进记录
const saveBizCrmClueRecord = (record) => {
    console.log(record)
    const params = {
        businessId: formData.value.id,
        ...record
    }

    crmBusinessFollowRecordApi.bizCrmBusinessFollowRecordSubmitForm(params, record.id).then((res) => {
        console.log(res, '--1-1-1-')
        loadData();
    })
}
</script>
