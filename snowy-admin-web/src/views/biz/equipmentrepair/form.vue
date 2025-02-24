<template>
    <xn-form-container :title="formData.id ? '编辑设备维修' : '增加设备维修'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="报修人：" name="repairPersonId" :labelCol="{ style: { width: '80px' } }">
                        <!-- <a-input v-model:value="formData.repairPersionId" placeholder="请输入报修人" allow-clear /> -->
                        <a-select v-model:value="formData.repairPersonId" placeholder="请选择报修人员" show-search
                            optionFilterProp="label">
                            <a-select-option v-for="item in userInfoList" :value="item.id" :label="item.name">{{
                                item.name }}</a-select-option>


                        </a-select>
                    </a-form-item>
                </a-col>

                <a-col :span="8">
                    <a-form-item label="维修类型：" name="repairType" :labelCol="{ style: { width: '80px' } }">
                        <!-- <a-input v-model:value="formData.repairType" placeholder="请输入维修类型" allow-clear /> -->
                        <!-- <a-select v-model:value="formData.repairType">
                            <a-select-option v-for="(item, index) in repairTypeDict" :value="item.value"
                                :label="item.label">{{ item.label }}</a-select-option>
                            
                        </a-select> -->
                        <a-select v-model:value="formData.repairType" placeholder="请选择维修类型" :options="repairTypeDict"
                            show-search />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="维修优先级：" name="repairPriority" :labelCol="{ style: { width: '80px' } }">
                        <!-- <a-select v-model:value="formData.repairPriority">
                            <a-select-option v-for="(item, index) in priorityDict":value="item.value"
                            :label="item.label">{{ item.label }}</a-select-option>
                        </a-select> -->
                        <a-select v-model:value="formData.repairPriority" placeholder="请选择维修优先级" :options="priorityDict"
                            show-search />
                        <!-- <a-input v-model:value="formData.repairpriority" placeholder="请输入维修优先级" allow-clear /> -->
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="状态：" name="repairStatus" :labelCol="{ style: { width: '80px' } }">
                        <!-- <a-select v-model:value="formData.repairStatus">

                            <a-select-option v-for="(item, index) in repairStatusDict" :value="item.value"
                                :label="item.label">{{ item.label }}</a-select-option>
                                
                        </a-select> -->
                        <a-select v-model:value="formData.repairStatus" placeholder="请选择维修状态"
                            :options="repairStatusDict" show-search />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="手机号：" name="phoneNumber" :labelCol="{ style: { width: '80px' } }">
                        <a-input v-model:value="formData.phoneNumber" placeholder="请输入手机号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="约定时间：" name="appointeTime" :labelCol="{ style: { width: '80px' } }">
                        <a-date-picker v-model:value="formData.appointeTime" value-format="YYYY-MM-DD HH:mm:ss"
                             placeholder="请选择约定时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="问题描述：" name="breakDownDescription" :labelCol="{ style: { width: '80px' } }">
                        <a-textarea v-model:value="formData.breakDownDescription" placeholder="请输入问题描述" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="维修图片：" name="equipmentFileList" :labelCol="{ style: { width: '80px' } }">
                        <a-upload :file-list="formData.equipmentFileList" :beforeUpload="beforeUpload"
                            :custom-request="customRequest" list-type="picture-card" :max-size="2" :multiple="true"
                            :show-upload-list="false" :data="uploadData">
                            <a-icon type="plus" />
                            <div class="ant-upload-text">点击上传</div>
                        </a-upload>

                        <!-- <a-upload v-model:file-list="fileList" :custom-request="customRequest"
                            list-type="picture-card" >
                            <div v-if="fileList.length < 8">
                                <plus-outlined />
                                <div style="margin-top: 8px">Upload</div>
                            </div>
                        </a-upload> -->
                        <a-modal :open="previewVisible" :title="previewTitle" :footer="null">
                            <img alt="example" style="width: 100%" :src="previewImage" />
                        </a-modal>
                    </a-form-item>
                </a-col>
            </a-row>


        </a-form>
        <a-table :columns="columns" :data-source="data" bordered>
            <template #bodyCell="{ column, text, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a @click="data.splice(index, 1)">删除</a>
                </template>
            </template>
            <template #title>
                <div class="flex-x">
                    <div class="font18"></div>
                    <div @click="formPatorRef.onOpen()">添加设备</div>
                </div>
            </template>
        </a-table>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <FormPatrol ref="formPatorRef" @successful="onSuccessful" />
</template>

<script setup name="bizEquipmentRepairForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentRepairApi from '@/api/biz/bizEquipmentRepairApi'
import FormPatrol from './formPatrol.vue'
import fileApi from '@/api/dev/fileApi'
import tool from '@/utils/tool'
import bizUserApi from '@/api/biz/bizUserApi'
import dayjs from 'dayjs'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const formPatorRef = ref()
const fileList = ref([])
const previewVisible = ref(false)
const previewImage = ref('')
const previewTitle = ref('')
const userInfoList = ref([])
const priorityDict = ref([])
const repairTypeDict = ref([])
const repairStatusDict = ref([])

// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 80,
    },
    {
        title: '设备编码',
        dataIndex: 'equipmentNumber',
        align: 'center',
    },
    {
        title: '设备名称',
        dataIndex: 'equipmentName',
        align: 'center',
    },
    {
        title: '设备类型',
        dataIndex: 'equipmentCategoryId',
        align: 'center',
    },
    {
        title: '规格型号',
        dataIndex: 'equipmentSpecification',
        align: 'center',
    },
    {
        title: '操作',
        dataIndex: 'action',
        align: 'center',
    },
];
const data = ref([])
const onSuccessful = (res, arr) => {
    console.log(res)
    let arrData = []
    arrData = [...data.value, ...arr]

    // 过滤数组重复元素，通过id判断
    let newArr = arrData.filter((item, index) => {
        return arrData.findIndex(i => i.id === item.id) === index
    })
    data.value = newArr

}
const getUsers = () => {
    bizUserApi.userSelector().then((res) => {
        userInfoList.value = res.records
    })
}

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    // 获取优先级字典
    priorityDict.value = tool.dictList("WORK_ORDER_PRIORITY")
    // 维修类型
    repairTypeDict.value = tool.dictList("REPAIR_TYPE")
    // 维修状态
    repairStatusDict.value = tool.dictList("REPAIR_STATUS")
    getUsers()
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        formData.value.appointeTime = recordData.appointeTime ? dayjs(recordData.appointeTime) : ''
        data.value = formData.value.equipmentInfos;
        formData.value.repairPriority = formData.value.repairPriority.toString();
        formData.value.repairStatus = formData.value.repairStatus.toString();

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
    repairPersonId: [{ required: true, message: '请选择报修人', trigger: 'change' }],
    repairType: [{ required: true, message: '请选择维修类型', trigger: 'change' }],
    phoneNumber: [{ required: true, message: '请输入手机号', trigger: 'change' }],
    appointeTime: [{ required: true, message: '请选择约定时间', trigger: 'change' }],
    breakDownDescription: [{ required: true, message: '请输入问题描述', trigger: 'change' }],
}

// 上传loading
const uploadLoading = ref(false)
// 上传图片
const customRequest = (options) => {

    const fileData = new FormData()
    console.log(options, 'options')
    fileData.append('file', options.file)
    fileApi
        .fileUploadLocalReturnUrl(fileData)
        .then((res) => {
            fileList.value.push({ url: res })
            // previewVisible.value = true
            previewImage.value = res
        })
        .finally(() => {
            uploadLoading.value = false
        })
}
const handlePreview = (file) => {
    console.log(file, 'file')
    previewImage.value = file.url
    // previewVisible.value = true
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        formDataParam.equipmentInfos = data.value;
        let arr = []
        data.value.forEach(item => {
            arr.push(item.id)
        })
        formDataParam.equipmentIds = arr;
        formDataParam.appointeTime = dayjs(formDataParam.appointeTime).format('YYYY-MM-DD HH:ss:mm')
        bizEquipmentRepairApi
            .bizEquipmentRepairSubmitForm(formDataParam, formDataParam.id)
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
<style lang="less" scoped>
.flex-x {
    display: flex;
    justify-content: space-between;
    align-items: center;
}
</style>
