<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP其他入库单表' : '增加ERP其他入库单表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="其他入库编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入其他入库编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库仓库：" name="inWarehouse">
                        <a-input v-model:value="formData.inWarehouse" placeholder="请输入入库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库类型：" name="inType">
                        <a-input v-model:value="formData.inType" placeholder="请输入入库类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库确认：" name="stockInConfirm">
                        <a-input v-model:value="formData.stockInConfirm" placeholder="请输入入库确认" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库时间：" name="stockInDate">
                        <a-date-picker v-model:value="formData.stockInDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择入库时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库产品总数：" name="stockInCount">
                        <a-input v-model:value="formData.stockInCount" placeholder="请输入入库产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库产品售价总额(含税)/元：" name="stockInSaleTotalPrice">
                        <a-input v-model:value="formData.stockInSaleTotalPrice" placeholder="请输入入库产品售价总额(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库产品成本总额/元：" name="stockInCoastTotalPrice">
                        <a-input v-model:value="formData.stockInCoastTotalPrice" placeholder="请输入入库产品成本总额/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库员：" name="stockInPerson">
                        <a-input v-model:value="formData.stockInPerson" placeholder="请输入入库员" allow-clear />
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

<script setup name="erpStockInForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpStockInApi from '@/api/erp/erpStockInApi'
	//编码前缀
	const prefix = "QTRK"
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
            erpStockInApi
                .erpStockInSubmitForm(formDataParam, formDataParam.id)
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
