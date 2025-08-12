<template>
	<xn-form-container
		:title="formData.id ? '编辑售后管理-合同订单' : '增加售后管理-合同订单'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="客户id：" name="customerId">
					<a-input v-model:value="formData.customerId" placeholder="请输入客户id" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同标题：" name="contractTitle">
						<a-input v-model:value="formData.contractTitle" placeholder="请输入合同标题" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同编号：" name="contractCode">
						<a-select
              v-model:value="formData.contractCode"
              placeholder="请选择合同编号"
              show-search
              option-filter-prop="label"
              :loading="contractLoading"
              :options="contractOptions"
              @focus="loadContracts"
            ></a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同金额：" name="contractMoney">
						<a-input v-model:value="formData.contractMoney" placeholder="请输入合同金额" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="产品型号：" name="productModel">
						<a-input v-model:value="formData.productModel" placeholder="请输入产品型号" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="序列号：" name="sn">
						<a-input v-model:value="formData.sn" placeholder="请输入序列号" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同签订日期：" name="signingDate">
						<a-date-picker
							v-model:value="formData.signingDate"
							value-format="YYYY-MM-DD HH:mm:ss"
							show-time
							placeholder="请选择合同签订日期"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="内部负责人：" name="internalManager">
						<a-input v-model:value="formData.internalManager" placeholder="请输入内部负责人" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="扩展信息：" name="extJson">
						<a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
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

<script setup name="bizAfterSalesTicketForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import bizAfterSalesTicketApi from '@/api/aftersalesticket/bizAfterSalesTicketApi'
    import crmContractApi from '@/api/crm/crmContractApi'

// 合同编号下拉框相关
const contractOptions = ref([])
const contractLoading = ref(false)
// 加载合同编号列表
const loadContracts = async () => {
  try {
    contractLoading.value = true;
    const response = await crmContractApi.crmContractListName();
    console.log('API响应数据:', response); // 保留用于调试
    
    // 检查响应数据格式
    if (!response || !Array.isArray(response)) {
      throw new Error('返回数据格式不正确');
    }
    
    // 使用正确的字段名: contractNumber 和 contractName
    contractOptions.value = response.map(item => ({
      value: item.contractNumber,  // 使用contractNumber作为值
      label: `${item.contractName || '无标题'}` // 使用contractName作为显示名称
    }));
    
  } catch (error) {
    console.error('加载合同失败:', error);
    message.error('加载合同列表失败: ' + error.message);
  } finally {
    contractLoading.value = false;
  }
}
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
        loadContracts(); // 提前加载
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
		// 编辑模式下，如果已有合同编号，确保它在选项中
    if (recordData.contractCode && contractOptions.value.length === 0) {
      loadContracts()
    }
        }
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 默认要校验的
	const formRules = {contractCode: [required('请选择合同编号')]}
	// 验证并提交数据a
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizAfterSalesTicketApi
				.bizAfterSalesTicketSubmitForm(formDataParam, formDataParam.id)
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
