<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP其他出库单表' : '增加ERP其他出库单表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="其他出库编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入其他出库编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库仓库：" name="outWarehouse">
                        <a-input v-model:value="formData.outWarehouse" placeholder="请输入出库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库类型：" name="outType">
                        <a-input v-model:value="formData.outType" placeholder="请输入出库类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库确认：" name="stockOutConfirm">
                        <a-input v-model:value="formData.stockOutConfirm" placeholder="请输入出库确认" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库时间：" name="stockOutDate">
                        <a-date-picker v-model:value="formData.stockOutDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择出库时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库产品总数：" name="stockOutCount">
                        <a-input v-model:value="formData.stockOutCount" placeholder="请输入出库产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库产品售价总额(含税)/元：" name="stockOutSaleTotalPrice">
                        <a-input v-model:value="formData.stockOutSaleTotalPrice" placeholder="请输入出库产品售价总额(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库产品成本总额/元：" name="stockOutCoastTotalPrice">
                        <a-input v-model:value="formData.stockOutCoastTotalPrice" placeholder="请输入出库产品成本总额/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="出库员：" name="stockOutPerson">
                        <a-input v-model:value="formData.stockOutPerson" placeholder="请输入出库员" allow-clear />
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

<script setup name="erpStockOutForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpStockOutApi from '@/api/erp/erpStockOutApi'
	//编码前缀
	const prefix = "QTCK"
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
            erpStockOutApi
                .erpStockOutSubmitForm(formDataParam, formDataParam.id)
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
