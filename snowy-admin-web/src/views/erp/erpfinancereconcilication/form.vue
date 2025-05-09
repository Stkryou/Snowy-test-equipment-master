<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP财务对账表' : '增加ERP财务对账表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="对账单编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入对账单编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户/供应商编码：" name="counterpartyNumber">
                        <a-input v-model:value="formData.counterpartyNumber" placeholder="请输入客户/供应商编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收付对账类型：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入收付对账类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="对账开始日期：" name="startDate">
                        <a-date-picker v-model:value="formData.startDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择对账开始日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="对账结束日期：" name="endDate">
                        <a-date-picker v-model:value="formData.endDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择对账结束日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="（应收/付）账单编码：" name="paymentId">
                        <a-input v-model:value="formData.paymentId" placeholder="请输入（应收/付）账单编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应收/付款金额(含税): " name="priceIncludinTax">
                        <a-input v-model:value="formData.priceIncludinTax" placeholder="请输入应收/付款金额(含税)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应收/付金额(含税): " name="netPrice">
                        <a-input v-model:value="formData.netPrice" placeholder="请输入应收/付金额(含税)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="预计(收/付)款方式：" name="expectedPaymentMethod">
                        <a-input v-model:value="formData.expectedPaymentMethod" placeholder="请输入预计(收/付)款方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="预计(收/付)款日期：" name="exceptedDate">
                        <a-date-picker v-model:value="formData.exceptedDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择预计(收/付)款日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="对账确认：" name="reconcilicationConfirmation">
                        <a-input v-model:value="formData.reconcilicationConfirmation" placeholder="请输入对账确认" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="对账时间：" name="confirmationDate">
                        <a-date-picker v-model:value="formData.confirmationDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择对账时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="对账人员：" name="reconcilicationPersonal">
                        <a-input v-model:value="formData.reconcilicationPersonal" placeholder="请输入对账人员" allow-clear />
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

<script setup name="erpFinanceReconcilicationForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpFinanceReconcilicationApi from '@/api/erp/erpFinanceReconcilicationApi'
	//编码前缀
	const prefix = "DZ"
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
            erpFinanceReconcilicationApi
                .erpFinanceReconcilicationSubmitForm(formDataParam, formDataParam.id)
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
