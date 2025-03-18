<template>
    <xn-form-container :title="formData.id ? '编辑物料信息' : '增加物料信息'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical" :label-col="labelCol">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="物料代码" name="materialCode">
                        <a-input v-model:value="formData.materialCode" placeholder="系统自动生成" allow-clear readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="分类名称：" name="categoryName">
                        <a-input v-model:value="formData.categoryName" placeholder="请输入分类名称" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料名称：" name="materialName">
                        <a-input v-model:value="formData.materialName" placeholder="请输入物料名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号" name="materialSpec">
                        <a-input v-model:value="formData.materialSpec" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="materialUnit">
                        <a-select v-model:value="formData.materialUnit" placeholder="请选择单位" :options="categoryOptions">
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-form-item label="是否启用：" name="enabled">
                    <a-radio-group v-model:value="formData.enabled" name="enabled">
                        <a-radio :value="1">是</a-radio>
                        <a-radio :value="0">否</a-radio>
                    </a-radio-group>
                </a-form-item>

                <a-col :span="24">
                    <a-form-item label="备注" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear row="4" />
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

<script setup name="materialCategoryForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import materialInfoApi from '@/api/mes/materialInfoApi'
import tool from '@/utils/tool'
const categoryOptions = tool.dictList('MATERIAL_UNIT')//单位字典
console.log('categoryOptions', categoryOptions)
// 抽屉状态
const open = ref(false)
// 表单固定label实现
const labelCol = ref({
    style: {
        width: '100px'
    }
})
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
// 定义树元素
const treeData = ref([])
// 默认展开的节点(顶级)
const defaultExpandedKeys = ref([0])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    formData.value = {
        sortCode: 99
    }
    console.log('record', record)
    if (record) {
        let recordData = cloneDeep(record)

        formData.value = Object.assign({}, recordData)
        if (!record.id) {
            formData.value.categoryType = '0'
            formData.value.enabled = 1
        }
        console.log('formData.value', formData.value)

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
    categoryName: [required('请输入分类名称')],
    materialName: [required('请输入物料名称')],
    materialSpec: [required('请输入规格型号')],
    materialUnit: [required('请选择单位')],
    enabled: [required('请选择是否启用')]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true

        const formDataParam = cloneDeep(formData.value)
        console.log(formDataParam)
        if (formDataParam.parentId !== '-1') {
            formDataParam.categoryType = ""
        }
        materialInfoApi
            .materialInfoSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// const changeTreeSelect = (value, label, extra) => {
//     console.log(value, label, extra)

// }
// 抛出函数
defineExpose({
    onOpen
})
</script>
