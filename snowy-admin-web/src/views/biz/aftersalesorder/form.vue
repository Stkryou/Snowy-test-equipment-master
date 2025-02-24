<template>
    <xn-form-container :title="formData.id ? '编辑合同订单' : '增加合同订单'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="客户名称：" name="customerId">
                        <!-- <a-input v-model:value="formData.customersName" placeholder="请输入客户名称" allow-clear /> -->
                        <a-select v-model:value="formData.customerId" placeholder="请选择客户名称">
                            <a-select-option v-for="item in customersList" :key="item.id" :value="item.id">{{ item.customerName
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同标题：" name="contractTitle">
                        <a-input v-model:value="formData.contractTitle" placeholder="请输入合同标题" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同编号：" name="contractCode">
                        <a-input v-model:value="formData.contractCode" placeholder="请输入合同编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同金额：" name="contractMoney">
                        <!-- <a-input v-model:value="formData.contractMoney" placeholder="请输入合同金额" allow-clear /> -->
                        <a-input-number v-model:value="formData.contractMoney" prefix="￥" placeholder="请输入合同金额"
                            style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="产品型号：" name="productModel">
                        <a-input v-model:value="formData.productModel" placeholder="请输入产品型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="序列号：" name="sn">
                        <a-input v-model:value="formData.sn" placeholder="请输入序列号" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同签订日期：" name="signingDate">
                        <a-date-picker v-model:value="formData.signingDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择合同签订日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="内部负责人：" name="internalManager">
                        <!-- <a-input v-model:value="formData.internalManager" placeholder="请输入内部负责人" allow-clear />. -->
                        <a-select v-model:value="formData.internalManager" placeholder="请选择内部负责人">
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同附件：" name="salesOrderFiles">
                        <!-- <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear /> -->
                        <a-upload v-model:file-list="formData.salesOrderFiles" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button><span>（不超过500M）</span>
                            <template #downloadIcon>download</template>
                            <template #removeIcon>
                                <DeleteOutlined @click="handleClick" />
                            </template>
                        </a-upload>
                    </a-form-item>
                </a-col>
                <a-col :span="12"></a-col>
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
        bizAfterSalesOrderApi
            .bizAfterSalesOrderSubmitForm(formDataParam, formDataParam.id)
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
