<template>
	<xn-form-container :title="formData.id ? '编辑质检IPQC执行' : '增加质检IPQC执行'" :width="700" v-model:open="open"
		:destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="选择模版" name="modelId">
						<a-select v-model:value="formData.modelId" placeholder="请输入选择模版" show-search :filter-option="false"
							:loading="loading" @focus="getIPQSModel" @change="handleModelChange">
							<a-select-option v-for="item in modelList" :key="item.id" :value="item.id">
								{{ item.name }}
							</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
			</a-row>
			<a-row>
				<a-col :span="12">
					<a-form-item label="巡检名称：" name="patrolName">
						<a-input v-model:value="formData.patrolName" placeholder="请输入巡检名称" allow-clear />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row>
				<a-col :span="24">
					<a-form-item label="巡检内容：" name="content">
						<a-textarea v-model:value="formData.content" placeholder="请输入模版内容" allow-clear :rows="10"
							style="font-family: monospace; font-size: 14px; width: 100%;" />
					</a-form-item>
				</a-col>
			</a-row>
			<a-row>
				<a-col :span="12">
					<a-form-item label="巡检员：" name="patrolInspector">
						<a-input v-model:value="formData.patrolInspector" placeholder="请输入巡检员" allow-clear />
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="qualityIpqcActionForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import qualityIpqcActionApi from '@/api/qms/qualityIpqcActionApi'
import qualityIpqcModelApi from '@/api/qms/qualityIpqcModelApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
// 模板列表数据
const modelList = ref([]);
// 加载状态
const loading = ref(false);

// 打开抽屉
const onOpen = (record) => {
	open.value = true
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
// 默认要校验的
const formRules = {
}
// 验证并提交数据
const onSubmit = () => {
	formRef.value.validate().then(() => {
		submitLoading.value = true
		const formDataParam = cloneDeep(formData.value)
		qualityIpqcActionApi
			.qualityIpqcActionSubmitForm(formDataParam, formDataParam.id)
			.then(() => {
				onClose()
				emit('successful')
			})
			.finally(() => {
				submitLoading.value = false
			})
	})
}
// 后端API请求
const getIPQSModel = () => {
	if (loading.value) return;

	loading.value = true;

	qualityIpqcModelApi.qualityIpqsModelList()
		.then((data) => {
			console.log('API 响应:', data);
			// 处理直接返回数组的情况
			if (Array.isArray(data)) {
				modelList.value = data;
			}
			else {
				console.warn('API返回的数据结构不符合预期，未找到数组');
				modelList.value = [];
			}
		})
		.catch((error) => {
			console.error('获取模板列表失败:', error);
			modelList.value = [];
			message.error('获取模板列表失败，请稍后重试');
		})
		.finally(() => {
			loading.value = false;
			console.log('获取模板列表完成，loading 状态:', loading.value);
		});
};
// 处理模板选择变化
const handleModelChange = (modelId) => {
	if (!modelId) return;

	// 1. 查找选中的模板
	const selectedModel = modelList.value.find(item => item.id === modelId);
	if (!selectedModel) return;

	// 2. 设置巡检名称为"模板名称+YYYY-MM-DD"
	const today = new Date();
	const dateString = `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, '0')}-${String(today.getDate()).padStart(2, '0')}`;
	if (formData.value.patrolName == null) {
		formData.value.patrolName = `${selectedModel.name} ${dateString}`;
	}
	// 3. 设置巡检内容为模板内容
	formData.value.content = selectedModel.content;
};
// 抛出函数
defineExpose({
	onOpen
})
</script>
