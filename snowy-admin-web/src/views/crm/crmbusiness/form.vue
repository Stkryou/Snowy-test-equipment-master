<template>
    <xn-form-container :title="formData.id ? '编辑商机管理' : '增加商机管理'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="10">
                    <a-form-item label="客户名称：" name="customerName">
                        <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="14">
                    <a-form-item label="商机名称：" name="businessName">
                        <a-input v-model:value="formData.businessName" placeholder="请输入商机名称" allow-clear />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="10">
                    <a-form-item label="商机状态：" name="businessStatus">
                        <!-- <a-input v-model:value="formData.businessStatus"
                            placeholder="请输入商机状态(0：需求确认 1:方案确认 2:价格确认  3:赢单 4:输单)" allow-clear /> -->
                        <a-select v-model:value="formData.businessStatus" placeholder="请选择商机状态">
                            <a-select-option :value="0">需求确认</a-select-option>
                            <a-select-option :value="1">方案确认</a-select-option>
                            <a-select-option :value="2">价格确认</a-select-option>
                            <a-select-option :value="3">赢单</a-select-option>
                            <a-select-option :value="4">输单</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="14">
                    <a-form-item label="下次跟进时间：" name="nextFollowUpTime">
                        <a-date-picker v-model:value="formData.nextFollowUpTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择下次跟进时间" style="width: 100%" />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="备注：" name="remark">
                        <a-textarea v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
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

<script setup name="crmBusinessForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import crmBusinessApi from '@/api/crm/crmBusinessApi'
import crmBusinessGoodsApi from '@/api/crm/crmBusinessGoodsApi'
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
        formData.value.customerId = recordData.id;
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
        crmBusinessApi
            .crmBusinessSubmitForm(formDataParam)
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
