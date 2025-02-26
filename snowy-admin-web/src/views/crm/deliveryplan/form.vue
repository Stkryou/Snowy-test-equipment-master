<template>
    <xn-form-container
        :title="formData.id ? '编辑交货计划' : '增加交货计划'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="合同ID：" name="contractId">
                <a-input v-model:value="formData.contractId" placeholder="请输入合同ID" allow-clear />
            </a-form-item>
            <a-form-item label="合同价（单位元）：" name="contractPrice">
                <a-input v-model:value="formData.contractPrice" placeholder="请输入合同价（单位元）" allow-clear />
            </a-form-item>
            <a-form-item label="交货日期：" name="deliveryDate">
                <a-date-picker v-model:value="formData.deliveryDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择交货日期" style="width: 100%" />
            </a-form-item>
            <a-form-item label="交货地点：" name="deliveryAddress">
                <a-input v-model:value="formData.deliveryAddress" placeholder="请输入交货地点" allow-clear />
            </a-form-item>
            <a-form-item label="产品名称：" name="productName">
                <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
            </a-form-item>
            <a-form-item label="产品规格：" name="productSpec">
                <a-input v-model:value="formData.productSpec" placeholder="请输入产品规格" allow-clear />
            </a-form-item>
            <a-form-item label="产品数量：" name="productQuantity">
                <a-input v-model:value="formData.productQuantity" placeholder="请输入产品数量" allow-clear />
            </a-form-item>
            <a-form-item label="产品批次：" name="productBatch">
                <a-input v-model:value="formData.productBatch" placeholder="请输入产品批次" allow-clear />
            </a-form-item>
            <a-form-item label="交货状态：" name="deliveryStatus">
                <a-input v-model:value="formData.deliveryStatus" placeholder="请输入交货状态" allow-clear />
            </a-form-item>
            <a-form-item label="物流单号：" name="logisticsNumber">
                <a-input v-model:value="formData.logisticsNumber" placeholder="请输入物流单号" allow-clear />
            </a-form-item>
            <a-form-item label="交货方：" name="deliveryParty">
                <a-input v-model:value="formData.deliveryParty" placeholder="请输入交货方" allow-clear />
            </a-form-item>
            <a-form-item label="收货方：" name="receivingParty">
                <a-input v-model:value="formData.receivingParty" placeholder="请输入收货方" allow-clear />
            </a-form-item>
            <a-form-item label="备注：" name="notes">
                <a-input v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
            </a-form-item>
            <a-form-item label="附件路径：" name="attachment">
                <a-input v-model:value="formData.attachment" placeholder="请输入附件路径" allow-clear />
            </a-form-item>
            <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizDeliveryPlanForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizDeliveryPlanApi from '@/api/biz/bizDeliveryPlanApi'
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
            bizDeliveryPlanApi
                .bizDeliveryPlanSubmitForm(formDataParam, formDataParam.id)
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
