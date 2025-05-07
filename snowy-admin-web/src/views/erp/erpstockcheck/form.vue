<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP库存盘点表' : '增加ERP库存盘点表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="盘点单编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入盘点单编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘点类型：" name="stockCheckType">
                        <a-input v-model:value="formData.stockCheckType" placeholder="请输入盘点类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘点开始日期：" name="startDate">
                        <a-date-picker v-model:value="formData.startDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择盘点开始日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘点结束日期：" name="endDate">
                        <a-date-picker v-model:value="formData.endDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择盘点结束日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘点仓库：" name="checkStockId">
                        <a-input v-model:value="formData.checkStockId" placeholder="请输入盘点仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘点员：" name="inventoryChecker">
                        <a-input v-model:value="formData.inventoryChecker" placeholder="请输入盘点员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘亏产品总数：" name="totalInventoryShortage">
                        <a-input v-model:value="formData.totalInventoryShortage" placeholder="请输入盘亏产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘亏产品售价总额(含税)/元：" name="shortageTotalPrice">
                        <a-input v-model:value="formData.shortageTotalPrice" placeholder="请输入盘亏产品售价总额(含税)/元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘盈产品总数：" name="totalInventoryOverage">
                        <a-input v-model:value="formData.totalInventoryOverage" placeholder="请输入盘盈产品总数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="盘盈产品售价总额(含税)/元：" name="overageTotalPrice">
                        <a-input v-model:value="formData.overageTotalPrice" placeholder="请输入盘盈产品售价总额(含税)/元" allow-clear />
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

<script setup name="erpStockCheckForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpStockCheckApi from '@/api/erp/erpStockCheckApi'
	//编码前缀
	const prefix = "PD"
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
            erpStockCheckApi
                .erpStockCheckSubmitForm(formDataParam, formDataParam.id)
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
