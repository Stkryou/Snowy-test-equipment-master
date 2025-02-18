<template>
    <xn-form-container :title="formData.id ? '编辑办公用品领用' : '增加办公用品领用'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <!-- <a-form-item label="审核人：" name="auditId">
                <a-input v-model:value="formData.auditId" placeholder="请输入审核人" allow-clear />
            </a-form-item> -->
            <!-- <a-form-item label="办公用品ID：" name="officeSuppliesId">
                <a-input v-model:value="formData.officeSuppliesId" placeholder="请输入办公用品ID" allow-clear />
            </a-form-item> -->
            
            <a-form-item label="办公用品名称：" name="officeSuppliesName">
                <!-- <a-input v-model:value="formData.officeSuppliesName" placeholder="请输入用品名称" allow-clear /> -->
                <a-tree-select v-model:value="formData.officeSuppliesName" show-search style="width: 100%"
                    :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请搜索办公用品名称" allow-clear
                    tree-default-expand-all :tree-data="treeData" @change="getTreeData" tree-node-filter-prop="suppliesName" :field-names="{
                        children: 'children',
                        label: 'suppliesName',
                        value: 'id'
                    }">
                </a-tree-select>
            </a-form-item>
            <a-form-item label="当前库存" name="stock">
                <a-input v-model:value="formData.stock" allow-clear placeholder="当前库存数" disabled />
            </a-form-item>
            <a-form-item label="领用数量：" name="receiveNum">
                <a-input v-model:value="formData.receiveNum" placeholder="请输入领用数量" allow-clear />
            </a-form-item>
            <!-- <a-form-item label="领用审核状态(0:待审核 1:审核通过 2:审核不通过）：" name="receiveStatus">
                <a-input v-model:value="formData.receiveStatus" placeholder="请输入领用审核状态(0:待审核 1:审核通过 2:审核不通过）"
                    allow-clear />
            </a-form-item>
            <a-form-item label="审核意见：" name="auditOpinion">
                <a-input v-model:value="formData.auditOpinion" placeholder="请输入审核意见" allow-clear />
            </a-form-item> -->
            <a-form-item label="备注：" name="remark">
                <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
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

<script setup name="bizOfficeSuppliesReceiveForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizOfficeSuppliesReceiveApi from '@/api/biz/bizOfficeSuppliesReceiveApi'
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
    officeSuppliesName:[{ required: true, message: '请选择办公用品名称', trigger: 'change' }],
    receiveNum: [required('请输入领用数量')]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizOfficeSuppliesReceiveApi
            .bizOfficeSuppliesReceiveSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// 获取库存
const getStock = (id) => {
     return bizOfficeSuppliesApi.bizOfficeSuppliesDetail({ id: id }).then(res => {
        return res
    })
}
// 获取树数据
const getTreeData = (selectedKeys, info,data) => {
    console.log(selectedKeys, info, '2222',data)
    formData.value.officeSuppliesName = info[0]
    formData.value.officeSuppliesId = selectedKeys;
    getStock(selectedKeys).then(res => {
        console.log(res, '3333')
        formData.value.stock = res.num;
    })
}

// 抛出函数
defineExpose({
    onOpen
})
</script>
