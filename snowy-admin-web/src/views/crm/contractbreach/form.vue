<template>
    <xn-form-container :title="formData.id ? '编辑合同违约' : '增加合同违约'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
        :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同ID：" name="contractId">
                        <!-- <a-input v-model:value="formData.contractId" placeholder="请输入合同ID" allow-clear /> -->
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
                    <a-form-item label="违约方：" name="breachingParty">
                        <a-input v-model:value="formData.breachingParty"  placeholder="请输入违约方"  allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="违约金额：" name="breachAmount">
                        <a-input-number style="width: 100%" v-model:value="formData.breachAmount" placeholder="请输入违约金额" addon-after="元" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="违约开始时间：" name="breachStartDate">
                        <a-date-picker v-model:value="formData.breachStartDate" value-format="YYYY-MM-DD HH:mm:ss"
                             placeholder="请选择违约开始时间" style="width: 100%" />
                    </a-form-item>

                </a-col>
                <a-col :span="12">
                    <a-form-item label="违约结束时间：" name="breachEndDate">
                        <a-date-picker v-model:value="formData.breachEndDate" value-format="YYYY-MM-DD HH:mm:ss"
                             placeholder="请选择违约结束时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="违约原因：" name="breachReason">
                        <a-textarea v-model:value="formData.breachReason" placeholder="请输入违约原因" allow-clear />
                    </a-form-item>

                </a-col>
                <a-col :span="12">
                    <a-form-item label="处理程序：" name="handlingProcedure">
                        <a-textarea v-model:value="formData.handlingProcedure" placeholder="请输入处理程序" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="处理结果：" name="handlingResult">
                        <a-textarea v-model:value="formData.handlingResult" placeholder="请输入处理结果" allow-clear />
                    </a-form-item>

                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="附件路径：" name="attchment">
                        <a-upload v-model:file-list="formData.attchment" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button>
                            <!-- <template #downloadIcon>下载</template> -->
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

<script setup name="bizContractBreachForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizContractBreachApi from '@/api/crm/bizContractBreachApi'
import fileApi from '@/api/dev/fileApi'
import crmContractApi from '@/api/crm/crmContractApi'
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
        let arr = formDataParam.attchment || []
        formDataParam.attchment = [] 
        arr.forEach(item => {
            formDataParam.attchment.push({ name: item.name, url: item.response })
        })
        bizContractBreachApi
            .bizContractBreachSubmitForm(formDataParam, formDataParam.id)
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
