<template>
    <xn-form-container
        :title="formData.id ? '编辑质量管理-检测报告' : '增加质量管理-检测报告'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="上传附件：" name="file">
                        <a-input v-model:value="formData.file" placeholder="请输入上传附件" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="抽检结果：" name="outcome">
                        <a-input v-model:value="formData.outcome" placeholder="请输入抽检结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验人：" name="inspectors">
                        <a-input v-model:value="formData.inspectors" placeholder="请输入检验人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="分析方法：" name="analyticalMethods">
                        <a-input v-model:value="formData.analyticalMethods" placeholder="请输入分析方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不合格原因：" name="cause">
                        <a-input v-model:value="formData.cause" placeholder="请输入不合格原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不合格数量：" name="unqualifiedQuantity">
                        <a-input v-model:value="formData.unqualifiedQuantity" placeholder="请输入不合格数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合格数量：" name="qualifiedQuantity">
                        <a-input v-model:value="formData.qualifiedQuantity" placeholder="请输入合格数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="抽检数量：" name="quantity">
                        <a-input v-model:value="formData.quantity" placeholder="请输入抽检数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品批次：" name="batch">
                        <a-input v-model:value="formData.batch" placeholder="请输入产品批次" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检测时间：" name="date">
                        <a-date-picker v-model:value="formData.date" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择检测时间" style="width: 100%" />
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

<script setup name="glglInspectionstandardReportForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import glglInspectionstandardReportApi from '@/api/qms/glglInspectionstandardReportApi'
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
            glglInspectionstandardReportApi
                .glglInspectionstandardReportSubmitForm(formDataParam, formDataParam.id)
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
