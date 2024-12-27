<template>
    <xn-form-container
        :title="formData.id ? '编辑设备人员信息' : '增加设备人员信息'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="基本信息ID：" name="equipmentInfoId">
                <a-input v-model:value="formData.equipmentInfoId" placeholder="请输入基本信息ID" allow-clear />
            </a-form-item>
            <a-form-item label="人员ID：" name="staffId">
                <a-input v-model:value="formData.staffId" placeholder="请输入人员ID" allow-clear />
            </a-form-item>
            <a-form-item label="职位(0:管理 1:操作人 2:维护)：" name="position">
                <a-input v-model:value="formData.position" placeholder="请输入职位(0:管理 1:操作人 2:维护)" allow-clear />
            </a-form-item>
            <a-form-item label="证书地址：" name="certificateUrl">
                <a-input v-model:value="formData.certificateUrl" placeholder="请输入证书地址" allow-clear />
            </a-form-item>
            <a-form-item label="人员名字：" name="staffName">
                <a-input v-model:value="formData.staffName" placeholder="请输入人员名字" allow-clear />
            </a-form-item>
            <a-form-item label="手机号：" name="staffPhone">
                <a-input v-model:value="formData.staffPhone" placeholder="请输入手机号" allow-clear />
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

<script setup name="bizEquipmentStaffForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentStaffApi from '@/api/biz/bizEquipmentStaffApi'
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
            bizEquipmentStaffApi
                .bizEquipmentStaffSubmitForm(formDataParam, formDataParam.id)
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
