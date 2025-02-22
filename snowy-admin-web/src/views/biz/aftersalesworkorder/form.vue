<template>
    <xn-form-container :title="formData.id ? '编辑工单' : '增加工单'" :width="900" v-model:open="open" :destroy-on-close="true"
        @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
        :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同订单：" name="orderId">
                        <!-- <a-input v-model:value="formData.orderId" placeholder="请输入合同订单id" allow-clear /> -->
                        <a-select v-model:value="formData.orderId" placeholder="请选择合同订单">
                            <a-select-option v-for="item in salesOrderList" :key="item.id" :value="item.id">{{item.contractCode}} | {{ item.contractTitle
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12"></a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="故障现象：" name="faultPhenomenon">
                        <a-input v-model:value="formData.faultPhenomenon" placeholder="请输入故障现象" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="影响程度：" name="degreeOfImpact">
                        <a-input v-model:value="formData.degreeOfImpact" placeholder="请输入影响程度" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="服务类型：" name="serviceType">
                        <!-- <a-input v-model:value="formData.serviceType" placeholder="请输入服务类型" allow-clear /> -->
                         <a-select v-model:value="formData.serviceType" placeholder="请选择服务类型">   
                             <a-select-option v-for="item in serviceTypeList" :key="item.label" :value="item.value">{{ item.label
                                }}</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="服务地点：" name="serviceLocation">
                        <a-input v-model:value="formData.serviceLocation" placeholder="请输入服务地点" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="更换零部件：" name="replaceParts">
                        <a-input v-model:value="formData.replaceParts" placeholder="请输入更换零部件" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="维修时间：" name="maintenanceTime">
                        <a-date-picker v-model:value="formData.maintenanceTime" value-format="YYYY-MM-DD HH:mm:ss"
                             placeholder="请选择维修时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="维修结果：" name="repairResults">
                        <a-input v-model:value="formData.repairResults" placeholder="请输入维修结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户反馈：" name="customerFeedback">
                        <a-input v-model:value="formData.customerFeedback" placeholder="请输入客户反馈" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="备注：" name="notes">
                        <a-input v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="相关附件：" name="salesWorkOrderFiles">
                        <a-upload v-model:file-list="formData.salesWorkOrderFiles" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button><span>（不超过500M）</span>
                            <template #downloadIcon>download</template>
                            <template #removeIcon>
                                <DeleteOutlined @click="handleClick" />
                            </template>
                        </a-upload>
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

<script setup name="bizAfterSalesWorkOrderForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizAfterSalesWorkOrderApi from '@/api/biz/bizAfterSalesWorkOrderApi'
import fileApi from '@/api/dev/fileApi'
import dayjs from 'dayjs'
import bizAfterSalesOrderApi from '@/api/biz/bizAfterSalesOrderApi'
import tool from '@/utils/tool'
// 
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const uploadLoading = ref(false)
const salesOrderList = ref([])

// 获取字典数据
const serviceTypeList = tool.dictList('SERVICE_TYPE')
// 打开抽屉
const onOpen = (record) => {
    open.value = true;
    getOrderList()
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
    orderId:[{required:true,message:'请输入合同订单id',trigger:['blur','change']}],
    faultPhenomenon:[{required:true,message:'请输入故障现象',trigger:['blur','change']}],
    degreeOfImpact:[{required:true,message:'请输入影响程度',trigger:['blur','change']}],
    serviceType:[{required:true,message:'请输入服务类型',trigger:['blur','change']}],
    serviceLocation:[{required:true,message:'请输入服务地点',trigger:['blur','change']}]
}

// 上传本地文件
const customRequestLocal = (data) => {

uploadLoading.value = true
const fileData = new FormData()
fileData.append('file', data.file)
fileApi
    .fileUploadDynamicReturnUrl(fileData)
    .then((res) => {
        data.onSuccess(res, data.file)

    }).catch((err) => {
        data.onError(err, err, data.file)
    })
    .finally(() => {
        uploadLoading.value = false
    })
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        let arr = formDataParam.salesWorkOrderFiles || []
        formDataParam.salesWorkOrderFiles = []
        arr.forEach(item => {
            formDataParam.salesWorkOrderFiles.push({ name: item.name, url: item.response })
        })
        bizAfterSalesWorkOrderApi
            .bizAfterSalesWorkOrderSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 获取订单列表
const getOrderList = () => {
    bizAfterSalesOrderApi.bizAfterSalesOrderList().then(res => {
        salesOrderList.value = res;
    })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
