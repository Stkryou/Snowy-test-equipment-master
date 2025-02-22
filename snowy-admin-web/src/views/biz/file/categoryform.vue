<template>
    <xn-form-container :title="titlename" :width="400" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="类型名称：" name="categoryName">
                <a-input v-model:value="formData.categoryName" placeholder="请输入类型名称" allow-clear />
            </a-form-item>
            <a-form-item label="组织机构：" name="orgIds">
                <a-tree-select v-model:value="formData.orgIds" show-search multiple style="width: 100%"
                    :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请选择部门" allow-clear
                    tree-default-expand-all :tree-data="treeData" tree-node-filter-prop="label" :field-names="{
                        children: 'children',
                        label: 'name',
                        value: 'id'
                    }">
                </a-tree-select>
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
import bizUserApi from '@/api/biz/bizUserApi'

// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const titlename = ref('文件分类')
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const treeData = ref([])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getOrdList();
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        titlename.value = record.key == '1' ? '新增文件分类' : '编辑文件分类'
        if (record.key == '2') {
            formData.value.categoryName = record.categoryName;
            formData.value.id = record.id;
            getDetail(record.id)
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

// 获取文件类型详情
const getDetail = (id) => {
    bizFileCategoryApi.bizFileCategoryDetail({ id }).then((res) => {
        console.log(res)
        formData.value.orgIds = res.orgList
    })
}
// 获取部门列表
const getOrdList = () => {
    bizUserApi.userOrgTreeSelector().then((res) => {
        if (res) {

            treeData.value = res
            // formRules.ordId = [required(), { type: 'array', required: true, message: '请选择用车部门', trigger: 'change' }]
            // formRef.value.setFields([{ name: 'ordId', options: ordList }])
        }
    })
}

// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizFileCategoryApi
            .bizFileCategorySubmitForm(formDataParam, formDataParam.key == '2' ? true : '')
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
