<template>
    <xn-form-container :title="formData.id ? '编辑设备文件' : '增加设备文件'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="layout">
            <a-form-item label="资料名称：" name="fileTitle">
                <a-input v-model:value="formData.fileTitle" placeholder="请输入资料名称" allow-clear />
            </a-form-item>
            <a-form-item label="文件类型：" name="fileType">
                <a-radio-group v-model:value="formData.fileType">
                    <a-radio value="1">文档</a-radio>
                    <a-radio value="2">图片</a-radio>
                </a-radio-group>
            </a-form-item>
            <a-form-item label="文件地址：" name="fileUrl">
                <!-- <a-input v-model:value="formData.fileUrl" placeholder="请输入文件地址" allow-clear /> -->
                <a-form-item label="APP文件" name="fileUrl">
                    <a-upload-dragger :show-upload-list="false" :multiple="false" :custom-request="customRequestLocal"
                        accept=".apk">
                        <p class="ant-upload-drag-icon">
                            <inbox-outlined></inbox-outlined>
                        </p>
                        <p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
                        <p class="ant-upload-hint">仅支持单个.apk文件上传</p>
                    </a-upload-dragger>
                    <span v-if="formData.fileUrl" style="color:aliceblue;margin-top:10px;">上传成功</span>
                </a-form-item>
            </a-form-item>
            <a-form-item label="文件后缀：" name="fileSuffix">
                <a-input v-model:value="formData.fileSuffix" placeholder="请输入文件后缀" allow-clear />
            </a-form-item>

        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizEquipmentFileForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentFileApi from '@/api/biz/bizEquipmentFileApi'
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
// 上传loading
const uploadLoading = ref(false)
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
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizEquipmentFileApi
            .bizEquipmentFileSubmitForm(formDataParam, formDataParam.id)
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
