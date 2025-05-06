<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP基础数据生产工序表' : '增加ERP基础数据生产工序表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="工序编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入工序编码" allow-clear @input="handleProductCodeInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工序名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入工序名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="班组长ID：" name="teamLeaderId">
                        <a-input v-model:value="formData.teamLeaderId" placeholder="请输入班组长ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="班组人数：" name="teamCount">
                        <a-input v-model:value="formData.teamCount" placeholder="请输入班组人数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检员ID：" name="qualityInspectorId">
                        <a-input v-model:value="formData.qualityInspectorId" placeholder="请输入质检员ID" allow-clear />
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

<script setup name="erpBasicProcessForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpBasicProcessApi from '@/api/erp/erpBasicProcessApi'
	//工序编码前缀
	const prefix = "GXBM"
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
            erpBasicProcessApi
                .erpBasicProcessSubmitForm(formDataParam, formDataParam.id)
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
    	if (!formData.value.startsWith(prefix)) {
        	formData.value.number = prefix + value.replace(prefix, '');
    	}
	};
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
