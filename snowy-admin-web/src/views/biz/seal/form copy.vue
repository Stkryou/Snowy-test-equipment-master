<template>
    <xn-form-container :title="formData.id ? '编辑印章管理' : '增加印章管理'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="印章名称：" name="sealName">
                <a-input v-model:value="formData.sealName" placeholder="请输入印章名称" allow-clear />
            </a-form-item>
            <a-form-item label="用印材料名称：" name="sealTypr">
                <a-input v-model:value="formData.sealTypr" placeholder="请输入用印材料名称" allow-clear />
            </a-form-item>
            <a-form-item label="印章管理人：" name="sealManager">
                <a-input v-model:value="formData.sealManager" placeholder="请输入印章管理人" allow-clear />
            </a-form-item>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="印章状态：" name="sealUserStatus">
                        <a-switch v-model:checked="formData.sealUserStatus" />
                        <!-- <a-input v-model:value="formData.sealUserStatus" placeholder="请输入印章状态(0:未启用 1：启用)" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="借用状态：" name="borrowStatus">
                        <a-switch v-model:checked="formData.borrowStatus" />
                        <!-- <a-input v-model:value="formData.borrowStatus" placeholder="请输入借用状态(0:未借用 1:已借用)" allow-clear /> -->
                    </a-form-item>
                </a-col>
            </a-row>


            <a-form-item label="备注：" name="remark">
                <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizSealForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizSealApi from '@/api/biz/bizSealApi'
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
        bizSealApi
            .bizSealSubmitForm(formDataParam, formDataParam.id)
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
