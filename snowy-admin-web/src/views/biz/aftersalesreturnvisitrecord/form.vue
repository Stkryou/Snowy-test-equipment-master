<template>
    <xn-form-container
        :title="formData.id ? '编辑售后管理-回访记录' : '增加售后管理-回访记录'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{ style: { width: '80px' } }">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="计划编号：" name="planId">
                        <a-select v-model:value="formData.planId" placeholder="请选择计划">
                            <a-select-option v-for="item in planList" :key="item.id" :value="item.id" @click="()=>formData.customerId=item.customerId">{{ item.planNo }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.planId" placeholder="请输入计划Id" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="回访时间：" name="visitTime">
                        <a-date-picker v-model:value="formData.visitTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择回访时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系方式：" name="contactWay">
                        <a-input v-model:value="formData.contactWay" placeholder="请输入联系方式" allow-clear />
                    </a-form-item>
                </a-col>
                
                <a-col :span="12">
                    <a-form-item label="满意度：" name="satisfaction">
                        <a-input v-model:value="formData.satisfaction" placeholder="请输入满意度" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="反馈内容：" name="customerFeedback">
                        <a-textarea v-model:value="formData.customerFeedback" placeholder="请输入反馈内容" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="问题描述：" name="problemDesc">
                        <a-textarea v-model:value="formData.problemDesc" placeholder="请输入问题描述" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="处理建议：" name="handlingSuggestion">
                        <a-textarea v-model:value="formData.handlingSuggestion" placeholder="请输入处理建议" allow-clear />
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

<script setup name="bizAfterSalesReturnVisitRecordForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizAfterSalesReturnVisitRecordApi from '@/api/biz/bizAfterSalesReturnVisitRecordApi'
    import bizAfterSalesReturnVisitPlanApi from '@/api/biz/bizAfterSalesReturnVisitPlanApi'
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
        getReturnVisitPlanList()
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
            if(formDataParam.visitTime) {
                formDataParam.visitTime = dayjs(formDataParam.visitTime).format('YYYY-MM-DD HH:mm:ss')
            }
            bizAfterSalesReturnVisitRecordApi
                .bizAfterSalesReturnVisitRecordSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
    const planList = ref([])
    //获取回访计划列表
    const getReturnVisitPlanList = () => {
        bizAfterSalesReturnVisitPlanApi.bizAfterSalesReturnVisitPlanList().then(res => {
            planList.value = res;
        })
    }
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
