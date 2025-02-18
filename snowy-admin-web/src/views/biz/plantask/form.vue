<template>
    <xn-form-container
        :title="formData.id ? '编辑计划任务' : '增加计划任务'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="计划年月：" name="planTime">
                <a-date-picker v-model:value="formData.planTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择计划年月" style="width: 100%" />
            </a-form-item>
            <a-form-item label="计划类型：" name="planType">
                <!-- <a-input v-model:value="formData.planType" placeholder="请输入计划类型" allow-clear /> -->
                 <a-select v-model:value="formData.planType" placeholder="请选择计划类型">
                    <a-select-option value="个人周计划">个人周计划</a-select-option>
                    <a-select-option value="个人月计划">个人月计划</a-select-option>
                    <a-select-option value="小组周计划">小组周计划</a-select-option>
                    <a-select-option value="小组月计划">小组月计划</a-select-option>
                    <a-select-option value="部门周计划">部门周计划</a-select-option>
                    <a-select-option value="部门月计划">部门月计划</a-select-option>
                    <a-select-option value="公司年计划">公司年计划</a-select-option>
                </a-select>
            </a-form-item>
            <a-form-item label="计划内容：" name="planContent">
                <a-textarea v-model:value="formData.planContent" placeholder="请输入计划内容" allow-clear />
            </a-form-item>
            <a-form-item label="总结：" name="sumUp">
                <a-textarea v-model:value="formData.sumUp" placeholder="请输入总结" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizPlanTaskForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizPlanTaskApi from '@/api/biz/bizPlanTaskApi'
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
        planTime:[{required: true, message: '请选择计划年月', trigger: ['blur', 'change']}],
        planType:[{required: true, message: '请选择计划类型', trigger: ['blur', 'change']}],
        planContent:[{required: true, message: '请输入计划内容', trigger: ['blur', 'change']}],
        sumUp:[{required: true, message: '请输入总结', trigger: ['blur', 'change']}]
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizPlanTaskApi
                .bizPlanTaskSubmitForm(formDataParam, formDataParam.id)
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
