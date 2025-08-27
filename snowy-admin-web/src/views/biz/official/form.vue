<template>
    <xn-form-container
        :title="formData.id ? '编辑发文管理' : '增加发文管理'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="标题：" name="title">
                        <a-input v-model:value="formData.title" placeholder="请输入标题" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="封面图：" name="image">
                        <a-input v-model:value="formData.image" placeholder="请输入封面图" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="内容：" name="content">
                        <a-input v-model:value="formData.content" placeholder="请输入内容" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="摘要：" name="digest">
                        <a-input v-model:value="formData.digest" placeholder="请输入摘要" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="类型：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发布位置：" name="place">
                        <a-input v-model:value="formData.place" placeholder="请输入发布位置" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="状态：" name="status">
                        <a-input v-model:value="formData.status" placeholder="请输入状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="排序：" name="sortCode">
                        <a-input v-model:value="formData.sortCode" placeholder="请输入排序" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="当前状态：" name="currentState">
                        <a-input v-model:value="formData.currentState" placeholder="请输入当前状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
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

<script setup name="bizOfficialForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizOfficialApi from '@/api/biz/bizOfficialApi'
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
            bizOfficialApi
                .bizOfficialSubmitForm(formDataParam, formDataParam.id)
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
