<template>
    <xn-form-container
        :title="formData.id ? '编辑售后管理-回访计划' : '增加售后管理-回访计划'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{ style: { width: '100px' } }">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="客户" name="customerId">
                        <a-select v-model:value="formData.customerId" placeholder="请选择客户">
                            <a-select-option v-for="item in custermersList" :key="item.id" :value="item.id">
                                {{ item.customerName }}
                            </a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.customerId" placeholder="请输入客户Id" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="计划编号：" name="planNo">
                        <a-input v-model:value="formData.planNo" placeholder="请输入计划编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="订单编号：" name="orderId">
                        <a-input v-model:value="formData.orderId" placeholder="请输入订单编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品型号：" name="productId">
                        <a-input v-model:value="formData.productId" placeholder="请输入产品型号" allow-clear />
                    </a-form-item>
                </a-col>
                
                <a-col :span="12">
                    <a-form-item label="计划执行时间：" name="planTime">
                        <a-range-picker v-model:value="formData.planTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择计划开始时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="优先级：" name="priority">
                        <a-input v-model:value="formData.priority" placeholder="请输入优先级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="回访类型：" name="visitType">
                        <a-input v-model:value="formData.visitType" placeholder="请输入回访类型" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="回访目的：" name="visitPurpose">
                        <a-textarea v-model:value="formData.visitPurpose" placeholder="请输入回访目的" allow-clear />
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

<script setup name="bizAfterSalesReturnVisitPlanForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizAfterSalesReturnVisitPlanApi from '@/api/biz/bizAfterSalesReturnVisitPlanApi'
    import bizAfterSalesCustomersApi from '@/api/biz/bizAfterSalesCustomersApi'
    import dayjs from 'dayjs'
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
        getCustomersList();
    }
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        open.value = false
    }
    // 默认要校验的
    const formRules = {
        customerId: [{required, message: '请选择客户', trigger: 'blur'}],
        planNo: [{required, message: '请输入计划编号', trigger: 'blur'}],
        visitType: [{required, message: '请输入回访类型', trigger: 'blur'}],
        visitPurpose: [{required, message: '请输入回访目的', trigger: 'blur'}],
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            if(formDataParam.planTime) {
                formDataParam.planStartTime = dayjs(formDataParam.planTime[0]).format('YYYY-MM-DD HH:mm:ss')
                formDataParam.planEndTime = dayjs(formDataParam.planTime[1]).format('YYYY-MM-DD HH:mm:ss')
                delete formDataParam.planTime
            }
            bizAfterSalesReturnVisitPlanApi
                .bizAfterSalesReturnVisitPlanSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
    //获取客户列表
    const custermersList = ref([])
    const getCustomersList = () => {
        bizAfterSalesCustomersApi.bizAfterSalesCustomersList().then(res => {
            custermersList.value = res || []
        })
    }
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
