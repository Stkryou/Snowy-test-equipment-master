<template>
	<xn-form-container :title="'生成检查任务'" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-card :bordered="false" :expandable="true" class="custom-card">
				<template #title>
					<span class="card-title"> 基本信息 </span>
				</template>
				<a-row :gutter="16">
					<a-col :span="12">
						<a-form-item label="质检类型" name="checkType">
							<a-input v-model:value="formData.checkType" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="生产工单" name="id">
							<a-input v-model:value="formData.id" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="产品编码" name="productNumber">
							<a-input v-model:value="formData.productNumber" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="产品名称" name="productName">
							<a-input v-model:value="formData.productName" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="质检结果" name="inspectionResult">
							<a-select v-model:value="formData.inspectionResult" placeholder="请选择质检结果">
								<a-select-option value="qualified">合格</a-select-option>
								<a-select-option value="unqualified">不合格</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="24">
						<a-form-item label="质检备注" name="inspectionRemark">
							<a-textarea v-model:value="formData.inspectionRemark" placeholder="请输入质检备注" :rows="4" />
						</a-form-item>
					</a-col>
				</a-row>
			</a-card>
			<a-card :bordered="false" :expandable="true" class="custom-card">
				<template #title>
					<span class="card-title"> 质检项 </span>
				</template>
				<s-table
					:columns="columns"
					:data="loaditemsData"
					:pagination="false"
					:row-key="(record) => record.id"
					:scroll="{ x: 1500 }"
				/>
			</a-card>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizQualityManagmentInspectionTaskForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import { DownOutlined, RightOutlined } from '@ant-design/icons-vue'
	import qualityManagmentInspectionActionApi from '@/api/qms/qualityManagmentInspectionActionApi'
	import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'

	// 基础列定义
	const columns = [
		{
			title: '产品编码',
			dataIndex: 'productNumber',
			align: 'center',
			fixed: 'left'
		},
		{
			title: '产品名称',
			dataIndex: 'productName',
			align: 'center',
			fixed: 'left'
		},
		{
			title: '规格型号',
			dataIndex: 'productSpecification',
			align: 'center',
			fixed: 'left'
		},
		{
			title: '工序名称',
			dataIndex: 'processName',
			align: 'center'
		},
		{
			title: '质检计划',
			dataIndex: 'inspectionName',
			align: 'center'
		},
		{
			title: '质检项目',
			dataIndex: 'projectName',
			align: 'center'
		},
		{
			title: '标准值',
			dataIndex: 'targetValue',
			align: 'center'
		},
		{
			title: '上控制限',
			dataIndex: 'limitUp',
			align: 'center'
		},
		{
			title: '下控制限',
			dataIndex: 'limitDown',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'abbreviation',
			align: 'center'
		},
		{
			title: '判定结果',
			dataIndex: 'judgmentResult',
			align: 'center'
		},
		{
			title: '图片是否上传',
			dataIndex: 'isImageUpload',
			align: 'center'
		},
		{
			title: '检测工具',
			dataIndex: 'checkTool',
			align: 'center'
		}
		// {
		// 	title: '首检数量',
		// 	dataIndex: 'firstCheckNum',
		// 	align: 'center'
		// },
		// {
		// 	title: '巡检数量',
		// 	dataIndex: 'partRolCheckNum',
		// 	align: 'center'
		// },
		// {
		// 	title: '自检数量',
		// 	dataIndex: 'selfCheckNum',
		// 	align: 'center'
		// },
		// {
		// 	title: '末检数量',
		// 	dataIndex: 'finalCheckNum',
		// 	align: 'center'
		// }
	]

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 展开状态控制
	const basicInfoExpanded = ref(true)
	const inspectionItemsExpanded = ref(true)
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = (record, checkType) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = {
				...recordData,
				checkType: checkType
			}
			loaditemsData({
				productNumber: recordData.productNumber,
				checkType: formData.value.checkType
			})
		}
	}

	// 加载表格数据
	const loaditemsData = async (parameter) => {
		try {
			const data = await qualityManagmentInspectionItemApi.qualityManagmentInspectionItemPage(Object.assign(parameter))
			return data
		} catch (error) {
			return { data: [], total: 0 }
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
		// inspectionResult: [{ required: true, message: '请选择质检结果' }]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			qualityManagmentInspectionActionApi
				.qulityManagmentInspectionActionGenerateTask(formDataParam)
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
	.custom-card {
		margin-bottom: 16px;

		:deep(.ant-card-head) {
			cursor: pointer;
			background-color: #fafafa;
			border-radius: 4px;

			&:hover {
				background-color: #f0f0f0;
			}
		}

		.card-title {
			display: flex;
			align-items: center;
			gap: 8px;
			font-weight: 500;

			.anticon {
				font-size: 12px;
				transition: transform 0.3s;
			}
		}
	}
</style>
