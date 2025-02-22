<template>
    <xn-form-container :title="formData.id ? '编辑合同管理' : '增加合同管理'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '120px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="人员选择：" name="userId">
                        <!-- <a-input v-model:value="formData.userId" placeholder="请输入用户ID" allow-clear /> -->
                        <a-select v-model:value="formData.userId" placeholder="请选择班组人员" show-search
                            optionFilterProp="label">
                            <a-select-option v-for="item in userInfoList" :value="item.id" :label="item.name">{{
                                item.name }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="人员类型：" name="userType">
                        <!-- <a-input v-model:value="formData.userType" placeholder="请输入人员类型" allow-clear /> -->
                        <a-select v-model:value="formData.userType" placeholder="请选择人员类型" allow-clear>
                            <a-select-option :value="item.value" v-for="(item, index) in userTypeOptions">{{ item.label
                                }}</a-select-option>
                            <!-- <a-select-option value="1">派遣</a-select-option>
                            <a-select-option value="1">临聘</a-select-option> -->
                        </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同类型：" name="contractType">
                        <!-- <a-input v-model:value="formData.contractType" placeholder="请输入合同类型" allow-clear /> -->
                        <a-select v-model:value="formData.contractType" placeholder="请选择合同类型" allow-clear>
                            <a-select-option :value="item.value" v-for="(item, index) in contractTypeOptions">{{
                                item.label }}</a-select-option>
                            <!-- <a-select-option value="1">实习协议</a-select-option>
                            <a-select-option value="1">保密协议</a-select-option>
                            <a-select-option value="1">兼职合同</a-select-option>
                            <a-select-option value="1">借调合同</a-select-option> -->
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="签订时间：" name="signTime">
                        <a-date-picker v-model:value="formData.signTime" value-format="YYYY-MM-DD HH:mm:ss" show-time
                            placeholder="请选择签订时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="合同生效时间：" name="contractStartTime">
                        <a-date-picker v-model:value="formData.contractStartTime" value-format="YYYY-MM-DD HH:mm:ss"
                            show-time placeholder="请选择合同生效时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同结束时间：" name="contractEndTime">
                        <a-date-picker v-model:value="formData.contractEndTime" value-format="YYYY-MM-DD HH:mm:ss"
                            show-time placeholder="请选择合同结束时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="到期是否提醒：" name="expirationReminder">
                        <!-- <a-input v-model:value="formData.expirationReminder" placeholder="请输入到期是否提醒(0:关闭 1:开启)"
                            allow-clear /> -->
                        <a-switch v-model:checked="formData.expirationReminder" />
                    </a-form-item>
                </a-col>
                
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="合同上传附件：" name="contractUrl">
                        <a-upload v-model:file-list="formData.contractUrl" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button>
                            <!-- <template #downloadIcon>下载</template> -->
                            <template #removeIcon>
                                <DeleteOutlined @click="handleClick" />
                            </template>
                        </a-upload>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="备注：" name="remark">
                        <a-textarea v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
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

<script setup name="bizContractForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizContractApi from '@/api/biz/bizContractApi'
import bizUserApi from '@/api/biz/bizUserApi'
import dayjs from 'dayjs'
import tool from '@/utils/tool'
import fileApi from '@/api/dev/fileApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const userInfoList = ref([])
const userTypeOptions = tool.dictList("CONTRACT_USER_TYPE")
const contractTypeOptions = tool.dictList("CONTRACT_TYPE")
const getUsers = () => {
    bizUserApi.userSelector().then((res) => {
        userInfoList.value = res.records
    })
}
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getUsers()
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        formData.value.signTime = recordData.signTime ? dayjs(recordData.signTime) : ''
        formData.value.contractStartTime = recordData.contractStartTime ? dayjs(recordData.contractStartTime) : ''
        formData.value.contractEndTime = recordData.contractEndTime ? dayjs(recordData.contractEndTime) : ''
        formData.value.expirationReminder = formData.value.expirationReminder ? true :false;
    }else{
        formData.value.expirationReminder = true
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
    userId:[{required:true,message:'请选择人员',trigger:'blur'}],
    userType:[{required:true,message:'请选择人员类型',trigger:'blur'}],
    contractType:[{required:true,message:'请选择合同类型',trigger:'blur'}],
    signTime:[{required:true,message:'请选择签订时间',trigger:'blur'}],
    contractStartTime:[{required:true,message:'请选择合同生效时间',trigger:'blur'}],
    contractEndTime:[{required:true,message:'请选择合同结束时间',trigger:'blur'}]
}

const uploadLoading = ref(false)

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
        formDataParam.signTime = dayjs(formDataParam.signTime).format('YYYY-MM-DD HH:ss:mm')
        formDataParam.contractStartTime = dayjs(formDataParam.contractStartTime).format('YYYY-MM-DD HH:ss:mm')
        formDataParam.contractEndTime = dayjs(formDataParam.contractEndTime).format('YYYY-MM-DD HH:ss:mm')
        formDataParam.expirationReminder = formDataParam.expirationReminder ? 1 : 0;
        let arr = formDataParam.contractUrl || []
        formDataParam.contractUrl = []
        arr.forEach(item => {   
            formDataParam.contractUrl.push({name:item.name,url:item.response})
        })

        bizContractApi
            .bizContractSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

const handleClick = (file) => {
    console.log(file,'file')
    // fileApi.fileDelete(file.url).then(() => {
    const index = formData.value.contractUrl.findIndex((item) => item.url === file.url)
    formData.value.contractUrl.splice(index, 1)
    // })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
