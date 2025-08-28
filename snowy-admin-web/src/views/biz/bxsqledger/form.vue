<template>
    <xn-form-container
        :title="formData.id ? '编辑报销台账' : '增加报销台账'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="报销人：" name="bxr">
                        <a-input v-model:value="formData.bxr" placeholder="请输入报销人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报销部门：" name="bxbm">
                        <a-input v-model:value="formData.bxbm" placeholder="请输入报销部门" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="费用所属部门：" name="fyssbm">
                        <a-input v-model:value="formData.fyssbm" placeholder="请输入费用所属部门" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="费用类型：" name="fylx">
                        <a-input v-model:value="formData.fylx" placeholder="请输入费用类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报销金额：" name="bxje">
                        <a-input v-model:value="formData.bxje" placeholder="请输入报销金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="冲借款金额：" name="cjkje">
                        <a-input v-model:value="formData.cjkje" placeholder="请输入冲借款金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际报销金额：" name="sjje">
                        <a-input v-model:value="formData.sjje" placeholder="请输入实际报销金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报销时间：" name="bxsj">
                        <a-date-picker v-model:value="formData.bxsj" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择报销时间" style="width: 100%" />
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

<script setup name="bizBxsqLedgerForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizBxsqLedgerApi from '@/api/biz/bizBxsqLedgerApi'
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
            bizBxsqLedgerApi
                .bizBxsqLedgerSubmitForm(formDataParam, formDataParam.id)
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
