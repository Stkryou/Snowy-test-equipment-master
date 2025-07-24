<template>
    <xn-form-container
        :title="formData.id ? '编辑qms首末检验表' : '增加qms首末检验表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="生产任务单编号：" name="taskNumber">
                        <a-input v-model:value="formData.taskNumber" placeholder="请输入生产任务单编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产线：" name="line">
                        <a-input v-model:value="formData.line" placeholder="请输入生产线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="类型（首检/末检）：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入类型（首检/末检）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="班次：" name="workShift">
                        <a-input v-model:value="formData.workShift" placeholder="请输入班次" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品编码：" name="productNumber">
                        <a-input v-model:value="formData.productNumber" placeholder="请输入产品编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="productName">
                        <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="specifications">
                        <a-input v-model:value="formData.specifications" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验数量：" name="checkQuantity">
                        <a-input v-model:value="formData.checkQuantity" placeholder="请输入检验数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不良数量：" name="defectiveQuantity">
                        <a-input v-model:value="formData.defectiveQuantity" placeholder="请输入不良数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员：" name="worker">
                        <a-input v-model:value="formData.worker" placeholder="请输入检验员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验日期：" name="checkDate">
                        <a-date-picker v-model:value="formData.checkDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择检验日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验方式：" name="checkType">
                        <a-input v-model:value="formData.checkType" placeholder="请输入检验方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="模版：" name="model">
                        <a-input v-model:value="formData.model" placeholder="请输入模版" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结论：" name="conclusion">
                        <a-input v-model:value="formData.conclusion" placeholder="请输入结论" allow-clear />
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

<script setup name="qmsCommonFirtstFinalInspectionForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qmsCommonFirtstFinalInspectionApi from '@/api/qms/qmsCommonFirtstFinalInspectionApi'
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
            qmsCommonFirtstFinalInspectionApi
                .qmsCommonFirtstFinalInspectionSubmitForm(formDataParam, formDataParam.id)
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
