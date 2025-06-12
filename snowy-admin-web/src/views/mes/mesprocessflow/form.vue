<template>
	<xn-form-container :title="formData.id ? '编辑工艺流程' : '增加工艺流程'" :width="900" v-model:open="open" :destroy-on-close="true"
		@close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
			:label-col="{ style: 'width:100px' }">
			<a-row :gutter="24">
				<div>
					<text> 工艺编码生成：</text>
					<a-col :span="24">
						<a-form-item label="选择公司" name="company">
							<a-select v-model:value="formData.company" placeholder="请选择公司" show-search
								:filter-option="false" :loading="loading" @focus="handleCompanyChange"
								style="width: 400px"
								:dropdown-style="{ width: '400px', maxHeight: '300px', overflowY: 'scroll' }">
								<a-select-option v-for="company in companyList" :key="company.dictValue"
									:value="company.dictValue">
									{{ company.dictLabel }}
								</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="24">
						<a-form-item label="选择部门" name="division">
							<a-select v-model:value="formData.division" placeholder="请选择部门" show-search
								:filter-option="false" :loading="loading" @focus="handleDivisionChange"
								style="width: 400px"
								:dropdown-style="{ width: '400px', maxHeight: '300px', overflowY: '' }">
								<a-select-option v-for="division in divisionList" :key="division.dictValue"
									:value="division.dictValue">
									{{ division.dictLabel }}
								</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="24">
						<a-form-item label="选择工序" name="operation">
							<a-select v-model:value="formData.operation" placeholder="请选择工序" show-search
								:filter-option="false" :loading="loading" @focus="handleOperationChange"
								style="width: 400px"
								:dropdown-style="{ width: '400px', maxHeight: '300px', overflowY: 'scroll' }"
								:getPopupContainer="trigger => trigger.parentNode">
								<a-select-option v-for="operation in operationList" :key="operation.dictValue"
									:value="operation.dictValue">
									{{ operation.dictLabel }}
								</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
				</div>
			</a-row>
			<a-row>
				<!-- <a-col :span="12">
					<a-form-item label="工艺流程编码：" name="flowCode">
						<a-input v-model:value="formData.flowCode" placeholder="系统自动生成" allow-clear readonly />
					</a-form-item>
				</a-col> -->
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
							<a-select-option v-for="item in materialList" :value="item.id">{{ item.materialName
							}}</a-select-option>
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
							<a-select-option v-for="item in productionTypeOptions" :key="item.value"
								:value="item.label"></a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="工艺类型" name="processType">
						<a-select v-model:value="formData.processType" placeholder="请选择工艺类型">
							<a-select-option v-for="item in technologyTypeOptions" :key="item.value"
								:value="item.label"></a-select-option>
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
import dictApi from '@/api/dev/dictApi'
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
// 加载状态
const loading = ref(false);
//公司
const companyList = ref(null)
//部门
const divisionList = ref(null)
//工序
const operationList = ref(null)

//尝试缓存
const saveFormData = () => {
  localStorage.setItem('lastProcessFlowForm', JSON.stringify(formData.value))
}

const loadFormData = () => {
  const savedData = localStorage.getItem('lastProcessFlowForm')
  if (savedData) {
    formData.value = JSON.parse(savedData)
  }
}
// 打开抽屉
const onOpen = (record) => {
	loadFormData()  //先尝试加载缓存
	productionTypeOptions.value = tool.dictList('PRODUCTION_TYPE')
	technologyTypeOptions.value = tool.dictList('TECHNOLOGY_TYPE')
	open.value = true
	if(!formData.value){
		formData.value.company = null
		formData.value.division = null
		formData.value.operation = null
	}
	formData.value.enabled = true
	getmaterialList();
	if (record) {
		let recordData = cloneDeep(record)
		formData.value = Object.assign({}, recordData)// 如果有传入新数据，覆盖缓存
		formData.value = Object.assign({}, recordData) // 如果有传入新数据，覆盖缓存

        // 解析 flowCode 并赋值
        if (recordData.flowCode) {
            const parts = recordData.flowCode.split('-') // 按 '-' 分割字符串
            if (parts.length >= 4) { // 确保至少有 4 部分（YG-ES-SOP-01002）
                formData.value.company = parts[0] // YG
                formData.value.division = parts[1] // ES
                const operationPart = parts[3] // 01002
				formData.value.operation = operationPart.substring(0, operationPart.length - 3) // 取前两位（01）
            }
        }
	}
}
// 关闭抽屉
const onClose = () => {
	const { company, division, operation } = formData.value
	formRef.value.resetFields()
	formData.value = { company, division, operation } // 只保留这些字段
	saveFormData()
	// formData.value = {}
	open.value = false
}

// 获取物料列表
const getmaterialList = () => {
	materialInfoApi.materialInfoList().then(res => {
		console.log(res)
		materialList.value = res;
	})
}
// 默认要校验的
const formRules = {
	company: [required('请选择公司')],
	division: [required('请选择部门')],
	operation: [required('请选择工序')],
	flowName: [required('请输入工艺流程名称')],
	produceCategory: [required('请选择生产类别')],
	processType: [required('请选择工艺类型')],
	enabled: [required('请选择是否启用')],
	materialId: [required('请选择物料')]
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
const handleCompanyChange = () => {
	if (loading.value) return;

	loading.value = true;
	const params = {
		dictLabel: '公司',
		category: 'BIZ',
	}
	dictApi.dictListByLabel(params).then(res => {
		console.log('公司数据:', res); // 处理返回结果
		companyList.value = res;
		// 这里可以更新部门列表或其他逻辑
	}).catch(err => {
		console.error('获取公司数据失败:', err);
	}).finally(() => {
		loading.value = false;
	});
}
// 部门选择变化
const handleDivisionChange = () => {
	if (loading.value) return;

	loading.value = true;
	const params = {
		dictLabel: '部门',
		category: 'BIZ',
	}
	dictApi.dictListByLabel(params).then(res => {
		console.log('部门数据:', res); // 处理返回结果
		divisionList.value = res;
		// 这里可以更新部门列表或其他逻辑
	}).catch(err => {
		console.error('获取部门数据失败:', err);
	}).finally(() => {
		loading.value = false;
	});
};

// 工序选择变化
const handleOperationChange = () => {
	if (loading.value) return;

	loading.value = true;
	const params = {
		dictLabel: '工序',
		category: 'BIZ',
	}
	dictApi.dictListByLabel(params).then(res => {
		console.log('工序数据:', res); // 处理返回结果
		operationList.value = res;
		// 这里可以更新部门列表或其他逻辑
	}).catch(err => {
		console.error('获取工序数据失败:', err);
	}).finally(() => {
		loading.value = false;
	});
};
// 抛出函数
defineExpose({
	onOpen
})
</script>
