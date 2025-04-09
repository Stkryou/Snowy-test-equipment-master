<template>
	<a-divider dashed />
	<xn-form-container title="导入导出" :width="700" :visible="visible" :destroy-on-close="true" @close="onClose">
		<div>
			<a-spin :spinning="impUploadLoading">
				<a-upload-dragger :show-upload-list="false" :custom-request="customRequestLocal" :accept="uploadAccept">
					<p class="ant-upload-drag-icon">
						<inbox-outlined></inbox-outlined>
					</p>
					<p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
					<p class="ant-upload-hint">仅支持xls、xlsx格式文件</p>
				</a-upload-dragger>
			</a-spin>
		</div>
		<a-alert
			v-if="impAlertStatus && impResultData.msg == null"
			type="info"
			:show-icon="false"
			banner
			closable
			@close="onImpClose"
			class="mt-3"
		>
			<template #description>
				<p>导入总数：{{ impResultData.totalCount }} 条</p>
				<p>导入成功：{{ impResultData.successCount }} 条</p>
				<div v-if="impResultData.errorCount > 0">
					<p><span class="xn-color-red">失败条数：</span>{{ impResultData.errorCount }} 条</p>
					<a-table :dataSource="impResultErrorDataSource" :columns="impErrorColumns" size="small" />
				</div>
			</template>
		</a-alert>
		<a-alert
			v-if="impAlertStatus && impResultData.msg != null"
			type="info"
			:show-icon="false"
			banner
			closable
			@close="onImpClose"
			class="mt-4"
		>
			<template #description>
				<p>{{ impResultData.msg }}</p>
				<div class="mt-2" style="text-align: right">
					<a-button type="primary" @click="duplicateImport" style="margin-right: 8px"> 重新导入 </a-button>
					<a-button @click="onClose"> 取消 </a-button>
				</div>
			</template>
		</a-alert>
	</xn-form-container>
</template>

<script setup name="userImpExp">
	import { message } from 'ant-design-vue'
	import qualityManagementInspectionDefModelApi from '@/api/qms/qualityManagementInspectionDefModelApi'
	import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'
	import downloadUtil from '@/utils/downloadUtil'


	const impUploadLoading = ref(false)
	const impAlertStatus = ref(false)
	const impResultData = ref({})
	const impResultErrorDataSource = ref([])
	const importedExcelData = ref(null)
	const modelId = ref(null)
	const impAccept = [
		{
			extension: '.xls',
			mimeType: 'application/vnd.ms-excel'
		},
		{
			extension: '.xlsx',
			mimeType: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
		}
	]
	// 指定能选择的文件类型
	const uploadAccept = String(
		impAccept.map((item) => {
			return item.mimeType
		})
	)
	// 导入
	const customRequestLocal = (data) => {
		impUploadLoading.value = true
		const fileData = new FormData()
		// 校验上传文件扩展名和文件类型是否为.xls、.xlsx
		const extension = '.'.concat(data.file.name.split('.').slice(-1).toString().toLowerCase())
		const mimeType = data.file.type
		// 提取允许的扩展名
		const extensionArr = impAccept.map((item) => item.extension)
		// 提取允许的MIMEType
		const mimeTypeArr = impAccept.map((item) => item.mimeType)
		if (!extensionArr.includes(extension) || !mimeTypeArr.includes(mimeType)) {
			message.warning('上传文件类型仅支持xls、xlsx格式文件！')
			impUploadLoading.value = false
			return false
		}
		fileData.append('file', data.file)
		return qualityManagementInspectionDefModelApi
			.qualityManagementInspectionDefModelParse(fileData)
			.then((res) => {

				//保存表格数据和模板ID，以便待会儿使用
				importedExcelData.value = data;
				if(res.modelID){
					console.log("test:", res.modelID);
					modelId.value = res.modelID;
				}

				impAlertStatus.value = true
				impResultData.value = res
				impResultErrorDataSource.value = res.errorDetail
				// 新增：通过 emit 事件将解析的数据传递给父组件
				emit('importSuccess', res.data)
			})
			.finally(() => {
				impUploadLoading.value = false;
			})
	}
	// 关闭导入提示
	const onImpClose = () => {
		impAlertStatus.value = false
	}
	const impErrorColumns = [
		{
			title: '索引',
			dataIndex: 'index',
			width: '80px'
		},
		{
			title: '原因',
			dataIndex: 'msg'
		}
	]
	// 定义 emit 事件
	const emit = defineEmits(['successful', 'importSuccess']) // 新增 importSuccess 事件
	// 默认是关闭状态
	const visible = ref(false)
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = () => {
		visible.value = true
	}
	// 关闭抽屉
	const onClose = () => {
		visible.value = false
		// 关闭导入的提示
		onImpClose()
	}
	// 调用这个函数将子组件的一些数据和方法暴露出去
	defineExpose({
		onOpen
	})

	//确认重新导入
	const duplicateImport = async () => {
		if (!importedExcelData.value) {
	   message.error("请先上传文件");
	   return;
	 }

	 try {
	   impUploadLoading.value = true;

	   // 复用之前上传的文件数据
	   const fileData = new FormData();
	   fileData.append('file', importedExcelData.value.file); // 注意这里使用.file获取原始文件对象
	   fileData.append('modelId', modelId.value);

	   // 调用不同的API接口（带modelId参数）
	   const res = await qualityManagmentInspectionItemApi.qualityManagmentDuplicateImport(
	     fileData
	   );

	   // 更新导入结果展示
	   impAlertStatus.value = true;
	   impResultData.value = res;
	   impResultErrorDataSource.value = res.errorDetail || [];

	   // 可以触发成功事件（根据需要取消注释）
	   // emit('importSuccess', res.data);

	   message.success('重新导入成功');
	 } catch (error) {
	   message.error('重新导入失败: ' + (error.message || '未知错误'));
	 } finally {
	   impUploadLoading.value = false;
	 }
	}
</script>
<style scoped>
	.xn-color-red {
		color: #ff0000;
	}
</style>
