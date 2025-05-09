<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP生产管理生产报工表' : '增加ERP生产管理生产报工表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="生产报工单编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入生产报工单编号" allow-clear @input="handleInput" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产工单ID：" name="workOrderId">
                        <a-input v-model:value="formData.workOrderId" placeholder="请输入生产工单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报工时间：" name="reportingDate">
                        <a-date-picker v-model:value="formData.reportingDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择报工时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报工数：" name="reportingCount">
                        <a-input v-model:value="formData.reportingCount" placeholder="请输入报工数" allow-clear />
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

<script setup name="erpProductWorkReportingForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpProductWorkReportingApi from '@/api/erp/erpProductWorkReportingApi'
	//编码前缀
	const prefix = "SCBG"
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
            erpProductWorkReportingApi
                .erpProductWorkReportingSubmitForm(formDataParam, formDataParam.id)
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
