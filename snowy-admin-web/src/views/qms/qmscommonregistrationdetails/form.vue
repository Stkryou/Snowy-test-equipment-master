<template>
    <xn-form-container
        :title="formData.id ? '编辑qms检验登记明细表' : '增加qms检验登记明细表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="检验表单ID：" name="inspectionId">
                        <a-input v-model:value="formData.inspectionId" placeholder="请输入检验表单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验项目：" name="checkProject">
                        <a-input v-model:value="formData.checkProject" placeholder="请输入检验项目" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="标准要求：" name="standard">
                        <a-input v-model:value="formData.standard" placeholder="请输入标准要求" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格上线：" name="specificationOn">
                        <a-input v-model:value="formData.specificationOn" placeholder="请输入规格上线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格下线：" name="specificationDown">
                        <a-input v-model:value="formData.specificationDown" placeholder="请输入规格下线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验工具：" name="checkTool">
                        <a-input v-model:value="formData.checkTool" placeholder="请输入检验工具" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="缺陷判断：" name="judgment">
                        <a-input v-model:value="formData.judgment" placeholder="请输入缺陷判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结果：" name="result">
                        <a-input v-model:value="formData.result" placeholder="请输入结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结论：" name="conclusion">
                        <a-input v-model:value="formData.conclusion" placeholder="请输入结论" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remarks">
                        <a-input v-model:value="formData.remarks" placeholder="请输入备注" allow-clear />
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

<script setup name="qmsCommonRegistrationDetailsForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qmsCommonRegistrationDetailsApi from '@/api/qms/qmsCommonRegistrationDetailsApi'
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
            qmsCommonRegistrationDetailsApi
                .qmsCommonRegistrationDetailsSubmitForm(formDataParam, formDataParam.id)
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
