<template>
    <xn-form-container :title="formData.id ? '编辑办公用品' : '增加办公用品'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="办公用品名称：" name="suppliesName">
                <a-input v-model:value="formData.suppliesName" placeholder="请输入办公用品名称" allow-clear />
            </a-form-item>
            <a-form-item label="单位：" name="suppliesUnit">
                <a-input v-model:value="formData.suppliesUnit" placeholder="请输入单位" allow-clear />
            </a-form-item>
            <a-form-item label="状态：" name="status">
                <!-- <a-input v-model:value="formData.status" placeholder="请输入状态(0:未启用 1:启用）" allow-clear /> -->
                <!-- <a-select v-model:value="formData.status" placeholder="请选择状态(0:未启用 1:启用)">
                    <a-select-option :value="0">未启用</a-select-option>
                    <a-select-option :value="1">启用</a-select-option>
                </a-select> -->
                <a-switch v-model:checked="formData.status" />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizOfficeSuppliesForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizOfficeSuppliesApi from '@/api/biz/bizOfficeSuppliesApi'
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
        formData.value.status = formData.value.status ? true :false;
    }else{
        formData.value.status = true;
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
    suppliesName:[{ required, message: '请输入办公用品名称', trigger: 'blur' }],
    suppliesUnit:[{ required, message: '请输入单位', trigger: 'blur' }],
    status:[{ required, message: '请选择状态', trigger: 'blur' }]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        formDataParam.status = formDataParam.status ? 1 : 0;
        bizOfficeSuppliesApi
            .bizOfficeSuppliesSubmitForm(formDataParam, formDataParam.id)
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
