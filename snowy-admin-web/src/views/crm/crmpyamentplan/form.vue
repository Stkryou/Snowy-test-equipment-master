<template>
    <xn-form-container :title="formData.id ? '编辑收款计划' : '增加收款计划'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同：" name="contractName">
                        <a-input v-model:value="formData.contractName" placeholder="请选择合同" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看客户">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="contractFormRef.onOpen(formData)" />
                                </a-tooltip>
                            </template>
                        </a-input>
                        <!-- <a-input v-model:value="formData.contractId" placeholder="请输入合同ID" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同价（元）：" name="contractPrice">
                        <a-input-number v-model:value="formData.contractPrice" placeholder="请输入合同价（单位元）" allow-clear
                            :min="0" :precision="2" style="width: 100%;" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划收款（元）：" name="plannedAmount">
                        <a-input-number v-model:value="formData.plannedAmount" placeholder="请输入计划收款金额（单位元）" allow-clear
                            :min="0" :precision="2" style="width: 100%;" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收款方式：" name="paymentMethod">
                        <a-select v-model:value="formData.paymentMethod" placeholder="请选择收款方式"
                            :options="paymentMethodList"></a-select>

                        <!-- <a-input v-model:value="formData.paymentMethod" placeholder="请输入收款方式" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收款状态：" name="paymentStatus">
                        <a-select v-model:value="formData.paymentStatus" placeholder="请选择收款状态"
                            :options="paymentStatusList"></a-select>
                        <!-- <a-input v-model:value="formData.paymentStatus" placeholder="请输入收款状态" allow-clear /> -->
                    </a-form-item>
                </a-col>

                <a-col :span="12">
                    <a-form-item label="附件：" name="attachment">
                        <!-- <a-upload v-model:file-list="formData.attachment" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button>
                          <template #downloadIcon>下载</template> -->
                        <!-- <template #removeIcon>
                            <DeleteOutlined @click="handleClick" />
                        </template>
                        </a-upload> -->
                        <xn-upload v-model:value="formData.attachment" uploadMode="file" />
                    </a-form-item>
                    <!-- <a-form-item label="附件路径：" name="attachment">
                        <a-input v-model:value="formData.attachment" placeholder="请输入附件路径" allow-clear />
                    </a-form-item> -->
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear :row="4" />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
                    </a-form-item>
                </a-col> -->
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <contractForm ref="contractFormRef" @successful="getContractData" />

</template>

<script setup name="bizCrmPyamentPlanForm">
import { cloneDeep } from 'lodash-es'
import contractForm from './contractform.vue'

import { required } from '@/utils/formRules'
import fileApi from '@/api/dev/fileApi'
import bizCrmPyamentPlanApi from '@/api/crm/bizCrmPyamentPlanApi'
import tool from '@/utils/tool'
const paymentMethodList = ref([])
const paymentStatusList = ref([])
const contractFormRef = ("")
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

paymentMethodList.value = tool.dictList("COLLECTION_TYPE")
paymentStatusList.value = tool.dictList("COLLECTION_STATUS")
// 打开抽屉
const onOpen = (record) => {
    open.value = true

    console.log(paymentMethodList)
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
    contractName: [required('请选择合同')],
    plannedAmount: [required('请输入计划收款金额')],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizCrmPyamentPlanApi
            .bizCrmPyamentPlanSubmitForm(formDataParam, formDataParam.id)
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
// 获取合同信息
const getContractData = (val) => {

    formData.value.contractId = val.id;
    formData.value.contractName = val.contractName;
    formData.value.contractPrice = val.totalAmount
    if (formData.value.contractName) {
        formRef.value.clearValidate("contractName")

    }
}
</script>
