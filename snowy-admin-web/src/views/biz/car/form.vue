<template>
    <xn-form-container :title="formData.id ? '编辑车辆信息 ' : '增加车辆信息 '" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="车辆名称：" name="carName">
                        <a-input v-model:value="formData.carName" placeholder="请输入车辆名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="车辆类型：" name="carType">
                        <a-input v-model:value="formData.carType" placeholder="请输入车辆类型" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="车辆型号：" name="carModelNumber">
                        <a-input v-model:value="formData.carModelNumber" placeholder="请输入车辆型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="车牌号：" name="carLicensePlate">
                        <a-input v-model:value="formData.carLicensePlate" placeholder="请输入车牌号" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="车牌识别代码：" name="carIdentificationNumber">
                        <a-input v-model:value="formData.carIdentificationNumber" placeholder="请输入车牌识别代码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="购置价格：" name="carPrice">
                        <a-input v-model:value="formData.carPrice" placeholder="请输入购置价格" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="年检时间：" name="carAnnualInspectionTime">
                        <a-date-picker v-model:value="formData.carAnnualInspectionTime"
                            value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择年检时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否启用：" name="carStatus">
                        <!-- <a-input v-model:value="formData.carStatus" placeholder="请输入是否启用" allow-clear /> -->
                         <a-select v-model:value="formData.carStatus">
                            <a-select-option :value="1">启用</a-select-option>
                            <a-select-option :value="0">未启用</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="相关附件：" name="carAnnex">
                        <!-- <a-input v-model:value="formData.carAnnex" placeholder="请输入相关附件" allow-clear /> -->
                        <a-spin :spinning="uploadLoading">
                            <a-upload-dragger :show-upload-list="false" :custom-request="customRequestLocal">
                                <img src="/src/assets/images/fileImg/file.png" class="record-img" v-if="hasUploaded" />
                                <template v-else>
                                    <p class="ant-upload-drag-icon">
                                        <inbox-outlined></inbox-outlined>
                                    </p>
                                    <p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
                                </template>
                            </a-upload-dragger>
                        </a-spin>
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

<script setup name="bizCarForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizCarApi from '@/api/biz/bizCarApi'
import fileApi from '@/api/dev/fileApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const uploadLoading = ref(false)
const hasUploaded = ref(false)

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
    carName: [{ required, message: '请输入车辆名称', trigger: 'blur' }],
    carType: [{ required, message: '请输入车辆类型', trigger: 'blur' }],
    carModelNumber: [{ required, message: '请输入车辆型号', trigger: 'blur' }],
    carLicensePlate: [{ required, message: '请输入车牌', trigger: 'blur' }],
    carIdentificationNumber: [{ required, message: '请输入车牌识别代码', trigger: 'blur' }],
    carPrice: [{ required, message: '请输入购置价格', trigger: 'blur' }],
    carAnnualInspectionTime: [{ required, message: '请选择年检时间', trigger: 'blur' }],
    carStatus: [{ required, message: '请输入是否启用', trigger: 'blur' }],
    carAnnex: [{ required, message: '请输入相关附件', trigger: 'blur' }]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizCarApi
            .bizCarSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 上传本地文件
const customRequestLocal = (data) => {
   
    uploadLoading.value = true
    const fileData = new FormData()
    fileData.append('file', data.file)
    fileApi
		.fileUploadLocalReturnUrl(fileData)
		.then((res) => {
			console.log(res,'res')
			formData.value.fileUrl = res
		})
		.finally(() => {
			uploadLoading.value = false
		})
}

// 抛出函数
defineExpose({
    onOpen
})
</script>
