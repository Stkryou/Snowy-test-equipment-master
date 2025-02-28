<template>
    <xn-form-container :title="formData.id ? '编辑合同发票' : '增加合同发票'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
        :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="选择合同：" name="contractId">
                        <a-select v-model:value="formData.contractId" placeholder="请选择合同" @change="changeContract">
                             <a-select-option v-for="item in contractList" :key="item.id" :value="item.id">{{ item.contractName }}</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同价：" name="contractPrice">
                        <a-input-number style="width: 100%" disabled v-model:value="formData.contractPrice" placeholder="请选择合同" addon-after="元" readonly />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="发票编号：" name="invoiceNumber">
                        <a-input v-model:value="formData.invoiceNumber" placeholder="请输入发票编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发票类型：" name="invoiceType">
                        <a-input v-model:value="formData.invoiceType" placeholder="请输入发票类型" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="开票日期：" name="invoiceDate">
                        <a-date-picker v-model:value="formData.invoiceDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择开票日期" style="width: 100%" />
                    </a-form-item>

                </a-col>
                <a-col :span="12">
                    <a-form-item label="发票金额：" name="invoiceAmount">
                        <a-input-number style="width: 100%" v-model:value="formData.invoiceAmount" placeholder="请输入发票金额" addon-after="元" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="开票方名称：" name="issuerName">
                        <a-input v-model:value="formData.issuerName" placeholder="请输入开票方名称" allow-clear />
                    </a-form-item>

                </a-col>
                <a-col :span="12">
                    <a-form-item label="纳税人识别号：" name="taxpayerId">
                        <a-input v-model:value="formData.taxpayerId" placeholder="请输入纳税人识别号" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="开票方地址：" name="issuerAddress">
                        <a-input v-model:value="formData.issuerAddress" placeholder="请输入开票方地址" allow-clear />
                    </a-form-item>

                </a-col>
                <a-col :span="12">
                    <a-form-item label="开票方电话：" name="issuerPhone">
                        <a-input v-model:value="formData.issuerPhone" placeholder="请输入开票方电话" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="开户行及行号：" name="bankInfo">
                        <a-input v-model:value="formData.bankInfo" placeholder="请输入开户行及行号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-textarea v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="附件路径：" name="attachment">
                        <a-upload v-model:file-list="formData.attachment" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button>
                            <template #removeIcon>
                                <DeleteOutlined @click="handleClick" />
                            </template>
                        </a-upload>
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

<script setup name="contractInvoiceForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import contractInvoiceApi from '@/api/crm/contractInvoiceApi'
import crmContractApi from '@/api/crm/crmContractApi'
import fileApi from '@/api/dev/fileApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
    getContractList()
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    contractId:[{ required: true, message: '请选择合同', trigger: 'change' }],
    invoiceNumber:[{ required: true, message: '请输入发票编号', trigger: 'change' }],
    invoiceType:[{ required: true, message: '请输入发票类型', trigger: 'change' }],
    invoiceDate:[{ required: true, message: '请选择开票日期', trigger: 'change' }],
    invoiceAmount:[{ required: true, message: '请输入发票金额', trigger: 'change' }],
    issuerName:[{ required: true, message: '请输入开票方名称', trigger: 'change' }],
    taxpayerId:[{ required: true, message: '请输入纳税人识别号', trigger: 'change' }],
    issuerAddress:[{ required: true, message: '请输入开票方地址', trigger: 'change' }],
    issuerPhone:[{ required: true, message: '请输入开票方电话', trigger: 'change' }],
    bankInfo:[{ required: true, message: '请输入开户行及行号', trigger: 'change' }],
}
// 获取客户列表
const contractList = ref([])
const getContractList = () => {
    return crmContractApi.crmContractList().then((res) => {
        contractList.value = res;
    })
}
const changeContract = (value) => {
    console.log(value)
    // 匹配客户列表中的数据
    contractList.value.forEach(item => {
        if (item.id === value) {
            formData.value.contractPrice = item.totalAmount
        }
    })
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        let arr = formDataParam.attachment || []
        formDataParam.attachment = [] 
        arr.forEach(item => {
            formDataParam.attachment.push({ name: item.name, url: item.response })
        })
        contractInvoiceApi
            .contractInvoiceSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}


const uploadLoading = ref(false)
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
</script>
