<template>
    <xn-form-container
        :title="formData.id ? '编辑供应商资质' : '增加供应商资质'"
        :width="900"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules"  layout="horizontal"
        :labelCol="{ style: { width: '100px' } }">
        <a-row :gutter="24">
            <a-col :span="12">
            <a-form-item label="供应商：" name="supplierName">
                <a-input v-model:value="formData.supplierName" placeholder="请选择供应商" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看供应商">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="supplierFormRef.onOpen(formData)" />
                                </a-tooltip>
                            </template>
                        </a-input>
                <!-- <a-input v-model:value="formData.supplierId" placeholder="请输入供应商Id" allow-clear /> -->
            </a-form-item>
        </a-col>
        <a-col :span="12">
            <a-form-item label="资质名称：" name="certificationName">
                <a-input v-model:value="formData.certificationName" placeholder="请输入资质名称" allow-clear />
            </a-form-item>
        </a-col>
        <a-col :span="12">
            <a-form-item label="有效期范围：" name="certificationTime">
                <a-range-picker v-model:value="formData.certificationTime" :value-format="dataFormat" show-time placeholder="请选择有效期范围" style="width: 100%" />
                
                <!-- <a-date-picker v-model:value="formData.certificationStartTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择有效期起始" style="width: 100%" /> -->
            </a-form-item>
        </a-col>
        <!-- <a-col :span="12">
            <a-form-item label="截止时间：" name="certificationEndTime">
                <a-date-picker v-model:value="formData.certificationEndTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择截止时间" style="width: 100%" />
            </a-form-item>
        </a-col> -->
        <a-col :span="12">
            <a-form-item label="证件图片" name="certificationUrl">
                <xn-upload v-model:value="formData.certificationUrl" uploadMode="image" />
            </a-form-item>
        </a-col>
        <!-- <a-col :span="12">
            <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item>
        </a-col> -->
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <supplierForm ref="supplierFormRef" @successful="getSupplier" />
</template>

<script setup name="supplierCertificationForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import supplierCertificationApi from '@/api/srm/supplierCertificationApi'
    import supplierForm from './supplierform.vue'
    import { message } from 'ant-design-vue'
import  dayjs from 'dayjs'
const dataFormat = 'YYYY-MM-DD HH:mm:ss'
    // 抽屉状态
    const open = ref(false)
    const supplierFormRef = ref()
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
            console.log('888',recordData)
            if (recordData.certificationStartTime && recordData.certificationEndTime) {
                formData.value.certificationTime = [dayjs(recordData.certificationStartTime,dataFormat), dayjs(recordData.certificationEndTime,dataFormat)]
                console.log('888', formData.value.certificationTime)
            }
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
        supplierName:[{ required: true, message: '供应商不能为空' }],
        certificationName: [{ required: true, message: '资质名称不能为空' }],
        certificationTime: [{ required: true, message: '有效期范围不能为空' }],
        certificationUrl: [{ required: false, message: '证件图片不能为空' }],
        // extJson: [required]
    }
    //获取供应商信息
const getSupplier = (val) => {
    formData.value.supplierId = val.id;
    formData.value.supplierName = val.supplierName;
    if (formData.value.supplierName) {
        formRef.value.clearValidate("supplierName")

    }
}
    // 验证并提交数据
    const onSubmit = () => {
         console.log(formData.value)
         
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            formDataParam.certificationStartTime= dayjs(formDataParam.certificationTime[0]).format('YYYY-MM-DD HH:ss:mm')
            formDataParam.certificationEndTime=dayjs(formDataParam.certificationTime[1]).format('YYYY-MM-DD HH:ss:mm')
            delete formDataParam.certificationTime
            supplierCertificationApi
                .supplierCertificationSubmitForm(formDataParam, formDataParam.id)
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
