<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP财务应付账款表' : '增加ERP财务应付账款表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="采购单（入库/退货）ID：" name="purchaseOrderId">
                        <a-input v-model:value="formData.purchaseOrderId" placeholder="请输入采购单（入库/退货）ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品ID：" name="productId">
                        <a-input v-model:value="formData.productId" placeholder="请输入产品ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购数量：" name="purchaseCount">
                        <a-input v-model:value="formData.purchaseCount" placeholder="请输入采购数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际采购价格（含税）：" name="finalPurchasePriceIncludinTax">
                        <a-input v-model:value="formData.finalPurchasePriceIncludinTax" placeholder="请输入实际采购价格（含税）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际采购价格不含税：" name="finalPurchaseNetPrice">
                        <a-input v-model:value="formData.finalPurchaseNetPrice" placeholder="请输入实际采购价格不含税" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应付状态：" name="paymentStatus">
                        <a-input v-model:value="formData.paymentStatus" placeholder="请输入应付状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应付金额：" name="paymentAmount">
                        <a-input v-model:value="formData.paymentAmount" placeholder="请输入应付金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应付对账时间：" name="paymentDate">
                        <a-date-picker v-model:value="formData.paymentDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择应付对账时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="付款款状态：" name="payStatus">
                        <a-input v-model:value="formData.payStatus" placeholder="请输入付款款状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="付款金额：" name="payAmount">
                        <a-input v-model:value="formData.payAmount" placeholder="请输入付款金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="付款时间：" name="payDate">
                        <a-date-picker v-model:value="formData.payDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择付款时间" style="width: 100%" />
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

<script setup name="erpFinancePaymentForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpFinancePaymentApi from '@/api/erp/erpFinancePaymentApi'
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
            erpFinancePaymentApi
                .erpFinancePaymentSubmitForm(formDataParam, formDataParam.id)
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
