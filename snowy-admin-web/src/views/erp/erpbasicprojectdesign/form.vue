<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP基础数据方案设计表' : '增加ERP基础数据方案设计表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="方案名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入方案名称" allow-clear />
                    </a-form-item>
                </a-col>
				<a-col :span="12">
                    <a-form-item label="方案设计编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入方案设计编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="选择报价单" name="quotationId">
                        <a-select v-model:value="formData.quotationId" placeholder="请选择报价单" show-search
							:default-open="true"
							:filter-option="(input, option) => option.label.toLowerCase().indexOf(input.toLowerCase()) >= 0"
							optionFilterProp="label">
							<a-select-option v-for="item in quotationInfoList" :key="item.id" :value="item.id"
								:label="item.number">{{ item.number }}</a-select-option>
						</a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="设计完工需求日期：" name="designCompletionDate">
                        <a-date-picker v-model:value="formData.designCompletionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择设计完工需求日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="所属部门ID：" name="department">
                        <a-input v-model:value="formData.department" placeholder="请输入所属部门ID" allow-clear />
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

<script setup name="erpBasicProjectDesignForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpBasicProjectDesignApi from '@/api/erp/erpBasicProjectDesignApi'
	import erpFinanceQuotationApi from '@/api/erp/erpFinanceQuotationApi'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
	const quotationInfoList = ref([])

	const getQuotationInfo = () =>{
		erpFinanceQuotationApi.erpFinanceQuotationList().then((res) =>{
			quotationInfoList.value = res
		})
	}

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
		getQuotationInfo()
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
            erpBasicProjectDesignApi
                .erpBasicProjectDesignSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
