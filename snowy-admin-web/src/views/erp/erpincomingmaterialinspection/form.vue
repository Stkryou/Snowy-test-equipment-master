<template>
    <xn-form-container
        :title="formData.id ? '编辑来料检验良率' : '增加来料检验良率'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="序号：" name="code">
                        <a-input v-model:value="formData.code" placeholder="请输入序号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="送检日期：" name="submissiondate">
                        <a-date-picker v-model:value="formData.submissiondate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择送检日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商：" name="supplier">
                        <a-input v-model:value="formData.supplier" placeholder="请输入供应商" allow-clear />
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
                    <a-form-item label="规格型号：" name="specificationsMouduels">
                        <a-input v-model:value="formData.specificationsMouduels" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="订单数量：" name="orderQuantity">
                        <a-input v-model:value="formData.orderQuantity" placeholder="请输入订单数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="送检数量：" name="inspectionQuantity">
                        <a-input v-model:value="formData.inspectionQuantity" placeholder="请输入送检数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验方式：" name="inspectionMethod">
                        <a-input v-model:value="formData.inspectionMethod" placeholder="请输入检验方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验单号：" name="inspectionNumber">
                        <a-input v-model:value="formData.inspectionNumber" placeholder="请输入检验单号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验项目：" name="inspectionItem">
                        <a-input v-model:value="formData.inspectionItem" placeholder="请输入检验项目" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="抽检数：" name="randomInspectionsNumber">
                        <a-input v-model:value="formData.randomInspectionsNumber" placeholder="请输入抽检数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不良数：" name="defectQuantity">
                        <a-input v-model:value="formData.defectQuantity" placeholder="请输入不良数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不良原因：" name="defectCause">
                        <a-input v-model:value="formData.defectCause" placeholder="请输入不良原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="判定：" name="decide">
                        <a-input v-model:value="formData.decide" placeholder="请输入判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="处理结论：" name="processingConclusion">
                        <a-input v-model:value="formData.processingConclusion" placeholder="请输入处理结论" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验状态：" name="inspectionStatus">
                        <a-input v-model:value="formData.inspectionStatus" placeholder="请输入检验状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员：" name="inspector">
                        <a-input v-model:value="formData.inspector" placeholder="请输入检验员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验完成日期：" name="completionDate">
                        <a-date-picker v-model:value="formData.completionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择检验完成日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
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

<script setup name="bizErpIncomingMaterialInspectionForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizErpIncomingMaterialInspectionApi from '@/api/erp/bizErpIncomingMaterialInspectionApi'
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
            bizErpIncomingMaterialInspectionApi
                .bizErpIncomingMaterialInspectionSubmitForm(formDataParam, formDataParam.id)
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
