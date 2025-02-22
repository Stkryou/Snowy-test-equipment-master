<template>
    <xn-form-container :title="formData.id ? '编辑供应商' : '增加供应商'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12" v-if="formData.id">
                    <a-form-item label="供应商编码：" name="supplierCode">
                        <a-input v-model:value="formData.supplierCode" placeholder="请输入供应商编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商名称：" name="supplierName">
                        <a-input v-model:value="formData.supplierName" placeholder="请输入供应商名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="手机号码：" name="supplierSmartphone">
                        <a-input v-model:value="formData.supplierSmartphone" placeholder="请输入手机号码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人：" name="supplierContact">
                        <a-input v-model:value="formData.supplierContact" placeholder="请输入联系人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="统一社会信用代码：" name="supplierUsci">
                        <a-input v-model:value="formData.supplierUsci" placeholder="请输入统一社会信用代码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系地址：" name="supplierAddress">
                        <a-input v-model:value="formData.supplierAddress" placeholder="请输入联系地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="启用标志：" name="enabled">
                        <a-select v-model:value="formData.enabled">
                            <a-select-option :value="true">启用</a-select-option>
                            <a-select-option :value="false">未启用</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="note">
                        <a-textarea v-model:value="formData.note" placeholder="请输入备注" allow-clear :row="4" />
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

<script setup name="wmsSupplierForm">
import { cloneDeep } from 'lodash-es'
import { rules } from '@/utils/formRules'
import wmsSupplierApi from '@/api/wms/wmsSupplierApi'
import { message } from 'ant-design-vue'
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
    // supplierCode: [{ required: true, message: '供应商编码不能为空' }],
    supplierName: [{ required: true, message: '供应商名称不能为空' }],
    supplierSmartphone: [{ required: false }, rules.phone],
    USCI: [{ required: false }, rules.USCI]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        wmsSupplierApi
            .wmsSupplierSubmitForm(formDataParam, formDataParam.id)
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
