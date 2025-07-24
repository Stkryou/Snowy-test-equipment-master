<template>
    <xn-form-container
        :title="formData.id ? '编辑qms完工检验表' : '增加qms完工检验表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="生产任务：" name="productTask">
                        <a-input v-model:value="formData.productTask" placeholder="请输入生产任务" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产线：" name="line">
                        <a-input v-model:value="formData.line" placeholder="请输入生产线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工序：" name="process">
                        <a-input v-model:value="formData.process" placeholder="请输入工序" allow-clear />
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
                    <a-form-item label="单据编号：" name="documentNubmer">
                        <a-input v-model:value="formData.documentNubmer" placeholder="请输入单据编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验数量：" name="checkQuanitty">
                        <a-input v-model:value="formData.checkQuanitty" placeholder="请输入检验数量" allow-clear />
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
                    <a-form-item label="外观检验：" name="visualInspection">
                        <a-input v-model:value="formData.visualInspection" placeholder="请输入外观检验" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="尺寸检验：" name="sizeInspection">
                        <a-input v-model:value="formData.sizeInspection" placeholder="请输入尺寸检验" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="平台测试：" name="platformInspection">
                        <a-input v-model:value="formData.platformInspection" placeholder="请输入平台测试" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="模版：" name="model">
                        <a-input v-model:value="formData.model" placeholder="请输入模版" allow-clear />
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

<script setup name="qmsCommonCompletionInspectionForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qmsCommonCompletionInspectionApi from '@/api/qms/qmsCommonCompletionInspectionApi'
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
            qmsCommonCompletionInspectionApi
                .qmsCommonCompletionInspectionSubmitForm(formDataParam, formDataParam.id)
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
