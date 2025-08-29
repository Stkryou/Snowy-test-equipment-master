<template>
	<a-card>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical" :label-col="labelCol">
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="考勤机SN：" name="attendanceMachineSn">
						<a-input v-model:value="formData.attendanceMachineSn" style="width: 100%"  />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="考勤机名称：" name="attendanceMachineName">
						<a-input v-model:value="formData.attendanceMachineName" style="width: 100%"  />
					</a-form-item>
				</a-col>
			</a-row>
		
		<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="经度：" name="longitude">
						<a-input-number v-model:value="formData.longitude" style="width: 100%"  :precision="6" />
					</a-form-item>
				</a-col>
			</a-row>
		
			<a-row :gutter="16">
				<a-col :span="8">
					<a-form-item label="纬度：" name="latitude">
						<a-input-number v-model:value="formData.latitude" style="width: 100%"  :precision="6" />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row :gutter="16">
				<a-col :span="8">
				<a-space>
					<a-button type="primary" @click="onSubmit()">保存</a-button>
					<a-button type="primary" @click="mapFormRef.onOpen(formData)">获取经纬度</a-button>
				</a-space>
					
				</a-col>
			</a-row>
		</a-form>
	</a-card>
	<Form ref="mapFormRef" @successful="successful" />
</template>

<script setup name="attendancesetting">
import Form from './form.vue'
import bizattendancesettingApi from '@/api/biz/bizattendancesettingApi'
import { onMounted } from 'vue'
import fileApi from '@/api/dev/fileApi'
import { message } from 'ant-design-vue'
import { cloneDeep } from 'lodash-es'

// 表单数据
const formData = ref({})
const formRef = ref()
const mapFormRef = ref()
const submitLoading = ref(false)
const loadData = (parameter) => {
	return bizattendancesettingApi.bizattendancesettingDetail(parameter).then((data) => {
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
	
	longitude: [{ required: true, message: '请输入经度', trigger: 'blur' }],
	latitude: [{ required: true, message: '请输入纬度', trigger: 'blur' }]
}

// 表单布局
const labelCol = { span: 8 }


const successful = (data) => {
	if(data.longitude && data.latitude){
		formData.value.longitude = Number.parseFloat(data.longitude).toFixed(6)
		formData.value.latitude = Number.parseFloat(data.latitude).toFixed(6)
		// formData.value.latitude = data.latitude
	}
	// formData.value.longitude = data.longitude
	// formData.value.latitude = data.latitude
}

const onSubmit = () => {
        formRef.value.validate().then(() => {
			if(formData.value.newVersionNo<=formData.value.versionNo){
				return message.error('新版本号必须大于当前版本号')
			}
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizattendancesettingApi
                .bizattendancesettingSubmitForm(formDataParam,true)
                .then(() => {
					submitLoading.value = false
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
</script>
