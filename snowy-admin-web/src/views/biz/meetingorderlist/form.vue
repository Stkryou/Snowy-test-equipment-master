<template>
    <xn-form-container :title="formData.id ? '编辑会议预约管理' : '增加会议预约管理'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :label-col="{ style: { width: '100px' } }">
            <a-form-item label="会议室名称：" name="rootName">
                <a-input v-model:value="formData.rootName" placeholder="请输入会议室ID" allow-clear />
            </a-form-item>
            <a-form-item label="时间段：" name="timePeriod">
                <a-select v-model:value="formData.timePeriod" placeholder="请选择时间段">
                    <a-select-option value="AM">上午</a-select-option>
                    <a-select-option value="PM">下午</a-select-option>
                    <a-select-option value="ALL">全天</a-select-option>
                </a-select>
                <!-- <a-input v-model:value="formData.timePeriod" placeholder="请输入时间段(AM:上午 PM:下午 ALL:全天)" allow-clear /> -->
            </a-form-item>
            <a-form-item label="会议主题：" name="meetingSubject">
                <a-input v-model:value="formData.meetingSubject" placeholder="请输入会议主题" allow-clear />
            </a-form-item>
            <a-form-item label="会议时间：" name="meetingStartTime">
                <a-date-picker v-model:value="formData.meetingStartTime" disabled placeholder="请选择会议开始时间" />
                <a-time-picker v-model:value="formData.startTime" value-format="HH:mm:ss" show-time
                    placeholder="请选择会议结束时间" />
                <a-time-picker v-model:value="formData.endTime" value-format="HH:mm:ss" show-time
                    placeholder="请选择会议结束时间" />
                <!-- <a-time-picker v-model:value="formData.meetingStartTime" value-format="HH:mm:ss" show-time placeholder="请选择会议开始时间" style="width: 100%" /> -->
            </a-form-item>
            <a-form-item label="会议人：" name="userIds">
                <a-select v-model:value="formData.userIds" placeholder="请选择会议人" mode="multiple">
                    <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name }}</a-select-option>
                </a-select>
            </a-form-item>
            <a-form-item label="会议内容：" name="meetingContent">
                <a-textarea v-model:value="formData.meetingContent" placeholder="请输入会议内容" allow-clear />
            </a-form-item>

            <a-form-item label="是否通知：" name="inform">
                <!-- <a-input v-model:value="formData.inform" placeholder="请输入是否进行通知(0:不通知 1:通知)" allow-clear /> -->
                <a-switch v-model:checked="formData.inform" />
            </a-form-item>
            <a-form-item label="通知内容：" name="informContent">
                <a-textarea v-model:value="formData.informContent" placeholder="请输入通知内容" allow-clear />
            </a-form-item>
            <a-form-item label="会议材料：" name="meetingFiles">
                <a-upload v-model:file-list="formData.meetingFiles" :custom-request="customRequestLocal"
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
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizMeetingOrderForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizMeetingOrderApi from '@/api/biz/bizMeetingOrderApi'
import fileApi from '@/api/dev/fileApi'
import dayjs from 'dayjs'
import {message} from 'ant-design-vue'
import bizUserApi from '@/api/biz/bizUserApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const uploadLoading = ref(false)
// 打开抽屉
const onOpen = (record,type) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        
        // formData.value.roomId = recordData.id;
        formData.value.inform = recordData.inform ? true:false;
        formData.value.startTime = dayjs(recordData.meetingStartTime).format('HH:mm:ss');
        formData.value.endTime = dayjs(recordData.meetingEndTime).format('HH:mm:ss');
        formData.value.meetingStartTime = dayjs(recordData.meetingStartTime)
        getUserList()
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
    meetingSubject: [{ required: true, message: '请输入会议主题', trigger: 'blur' }],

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

// 获取用户列表
const userList = ref([])
const getUserList = () => {
    bizUserApi.userSelector().then((res) => {
        console.log(res)
        userList.value = res.records;
    })
}



// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        formDataParam.inform = formDataParam.inform ? 1 : 0;
        formDataParam.meetingStartTime = dayjs(formDataParam.meetingStartTime).format('YYYY-MM-DD HH:mm:ss')
        let arr = formDataParam.meetingFiles || []
        formDataParam.meetingFiles = []
        arr.forEach(item => {   
            formDataParam.meetingFiles.push({name:item.name,url:item.response})
        })
        formDataParam.meetingOrderStatus = 1;
        bizMeetingOrderApi
            .bizMeetingOrderSubmitForm(formDataParam, formDataParam.id)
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
