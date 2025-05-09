<template>
    <xn-form-container
        :title="formData.id ? '编辑EPR供应商管理表' : '增加EPR供应商管理表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="供应商编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入供应商编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商名称：" name="supplierName">
                        <a-input v-model:value="formData.supplierName" placeholder="请输入供应商名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商分类：" name="category">
                        <a-input v-model:value="formData.category" placeholder="请输入供应商分类" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商等级：" name="supplierLevel">
                        <a-input v-model:value="formData.supplierLevel" placeholder="请输入供应商等级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="签约开始日期：" name="startDate">
                        <a-date-picker v-model:value="formData.startDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择签约开始日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结算期限：" name="settlementPeriod">
                        <a-input v-model:value="formData.settlementPeriod" placeholder="请输入结算期限" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购负责人：" name="supplierChainManager">
                        <a-input v-model:value="formData.supplierChainManager" placeholder="请输入采购负责人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="签约结束日期：" name="endDate">
                        <a-date-picker v-model:value="formData.endDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择签约结束日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="信用额度：" name="creditLimit">
                        <a-input v-model:value="formData.creditLimit" placeholder="请输入信用额度" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商地区：" name="address">
                        <a-input v-model:value="formData.address" placeholder="请输入供应商地区" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="具体地址：" name="addressDetail">
                        <a-input v-model:value="formData.addressDetail" placeholder="请输入具体地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同附件：" name="contract">
                        <a-input v-model:value="formData.contract" placeholder="请输入合同附件" allow-clear />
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

<script setup name="erpSupplierForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpSupplierApi from '@/api/erp/erpSupplierApi'
	//编码前缀
	const prefix = "GYS"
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
            erpSupplierApi
                .erpSupplierSubmitForm(formDataParam, formDataParam.id)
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
