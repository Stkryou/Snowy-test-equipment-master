<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP采购入库表' : '增加ERP采购入库表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="采购入库单编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入采购入库单编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库仓库：" name="inWarehouse">
                        <a-input v-model:value="formData.inWarehouse" placeholder="请输入入库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否存在不合格产品：" name="existFailProduct">
                        <a-input v-model:value="formData.existFailProduct" placeholder="请输入是否存在不合格产品" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合格品入库确实：" name="isCheckPassProduct">
                        <a-input v-model:value="formData.isCheckPassProduct" placeholder="请输入合格品入库确实" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库产品采购价总额(含税)/元：" name="inPurchaerTotalPrice">
                        <a-input v-model:value="formData.inPurchaerTotalPrice" placeholder="请输入入库产品采购价总额(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检时间：" name="qmsDate">
                        <a-date-picker v-model:value="formData.qmsDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择质检时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检员：" name="qmsPerson">
                        <a-input v-model:value="formData.qmsPerson" placeholder="请输入质检员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库时间：" name="inDate">
                        <a-date-picker v-model:value="formData.inDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择入库时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库员：" name="inPerson">
                        <a-input v-model:value="formData.inPerson" placeholder="请输入入库员" allow-clear />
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

<script setup name="erpPurchaseInForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpPurchaseInApi from '@/api/erp/erpPurchaseInApi'
	//编码前缀
	const prefix = "CP"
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
            erpPurchaseInApi
                .erpPurchaseInSubmitForm(formDataParam, formDataParam.id)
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
