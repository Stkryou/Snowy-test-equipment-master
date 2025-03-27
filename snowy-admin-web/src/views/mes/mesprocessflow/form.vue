<template>
	<xn-form-container
		:title="formData.id ? '编辑工艺流程' : '增加工艺流程'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{style:'width:100px'}">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="工艺流程编码：" name="flowCode">
						<a-input v-model:value="formData.flowCode" placeholder="系统自动生成" allow-clear readonly />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="工艺流程名称：" name="flowName">
						<a-input v-model:value="formData.flowName" placeholder="请输入工艺流程名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="选择物料" name="materialId">
						<!-- <a-radio-group v-model:value="formData.materialId"> -->
							<!-- <a-radio :value="1">是</a-radio> -->
							<!-- <a-radio :value="0">否</a-radio> -->
						<!-- </a-radio-group> -->
						 <a-select v-model:value="formData.materialId">
							<a-select-option
								v-for="item in materialList"
								:value="item.id"
							>{{ item.materialName }}</a-select-option>
						 </a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="是否启用" name="enabled">
						<!-- <a-radio-group v-model:value="formData.enabled">
							<a-radio :value="1">是</a-radio>
							<a-radio :value="0">否</a-radio>
						</a-radio-group> -->
						<a-switch v-model:checked="formData.enabled" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="生产类别" name="produceCategory">
						<a-select v-model:value="formData.produceCategory" placeholder="请选择生产类别">
							<a-select-option
								v-for="item in productionTypeOptions"
								:key="item.value"
								:value="item.label"
							></a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="工艺类型" name="processType">
						<a-select v-model:value="formData.processType" placeholder="请选择工艺类型">
							<a-select-option
								v-for="item in technologyTypeOptions"
								:key="item.value"
								:value="item.label"
							></a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				
				<a-col :span="24">
					<a-form-item label="流程描述" name="description">
						<a-textarea v-model:value="formData.description" placeholder="请输入流程描述" allow-clear />
					</a-form-item>
				</a-col>

				
				<!-- <a-col :span="24">
					<a-form-item label="备注" name="notes">
						<a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear :row="4" />
					</a-form-item>
				</a-col> -->
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizMesProcessFlowForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import tool from '@/utils/tool'
	import bizMesProcessFlowApi from '@/api/mes/bizMesProcessFlowApi'
	import materialInfoApi from '@/api/mes/materialInfoApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const productionTypeOptions = ref([])
	const technologyTypeOptions = ref([])
	const materialList = ref([])
	// 打开抽屉
	const onOpen = (record) => {
		productionTypeOptions.value = tool.dictList('PRODUCTION_TYPE')
		technologyTypeOptions.value = tool.dictList('TECHNOLOGY_TYPE')
		open.value = true
		formData.value.enabled = true
		getmaterialList();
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

	// 获取物料列表
	const getmaterialList = ()=>{
		materialInfoApi.materialInfoList().then(res=>{
			console.log(res)
			materialList.value = res;
		})
	}
	// 默认要校验的
	const formRules = {
		flowName: [required('请输入工艺流程名称')],
		produceCategory: [required('请选择生产类别')],
		processType: [required('请选择工艺类型')],
		enabled: [required('请选择是否启用')],
		materialId:[required('请选择物料')]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizMesProcessFlowApi
				.bizMesProcessFlowSubmitForm(formDataParam, formDataParam.id)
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
