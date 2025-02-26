<template>
    <xn-form-container
        :title="formData.id ? '编辑合同违约' : '增加合同违约'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="合同ID：" name="contractId">
                <a-input v-model:value="formData.contractId" placeholder="请输入合同ID" allow-clear />
            </a-form-item>
            <a-form-item label="合同价（单位元）：" name="contractPrice">
                <a-input v-model:value="formData.contractPrice" placeholder="请输入合同价（单位元）" allow-clear />
            </a-form-item>
            <a-form-item label="违约方：" name="breachingParty">
                <a-input v-model:value="formData.breachingParty" placeholder="请输入违约方" allow-clear />
            </a-form-item>
            <a-form-item label="违约金额（单位元）：" name="breachAmount">
                <a-input v-model:value="formData.breachAmount" placeholder="请输入违约金额（单位元）" allow-clear />
            </a-form-item>
            <a-form-item label="违约开始时间：" name="breachStartDate">
                <a-date-picker v-model:value="formData.breachStartDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择违约开始时间" style="width: 100%" />
            </a-form-item>
            <a-form-item label="违约结束时间：" name="breachEndDate">
                <a-date-picker v-model:value="formData.breachEndDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择违约结束时间" style="width: 100%" />
            </a-form-item>
            <a-form-item label="违约原因：" name="breachReason">
                <a-input v-model:value="formData.breachReason" placeholder="请输入违约原因" allow-clear />
            </a-form-item>
            <a-form-item label="处理程序：" name="handlingProcedure">
                <a-input v-model:value="formData.handlingProcedure" placeholder="请输入处理程序" allow-clear />
            </a-form-item>
            <a-form-item label="处理结果：" name="handlingResult">
                <a-input v-model:value="formData.handlingResult" placeholder="请输入处理结果" allow-clear />
            </a-form-item>
            <a-form-item label="备注：" name="notes">
                <a-input v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
            </a-form-item>
            <a-form-item label="附件路径：" name="attachment">
                <a-input v-model:value="formData.attachment" placeholder="请输入附件路径" allow-clear />
            </a-form-item>
            <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizContractBreachForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizContractBreachApi from '@/api/biz/bizContractBreachApi'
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
            bizContractBreachApi
                .bizContractBreachSubmitForm(formDataParam, formDataParam.id)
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
