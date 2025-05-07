<template>
    <xn-form-container
        :title="formData.id ? '编辑人事管理_人事档案' : '增加人事管理_人事档案'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="姓名：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入姓名" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="性别：" name="sex">
                        <a-input v-model:value="formData.sex" placeholder="请输入性别" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="手机号：" name="phone">
                        <a-input v-model:value="formData.phone" placeholder="请输入手机号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="身份证号：" name="idNumber">
                        <a-input v-model:value="formData.idNumber" placeholder="请输入身份证号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="身份证附件：" name="idCard">
                        <a-input v-model:value="formData.idCard" placeholder="请输入身份证附件" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="家庭住址：" name="address">
                        <a-input v-model:value="formData.address" placeholder="请输入家庭住址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="紧急联系人：" name="emergencyContactPerson">
                        <a-input v-model:value="formData.emergencyContactPerson" placeholder="请输入紧急联系人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="紧急联系人关系：" name="emergencyContactRelation">
                        <a-input v-model:value="formData.emergencyContactRelation" placeholder="请输入紧急联系人关系" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="紧急联系人电话：" name="emergencyContactPhoen">
                        <a-input v-model:value="formData.emergencyContactPhoen" placeholder="请输入紧急联系人电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="学历：" name="education">
                        <a-input v-model:value="formData.education" placeholder="请输入学历" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="毕业院校：" name="college">
                        <a-input v-model:value="formData.college" placeholder="请输入毕业院校" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="专业：" name="major">
                        <a-input v-model:value="formData.major" placeholder="请输入专业" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="学历证明附件：" name="degreeFile">
                        <a-input v-model:value="formData.degreeFile" placeholder="请输入学历证明附件" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="简历附件：" name="certificate">
                        <a-input v-model:value="formData.certificate" placeholder="请输入简历附件" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入职时间：" name="startDate">
                        <a-date-picker v-model:value="formData.startDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择入职时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="邮箱地址：" name="email">
                        <a-input v-model:value="formData.email" placeholder="请输入邮箱地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="职位ID：" name="positionId">
                        <a-input v-model:value="formData.positionId" placeholder="请输入职位ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="直属主管：" name="directorId">
                        <a-input v-model:value="formData.directorId" placeholder="请输入直属主管" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="员工编号：" name="empNo">
                        <a-input v-model:value="formData.empNo" placeholder="请输入员工编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="员工类型（全职、兼职）：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入员工类型（全职、兼职）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="员工状态（正式、实习）：" name="status">
                        <a-input v-model:value="formData.status" placeholder="请输入员工状态（正式、实习）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="民族：" name="nationality">
                        <a-input v-model:value="formData.nationality" placeholder="请输入民族" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="政治面貌：" name="membership">
                        <a-input v-model:value="formData.membership" placeholder="请输入政治面貌" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="婚姻状况：" name="marryState">
                        <a-input v-model:value="formData.marryState" placeholder="请输入婚姻状况" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="银行卡号（工商）：" name="bankCard">
                        <a-input v-model:value="formData.bankCard" placeholder="请输入银行卡号（工商）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户行：" name="bankAddress">
                        <a-input v-model:value="formData.bankAddress" placeholder="请输入开户行" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同类型：" name="contractType">
                        <a-input v-model:value="formData.contractType" placeholder="请输入合同类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同生效时间：" name="contractStartTime">
                        <a-date-picker v-model:value="formData.contractStartTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择合同生效时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同结束时间：" name="contractEndTime">
                        <a-date-picker v-model:value="formData.contractEndTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择合同结束时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="离职附件证明：" name="employmentSeparationCertificate">
                        <a-input v-model:value="formData.employmentSeparationCertificate" placeholder="请输入离职附件证明" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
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

<script setup name="humanresourceRecordForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import humanresourceRecordApi from '@/api/biz/humanresourceRecordApi'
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
            humanresourceRecordApi
                .humanresourceRecordSubmitForm(formDataParam, formDataParam.id)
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
