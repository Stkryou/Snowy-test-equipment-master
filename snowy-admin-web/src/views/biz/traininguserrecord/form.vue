<template>
	<xn-form-container
		:title="formData.id ? '补考培训记录' : '增加用户培训记录'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="用户：" name="userId">
						<a-select v-model:value="formData.userId" placeholder="请选择用户" :disabled="formData.id? true : false">
							<a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{
								item.name
							}}</a-select-option>
						</a-select>
						<!-- <a-input v-model:value="formData.userId" placeholder="请输入用户Id" allow-clear /> -->
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="计划：" name="schemeId">
                        <a-select v-model:value="formData.schemeId" placeholder="请选择计划" :disabled="formData.id? true : false">
                            <a-select-option v-for="item in trainingSchemeList" :key="item.id" :value="item.id">
                                {{
                                item.schemeName
                            }}</a-select-option>    
                        </a-select>

					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="分数：" name="scores">
						<a-input v-model:value="formData.scores" :min="0" :precision="2" placeholder="请输入分数" allow-clear :disabled="formData.id? true : false" style="width: 100%;"/>
					</a-form-item>
				</a-col>
				<!-- <a-col :span="12">
					<a-form-item label="是否通过：" name="result">
						<a-select v-model:value="formData.result" placeholder="请选择是否通过">
							<a-select-option :value="1">通过</a-select-option>
							<a-select-option :value="0">不通过</a-select-option>
						</a-select>
					</a-form-item>
				</a-col> -->
			
				<a-col :span="12" >
					<a-form-item label="审核员：" name="auditor">
						<a-select v-model:value="formData.auditor" placeholder="请选择审核员" :disabled="formData.id? true : false">
							<a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{
								item.name
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
                	<a-col :span="12" v-if="formData.id">
					<a-form-item label="重考分数：" name="makeUpScores">
						<a-input-number v-model:value="formData.makeUpScores" :min="0" :precision="2" placeholder="请输入重考分数" allow-clear  style="width: 100%;"/>
					</a-form-item>
				</a-col>
				<a-col :span="12"  v-if="formData.id">
					<a-form-item label="补考结果：" name="makeUpResult">
						<a-input v-model:value="formData.makeUpResult" placeholder="请输入补考结果" allow-clear />
					</a-form-item>
				</a-col>
				<!-- <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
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

<script setup name="bizTrainingUserRecordForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	// 获取用户列表
	import bizUserApi from '@/api/biz/bizUserApi'
    import bizTrainingSchemeApi from '@/api/biz/bizTrainingSchemeApi'
	import bizTrainingUserRecordApi from '@/api/biz/bizTrainingUserRecordApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
     const userList = ref([])
	const getUserList = () => {
		bizUserApi.userSelector().then((res) => {
			userList.value = res.records
		})
	}
   
        const trainingSchemeList = ref([])
    const getTrainingSchemeList = () => {
		bizTrainingSchemeApi.bizTrainingSchemeList().then((res) => {
			trainingSchemeList.value = res
		})
	}


	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
		}
		getUserList()
        getTrainingSchemeList()
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 默认要校验的
	const formRules = {
		userId: [required('请选择用户')],
		schemeId: [required('请选择计划')],
		scores: [required('请输入分数')],
		result: [required('请选择是否通过')],
		// makeUpScores: [required('请输入重考分数')],
		// makeUpResult: [required('请输入补考结果')],
		remark: [required('请选择审核员')]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizTrainingUserRecordApi
				.bizTrainingUserRecordSubmitForm(formDataParam, formDataParam.id)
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
