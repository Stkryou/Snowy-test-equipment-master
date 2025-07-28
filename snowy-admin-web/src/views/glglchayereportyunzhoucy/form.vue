<template>
    <xn-form-container
        :title="formData.id ? '编辑质量管理-云州茶业检验报告' : '增加质量管理-云州茶业检验报告'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="备注：" name="bz">
                        <a-input v-model:value="formData.bz" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验结果：" name="jyjl">
                        <a-input v-model:value="formData.jyjl" placeholder="请输入检验结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验日期：" name="jyrq">
                        <a-date-picker v-model:value="formData.jyrq" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择检验日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产日期：" name="scrq">
                        <a-date-picker v-model:value="formData.scrq" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择生产日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质量等级：" name="zldj">
                        <a-input v-model:value="formData.zldj" placeholder="请输入质量等级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="批量（KG）：" name="pl">
                        <a-input v-model:value="formData.pl" placeholder="请输入批量（KG）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品批号：" name="cpph">
                        <a-input v-model:value="formData.cpph" placeholder="请输入产品批号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="cpmc">
                        <a-input v-model:value="formData.cpmc" placeholder="请输入产品名称" allow-clear />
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

<script setup name="bizGlglChayeReportYunzhouCyForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizGlglChayeReportYunzhouCyApi from '@/api/bizGlglChayeReport/bizGlglChayeReportYunzhouCyApi'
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
            bizGlglChayeReportYunzhouCyApi
                .bizGlglChayeReportYunzhouCySubmitForm(formDataParam, formDataParam.id)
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
