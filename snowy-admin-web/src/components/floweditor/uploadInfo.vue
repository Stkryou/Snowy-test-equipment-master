<template>
	<xn-form-container title="上传ESOP" :width="600" :visible="visible" :destroy-on-close="true" @close="onClose">
		<a-upload-dragger :show-upload-list="true" :multiple="false" :custom-request="customRequestLocal" accept=".pdf">
			<p class="ant-upload-drag-icon">
				<inbox-outlined></inbox-outlined>
			</p>
			<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
			<p class="ant-upload-hint">仅支持单个.pdf文件上传</p>
		</a-upload-dragger>
		<template #footer>
			<a-button class="xn-mr8" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="nodeInfo">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import { message } from "ant-design-vue"
import fileApi from '@/api/dev/fileApi'
import processFlowRelationApi from '@/api/mes/processflowrelationApi'
import bizMesProcessDetailApi from '@/api/mes/bizMesProcessDetailApi'
// 定义emit事件
const emit = defineEmits({ successful: null })
// 默认是关闭状态
const visible = ref(false)
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const cellUid = ref('')

// 打开抽屉
const showDiag = async (uid) => {
	visible.value = true
	cellUid.value = uid
	console.log(cellUid.value,'cellUid.value')
	let data = await getDetail(uid)
	console.log(data,'data')
	// if (data) {
	// 	// materialDataSource.value = data.filter((item) => item.relationType == 1)
	// 	// equipmentDataSource.value = data.filter((item) => item.relationType === 0)
	// }

}
const getDetail = (flowCellsId) => {
	return bizMesProcessDetailApi.getEsop({ id:flowCellsId })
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
			console.log(res, 'res')
			formData.value.fileUrl = res
			data.onSuccess(res, data.file)
			onClose()

			emit('successful', {uid:cellUid.value,fileUrl:res,file:data.file})
		})
		.finally(() => {
			uploadLoading.value = false
		})
}


// 关闭抽屉
const onClose = () => {
	visible.value = false
}


// 验证并提交数据
const onSubmit = () => {

	// emit("successful")
	// submitLoading.value = true


	// processFlowRelationApi.processFlowRelationAdd(data).then(() => {
	// 	onClose()

	// 	emit('successful',"ids")
	// }).finally(() => {
	// 	submitLoading.value = false
	// })

}
// 调用这个函数将子组件的一些数据和方法暴露出去
defineExpose({
	showDiag
})
</script>
