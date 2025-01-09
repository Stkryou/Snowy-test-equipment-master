<template>
    <xn-form-container
        :title="formData.id ? '编辑设备保养' : '增加设备保养'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <!-- <a-form-item label="设备ID：" name="equipmentId">
                <a-input v-model:value="formData.equipmentId" placeholder="请输入设备ID" allow-clear />
            </a-form-item> -->
            <a-form-item label="保养项目：" name="maintenanceProject">
                <a-input v-model:value="formData.maintenanceProject" placeholder="请输入保养项目" allow-clear />
            </a-form-item>
            <a-form-item label="备注信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入备注信息" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizEquipmentMaintenanceContentsForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentMainanceApi from '@/api/biz/bizEquipmentMainanceApi'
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
        maintenanceProject:[{required:true,message:'请输入保养项目',trigger:['blur','change']}]
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            formDataParam.maintenanceProjects = [formDataParam.maintenanceProject]
            delete formDataParam.maintenanceProject;
            bizEquipmentMainanceApi
                .bizEquipmentMaintenanceContentsSubmitForm(formDataParam)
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
