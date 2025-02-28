<template>
    <xn-form-container
        :title="formData.id ? '编辑证件信息 ' : '增加证件信息 '"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{style:'width:100px'}">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="证件拥有者：" name="certificateOwner">
                        <a-select v-model:value="formData.certificateOwner" placeholder="请选择证件拥有者" :options="userList" />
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
                        <a-input v-model:value="formData.certificateType" placeholder="请输入证件类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发证单位：" name="issueUnit">
                        <a-input v-model:value="formData.issueUnit" placeholder="请输入发证单位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="证书编号：" name="certificateNumber">
                        <a-input v-model:value="formData.certificateNumber" placeholder="请输入证书编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发证日期：" name="certificateRegistrationDate">
                        <a-date-picker v-model:value="formData.certificateRegistrationDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择发证日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="状态：" name="certificateStatus">
                        <a-radio-group v-model:value="formData.certificateStatus">
                            <a-radio value="0">空闲</a-radio>
                            <a-radio value="1">非空闲</a-radio>
                        </a-radio-group>
                        <!-- <a-input v-model:value="formData.certificateStatus" placeholder="请输入0：空闲  1：非空闲" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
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
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
    // 获取用户列表
    const userList = ref([])
    const getUserList = () => {
        bizUserApi.bizUserPage({}).then((res) => {
            userList.value = res;
        })
    }

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
        if (record) {
            let recordData = cloneDeep(record)
            formData.value = Object.assign({}, recordData)
        }
        getUserList()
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
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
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
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
