<template>
    <xn-form-container
        :title="formData.id ? '编辑qms-IQC检验' : '增加qms-IQC检验'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="采购单号：" name="purchaseOrderNubmer">
                        <a-input v-model:value="formData.purchaseOrderNubmer" placeholder="请输入采购单号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料编码：" name="materialCode">
                        <a-input v-model:value="formData.materialCode" placeholder="请输入物料编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料名称：" name="materialName">
                        <a-input v-model:value="formData.materialName" placeholder="请输入物料名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="specifications">
                        <a-input v-model:value="formData.specifications" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="批号：" name="pch">
                        <a-input v-model:value="formData.pch" placeholder="请输入批号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商：" name="supplier">
                        <a-input v-model:value="formData.supplier" placeholder="请输入供应商" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验结果：" name="checkResult">
                        <a-input v-model:value="formData.checkResult" placeholder="请输入检验结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="unit">
                        <a-input v-model:value="formData.unit" placeholder="请输入单位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="来料数量：" name="materialCount">
                        <a-input v-model:value="formData.materialCount" placeholder="请输入来料数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验数量：" name="checkQuantity">
                        <a-input v-model:value="formData.checkQuantity" placeholder="请输入检验数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合格数量：" name="passQuantity">
                        <a-input v-model:value="formData.passQuantity" placeholder="请输入合格数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不合格数量：" name="denyQauntity">
                        <a-input v-model:value="formData.denyQauntity" placeholder="请输入不合格数量" allow-clear />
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

<script setup name="qmsCommonIqcInspectionForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qmsCommonIqcInspectionApi from '@/api/qms/qmsCommonIqcInspectionApi'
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
            qmsCommonIqcInspectionApi
                .qmsCommonIqcInspectionSubmitForm(formDataParam, formDataParam.id)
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
