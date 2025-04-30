<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP财务应收账款表' : '增加ERP财务应收账款表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="类型（销售收款/退货收款）：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入类型（销售收款/退货收款）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售/退货单ID：" name="outReturnId">
                        <a-input v-model:value="formData.outReturnId" placeholder="请输入销售/退货单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品ID：" name="productId">
                        <a-input v-model:value="formData.productId" placeholder="请输入产品ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售数量：" name="saleCount">
                        <a-input v-model:value="formData.saleCount" placeholder="请输入销售数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库(出库-退货)数量：" name="outReturnCount">
                        <a-input v-model:value="formData.outReturnCount" placeholder="请输入出库(出库-退货)数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际售价(含税)/元：" name="finalSalePriceIncludinTax">
                        <a-input v-model:value="formData.finalSalePriceIncludinTax" placeholder="请输入实际售价(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际售价（不含税）：" name="finalSaleNetPrice">
                        <a-input v-model:value="formData.finalSaleNetPrice" placeholder="请输入实际售价（不含税）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应收状态：" name="receivableStatus">
                        <a-input v-model:value="formData.receivableStatus" placeholder="请输入应收状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应收金额：" name="receivableAmount">
                        <a-input v-model:value="formData.receivableAmount" placeholder="请输入应收金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应收对账时间：" name="receivableDate">
                        <a-date-picker v-model:value="formData.receivableDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择应收对账时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收款状态：" name="receiptStatus">
                        <a-input v-model:value="formData.receiptStatus" placeholder="请输入收款状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收款金额：" name="receiptAmount">
                        <a-input v-model:value="formData.receiptAmount" placeholder="请输入收款金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收款时间：" name="receiptDate">
                        <a-date-picker v-model:value="formData.receiptDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择收款时间" style="width: 100%" />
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

<script setup name="erpFinanceReceiptForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpFinanceReceiptApi from '@/api/erp/erpFinanceReceiptApi'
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
            erpFinanceReceiptApi
                .erpFinanceReceiptSubmitForm(formDataParam, formDataParam.id)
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
