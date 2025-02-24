<template>
    <xn-form-container :title="formData.id ? '编辑客户档案' : '增加客户档案'" :width="1200" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="客户类型：" name="customerType">
                        <!-- <a-input v-model:value="formData.customerType" placeholder="请输入客户类型" allow-clear /> -->
                        <a-select v-model:value="formData.customerType" placeholder="请选择客户类型">
                            <a-select-option :value="1">企业</a-select-option>
                            <a-select-option :value="2">个人</a-select-option>
                            <a-select-option :value="3">其他</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="客户名称：" name="customerName">
                        <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="客户编号：" name="customerCode">
                        <a-input v-model:value="formData.customerCode" placeholder="自动生成客户编号" readonly />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="联系电话：" name="phone">
                        <a-input v-model:value="formData.phone" placeholder="请输入联系电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="电子邮箱：" name="email">
                        <a-input v-model:value="formData.email" placeholder="请输入电子邮箱" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="地址：" name="address">
                        <a-textarea v-model:value="formData.address" placeholder="请输入地址" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="LOGO：" name="logo">
                        <a-upload v-model:file-list="formData.logo" list-type="picture-card"
                            :custom-request="customRequestLocal" :show-upload-list="false">
                            <img v-if="imageUrl" :src="imageUrl" alt="LOGO" style="width:50px;height:50px"/>
                            <div v-else>
                                <loading-outlined v-if="uploadLoading"></loading-outlined>
                                <plus-outlined v-else></plus-outlined>
                                <div class="ant-upload-text">Upload</div>
                            </div>
                        </a-upload>
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-row :gutter="24">
                        <a-col :span="24">
                            <a-form-item label="是否成交：" name="isItTransaction">
                                <!-- <a-input v-model:value="formData.isItTransaction" placeholder="请输入是否成交（0否，1是）" allow-clear /> -->
                                <a-select v-model:value="formData.isItTransaction" placeholder="请选择是否成交">
                                    <a-select-option value="0">否</a-select-option>
                                    <a-select-option value="1">是</a-select-option>
                                </a-select>

                            </a-form-item>
                        </a-col>
                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="24">
                            <a-form-item label="官网：" name="officealWebsite">
                                <a-input v-model:value="formData.officealWebsite" placeholder="请输入官网" allow-clear />
                            </a-form-item>
                        </a-col>
                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="24">
                            <a-form-item label="英文名：" name="englishName">
                                <a-input v-model:value="formData.englishName" placeholder="请输入英文名" allow-clear />
                            </a-form-item>
                        </a-col>
                    </a-row>
                </a-col>
                <a-col :span="8">
                    <a-row :gutter="24">
                        <a-col :span="24">
                            <a-form-item label="负责人：" name="personInCharge">
                                <a-input v-model:value="formData.personInCharge" placeholder="请输入负责人" allow-clear />
                            </a-form-item>
                        </a-col>
                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="24">
                            <a-form-item label="客户简称：" name="abbreviation">
                                <a-input v-model:value="formData.abbreviation" placeholder="请输入客户简称" allow-clear />
                            </a-form-item>
                        </a-col>
                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="24">
                            <a-form-item label="社会统一代码：" name="organizationCode">
                                <a-input v-model:value="formData.organizationCode" placeholder="请输入社会统一代码"
                                    allow-clear />
                            </a-form-item>

                        </a-col>
                    </a-row>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="联系人1：" name="contacts1">
                        <a-input v-model:value="formData.contacts1" placeholder="请输入联系人1" allow-clear />
                    </a-form-item>

                </a-col>
                <a-col :span="8">
                    <a-form-item label="联系人1电话：" name="phone1">
                        <a-input v-model:value="formData.phone1" placeholder="请输入联系人1电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="联系人1邮箱：" name="email1">
                        <a-input v-model:value="formData.email1" placeholder="请输入联系人1邮箱" allow-clear />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="联系人2：" name="contacts2">
                        <a-input v-model:value="formData.contacts2" placeholder="请输入联系人2" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="联系人2电话：" name="phone2">
                        <a-input v-model:value="formData.phone2" placeholder="请输入联系人2电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="联系人2邮箱：" name="联系人2邮箱">
                        <a-input v-model:value="formData.联系人2邮箱" placeholder="请输入联系人2邮箱" allow-clear />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="状态：" name="status">
                        <!-- <a-input v-model:value="formData.status" placeholder="请输入状态（1正常，0停用）" allow-clear /> -->
                        <a-radio-group v-model:value="formData.status">
                            <a-radio :value="1">正常</a-radio>
                            <a-radio :value="0">停用</a-radio>
                        </a-radio-group>
                    </a-form-item>
                </a-col>
                <a-col :span="8">


                    <a-form-item label="简介：" name="synopsis">
                        <a-textarea v-model:value="formData.synopsis" placeholder="请输入简介" allow-clear />
                    </a-form-item>
                </a-col>

                <a-col :span="8">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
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
import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
import fileApi from '@/api/dev/fileApi'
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
        imageUrl.value = formData.value.logo || '';
    }else{
        formData.value.status = 1;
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
    customerType: [{ required: true, message: '请选择客户类型', trigger: 'blur' }],
    customerName: [{ required: true, message: '请输入客户名称', trigger: 'blur' }],
    phone:[{ required: true, message: '请输入联系电话', trigger: 'blur' }]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        // let arr = formDataParam.logo || []
        // formDataParam.logo = []
        // arr.forEach(item => {   
        //     formDataParam.logo.push({name:item.name,url:item.response})
        // })
        formDataParam.logo = imageUrl.value 
        formDataParam.customerSeaType = 0;
        bizCrmCustomerApi
            .bizCrmCustomerSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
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
            console.log(res,data.file)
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
