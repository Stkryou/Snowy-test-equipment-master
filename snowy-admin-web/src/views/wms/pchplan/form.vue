<template>
    <xn-form-container :title="formData.id ? '编辑采购申请' : '增加采购申请'" :width="1100" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="计划编号：" name="billId">
                        <a-input v-model:value="formData.billId" placeholder="自动生成计划编号" disabled />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购类型：" name="planType">
                        <!-- <a-input v-model:value="formData.planType" placeholder="请输入采购类型" allow-clear /> -->
                        <a-select v-model:value="formData.planType" placeholder="请选择采购类型" :options="pchPlanTypeList" />
                    </a-form-item>
                </a-col>
                
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="申请日期：" name="applyDate">
                        <a-date-picker v-model:value="formData.applyDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择申请日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划到货日期：" name="arrivalDate">
                        <a-date-picker v-model:value="formData.arrivalDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择计划到货日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <a-divider>采购明细</a-divider>
        <a-space style="margin-bottom: 16px">
            <a-button type="primary" @click="addRow">
                <template #icon><plus-outlined /></template>
                新增明细
            </a-button>
        </a-space>
        <a-table ref="tableRef" :columns="columns" :data-source="tableData" bordered :row-key="(record) => record.id">
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'materialId'">
                    <a-button v-if="!record.materialId" type="primary" shape="circle" size="small"
                        @click="shopFormRef.onOpen(record, index)">
                        <template #icon>
                            <SearchOutlined />
                        </template>
                    </a-button>
                    <template v-else>
                        <!-- <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear /> -->
                        {{ record.materialCode }}
                    </template>
                </template>
                <template v-if="['qty', 'price'].includes(column.dataIndex)">
                    <a-input-number v-model:value="record[column.dataIndex]" :min="0" :step="0.01" />
                </template>
                <template v-if="['brand', 'notes'].includes(column.dataIndex)">
                    <a-input v-model:value="record[column.dataIndex]" />
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-popconfirm title="确定要删除吗？" @confirm="deletePchPlanDetail(index)">
                            <a-button type="link" danger size="small">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </a-table>
        <shopForm ref="shopFormRef" @successful="onShopFormSuccessful" />
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="pchPlanForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import pchPlanApi from '@/api/wms/pchPlanApi'
import pchPlanDetailApi from '@/api/wms/pchPlanDetailApi'
import tool from '@/utils/tool'
import shopForm from './shopform.vue'
import { message } from 'ant-design-vue'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const shopFormRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const pchPlanTypeList = tool.dictList('PCHPLAN_TYPE')
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        formData.value.planType = recordData.planType.toString();
        tableData.value = recordData.detail.length > 0 ? recordData.detail : []
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
    tableData.value = []
}
// 默认要校验的
const formRules = {
    planType: [
        { required: true, message: '请选择采购类型', trigger: 'change' }
    ],
    applyDate: [
        { required: true, message: '请选择申请日期', trigger: 'change' }
    ],
    arrivalDate: [
        { required: true, message: '请选择计划到货日期', trigger: 'change' }
    ]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        if (tableData.value.length === 0) {
            message.error('请至少添加一条明细')
        } else {
            formDataParam.detail = tableData.value
            pchPlanApi
                .pchPlanSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        }

    })
}



const tableRef = ref()
const tableData = ref([])
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width:80,
        customRender: ({ record, index }) => {
            return index + 1
        }
    },

    {
        title: '物料编号',
        dataIndex: 'materialId',
        align: 'center'
    },
    {
        title: '物料名称',
        dataIndex:'materialName',
        align: 'center'
    },
    {
        title: '数量',
        dataIndex: 'qty',
        align: 'center'
    },
    {
        title: '参考含税单价',
        dataIndex: 'price',
        align: 'center'
    },
    {
        title: '参考含税金额',
        dataIndex: 'amout',
        customRender: ({ record }) => {
            let price = record.qty * record.price
            console.log(price)
            return price.toFixed(2)
        },
        align: 'center'
    },
    {
        title: '建议品牌',
        dataIndex: 'brand',
        align: 'center',
        width: '100px'
    },
    {
        title: '备注',
        dataIndex: 'notes',
        align: 'center',
        width: '120px'
    },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['pchPlanDetailEdit', 'pchPlanDetailDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '80px'
    })
}


// 删除
const deletePchPlanDetail = (index) => {
    tableData.value.splice(index, 1)
}


const addRow = () => {
    tableData.value.push({
        materialId: '',
        qty: 0,
        price: 0,
        amout: 0,
        brand: '',
        notes: ''
    })
}

const onShopFormSuccessful = (records, index) => {
    tableData.value[index].materialId = records.id
    tableData.value[index].materialName = records.materialName
    tableData.value[index].materialCode = records.materialCode
}

// 抛出函数
defineExpose({
    onOpen
})
</script>
