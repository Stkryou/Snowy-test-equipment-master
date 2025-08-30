<template>
    <xn-form-container
        :title="formData.id ? '编辑设备点检计划表' : '增加设备点检计划表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="计划编号：" name="scheduleNumber">
                        <a-input v-model:value="formData.scheduleNumber" placeholder="请输入计划编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划名称：" name="scheduleName">
                        <a-input v-model:value="formData.scheduleName" placeholder="请输入计划名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="状态(0:未启用 1:启用)：" name="status">
                        <a-input v-model:value="formData.status" placeholder="请输入状态(0:未启用 1:启用)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划截止时间：" name="scheduleDeadline">
                        <a-date-picker v-model:value="formData.scheduleDeadline" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择计划截止时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="执行周期(天)：" name="executionCycle">
                        <a-input v-model:value="formData.executionCycle" placeholder="请输入执行周期(天)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="点检班组：" name="spotInspectionClass">
                        <a-input v-model:value="formData.spotInspectionClass" placeholder="请输入点检班组" allow-clear />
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

<script setup name="equipmentSpotInspectionScheduleForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import equipmentSpotInspectionScheduleApi from '@/api/equipment/equipmentSpotInspectionScheduleApi'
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
            equipmentSpotInspectionScheduleApi
                .equipmentSpotInspectionScheduleSubmitForm(formDataParam, formDataParam.id)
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
