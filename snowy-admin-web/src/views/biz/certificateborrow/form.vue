<template>
    <xn-form-container :title="formData.id ? '归还证书' : '增加证书借用'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="证书：" name="certificateId">
                        <a-select v-model:value="formData.certificateId" placeholder="请选择证书" :disabled="formData.id">
                            <a-select-option v-for="item in certificateList" :key="item.id" :value="item.id">{{
                                item.certificateName
                            }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.certificateId" placeholder="请输入证书id" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="借用人：" name="borrowId">
                        <!-- <a-input v-model:value="formData.borrowId" placeholder="请输入借用人ID" allow-clear /> -->
                        <a-select v-model:value="formData.borrowId" placeholder="请选择借用人" :disabled="formData.id">
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name
                            }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12" v-if="!formData.id">
                    <a-form-item label="借用日期：" name="borrowDate">
                        <a-date-picker v-model:value="formData.borrowDate" value-format="YYYY-MM-DD HH:mm:ss" show-time
                            placeholder="请选择借用日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12" v-if="formData.id">
                    <a-form-item label="归还时间：" name="returnDate">
                        <a-date-picker v-model:value="formData.returnDate" value-format="YYYY-MM-DD HH:mm:ss" show-time
                            placeholder="请选择归还时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="事由：" name="subjectMatter" :disabled="formData.id">
                        <a-input v-model:value="formData.subjectMatter" placeholder="请输入事由" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear :rows="4" />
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
</template>

<script setup name="bizCertificateBorrowForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizUserApi from '@/api/biz/bizUserApi'
import bizCertificateApi from "@/api/biz/bizCertificateApi"
import bizCertificateBorrowApi from '@/api/biz/bizCertificateBorrowApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const certificateList = ref([])
const getCertificateList = () => {
    const certificateStatus = false
    bizCertificateApi.bizCertificateList({ certificateStatus }).then(res => {
        certificateList.value = res
    })
}

// 获取人员
const userList = ref([])
const getUserList = () => {
    bizUserApi.userSelector().then(res => {
        userList.value = res.records;
        console.log(res)
    })
}

// 打开抽屉
const onOpen = (record) => {
    getCertificateList();
    getUserList()
    open.value = true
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
    certificateId: [{ required, message: '请选择证书', trigger: 'blur' }],
    borrowId: [{ required, message: '请选择借用人', trigger: 'blur' }],
    borrowTime: [{ required, message: '请选择借用时间', trigger: 'blur' }],
    returnDate: [{ required, message: '请选择归还时间', trigger: 'blur' }],
    subjectMatter: [{ required, message: '请选择归还时间', trigger: 'blur' }]
}


// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizCertificateBorrowApi
            .bizCertificateBorrowSubmitForm(formDataParam, formDataParam.id)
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
</script>
