<template>
    <xn-form-container :title="formData.id ? '编辑交货计划' : '增加交货计划'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同：" name="contractName">
                        <a-input v-model:value="formData.contractName" placeholder="请选择合同" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看客户">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="contractFormRef.onOpen(formData)" />
                                </a-tooltip>
                            </template>
                        </a-input>
                        <!-- <a-input v-model:value="formData.contractId" placeholder="请输入合同ID" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同价(元)：" name="contractPrice">
                        <a-input v-model:value="formData.contractPrice" placeholder="请输入合同价" allow-clear readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="交货日期：" name="deliveryDate">
                        <a-date-picker v-model:value="formData.deliveryDate" value-format="YYYY-MM-DD HH:mm:ss"
                            show-time placeholder="请选择交货日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="交货地点：" name="deliveryAddress">
                        <a-input v-model:value="formData.deliveryAddress" placeholder="请输入交货地点" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="productName">
                        <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品规格：" name="productSpec">
                        <a-input v-model:value="formData.productSpec" placeholder="请输入产品规格" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品数量：" name="productQuantity">
                        <a-input v-model:value="formData.productQuantity" placeholder="请输入产品数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品批次：" name="productBatch">
                        <a-input v-model:value="formData.productBatch" placeholder="请输入产品批次" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="交货状态：" name="deliveryStatus">
                        <a-select v-model:value="formData.paymentStatus" placeholder="请选择收款状态"
                            :options="deliveryStatusList"></a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物流单号：" name="logisticsNumber">
                        <a-input v-model:value="formData.logisticsNumber" placeholder="请输入物流单号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="交货方：" name="deliveryParty">
                        <a-input v-model:value="formData.deliveryParty" placeholder="请输入交货方" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收货方：" name="receivingParty">
                        <a-input v-model:value="formData.receivingParty" placeholder="请输入收货方" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="附件路径：" name="attachment">
                        <a-input v-model:value="formData.attachment" placeholder="请输入附件路径" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear row="24" />
                    </a-form-item>
                </a-col>

            </a-row>
            <!-- <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
                    </a-form-item> -->
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <contractForm ref="contractFormRef" @successful="getContractData" />
</template>

<script setup name="bizDeliveryPlanForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import contractForm from './contractform.vue'
import bizDeliveryPlanApi from '@/api/crm/bizDeliveryPlanApi'
import tool from "@/utils/tool"
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const contractFormRef = ("")
const deliveryStatusList = ref([])
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

// 打开抽屉
const onOpen = (record) => {

    deliveryStatusList.value = tool.dictList("DELIVERY_STATUS")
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
    contractName: [required('请选择合同')],
    deliveryAddress: [required('请输入交货地点')],
    productName: [required('请输入产品名称')],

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
// 获取合同数据
const getContractData = (val) => {

    formData.value.contractId = val.id;
    formData.value.contractName = val.contractName;
    formData.value.contractPrice = val.totalAmount
    if (formData.value.contractName) {
        formRef.value.clearValidate("contractName")

    }
}
// 抛出函数
defineExpose({
    onOpen
})
</script>