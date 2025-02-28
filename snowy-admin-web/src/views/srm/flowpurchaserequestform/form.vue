<template>
    <xn-form-container
        :title="formData.id ? '编辑采购需求申请表' : '增加采购需求申请表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="预算单价：" name="budgetPrice">
                        <a-input v-model:value="formData.budgetPrice" placeholder="请输入预算单价" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="预算总额：" name="totalBudget">
                        <a-input v-model:value="formData.totalBudget" placeholder="请输入预算总额" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购原因：" name="reason">
                        <a-input v-model:value="formData.reason" placeholder="请输入采购原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="数量：" name="quantity">
                        <a-input v-model:value="formData.quantity" placeholder="请输入数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="specifications">
                        <a-input v-model:value="formData.specifications" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物资名称：" name="materialName">
                        <a-input v-model:value="formData.materialName" placeholder="请输入物资名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="紧急程度：" name="urgency">
                        <a-input v-model:value="formData.urgency" placeholder="请输入紧急程度" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购类型：" name="purchaseType">
                        <a-select v-model:value="formData.purchaseType" placeholder="请选择采购类型" :options="purchaseTypeOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="申请日期：" name="applyDate">
                        <a-date-picker v-model:value="formData.applyDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择申请日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系电话：" name="contactPhone">
                        <a-input v-model:value="formData.contactPhone" placeholder="请输入联系电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="申请部门：" name="department">
                        <a-input v-model:value="formData.department" placeholder="请输入申请部门" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="申请人：" name="applicant">
                        <a-input v-model:value="formData.applicant" placeholder="请输入申请人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="unit">
                        <a-input v-model:value="formData.unit" placeholder="请输入单位" allow-clear />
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

<script setup name="flowPurchaserequestformForm">
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import flowPurchaserequestformApi from '@/api/srm/flowPurchaserequestformApi'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
    const purchaseTypeOptions = ref([])

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
        if (record) {
            let recordData = cloneDeep(record)
            formData.value = Object.assign({}, recordData)
        }
        purchaseTypeOptions.value = tool.dictList('MATERIAL_TYPE')
    }
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        open.value = false
    }
    // 默认要校验的
    const formRules = {
        quantity: [required('请输入数量')],
        materialName: [required('请输入物资名称')],
        purchaseType: [required('请输入采购类型')],
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            flowPurchaserequestformApi
                .flowPurchaserequestformSubmitForm(formDataParam, formDataParam.id)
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
