<template>
    <xn-form-container :title="formData.id ? '编辑证件信息 ' : '增加证件信息 '" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :label-col="{ style: 'width:100px' }">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="证件拥有者：" name="certificateOwner">
                        <xn-user-selector :org-tree-api="selectorApiFunction.orgTreeApi"
                            :user-page-api="selectorApiFunction.userPageApi" :radio-model="true"
                            v-model:value="formData.certificateOwner" />
                        <!-- <a-select v-model:value="formData.certificateOwner" placeholder="请选择证件拥有者">
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name
                                }}</a-select-option>
                        </a-select> -->
                        <!-- <a-input v-model:value="formData.certificateOwner" placeholder="请输入证件拥有者" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="证件名称：" name="certificateName">
                        <a-input v-model:value="formData.certificateName" placeholder="请输入证件名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="证件类型：" name="certificateType">
                        <a-select v-model:value="formData.certificateType" placeholder="请选择证件类型" :options="cardList" />
                        <!-- <a-input v-model:value="formData.certificateType" placeholder="请输入证件类型" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="证书编号：" name="certificateNumber">
                        <a-input v-model:value="formData.certificateNumber" placeholder="请输入证书编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发证单位：" name="issueUnit">
                        <a-input v-model:value="formData.issueUnit" placeholder="请输入发证单位" allow-clear />
                    </a-form-item>
                </a-col>

                <a-col :span="12">
                    <a-form-item label="发证日期：" name="certificateRegistrationDate">
                        <a-date-picker v-model:value="formData.certificateRegistrationDate"
                            value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择发证日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="附件：" name="attachment">
                            <a-upload v-model:file-list="formData.attachment" :custom-request="customRequestLocal"
                                :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                                <a-button>
                                    <upload-outlined></upload-outlined>
                                    选择文件
                                </a-button><span>（不超过500M）</span>
                                <template #removeIcon>
                                    <DeleteOutlined @click="handleClick" />
                                </template>
                            </a-upload>
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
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

<script setup name="bizCertificateForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizCertificateApi from '@/api/biz/bizCertificateApi'
import bizUserApi from '@/api/biz/bizUserApi'
import modelApi from '@/api/flw/modelApi'
import fileApi from '@/api/dev/fileApi'
import tool from '@/utils/tool'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const cardList = tool.dictList('CARD_TYPE')
// 获取用户列表
const userList = ref([])
const getUserList = () => {
    bizUserApi.userSelector().then((res) => {
        console.log(res, '1111')
        userList.value = res.records;
    })
}

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getUserList();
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
    certificateOwner: [{ required, message: '请选择证件拥有者', trigger: ['blur', 'change'] }],
    certificateName: [{ required, message: '请输入证件名称', trigger: ['blur', 'change'] }],
    certificateType: [{ required, message: '请输入证件类型', trigger: ['blur', 'change'] }],
    certificateNumber: [{ required, message: '请输入证书编号', trigger: ['blur', 'change'] }]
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
        bizCertificateApi
            .bizCertificateSubmitForm(formDataParam, formDataParam.id)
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

// 传递设计器需要的API
const selectorApiFunction = {
    orgTreeApi: (param) => {
        return modelApi.modelOrgTreeSelector(param).then((data) => {
            return Promise.resolve(data)
        })
    },
    userPageApi: (param) => {
        return modelApi.modelUserSelector(param).then((data) => {
            return Promise.resolve(data)
        })
    }
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
