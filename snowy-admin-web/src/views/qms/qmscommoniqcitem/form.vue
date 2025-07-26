<template>
    <xn-form-container
        :title="formData.id ? '编辑qms-IQC质检明细' : '增加qms-IQC质检明细'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="质检单id：" name="inspectionId">
                        <a-input v-model:value="formData.inspectionId" placeholder="请输入质检单id" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="排序id：" name="uid">
                        <a-input v-model:value="formData.uid" placeholder="请输入排序id" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="抽检产品id：" name="productId">
                        <a-input v-model:value="formData.productId" placeholder="请输入抽检产品id" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="外观检验：" name="visualInspection">
                        <a-input v-model:value="formData.visualInspection" placeholder="请输入外观检验" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="功能检验：" name="fuctionInspection">
                        <a-input v-model:value="formData.fuctionInspection" placeholder="请输入功能检验" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结论：" name="conclusion">
                        <a-input v-model:value="formData.conclusion" placeholder="请输入结论" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remarks">
                        <a-input v-model:value="formData.remarks" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="登记时间：" name="registration">
                        <a-date-picker v-model:value="formData.registration" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择登记时间" style="width: 100%" />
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

<script setup name="qmsCommonIqcItemForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qmsCommonIqcItemApi from '@/api/qms/qmsCommonIqcItemApi'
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
            qmsCommonIqcItemApi
                .qmsCommonIqcItemSubmitForm(formDataParam, formDataParam.id)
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
