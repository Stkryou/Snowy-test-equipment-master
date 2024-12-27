<template>
    <xn-form-container
        :title="formData.id ? '编辑设备参数' : '增加设备参数'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="设备基本信息ID：" name="equipmentInfoId">
                <a-input v-model:value="formData.equipmentInfoId" placeholder="请输入设备基本信息ID" allow-clear />
            </a-form-item>
            <a-form-item label="参数名称：" name="parameterName">
                <a-input v-model:value="formData.parameterName" placeholder="请输入参数名称" allow-clear />
            </a-form-item>
            <a-form-item label="参数标准：" name="parameterStandard">
                <a-input v-model:value="formData.parameterStandard" placeholder="请输入参数标准" allow-clear />
            </a-form-item>
            <a-form-item label="参数单位：" name="parameterUnit">
                <a-input v-model:value="formData.parameterUnit" placeholder="请输入参数单位" allow-clear />
            </a-form-item>
            <a-form-item label="参数上限值：" name="parameterMax">
                <a-input v-model:value="formData.parameterMax" placeholder="请输入参数上限值" allow-clear />
            </a-form-item>
            <a-form-item label="参数下限值：" name="parameterMin">
                <a-input v-model:value="formData.parameterMin" placeholder="请输入参数下限值" allow-clear />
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

<script setup name="bizEquipmentParameterForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentParameterApi from '@/api/biz/bizEquipmentParameterApi'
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
            bizEquipmentParameterApi
                .bizEquipmentParameterSubmitForm(formDataParam, formDataParam.id)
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
