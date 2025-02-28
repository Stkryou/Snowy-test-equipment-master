<template>
    <xn-form-container :title="formData.id ? '编辑采购合同变更' : '增加采购合同变更'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="选择合同：" name="contractId">
                        <a-select v-model:value="formData.contractId" placeholder="请选择合同" @change="changeContract">
                            <a-select-option v-for="item in contractList" :key="item.id" :value="item.id">{{
                                item.contractName }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.contractId" placeholder="请输入关联合同ID" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同价：" name="amount">
                        <a-input v-model:value="formData.amount" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="变更标题：" name="changeTitle">
                        <a-input v-model:value="formData.changeTitle" placeholder="请输入变更标题" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="变更类别：" name="changeType">
                        <a-select v-model:value="formData.changeType" :options="contractTypeList"
                            placeholder="请选择变更类别" />
                        <!-- <a-input v-model:value="formData.changeType" placeholder="请输入变更类别" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="变更原因：" name="changeReason">
                        <a-select v-model:value="formData.changeReason" :options="changeReasonList"
                            placeholder="请选择变更原因" />
                        <!-- <a-input v-model:value="formData.changeReason" placeholder="请输入变更原因（字典项）" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="变更时间：" name="changeDate">
                        <a-date-picker v-model:value="formData.changeDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择变更时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="批准人：" name="approver">
                        <a-select v-model:value="formData.approver" placeholder="请输入批准人">
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name
                                }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.approver" placeholder="请输入批准人（选人控件）" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="变更依据：" name="basis">
                        <a-textarea v-model:value="formData.basis" placeholder="请输入变更依据" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="变更说明：" name="description">
                        <a-textarea v-model:value="formData.description" placeholder="请输入变更说明" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="变更影响：" name="impact">
                        <a-textarea v-model:value="formData.impact" placeholder="请输入变更影响" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="相关附件：" name="attachment">
                        <a-upload v-model:file-list="formData.attachment" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button>
                            <!-- <template #downloadIcon>下载</template> -->
                            <template #removeIcon>
                                <DeleteOutlined  />
                            </template>
                        </a-upload>
                        <!-- <a-input v-model:value="formData.attachment" placeholder="请输入相关附件" allow-clear /> -->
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

<script setup name="purchaseContractChangeForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import purchaseContractChangeApi from '@/api/srm/purchaseContractChangeApi'
import purchaseContractApi from '@/api/srm/purchaseContractApi'
import bizUserApi from '@/api/biz/bizUserApi'
import fileApi from '@/api/dev/fileApi'
import tool from '@/utils/tool'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
// 获取合同类型字典
const contractTypeList = tool.dictList('SRM_CONTRACT_TYPE')
// 获取变更原因字典
const changeReasonList = tool.dictList('CHANGE_REASON')

// 合同列表
const contractList = ref([])
// 获取合同列表
const getContractList = () => {
    purchaseContractApi.purchaseContractList().then(res => {
        contractList.value = res
    })
}

// 获取用户列表
const userList = ref([])
const getUserList = () => {
    bizUserApi.userSelector().then((res) => {
        userList.value = res.records;
    })
}

const changeContract = (value) => {
    console.log(value)
    // 匹配客户列表中的数据
    contractList.value.forEach(item => {
        if (item.id === value) {
            formData.value.contractPrice = item.amount
        }
    })
}

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
    getContractList();
    getUserList();
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    contractId:[{ required, message: '请选择合同', trigger: 'change' }],
    changeTitle: [{ required, message: '请输入变更标题', trigger: 'blur' }]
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
        purchaseContractChangeApi
            .purchaseContractChangeSubmitForm(formDataParam, formDataParam.id)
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
