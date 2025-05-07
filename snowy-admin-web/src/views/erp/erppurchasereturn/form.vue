<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP采购退货表' : '增加ERP采购退货表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="供应商ID：" name="supplieroId">
                        <a-input v-model:value="formData.supplieroId" placeholder="请输入供应商ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购退货编号：" name="nubmer">
                        <a-input v-model:value="formData.nubmer" placeholder="请输入采购退货编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货状态：" name="state">
                        <a-input v-model:value="formData.state" placeholder="请输入退货状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货时间：" name="returnDate">
                        <a-date-picker v-model:value="formData.returnDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择退货时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购订单ID：" name="purchaseOrderId">
                        <a-input v-model:value="formData.purchaseOrderId" placeholder="请输入采购订单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购订单名称：" name="purchaerOrderName">
                        <a-input v-model:value="formData.purchaerOrderName" placeholder="请输入采购订单名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货原因：" name="returnReason">
                        <a-input v-model:value="formData.returnReason" placeholder="请输入退货原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货仓库：" name="returnWarehouse">
                        <a-input v-model:value="formData.returnWarehouse" placeholder="请输入退货仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="经办人：" name="returnPurchasePerson">
                        <a-input v-model:value="formData.returnPurchasePerson" placeholder="请输入经办人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="已入库-退货数量：" name="inReturnCount">
                        <a-input v-model:value="formData.inReturnCount" placeholder="请输入已入库-退货数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="未入库-退货数量：" name="uninReturnCount">
                        <a-input v-model:value="formData.uninReturnCount" placeholder="请输入未入库-退货数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货产品总数：" name="totalCount">
                        <a-input v-model:value="formData.totalCount" placeholder="请输入退货产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货产品采购价总额(含税)/元：" name="returnPurchaseTotalPrice">
                        <a-input v-model:value="formData.returnPurchaseTotalPrice" placeholder="请输入退货产品采购价总额(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品退回确认：" name="isReturn">
                        <a-input v-model:value="formData.isReturn" placeholder="请输入产品退回确认" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="已退款金额：" name="refundPrice">
                        <a-input v-model:value="formData.refundPrice" placeholder="请输入已退款金额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货处理时间：" name="dealReturnDate">
                        <a-date-picker v-model:value="formData.dealReturnDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择退货处理时间" style="width: 100%" />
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

<script setup name="erpPurchaseReturnForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpPurchaseReturnApi from '@/api/erp/erpPurchaseReturnApi'
	//编码前缀
	const prefix = "CGTH"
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
            erpPurchaseReturnApi
                .erpPurchaseReturnSubmitForm(formDataParam, formDataParam.id)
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
