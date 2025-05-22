<template>
    <xn-form-container :title="formData.id ? '编辑客户线索管理' : '增加客户线索管理'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="已转换：" name="converted">
                        <!-- <a-input v-model:value="formData.converted" placeholder="请输入是否已转换为客户（0否，1是）" allow-clear /> -->
                        <a-select v-model:value="formData.converted" placeholder="请选择是否已转换为客户" disabled>
                            <a-select-option :value="0">否</a-select-option>
                            <a-select-option :value="1">是</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="线索名称：" name="clueName">
                        <a-input v-model:value="formData.clueName" placeholder="请输入线索名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="负责人：" name="personInCharge">
                        <!-- <a-input v-model:value="formData.personInCharge" placeholder="请输入负责人" allow-clear /> -->
						<xn-user-selector
					:org-tree-api="selectorApiFunction.orgTreeApi"
					:user-page-api="selectorApiFunction.userPageApi"
					:radio-model="true"
					v-model:value="formData.personInCharge"
				/>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="线索来源：" name="sourceOfClues">
                        <a-select v-model:value="formData.sourceOfClues" placeholder="请选择线索来源" allow-clear>
                            <a-select-option v-for="item in getClueSource" :key="item.dictValue"
                                :value="item.dictValue">{{
                                    item.name
                                }}</a-select-option>
                        </a-select>

                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="客户级别：" name="customLevel">
                        <!-- <a-input v-model:value="formData.customLevel" placeholder="请输入客户级别（1一般客户，2重要客户）" allow-clear /> -->
                        <a-select v-model:value="formData.customLevel" placeholder="请选择客户级别" allow-clear>
                            <a-select-option v-for="item in getCustomLevel" :key="item.dictValue"
                                :value="item.dictValue">{{
                                    item.name
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="客户行业：" name="customerIndustry">
                        <!-- <a-input v-model:value="formData.customerIndustry" placeholder="请输入客户行业" allow-clear /> -->
                        <a-select v-model:value="formData.customerIndustry" placeholder="请选择客户行业" allow-clear>
                            <a-select-option v-for="item in getCustomerIndustry" :key="item.dictValue"
                                :value="item.dictValue">{{
                                    item.name
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="联系人：" name="contract">
                        <a-input v-model:value="formData.contract" placeholder="请输入联系人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="联系电话：" name="phone">
                        <a-input v-model:value="formData.phone" placeholder="请输入联系电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="跟进日期：" name="followTime">
                        <a-date-picker v-model:value="formData.followTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择跟进日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="地址：" name="address">
                        <a-textarea v-model:value="formData.address" placeholder="请输入地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="线索描述：" name="clubNotes">
                        <a-textarea v-model:value="formData.clubNotes" placeholder="请输入线索描述" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <a-divider>跟进记录</a-divider>
        <a-space style="margin-bottom: 16px">
            <a-button type="primary" @click="addRow">
                <template #icon><plus-outlined /></template>
                添加
            </a-button>
            <xn-batch-button buttonName="批量删除" icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                @batchCallBack="deleteBatchBizCrmClueRecord" />
        </a-space>
        <a-table ref="tableRef" :columns="columns" :data-source="tableData" bordered :row-key="(record) => record.id"
            :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #bodyCell="{ column, record }">
                <template v-if="['contract'].includes(column.dataIndex)">
                    <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear />
                </template>
                <template v-if="['followTime','nextContactTime'].includes(column.dataIndex)">
                    <!-- <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear /> -->
                     <a-date-picker v-model:value="record[column.dataIndex]" value-format="YYYY-MM-DD HH:mm:ss"
                        placeholder="请选择" style="width: 100%" />
                </template>
                <!-- <template v-if="['nextContactTime'].includes(column.dataIndex)">
                    <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear />
                </template> -->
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

        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizClueForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizClueApi from '@/api/crm/bizClueApi'
import tool from '@/utils/tool'
import bizCrmClueRecordApi from '@/api/crm/bizCrmClueRecordApi'
import orgApi from '@/api/sys/orgApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
// 表格数据
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const tableRef = ref()
const columns = [
    {
        title: '联系人',
        dataIndex: 'contract'
    },
    {
        title: '跟进时间',
        dataIndex: 'followTime'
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
const loadData = (parameter) => {
     bizCrmClueRecordApi.bizCrmClueRecordPage(parameter).then((data) => {
        tableData.value = data.records;
    })
}

const addRow = ()=>{
    tableData.value.push({
        contract: '',
        followTime: '',
        nextContactTime: '',
        followContent: '',
        extJson: '',
        action: ''
    })
}

loadData()

// 删除
const deleteBizCrmClueRecord = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizCrmClueRecordApi.bizCrmClueRecordDelete(params).then(() => {
        loadData();
    })
}
// 批量删除
const deleteBatchBizCrmClueRecord = (params) => {
    bizCrmClueRecordApi.bizCrmClueRecordDelete(params).then(() => {
        loadData();
    })
}
// 获取线索来源字典
const getClueSource = tool.dictTypeList('CLUB_NAME')
const getCustomLevel = tool.dictTypeList('CUSTOMER_LEVEL')
const getCustomerIndustry = tool.dictTypeList('CUSTOMER_INDUSTRY')

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    } else {
        formData.value.converted = 0;
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    clueName: [{ required, message: '请输入线索名称', trigger: 'blur' }],
    personInCharge: [{ required, message: '请输入负责人', trigger: 'blur' }],
    sourceOfClues: [{ required, message: '请选择线索来源', trigger: 'blur' }],
    customLevel: [{ required, message: '请选择客户级别', trigger: 'blur' }],
    customerIndustry: [{ required, message: '请选择客户行业', trigger: 'blur' }],
    contract: [{ required, message: '请输入联系人', trigger: 'blur' }],
    phone: [{ required, message: '请输入联系电话', trigger: 'blur' }],
    clubNotes: [{ required, message: '请输入线索描述', trigger: 'blur' }],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizClueApi
            .bizClueSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 保存当前商机
const saveBizCrmClueRecord = (record) => {
    console.log(record)
    const params = {
        clueId: formData.value.id,
        ...record
    }
    bizCrmClueRecordApi.bizCrmClueRecordSubmitForm(params,record.id).then((res) => {
        console.log(res,'--1-1-1-')
        loadData();
    })
}
const selectorApiFunction = {
		orgTreeApi: (param) => {
			return orgApi.orgOrgTreeSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		},
		userPageApi: (param) => {
			return orgApi.orgUserSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		}
	}
// 抛出函数
defineExpose({
    onOpen
})
</script>
