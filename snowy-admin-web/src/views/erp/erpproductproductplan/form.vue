<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP生产管理成产计划表' : '增加ERP生产管理成产计划表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="生产计划编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入生产计划编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="销售订单ID：" name="saleOrderId">
                        <a-input v-model:value="formData.saleOrderId" placeholder="请输入销售订单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户编号：" name="customNumber">
                        <a-input v-model:value="formData.customNumber" placeholder="请输入客户编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划开始日期：" name="startDate">
                        <a-date-picker v-model:value="formData.startDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择计划开始日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划完工日期：" name="endDate">
                        <a-date-picker v-model:value="formData.endDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择计划完工日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="领料仓库：" name="stockId">
                        <a-input v-model:value="formData.stockId" placeholder="请输入领料仓库" allow-clear />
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

<script setup name="erpProductProductPlanForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpProductProductPlanApi from '@/api/erp/erpProductProductPlanApi'
	//编码前缀
	const prefix = "SCJH"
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
            erpProductProductPlanApi
                .erpProductProductPlanSubmitForm(formDataParam, formDataParam.id)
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
