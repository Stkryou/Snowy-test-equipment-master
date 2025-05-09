<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP销售出库表' : '增加ERP销售出库表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="销售出库编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入销售出库编码" allow-clear @input="handleInput"/>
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
                    <a-form-item label="产品出口标签：" name="outLabel">
                        <a-input v-model:value="formData.outLabel" placeholder="请输入产品出口标签" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库仓库：" name="outboundWarehouse">
                        <a-input v-model:value="formData.outboundWarehouse" placeholder="请输入出库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="预计出库时间：" name="estimeatedOutboundTime">
                        <a-date-picker v-model:value="formData.estimeatedOutboundTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择预计出库时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库产品总数：" name="outboundCount">
                        <a-input v-model:value="formData.outboundCount" placeholder="请输入出库产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出口产品售价总额：" name="outboundTotalPrice">
                        <a-input v-model:value="formData.outboundTotalPrice" placeholder="请输入出口产品售价总额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库员：" name="outboundClerk">
                        <a-input v-model:value="formData.outboundClerk" placeholder="请输入出库员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户收货确认：" name="isRecived">
                        <a-input v-model:value="formData.isRecived" placeholder="请输入客户收货确认" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户确认收货时间：" name="recivedDate">
                        <a-date-picker v-model:value="formData.recivedDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择客户确认收货时间" style="width: 100%" />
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

<script setup name="erpSaleOutForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpSaleOutApi from '@/api/erp/erpSaleOutApi'
	//编码前缀
	const prefix = "XSCK"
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
            erpSaleOutApi
                .erpSaleOutSubmitForm(formDataParam, formDataParam.id)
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
