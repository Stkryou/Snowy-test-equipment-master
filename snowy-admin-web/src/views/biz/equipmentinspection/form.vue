<template>
    <xn-form-container :title="formData.id ? '编辑巡检计划' : '增加巡检计划'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <!-- <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划编号" name="scheduleNumber">
                        <a-input v-model:value="formData.scheduleNumber" placeholder="自动生成计划编号" disabled />
                    </a-form-item>
                </a-col>
            </a-row> -->
            <a-row :gutter="24">
                <a-col :span="24">

                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划名称：" name="scheduleName" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <a-input v-model:value="formData.inspectionType" placeholder="请输入计划名称" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划类型：" name="scheduleType" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <!-- <a-input v-model:value="formData.scheduleType" placeholder="请输入计划类型" allow-clear /> -->
                         <a-select v-model:value="formData.scheduleType" placeholder="请选择计划类型">
                            <a-select-option value="0">巡检</a-select-option>
                            <a-select-option value="1">点检</a-select-option>
                            <a-select-option value="2">保养</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划状态：" name="status" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <!-- <a-input v-model:value="formData.status" placeholder="请输入状态" allow-clear /> -->
                         <a-switch v-model:checked="formData.status" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="巡检班组：" name="inspectionClass" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <a-input v-model:value="formData.inspectionClass" placeholder="请输入巡检班组" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="执行周期：" name="executionCycle" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <a-input v-model:value="formData.executionCycle" placeholder="请输入执行周期(天)" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="截止时间：" name="scheduleDeadline" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <a-input v-model:value="formData.scheduleDeadline" placeholder="请输入计划截止时间" allow-clear />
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

<script setup name="bizEquipmentInspectionForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentInspectionApi from '@/api/biz/bizEquipmentInspectionApi'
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
        bizEquipmentInspectionApi
            .bizEquipmentInspectionSubmitForm(formDataParam, formDataParam.id)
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
