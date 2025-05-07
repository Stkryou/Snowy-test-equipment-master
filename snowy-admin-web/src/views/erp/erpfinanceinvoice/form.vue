<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP财务发票表' : '增加ERP财务发票表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="发票编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入发票编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="账款账单ID：" name="paymentId">
                        <a-input v-model:value="formData.paymentId" placeholder="请输入账款账单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户/供应商编码：" name="counterpartyNumber">
                        <a-input v-model:value="formData.counterpartyNumber" placeholder="请输入客户/供应商编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发票金额：" name="invoiceAmount">
                        <a-input v-model:value="formData.invoiceAmount" placeholder="请输入发票金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发票类型：" name="invoiceType">
                        <a-input v-model:value="formData.invoiceType" placeholder="请输入发票类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发票抬头：" name="invoiceHeader">
                        <a-input v-model:value="formData.invoiceHeader" placeholder="请输入发票抬头" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="发票税号：" name="taxpayerIdentificationNumber">
                        <a-input v-model:value="formData.taxpayerIdentificationNumber" placeholder="请输入发票税号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="税种：" name="dutyType">
                        <a-input v-model:value="formData.dutyType" placeholder="请输入税种" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="增值税税率：" name="vatRate">
                        <a-input v-model:value="formData.vatRate" placeholder="请输入增值税税率" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收付款类型：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入收付款类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收票邮箱：" name="email">
                        <a-input v-model:value="formData.email" placeholder="请输入收票邮箱" allow-clear />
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

<script setup name="erpFinanceInvoiceForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpFinanceInvoiceApi from '@/api/erp/erpFinanceInvoiceApi'
	//编码前缀
	const prefix = "FP"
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
            erpFinanceInvoiceApi
                .erpFinanceInvoiceSubmitForm(formDataParam, formDataParam.id)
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
