<template>
	<a-card>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical" :label-col="labelCol">
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="当前版本号：" name="versionNo">
						<a-input v-model:value="formData.versionNo" style="width: 100%" disabled />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="新版本号：" name="newVersionNo">
						<a-input-number
							v-model:value="formData.newVersionNo"
							size="large"
							:min="100"
							:max="65535"
							placeholder="请输入版本号："
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="APP文件" name="fileUrl">
						<a-upload-dragger
							:show-upload-list="false"
							:multiple="false"
							:custom-request="customRequestLocal"
							accept=".apk"
						>
							<p class="ant-upload-drag-icon">
								<inbox-outlined></inbox-outlined>
							</p>
							<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
							<p class="ant-upload-hint">仅支持单个.apk文件上传</p>
						</a-upload-dragger>
						<span v-if="formData.fileUrl" style="color:aliceblue;margin-top:10px;">上传成功</span>
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16" v-if="formData.fileUrl">
				<a-col :span="8">
					<a-form-item label="二维码：" name="fileUrl">
						<vue-qrcode :value="formData.fileUrl"></vue-qrcode>
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item>
						<a-button type="primary" @click="onSubmit()">保存</a-button>
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
	</a-card>
</template>

<script setup name="appversion">
import appVersionApi from '@/api/biz/appVersionApi'
import { onMounted } from 'vue'
import fileApi from '@/api/dev/fileApi'
import { message } from 'ant-design-vue'
import { cloneDeep } from 'lodash-es'
import VueQrcode from '@chenfengyuan/vue-qrcode'
// 表单数据
const formData = ref({})
const formRef = ref()
const submitLoading = ref(false)
const loadData = (parameter) => {
	return appVersionApi.appVersionGetOne(parameter).then((data) => {
		if(data){
			return data;
		}else{
			return {}
		}
		// return data
	})
}

onMounted(() => {
	loadData().then((data) => {
		formData.value = data
	})
})

// 表单校验规则
const formRules = {
	VERSION_NO: [
		{ required: true, message: '请输入版本号', trigger: 'blur' },
		{ type: 'number', message: '请输入正确的版本号', trigger: 'blur' },
		{ min: 100, max: 65535, message: '版本号范围为100-65535', trigger: 'blur' }
	],
	FILE_URL: [{ required: true, message: '请上传APP文件', trigger: 'blur' }]
}

// 表单布局
const labelCol = { span: 8 }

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
const onSubmit = () => {
        formRef.value.validate().then(() => {
			if(formData.value.newVersionNo<=formData.value.versionNo){
				return message.error('新版本号必须大于当前版本号')
			}
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            appVersionApi
                .appVersionSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
					submitLoading.value = false
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
</script>
