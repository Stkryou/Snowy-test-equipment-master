<template>
    <xn-form-container :title="titleName" :width="400" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="类型名称：" name="categoryName">
                <a-input v-model:value="formData.categoryName" placeholder="请输入类型名称" allow-clear />
            </a-form-item>

        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="categoryForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import mesReportCategoryApi from '@/api/mes/mesReportCategoryApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const titleName = ref('文件分类')
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const treeData = ref([])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        titleName.value = record.key == '1' ? '新增报表分类' : '编辑报表分类'
        if (record.key == '2') {
            formData.value.categoryName = record.categoryName;
            formData.value.id = record.id;
        } else {
            formData.value.categoryName = '';
            formData.value.id = '';
            formData.value.parentId = record.id;
        }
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
        mesReportCategoryApi
            .mesReportCategorySubmitForm(formDataParam, formDataParam.key == '2' ? true : '')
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
