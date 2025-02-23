<template>
    <xn-form-container :title="formData.id ? '编辑CRM合同管理' : '增加CRM合同管理'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同编号：" name="contractNumber">
                        <a-input v-model:value="formData.contractNumber" disabled placeholder="自动生成合同编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同名称：" name="contractName">
                        <a-input v-model:value="formData.contractName" placeholder="请输入合同名称" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="选择客户：" name="customerId">
                        <!-- <a-input v-model:value="formData.customerId" placeholder="请输入客户ID" allow-clear /> -->
                         <a-select v-model:value="formData.customerId" placeholder="请选择客户">
                             <a-select-option v-for="item in customerList" :key="item.id" :value="item.id">{{item.customerName}}</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同类型：" name="contractType">
                        <!-- <a-input v-model:value="formData.contractType" placeholder="请输入合同类型" allow-clear /> -->
                         <a-select v-model:value="formData.contractType" placeholder="请选择合同类型">
                             <a-select-option value="采购合同">采购合同</a-select-option>
                             <a-select-option value="销售合同">销售合同</a-select-option>
                             <a-select-option value="临时合同">临时合同</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <!-- <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同状态：" name="status">
                         <a-select v-model:value="formData.status" placeholder="请选择合同状态">
                             <a-select-option :value="1">有效</a-select-option>
                             <a-select-option :value="0">无效</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
            </a-row> -->
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="签约时间：" name="signingTime">
                        <a-date-picker v-model:value="formData.signingTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择签约时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="总金额：" name="totalAmount">
                        <a-input v-model:value="formData.totalAmount" placeholder="请输入总金额" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同开始时间：" name="startTime">
                        <a-date-picker v-model:value="formData.startTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择合同开始时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同结束时间：" name="endTime">
                        <a-date-picker v-model:value="formData.endTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择合同结束时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="甲方：" name="firstParty">
                        <a-input v-model:value="formData.firstParty" placeholder="请输入甲方" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="乙方：" name="secondParty">
                        <a-input v-model:value="formData.secondParty" placeholder="请输入乙方" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24" v-if="formData.id">
                <a-col :span="12">
                    <a-form-item label="商机名称">
                        <a-input v-model:value="formData.businessName" placeholder="请输入商机名称" allow-clear />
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

<script setup name="crmContractForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import crmContractApi from '@/api/crm/crmContractApi'
import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const customerList = ref([])
// 获取客户列表
const getCustomerList = () => {
    bizCrmCustomerApi.crmBusinessList().then(res => {
        customerList.value = res
    })
}

onMounted(() => {
    getCustomerList()
})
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
        crmContractApi
            .crmContractSubmitForm(formDataParam, formDataParam.id)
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
