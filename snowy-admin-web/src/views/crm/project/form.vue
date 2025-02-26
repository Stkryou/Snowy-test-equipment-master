<template>
    <xn-form-container :title="formData.id ? '编辑项目信息表' : '增加项目信息表'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
        :labelCol="{ style: { width: '80px' } }">
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="项目名称：" name="projectName">
                        <a-input v-model:value="formData.projectName" placeholder="请输入项目名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="项目编码：" name="projectCode">
                        <a-input v-model:value="formData.projectCode" placeholder="请输入项目编码" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="项目类型：" name="projectType">
                        <!-- <a-input v-model:value="formData.projectType" placeholder="请输入项目类型" allow-clear /> -->
                         <a-select v-model:value="formData.projectType" placeholder="请选择项目类型" :options="projectType" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="项目来源：" name="projectSource">
                        <!-- <a-input v-model:value="formData.projectSource" placeholder="请输入项目来源" allow-clear /> -->
                         <a-select v-model:value="formData.projectSource" placeholder="请选择项目来源" :options="projectSource" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="重要程度：" name="importanceLevel">
                        <!-- <a-input v-model:value="formData.importanceLevel" placeholder="请输入重要程度" allow-clear /> -->
                        <a-select v-model:value="formData.importanceLevel" placeholder="请选择重要程度" :options="importanceLevel" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="项目状态：" name="projectStatus">
                        <!-- <a-input v-model:value="formData.projectStatus" placeholder="请输入项目状态" allow-clear /> -->
                         <a-select v-model:value="formData.projectStatus" placeholder="请选择项目状态" :options="projectStatus" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="项目负责人：" name="projectLeader">
                        <!-- <a-input v-model:value="formData.projectLeader" placeholder="请输入项目负责人" allow-clear /> -->
                        <a-select v-model:value="formData.projectLeader" placeholder="请输入项目负责人" >
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name }}</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="项目成员：" name="members">
                        <!-- <a-input v-model:value="formData.projectLeader" placeholder="请输入项目负责人" allow-clear /> -->
                         <a-select v-model:value="formData.members" placeholder="请选择项目成员"  mode="multiple" >
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name }}</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="附件：" name="attchment">
                        <a-upload v-model:file-list="formData.attchment" :custom-request="customRequestLocal"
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
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="oaProjectForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import oaProjectApi from '@/api/crm/oaProjectApi'
import fileApi from '@/api/dev/fileApi'
import tool from '@/utils/tool'
import bizUserApi from '@/api/biz/bizUserApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const projectType = tool.dictList('PROJECT_TYPE')
// 项目来源
const projectSource = tool.dictList('PROJECT_SOURCE')
// 重要程度
const importanceLevel = tool.dictList('IMPORTANCE_LEVEL')
// 项目状态
const projectStatus = tool.dictList('PROJECT_STATUS')

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
    getUserList();
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    projectName:[{ required, message: '请输入项目名称', trigger: 'blur' }]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        let arr = formDataParam.attchment || []
        formDataParam.attchment = []
        arr.forEach(item => {
            formDataParam.attchment.push({ name: item.name, url: item.response })
        })
        oaProjectApi
            .oaProjectSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 获取用户列表
const userList = ref([])
const getUserList = () => {
    bizUserApi.userSelector().then((res) => {
        userList.value = res.records;
    })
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
// 抛出函数
defineExpose({
    onOpen
})
</script>
