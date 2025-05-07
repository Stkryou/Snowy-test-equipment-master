<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP采购订单表' : '增加ERP采购订单表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="采购订单编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入采购订单编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购订单名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入采购订单名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="订单签订日期：" name="poDate">
                        <a-date-picker v-model:value="formData.poDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择订单签订日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商：" name="supplierNumber">
                        <a-input v-model:value="formData.supplierNumber" placeholder="请输入供应商" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="订单交付日期：" name="orderDeliveryDate">
                        <a-date-picker v-model:value="formData.orderDeliveryDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择订单交付日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购负责人：" name="purchaePerson">
                        <a-input v-model:value="formData.purchaePerson" placeholder="请输入采购负责人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库仓库：" name="inWarehouse">
                        <a-input v-model:value="formData.inWarehouse" placeholder="请输入入库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购原价价格总额（含税）：" name="totalPurchasePrice">
                        <a-input v-model:value="formData.totalPurchasePrice" placeholder="请输入采购原价价格总额（含税）" allow-clear />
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
                    <a-form-item label="采购定单金额：" name="purchaseOrderPrice">
                        <a-input v-model:value="formData.purchaseOrderPrice" placeholder="请输入采购定单金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购金额合计(不含税)/元：" name="purchaseOrderNetPrice">
                        <a-input v-model:value="formData.purchaseOrderNetPrice" placeholder="请输入采购金额合计(不含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="到货地址：" name="address">
                        <a-input v-model:value="formData.address" placeholder="请输入到货地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="具体地址：" name="addressDetail">
                        <a-input v-model:value="formData.addressDetail" placeholder="请输入具体地址" allow-clear />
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

<script setup name="erpPurchaseOrderForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpPurchaseOrderApi from '@/api/erp/erpPurchaseOrderApi'
	//编码前缀
	const prefix = "CGDD"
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
            erpPurchaseOrderApi
                .erpPurchaseOrderSubmitForm(formDataParam, formDataParam.id)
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
