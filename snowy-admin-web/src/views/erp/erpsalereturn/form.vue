<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP销售退货表' : '增加ERP销售退货表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="销售退货编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入销售退货编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售订单ID：" name="orderId">
                        <a-input v-model:value="formData.orderId" placeholder="请输入销售订单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户编码：" name="customNumber">
                        <a-input v-model:value="formData.customNumber" placeholder="请输入客户编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货申请日期：" name="returnRequestDate">
                        <a-date-picker v-model:value="formData.returnRequestDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择退货申请日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货原因：" name="reason">
                        <a-input v-model:value="formData.reason" placeholder="请输入退货原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货仓库：" name="returnWarehouse">
                        <a-input v-model:value="formData.returnWarehouse" placeholder="请输入退货仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="未出库-退货数量：" name="unoutReturnCount">
                        <a-input v-model:value="formData.unoutReturnCount" placeholder="请输入未出库-退货数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="已出库-退货产品总数：" name="outReturnCount">
                        <a-input v-model:value="formData.outReturnCount" placeholder="请输入已出库-退货产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货总数：" name="returnCout">
                        <a-input v-model:value="formData.returnCout" placeholder="请输入退货总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="退货产品售价总额：" name="returnTotalPrice">
                        <a-input v-model:value="formData.returnTotalPrice" placeholder="请输入退货产品售价总额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="经办人：" name="handler">
                        <a-input v-model:value="formData.handler" placeholder="请输入经办人" allow-clear />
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

<script setup name="erpSaleReturnForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpSaleReturnApi from '@/api/erp/erpSaleReturnApi'
	//编码前缀
	const prefix = "XSTH"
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
            erpSaleReturnApi
                .erpSaleReturnSubmitForm(formDataParam, formDataParam.id)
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
