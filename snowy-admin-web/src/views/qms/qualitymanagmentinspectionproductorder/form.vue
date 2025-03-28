<template>
    <xn-form-container
        :title="formData.id ? '编辑质检产品工单' : '增加质检产品工单'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="产品编码：" name="productNumber">
                        <a-input v-model:value="formData.productNumber" placeholder="请输入产品编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="productName">
                        <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="productSpecification">
                        <a-input v-model:value="formData.productSpecification" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产线：" name="productLine">
                        <a-input v-model:value="formData.productLine" placeholder="请输入生产线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划数：" name="plannedQuantity">
                        <a-input v-model:value="formData.plannedQuantity" placeholder="请输入计划数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产出数：" name="outputQuantity">
                        <a-input v-model:value="formData.outputQuantity" placeholder="请输入产出数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报废数：" name="scrapQusntity">
                        <a-input v-model:value="formData.scrapQusntity" placeholder="请输入报废数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="返修数：" name="calledQuantity">
                        <a-input v-model:value="formData.calledQuantity" placeholder="请输入返修数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工艺ID：" name="processId">
                        <a-input v-model:value="formData.processId" placeholder="请输入工艺ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工艺名称：" name="processName">
                        <a-input v-model:value="formData.processName" placeholder="请输入工艺名称" allow-clear />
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

<script setup name="qualityManagmentInspectionProductOrderForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qualityManagmentInspectionProductOrderApi from '@/api/qms/qualityManagmentInspectionProductOrderApi'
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
            qualityManagmentInspectionProductOrderApi
                .qualityManagmentInspectionProductOrderSubmitForm(formDataParam, formDataParam.id)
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
