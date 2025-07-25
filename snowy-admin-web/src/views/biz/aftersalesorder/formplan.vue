<template>
    <xn-form-container title="新增回访计划" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="客户名称：" name="customerId">
                        <!-- <a-input v-model:value="formData.customersName" placeholder="请输入客户名称" allow-clear /> -->
                        <a-select disabled v-model:value="formData.customerId" placeholder="请选择客户名称">
                            <a-select-option v-for="item in customersList" :key="item.id" :value="item.id">{{ item.customerName
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同编号：" name="contractCode">
                        <a-input readonly v-model:value="formData.contractCode" placeholder="请输入合同编号" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="产品名称" name="productModel">
                        <a-input readonly v-model:value="formData.productModel" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划编号" name="planNo">
                        <a-input v-model:value="formData.planNo" placeholder="请输入计划编号" allow-clear />
                    </a-form-item>
                </a-col>
                
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="回访类型" name="visitType">
                        <a-input v-model:value="formData.visitType" placeholder="请输入回访类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="回访目的" name="visitPurpose">
                        <a-input v-model:value="formData.visitPurpose" placeholder="请输入回访目的" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="计划执行时间" name="planTime">
                        <a-date-picker v-model:value="formData.planTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择计划执行时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="优先级" name="priority">
                        <a-input v-model:value="formData.priority" placeholder="请输入优先级" allow-clear />
                    </a-form-item>
                </a-col>    
            </a-row>    
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizAfterSalesOrderForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizAfterSalesOrderApi from '@/api/biz/bizAfterSalesOrderApi'
import bizUserApi from '@/api/biz/bizUserApi'
import fileApi from '@/api/dev/fileApi'
import dayjs from 'dayjs'
import bizAfterSalesCustomersApi from '@/api/biz/bizAfterSalesCustomersApi'
import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
import bizAfterSalesReturnVisitPlanApi from '@/api/biz/bizAfterSalesReturnVisitPlanApi'
// bizAfterSalesCustomersList
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const uploadLoading = ref(false)
const customersList = ref([])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getUserList();
    getCustomersList();
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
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
    customerId: [{ required: true, message: '请输入客户名称', trigger: ['blur', 'change'] }],
    contractTitle: [{ required: true, message: '请输入合同标题', trigger: ['blur', 'change'] }],
    contractMoney: [{ required: true, message: '请输入合同金额', trigger: ['blur', 'change'] }],
    productModel: [{ required: true, message: '请输入产品型号', trigger: ['blur', 'change'] }],
    internalManager: [{ required: true, message: '请输入内部负责人', trigger: ['blur', 'change'] }],
    contractCode: [{ required: true, message: '请输入合同编号', trigger: ['blur', 'change'] }],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        let arr = formDataParam.salesOrderFiles || []
        formDataParam.salesOrderFiles = []
        arr.forEach(item => {
            formDataParam.salesOrderFiles.push({ name: item.name, url: item.response })
        })
        bizAfterSalesReturnVisitPlanApi
            .bizAfterSalesReturnVisitPlanSubmitForm(formDataParam)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 上传本地文件
const customRequestLocal = (data) => {

    uploadLoading.value = true
    const fileData = new FormData()
    fileData.append('file', data.file)
    fileApi
        .fileUploadDynamicReturnUrl(fileData)
        .then((res) => {
            data.onSuccess(res, data.file)

        }).catch((err) => {
            data.onError(err, err, data.file)
        })
        .finally(() => {
            uploadLoading.value = false
        })
}
// 抛出函数
defineExpose({
    onOpen
})

// 获取用户列表
const userList = ref([])
const getUserList = () => {
    bizUserApi.userSelector().then((res) => {
        userList.value = res.records;
    })
}

// 获取客户列表

const getCustomersList = () => {
    // bizAfterSalesCustomersApi.bizAfterSalesCustomersList().then((res) => {
    //     customersList.value = res;
    // })
    bizCrmCustomerApi.crmCustomerList().then(res=>{
        console.log(res,'res')
        customersList.value = res;
    })
}
</script>
