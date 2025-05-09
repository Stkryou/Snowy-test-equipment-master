<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP销售订单表' : '增加ERP销售订单表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="销售订单编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入销售订单编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售订单名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入销售订单名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户编号：" name="customNumber">
                        <a-input v-model:value="formData.customNumber" placeholder="请输入客户编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出口仓库：" name="outboundWarehouse">
                        <a-input v-model:value="formData.outboundWarehouse" placeholder="请输入出口仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="订单签订日期：" name="orderSigningDate">
                        <a-date-picker v-model:value="formData.orderSigningDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择订单签订日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="定案交付日期：" name="delivertyDate">
                        <a-date-picker v-model:value="formData.delivertyDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择定案交付日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品成本总价：" name="productTotalCost">
                        <a-input v-model:value="formData.productTotalCost" placeholder="请输入产品成本总价" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售原价总额（含税）：" name="totalOriginalPrice">
                        <a-input v-model:value="formData.totalOriginalPrice" placeholder="请输入销售原价总额（含税）" allow-clear />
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
                    <a-form-item label="订单毛利率：" name="orderGrossProfitMargin">
                        <a-input v-model:value="formData.orderGrossProfitMargin" placeholder="请输入订单毛利率" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售订单金额：" name="agreedTotalPrice">
                        <a-input v-model:value="formData.agreedTotalPrice" placeholder="请输入销售订单金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售归属部门：" name="department">
                        <a-input v-model:value="formData.department" placeholder="请输入销售归属部门" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="送货地区：" name="location">
                        <a-input v-model:value="formData.location" placeholder="请输入送货地区" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="具体地址：" name="locationDetail">
                        <a-input v-model:value="formData.locationDetail" placeholder="请输入具体地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结算期限：" name="settlementLimit">
                        <a-input v-model:value="formData.settlementLimit" placeholder="请输入结算期限" allow-clear />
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

<script setup name="erpSaleOrderForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpSaleOrderApi from '@/api/erp/erpSaleOrderApi'
	//编码前缀
	const prefix = "XSDD"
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
            erpSaleOrderApi
                .erpSaleOrderSubmitForm(formDataParam, formDataParam.id)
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
