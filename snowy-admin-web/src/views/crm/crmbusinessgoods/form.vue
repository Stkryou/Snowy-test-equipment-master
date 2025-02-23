<template>
    <xn-form-container
        :title="formData.id ? '编辑商机产品' : '增加商机产品'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="商机Id：" name="bussinessId">
                <a-input v-model:value="formData.bussinessId" placeholder="请输入商机Id" allow-clear />
            </a-form-item>
            <a-form-item label="产品名称：" name="goodsName">
                <a-input v-model:value="formData.goodsName" placeholder="请输入产品名称" allow-clear />
            </a-form-item>
            <a-form-item label="产品编号：" name="goodsNumber">
                <a-input v-model:value="formData.goodsNumber" placeholder="请输入产品编号" allow-clear />
            </a-form-item>
            <a-form-item label="规格型号：" name="specification">
                <a-input v-model:value="formData.specification" placeholder="请输入规格型号" allow-clear />
            </a-form-item>
            <a-form-item label="产品Id：" name="goodsId">
                <a-input v-model:value="formData.goodsId" placeholder="请输入产品Id" allow-clear />
            </a-form-item>
            <a-form-item label="商品单位：" name="goodsUnit">
                <a-input v-model:value="formData.goodsUnit" placeholder="请输入商品单位" allow-clear />
            </a-form-item>
            <a-form-item label="标准单价：" name="standardUnitPrice">
                <a-input v-model:value="formData.standardUnitPrice" placeholder="请输入标准单价" allow-clear />
            </a-form-item>
            <a-form-item label="售价：" name="sellPrice">
                <a-input v-model:value="formData.sellPrice" placeholder="请输入售价" allow-clear />
            </a-form-item>
            <a-form-item label="数量：" name="goodsNum">
                <a-input v-model:value="formData.goodsNum" placeholder="请输入数量" allow-clear />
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

<script setup name="crmBusinessGoodsForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import crmBusinessGoodsApi from '@/api/crm/crmBusinessGoodsApi'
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
            crmBusinessGoodsApi
                .crmBusinessGoodsSubmitForm(formDataParam, formDataParam.id)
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
