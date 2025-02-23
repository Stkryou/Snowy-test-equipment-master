<template>
    <xn-form-container :title="formData.id ? '编辑客户信息' : '增加客户信息'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :labelCol="{style:{width:'80px'}}">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="客户信息：" name="customerName">
                        <a-input v-model:value="formData.customerName" placeholder="请输入客户信息" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人：" name="contacts">
                        <a-input v-model:value="formData.contacts" placeholder="请输入联系人" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12"><a-form-item label="电话：" name="phone">
                        <a-input v-model:value="formData.phone" placeholder="请输入电话" allow-clear />
                    </a-form-item></a-col>
                <a-col :span="12"></a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12"><a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item></a-col>
                <a-col :span="12"></a-col>
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizAfterSalesCustomersForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizAfterSalesCustomersApi from '@/api/biz/bizAfterSalesCustomersApi'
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
    customerName:[{required:true,message:'请输入客户信息',trigger:['blur','change']}],
    contacts:[{required:true,message:'请输入联系人',trigger:['blur','change']}],
    phone:[{required:true,message:'请输入电话',trigger:['blur','change']}]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizAfterSalesCustomersApi
            .bizAfterSalesCustomersSubmitForm(formDataParam, formDataParam.id)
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
