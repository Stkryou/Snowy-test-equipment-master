<template>
    <xn-form-container
        :title="formData.id ? '编辑OA文件' : '增加OA文件'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="分类Id：" name="categoryId">
                <a-input v-model:value="formData.categoryId" placeholder="请输入分类Id" allow-clear />
            </a-form-item>
            <a-form-item label="文件名称：" name="name">
                <a-input v-model:value="formData.name" placeholder="请输入文件名称" allow-clear />
            </a-form-item>
            <a-form-item label="文件后缀：" name="suffix">
                <a-input v-model:value="formData.suffix" placeholder="请输入文件后缀" allow-clear />
            </a-form-item>
            <a-form-item label="文件大小kb：" name="sizeKb">
                <a-input v-model:value="formData.sizeKb" placeholder="请输入文件大小kb" allow-clear />
            </a-form-item>
            <a-form-item label="文件大小（格式化后）：" name="sizeInfo">
                <a-input v-model:value="formData.sizeInfo" placeholder="请输入文件大小（格式化后）" allow-clear />
            </a-form-item>
            <a-form-item label="文件的对象名（唯一名称）：" name="objName">
                <a-input v-model:value="formData.objName" placeholder="请输入文件的对象名（唯一名称）" allow-clear />
            </a-form-item>
            <a-form-item label="文件存储路径：" name="storagePath">
                <a-input v-model:value="formData.storagePath" placeholder="请输入文件存储路径" allow-clear />
            </a-form-item>
            <a-form-item label="文件下载路径：" name="downloadPath">
                <a-input v-model:value="formData.downloadPath" placeholder="请输入文件下载路径" allow-clear />
            </a-form-item>
            <a-form-item label="图片缩略图：" name="thumbnail">
                <a-input v-model:value="formData.thumbnail" placeholder="请输入图片缩略图" allow-clear />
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

<script setup name="bizFileForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizFileApi from '@/api/biz/bizFileApi'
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
            bizFileApi
                .bizFileSubmitForm(formDataParam, formDataParam.id)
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
