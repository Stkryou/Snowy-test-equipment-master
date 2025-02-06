<template>
    <xn-form-container :title="formData.id ? '编辑办公用品入库' : '增加办公用品入库'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <!-- <a-form-item label="办公物品ID：" name="officeSuppliesId">
                <a-input v-model:value="formData.officeSuppliesId" placeholder="请输入办公物品ID" allow-clear />
            </a-form-item> -->
            <a-form-item label="办公用品名称：" name="officeSuppliesName">
                <!-- <a-input v-model:value="formData.officeSuppliesName" placeholder="请输入办公用品名称" allow-clear /> -->
                <a-tree-select v-model:value="formData.officeSuppliesName" show-search style="width: 100%"
                    :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请搜索办公用品名称" allow-clear
                    tree-default-expand-all :tree-data="treeData" @change="getTreeData" tree-node-filter-prop="suppliesName" :field-names="{
                        children: 'children',
                        label: 'suppliesName',
                        value: 'id'
                    }">
                </a-tree-select>
            </a-form-item>
            <a-form-item label="入库数量：" name="addNum">
                <a-input v-model:value="formData.addNum" placeholder="请输入入库数量" allow-clear />
            </a-form-item>
            <!-- <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item> -->
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizOfficeSuppliesAddForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizOfficeSuppliesAddApi from '@/api/biz/bizOfficeSuppliesAddApi'
import bizOfficeSuppliesApi from '@/api/biz/bizOfficeSuppliesApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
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

    }
    bizOfficeSuppliesApi.bizOfficeSuppliesList().then(res => {
        console.log(res, '1111')
        treeData.value = res;
    })
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    officeSuppliesName:[{ required: true, message: '请选择办公用品名称', trigger: 'blur' }],
    addNum: [{ required: true, message: '请输入入库数量', trigger: 'blur' }]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizOfficeSuppliesAddApi
            .bizOfficeSuppliesAddSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

const getTreeData = (selectedKeys, info) => {
    console.log(selectedKeys, info, '2222')
    formData.value.officeSuppliesName = info[0]
    formData.value.officeSuppliesId = selectedKeys;
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
