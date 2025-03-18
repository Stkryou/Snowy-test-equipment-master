<template>
    <xn-form-container :title="formData.id ? '编物料类型' : '添加物料类型'" :width="500" :visible="visible"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" :label-col="labelCol" layout="layout">
            <!-- <a-form-item label="父级名称：" name="parentName" v-if="!formData.id">
                <a-input v-model:value="formData.parentName" placeholder="请输入父级名称" readonly />
            </a-form-item> -->
            <a-form-item label="父级名称：" name="parentName">
                <a-input v-model:value="formData.parentName" placeholder="请输入父级名称" readonly />
            </a-form-item>
            <a-form-item label="分类名称：" name="categoryName">
                <a-input v-model:value="formData.categoryName" placeholder="请输入分类名称：" allow-clear />
            </a-form-item>

        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="baseLocationForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import materialCategoryApi from '@/api/mes/materialCategoryApi'
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const baselocationMenu = ref([])
const treeData = ref([])
const labelCol = { style: { width: '80px' } };

const value = ref();


// 打开抽屉
const onOpen = (record) => {
    visible.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        console.log(formData.value)
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    visible.value = false
}
// 默认要校验的
const formRules = {
    categoryName: [required('请输入分类名称')],
}
// 验证并提交数据
const onSubmit = () => {

    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        // formDataParam.categoryType = '1'

        materialCategoryApi
            .materialCategorySubmitForm(formDataParam, formDataParam.id)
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
