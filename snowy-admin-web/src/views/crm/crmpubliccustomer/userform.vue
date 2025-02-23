<template>
    <xn-form-container title="分配客户" :width="400" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '80px' } }">
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="选择用户：" name="allocationPerson">
                        <!-- <a-input v-model:value="formData.customerType" placeholder="请输入客户类型" allow-clear /> -->
                        <a-select v-model:value="formData.allocationPerson" placeholder="请选择客户类型">
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name
                                }}</a-select-option>
                        </a-select>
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

<script setup name="bizCrmCustomerForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizUserApi from '@/api/biz/bizUserApi'
import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
import {message} from 'ant-design-vue'

// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const userList = ref([])
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

const getUserList = () => {
    bizUserApi.userSelector().then(res => {

        userList.value = res.records;
    })
}
const initData = ref([])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getUserList()
    if (record) {
        let recordData = cloneDeep(record)
        console.log(recordData)
        initData.value = recordData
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
    allocationPerson: [{ required: true, message: '请选择用户', trigger: ['blur', 'change'] }]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        initData.value.forEach((item, index) => {
            item.allocationPerson = formDataParam.allocationPerson
        })

        bizCrmCustomerApi.crmCustomerAssign(initData.value).then(() => {
            message.success('分配成功')
            onClose()
            emit('successful')
        })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 文件上传
// 上传本地文件
const imageUrl = ref('')
const uploadLoading = ref(false)
const customRequestLocal = (data) => {

    uploadLoading.value = true
    const fileData = new FormData()
    fileData.append('file', data.file)
    fileApi
        .fileUploadDynamicReturnUrl(fileData)
        .then((res) => {
            data.onSuccess(res, data.file)
            console.log(res, data.file)
            imageUrl.value = res;

        }).catch((err) => {
            data.onError(err, err, data.file)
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
