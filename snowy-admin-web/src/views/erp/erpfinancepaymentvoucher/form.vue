<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP财务付款单' : '增加ERP财务付款单'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="付款单编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入付款单编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="付款金额：" name="payAmount">
                        <a-input v-model:value="formData.payAmount" placeholder="请输入付款金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际付款方式：" name="payMethod">
                        <a-input v-model:value="formData.payMethod" placeholder="请输入实际付款方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="付款时间：" name="payDate">
                        <a-date-picker v-model:value="formData.payDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择付款时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="经办人：" name="contactPerson">
                        <a-input v-model:value="formData.contactPerson" placeholder="请输入经办人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应付对账单编码：" name="reconcilicationId">
                        <a-input v-model:value="formData.reconcilicationId" placeholder="请输入应付对账单编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商：" name="supplier">
                        <a-input v-model:value="formData.supplier" placeholder="请输入供应商" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="进项发票编码：" name="invoiceId">
                        <a-input v-model:value="formData.invoiceId" placeholder="请输入进项发票编码" allow-clear />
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

<script setup name="erpFinancePaymentVoucherForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpFinancePaymentVoucherApi from '@/api/erp/erpFinancePaymentVoucherApi'
	//编码前缀
	const prefix = "FK"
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
            erpFinancePaymentVoucherApi
                .erpFinancePaymentVoucherSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
	const handleInput = (e) => {
		const value = e.target.value;
    	if (!value.startsWith(prefix)) {
        	formData.value.number = prefix + value.replace(prefix, '');
    	}
	}
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
