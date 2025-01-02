<template>
    <xn-form-container
        :title="formData.id ? '编辑班组管理' : '增加班组管理'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="班组名称：" name="className">
                <a-input v-model:value="formData.className" placeholder="请输入班组名称" allow-clear />
            </a-form-item>
            <a-form-item label="班组状态(0:未启用 1:启用)：" name="classStatus">
                <a-input v-model:value="formData.classStatus" placeholder="请输入班组状态(0:未启用 1:启用)" allow-clear />
            </a-form-item>
            <a-form-item label="班组类型(0:巡检 1:保养)：" name="classType">
                <a-input v-model:value="formData.classType" placeholder="请输入班组类型(0:巡检 1:保养)" allow-clear />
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

<script setup name="bizEquipmentPatrolInspectionPointClassForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentPatrolInspectionPointClassApi from '@/api/biz/bizEquipmentPatrolInspectionPointClassApi'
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
            bizEquipmentPatrolInspectionPointClassApi
                .bizEquipmentPatrolInspectionPointClassSubmitForm(formDataParam, formDataParam.id)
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
