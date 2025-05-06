<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP基础数据产品表' : '增加ERP基础数据产品表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="产品编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入产品编码" @input="handleProductCodeInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品属性：" name="attribute">
                        <a-input v-model:value="formData.attribute" placeholder="请输入产品属性" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品类型：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入产品类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="品牌：" name="brand">
                        <a-input v-model:value="formData.brand" placeholder="请输入品牌" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="specification">
                        <a-input v-model:value="formData.specification" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="unit">
                        <a-input v-model:value="formData.unit" placeholder="请输入单位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="方案设计ID：" name="projectDesignId">
                        <a-input v-model:value="formData.projectDesignId" placeholder="请输入方案设计ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="获取方式：" name="gainWay">
                        <a-input v-model:value="formData.gainWay" placeholder="请输入获取方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="成本（单价/元）：" name="cost">
                        <a-input v-model:value="formData.cost" placeholder="请输入成本（单价/元）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="标准售价（含税）：" name="price">
                        <a-input v-model:value="formData.price" placeholder="请输入标准售价（含税）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品权限：" name="productPermission">
                        <a-input v-model:value="formData.productPermission" placeholder="请输入产品权限" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="当前库存数：" name="quantity">
                        <a-input v-model:value="formData.quantity" placeholder="请输入当前库存数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="可用库存数：" name="enableQuantity">
                        <a-input v-model:value="formData.enableQuantity" placeholder="请输入可用库存数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入产品备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品图片：" name="productImg">
                        <a-input v-model:value="formData.productImg" placeholder="请输入产品图片" allow-clear />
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

<script setup name="erpBasicProductForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpBasicProductApi from '@/api/erp/erpBasicProductApi'
	//编码前缀
	const prefix = "CPBM"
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
            erpBasicProductApi
                .erpBasicProductSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
	const handleProductCodeInput = (e) => {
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
