<template>
	<xn-form-container :title="'生成检查任务'" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" layout="horizontal">
			<a-card class="custom-card">
				<template #title>
					<span class="card-title">基本信息</span>
				</template>
				<a-row :gutter="16">
					<a-col :span="12">
						<a-form-item label="质检类型" name="checkType">
							<a-input v-model:value="formData.checkType" disabled />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="生产工单" name="taskCode">
							<a-input v-model:value="formData.taskCode" disabled />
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
					<!-- <a-col :span="12">
						<a-form-item label="质检结果" name="inspectionResult">
							<a-select v-model:value="formData.inspectionResult" placeholder="请选择质检结果">
								<a-select-option value="qualified">合格</a-select-option>
								<a-select-option value="unqualified">不合格</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="24">
						<a-form-item label="质检备注" name="inspectionRemark">
							<a-input v-model:value="formData.inspectionRemark" placeholder="请输入质检备注" :rows="4" />
						</a-form-item>
					</a-col> -->
				</a-row>
			</a-card>
			<a-card class="custom-card">
				<template #title>
					<span class="card-title">质检项</span>
				</template>
				<s-table
					:ref="tableRefShow ? 'tableRef' : 'tableRefZj'"
					:columns="columns"
					:data="loaditemsData"
					:alert="!tableRefShow && tableOptions.alert.show"
					bordered
					:row-key="(record) => record.id"
					:scroll="{ x: 1500 }"
					:row-selection="!tableRefShow ? tableOptions.rowSelection : undefined"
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
	import { message } from 'ant-design-vue'
	import { useRouter } from 'vue-router'
	import qualityManagmentInspectionActionApi from '@/api/qms/qualityManagmentInspectionActionApi'
	import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'

	const emit = defineEmits(['successful'])
	const formRef = ref()
	const open = ref(false)
	const formData = ref({})
	const submitLoading = ref(false)
	const selectedRowKeys = ref([])
	const tableLoaded = ref(false)
	const router = useRouter()

	const tableRefShow = computed(() => formData.value?.checkType !== '自检')

	const columns = [
		{ title: '产品编码', dataIndex: 'productNumber', align: 'center', fixed: 'left' },
		{ title: '产品名称', dataIndex: 'productName', align: 'center', fixed: 'left' },
		{ title: '规格型号', dataIndex: 'productSpecification', align: 'center', fixed: 'left' },
		{ title: '工序名称', dataIndex: 'processName', align: 'center' },
		{ title: '质检计划', dataIndex: 'inspectionName', align: 'center' },
		{ title: '质检项目', dataIndex: 'projectName', align: 'center' },
		{ title: '标准值', dataIndex: 'targetValue', align: 'center' },
		{ title: '上控制限', dataIndex: 'limitUp', align: 'center' },
		{ title: '下控制限', dataIndex: 'limitDown', align: 'center' },
		{ title: '单位', dataIndex: 'abbreviation', align: 'center' },
		{ title: '判定结果', dataIndex: 'judgmentResult', align: 'center' },
		{ title: '图片是否上传', dataIndex: 'isImageUpload', align: 'center' },
		{ title: '检测工具', dataIndex: 'checkTool', align: 'center' }
	]

	const tableOptions = {
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = []
			}
		},
		rowSelection: {
			selectedRowKeys,
			onChange: (selectedRowKey) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}

	const loaditemsData = async (parameter) => {
		try {
			if (!formData.value?.productNumber) {
				message.warning('请选择生产任务')
				return { data: [], total: 0 }
			}

			tableLoaded.value = false
			const result = await qualityManagmentInspectionItemApi.qualityManagmentInspectionItemPage({
				...parameter,
				productNumber: formData.value.productNumber,
				modelId: formData.value.modelId,
				checkType: formData.value.checkType
			})

			if (!result?.records?.length) {
				router.push({
					path: '/qms/qualitymanagementinspectiondefmodel'
				})

				message.warning('当前产品暂无质检项数据,请先导入质检项！')
				open.value = false
				return { data: [], total: 0 }
			}

			return result
		} catch (error) {
			message.error(`加载质检项数据失败: ${error.message || '未知错误'}`)
			return { data: [], total: 0 }
		} finally {
			tableLoaded.value = true
		}
	}

	const onOpen = async (record, checkType) => {
		open.value = true
		tableLoaded.value = false
		if (record) {
			formData.value = {
				...cloneDeep(record),
				checkType
			}
			await nextTick()
		}
	}

	const onClose = () => {
		formRef.value?.resetFields()
		formData.value = {}
		open.value = false
	}

	const onSubmit = async () => {
		try {
			await formRef.value.validate()
			submitLoading.value = true

			// 根据质检类型判断提交参数
			const submitData = cloneDeep(formData.value)
			if (submitData.checkType === '自检') {
				if (selectedRowKeys.value.length === 0) {
					message.warning('自检时必须选择至少一项质检项')
					return
				}
				submitData.selectedRowKeys = selectedRowKeys.value
			}

			await qualityManagmentInspectionActionApi.qulityManagmentInspectionActionGenerateTask(submitData)
			onClose()
			emit('successful')
		} finally {
			submitLoading.value = false
		}
	}

	defineExpose({ onOpen })
</script>

<style lang="less" scoped>
	.custom-card {
		margin-bottom: 16px;

		:deep(.ant-card-head) {
			cursor: pointer;
			background-color: #fafafa;
			border-radius: 4px;
			transition: background-color 0.3s;

			&:hover {
				background-color: #f0f0f0;
			}
		}

		.card-title {
			display: flex;
			align-items: center;
			gap: 8px;
			font-weight: 500;
		}
	}
</style>
