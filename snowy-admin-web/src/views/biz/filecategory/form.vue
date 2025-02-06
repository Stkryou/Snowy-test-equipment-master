<template>
    <xn-form-container
        :title="formData.id ? '编辑文件分类 ' : '增加文件分类 '"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="类型名称：" name="categoryName">
                <a-input v-model:value="formData.categoryName" placeholder="请输入类型名称" allow-clear />
            </a-form-item>
            <a-form-item label="父ID：" name="parentId">
                <a-input v-model:value="formData.parentId" placeholder="请输入父ID" allow-clear />
            </a-form-item>
            <a-form-item label="排序：" name="sort">
                <a-input v-model:value="formData.sort" placeholder="请输入排序" allow-clear />
            </a-form-item>
            <a-form-item label="备注 ：" name="notes">
                <a-input v-model:value="formData.notes" placeholder="请输入备注 " allow-clear />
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

<script setup name="bizFileCategoryForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizFileCategoryApi from '@/api/biz/bizFileCategoryApi'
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
            bizFileCategoryApi
                .bizFileCategorySubmitForm(formDataParam, formDataParam.id)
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
