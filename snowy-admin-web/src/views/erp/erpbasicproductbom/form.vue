<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP基础数据产品BOM表' : '增加ERP基础数据产品BOM表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="BOM编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入BOM编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="方案设计ID：" name="projectDesignId">
                        <a-input v-model:value="formData.projectDesignId" placeholder="请输入方案设计ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品ID：" name="productId">
                        <a-input v-model:value="formData.productId" placeholder="请输入产品ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="BOM父级ID：" name="bomIdParent">
                        <a-input v-model:value="formData.bomIdParent" placeholder="请输入BOM父级ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="选择生产工序：" name="selectedProcess">
                        <a-input v-model:value="formData.selectedProcess" placeholder="请输入选择生产工序" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工序编码：" name="processNumber">
                        <a-input v-model:value="formData.processNumber" placeholder="请输入工序编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工序名称：" name="processName">
                        <a-input v-model:value="formData.processName" placeholder="请输入工序名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产班组：" name="team">
                        <a-input v-model:value="formData.team" placeholder="请输入生产班组" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="productName">
                        <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品编码：" name="productNumber">
                        <a-input v-model:value="formData.productNumber" placeholder="请输入产品编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户名称：" name="customeName">
                        <a-input v-model:value="formData.customeName" placeholder="请输入客户名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户编码：" name="customeNumber">
                        <a-input v-model:value="formData.customeNumber" placeholder="请输入客户编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报价单ID：" name="quotationId">
                        <a-input v-model:value="formData.quotationId" placeholder="请输入报价单ID" allow-clear />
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

<script setup name="erpBasicProductBomForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpBasicProductBomApi from '@/api/erp/erpBasicProductBomApi'
	//编码前缀
	const prefix = "BOM"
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
            erpBasicProductBomApi
                .erpBasicProductBomSubmitForm(formDataParam, formDataParam.id)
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
