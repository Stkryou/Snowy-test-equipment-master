<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP财务报价单表' : '增加ERP财务报价单表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="报价单编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入报价单编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户编码：" name="customNumber">
                        <a-input v-model:value="formData.customNumber" placeholder="请输入客户编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库仓库：" name="outboundWarehouse">
                        <a-input v-model:value="formData.outboundWarehouse" placeholder="请输入出库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报价日期：" name="quatationDate">
                        <a-date-picker v-model:value="formData.quatationDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择报价日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售原价总额：" name="totalOriginalPrice">
                        <a-input v-model:value="formData.totalOriginalPrice" placeholder="请输入销售原价总额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="优惠金额：" name="discountAmount">
                        <a-input v-model:value="formData.discountAmount" placeholder="请输入优惠金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="整单折扣率：" name="discountRate">
                        <a-input v-model:value="formData.discountRate" placeholder="请输入整单折扣率" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售订单金额（含税）：" name="agreedTotalPrice">
                        <a-input v-model:value="formData.agreedTotalPrice" placeholder="请输入销售订单金额（含税）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报价毛利率：" name="quotationGrossMargin">
                        <a-input v-model:value="formData.quotationGrossMargin" placeholder="请输入报价毛利率" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="成本总价：" name="totalCost">
                        <a-input v-model:value="formData.totalCost" placeholder="请输入成本总价" allow-clear />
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

<script setup name="erpFinanceQuotationForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpFinanceQuotationApi from '@/api/erp/erpFinanceQuotationApi'
	//编码前缀
	const prefix = "BJ"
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
            erpFinanceQuotationApi
                .erpFinanceQuotationSubmitForm(formDataParam, formDataParam.id)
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
