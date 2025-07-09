<template>
	<xn-form-container title="选择" :width="600" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-form
			ref="formRef"
			:model="formData"
			:rules="formRules"
			layout="horizontal"
			:label-col="{ style: 'width:100px' }"
		>
			<a-row :gutter="16">
				<a-col :span="24">
					<a-form-item label="选择物料" name="materialId">
						<a-select v-model:value="formData.materialId" placeholder="请选择" allow-clear @change="changeMaterial">
							<a-select-option v-for="item in esopList" :key="item.id" :value="item.id">
								{{ item.materialName }}
							</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="工艺路线" name="flowCode" v-if="formData.materialId">
						<a-radio-group v-model:value="formData.flowCode" @change="changeFlow">
							<a-radio-button :value="item.flowCode" v-for="(item, index) in processList">{{
								item.flowName
							}}</a-radio-button>
						</a-radio-group>
						<!-- <a-input v-model:value="formData.processName" placeholder="请输入工序名称" allow-clear /> -->
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="当前工序" name="flowChatId" v-if="formData.flowCode">
						<a-radio-group v-model:value="formData.flowChatId">
							<a-radio-button
								v-for="(item, inde) in flowList"
								:value="item.flowChartId"
								@click="changeFlowChatId(item.id)"
								>{{ item.processCode }}</a-radio-button
							>
						</a-radio-group>
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">获取ESOP</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizMesProcessForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizMesProcessApi from '@/api/mes/bizMesProcessFlowApi'
	import bizMaterialInfoApi from '@/api/mes/materialInfoApi'
	import bizMesProcessDetailApi from '@/api/mes/bizMesProcessDetailApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// const radioStyle = reactive({
	//   display: 'flex',
	//   height: '30px',
	//   lineHeight: '30px',
	// });
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const esopList = ref([])
	const processList = ref([])
	const flowList = ref([])
	const processId = ref('')
	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
		}
		getEsopList()
	}

	const getEsopList = async () => {
		const data = await bizMaterialInfoApi.materialInfoList()
		esopList.value = data
		// formData.value.materialId = data[0].id;
		if (formData.value.materialId) {
			changeMaterial(formData.value.materialId)
		}
	}

	// 获取工艺流程
	const changeMaterial = () => {
		materialProcess(formData.value.materialId)
	}

	// 获取工序
	const changeFlow = (data) => {
		console.log(data)
		// processId.value = data.id;
		getFlowCode(data.target.value)
	}

	// 获取工序id
	const changeFlowChatId = (id) => {
		processId.value = id
	}

	const materialProcess = async (item) => {
		try {
			const data = await bizMesProcessApi.bizMesProcessFlowList({ materialId: item })
			processList.value = data
		} catch (e) {
			console.log(e)
		}
	}

	const getFlowCode = async (item) => {
		try {
			const data = await bizMesProcessDetailApi.getProcessFlowDetailList({ flowCode: item })
			flowList.value = data
		} catch (e) {
			console.log(e)
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		// formData.value = {}
		formData.value.materialId = ''
		formData.value.flowCode = ''
		formData.value.flowChatId = ''
		processList.value = []
		flowList.value = []
		esopList.value = []
		open.value = false
	}
	// 默认要校验的
	const formRules = {
		materialId: [{ required: true, message: '请选择物料', trigger: 'change' }],
		flowCode: [{ required: true, message: '请选择工艺路线', trigger: 'change' }],
		flowChatId: [{ required: true, message: '请选择当前工序', trigger: 'change' }]
	}

	// 验证并提交数据
	// 修改onSubmit方法以支持多SOP
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			console.log(formDataParam, 'params')
			bizMesProcessDetailApi
				.getEsop({ flowChatId: formData.value.flowChatId, processId: processId.value })
				.then((data) => {
					onClose()
					// 传递所有SOP文件数据
					emit('successful', Array.isArray(data) ? data : [data])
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
