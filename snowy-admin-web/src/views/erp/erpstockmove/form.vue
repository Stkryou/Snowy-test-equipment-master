<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP库存调拨单表' : '增加ERP库存调拨单表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="调拨单编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入调拨单编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="调拨类型：" name="stockMoveType">
                        <a-input v-model:value="formData.stockMoveType" placeholder="请输入调拨类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="调出仓库：" name="moveFrom">
                        <a-input v-model:value="formData.moveFrom" placeholder="请输入调出仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="调入仓库：" name="moveTo">
                        <a-input v-model:value="formData.moveTo" placeholder="请输入调入仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="拨调申请日期：" name="moveRequestDate">
                        <a-date-picker v-model:value="formData.moveRequestDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择拨调申请日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="期望到货日期：" name="expectedArrivelDate">
                        <a-date-picker v-model:value="formData.expectedArrivelDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择期望到货日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="申请人：" name="applicant">
                        <a-input v-model:value="formData.applicant" placeholder="请输入申请人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="调拨产品售价总额(含税)/元：" name="moveSaleTotalPrice">
                        <a-input v-model:value="formData.moveSaleTotalPrice" placeholder="请输入调拨产品售价总额(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="调拨产品成本总额/元：" name="moveCoastPrice">
                        <a-input v-model:value="formData.moveCoastPrice" placeholder="请输入调拨产品成本总额/元" allow-clear />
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

<script setup name="erpStockMoveForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpStockMoveApi from '@/api/erp/erpStockMoveApi'
	//编码前缀
	const prefix = "DB"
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
            erpStockMoveApi
                .erpStockMoveSubmitForm(formDataParam, formDataParam.id)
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
