<template>
	<xn-form-container title="上传ESOP" :width="600" :visible="visible" :destroy-on-close="true" @close="onClose">
		<!-- <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-form-item label="文件地址：" name="fileUrl"> -->
		<a-upload-dragger v-model:file-list="formData.fileUrl" :show-upload-list="true" :multiple="false"
			:custom-request="customRequestLocal" accept=".pdf" @download="handleDownload">
			<p class="ant-upload-drag-icon">
				<inbox-outlined></inbox-outlined>
			</p>
			<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
			<p class="ant-upload-hint">仅支持单个.pdf文件上传</p>
		</a-upload-dragger>
		<a-space>
		<a-button @click="download" v-if="formData.fileUrl.length">下载</a-button>
		<a-button @click="formRef.onOpen(formData.fileUrl[0])" v-if="formData.fileUrl.length">预览</a-button>
		</a-space>
		<!-- </a-form-item>
		</a-form> -->
		<previewForm ref="formRef" />
		<template #footer>
			<a-button class="xn-mr8" @click="onClose">关闭</a-button>
			<!-- <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button> -->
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
import downloadUtil from '@/utils/downloadUtil';
import previewForm from '@/components/floweditor/previewform.vue'
// 定义emit事件
const emit = defineEmits({ successful: null })
// 默认是关闭状态
const visible = ref(false)
const formRef = ref()

// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const cellUid = ref('')
const cellId = ref("")
// 打开抽屉
const showDiag = async (uid,cell) => {
	visible.value = true
	cellUid.value = uid
	cellId.value = cell.data?.id;
	let data = await getDetail(uid,cellId.value)
	console.log(data, 'data')
	if (data) {
		data.forEach((item) => {
			item.name = item.fileTitle
		})
		formData.value.fileUrl = data
	}
	// if (data) {
	// 	// materialDataSource.value = data.filter((item) => item.relationType == 1)
	// 	// equipmentDataSource.value = data.filter((item) => item.relationType === 0)
	// }

}
const getDetail = (flowChatId,processId) => {
	return bizMesProcessDetailApi.getEsop({ flowChatId ,processId})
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

			emit('successful', { uid: cellUid.value, fileUrl: res, file: data.file })
		})
		.finally(() => {
			uploadLoading.value = false
		})
}


// 关闭抽屉
const onClose = () => {
	visible.value = false
}

// 新增下载处理方法
const handleDownload = (file, fileList) => {
	try {
		console.log(file, fileList)
		const url = file.response || file.fileUrl  // 从响应或直接获取url
		if (url) {
			window.open(url)  // 在新标签页打开PDF
		} else {
			message.error('文件地址不存在')
		}
	} catch (e) {
		message.error('下载失败')
	}
}



const download = () => {
	try {
		if (formData.value.fileUrl && formData.value.fileUrl.length > 0) {
			window.open(formData.value.fileUrl[0].fileUrl)
			// downloadUtil.resultDownload(formData.value.fileUrl[0].fileUrl)
		}
		// console.log(formData.value.fileUrl)
	} catch (e) {
		message.error('下载失败')
	}
}

const preview = () => {
	try {
		if (formData.value.fileUrl && formData.value.fileUrl.length > 0) {
			previewFormRef.value = true;
		}
		// console.log(formData.value.fileUrl)
	} catch (e) {
		message.error('下载失败')
	}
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
