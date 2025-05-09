<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP客户表' : '增加ERP客户表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="客户编码：" name="customNumber">
                        <a-input v-model:value="formData.customNumber" placeholder="请输入客户编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户名称：" name="customName">
                        <a-input v-model:value="formData.customName" placeholder="请输入客户名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户分类：" name="type">
                        <a-input v-model:value="formData.type" placeholder="请输入客户分类" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户来源：" name="customResource">
                        <a-input v-model:value="formData.customResource" placeholder="请输入客户来源" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="价格等级：" name="priveLevel">
                        <a-input v-model:value="formData.priveLevel" placeholder="请输入价格等级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结算周期：" name="settlementCycle">
                        <a-input v-model:value="formData.settlementCycle" placeholder="请输入结算周期" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户标签：" name="customLable">
                        <a-input v-model:value="formData.customLable" placeholder="请输入客户标签" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户所在地区：" name="location">
                        <a-input v-model:value="formData.location" placeholder="请输入客户所在地区" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="具体地址：" name="locarionDetail">
                        <a-input v-model:value="formData.locarionDetail" placeholder="请输入具体地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户电话：" name="bankPhone">
                        <a-input v-model:value="formData.bankPhone" placeholder="请输入开户电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户行名称：" name="bankName">
                        <a-input v-model:value="formData.bankName" placeholder="请输入开户行名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户账号：" name="bankCount">
                        <a-input v-model:value="formData.bankCount" placeholder="请输入开户账号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户地址：" name="bankAddress">
                        <a-input v-model:value="formData.bankAddress" placeholder="请输入开户地址" allow-clear />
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

<script setup name="erpCustomForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpCustomApi from '@/api/erp/erpCustomApi'
	//编码前缀
	const prefix = "KH"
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
            erpCustomApi
                .erpCustomSubmitForm(formDataParam, formDataParam.id)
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
        	formData.value.customNumber = prefix + value.replace(prefix, '');
    	}
	}
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
