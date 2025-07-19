<template>
	<xn-form-container
		:title="formData.id ? '编辑人事管理_人事档案' : '增加人事管理_人事档案'"
		:width="900"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form
			ref="formRef"
			:model="formData"
			:rules="formRules"
			layout="horizontal"
			:label-col="{ span: 7 }"
			:wrapper-col="{ span: 17 }"
			@finish="handleSubmit"
		>
			<a-tabs v-model:activeKey="activeTab">
				<!-- 基本信息 -->
				<a-tab-pane key="basic" tab="基本信息">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="姓名：" name="name">
								<a-input v-model:value="formData.name" placeholder="请输入姓名" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="性别：" name="sex">
								<a-select v-model:value="formData.sex" placeholder="请选择性别" allow-clear>
									<a-select-option value="男">男</a-select-option>
									<a-select-option value="女">女</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="手机号：" name="phone">
								<a-input v-model:value="formData.phone" placeholder="请输入手机号" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="身份证号：" name="idNumber">
								<a-input v-model:value="formData.idNumber" placeholder="请输入身份证号" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="民族：" name="nationality">
								<a-input v-model:value="formData.nationality" placeholder="请输入民族" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="政治面貌：" name="membership">
								<a-select v-model:value="formData.membership" placeholder="请选择政治面貌" allow-clear>
									<a-select-option value="群众">群众</a-select-option>
									<a-select-option value="共青团员">共青团员</a-select-option>
									<a-select-option value="中共党员">中共党员</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="婚姻状况：" name="marryState">
								<a-select v-model:value="formData.marryState" placeholder="请选择婚姻状况" allow-clear>
									<a-select-option value="未婚">未婚</a-select-option>
									<a-select-option value="已婚">已婚</a-select-option>
									<a-select-option value="离异">离异</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="16">
							<a-form-item label="家庭住址：" name="address">
								<a-input v-model:value="formData.address" placeholder="请输入家庭住址" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>

				<!-- 紧急联系人 -->
				<a-tab-pane key="emergency" tab="紧急联系人">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="紧急联系人：" name="emergencyContactPerson">
								<a-input v-model:value="formData.emergencyContactPerson" placeholder="请输入紧急联系人" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="联系人关系：" name="emergencyContactRelation">
								<a-select v-model:value="formData.emergencyContactRelation" placeholder="请选择关系" allow-clear>
									<a-select-option value="父母">父母</a-select-option>
									<a-select-option value="配偶">配偶</a-select-option>
									<a-select-option value="子女">子女</a-select-option>
									<a-select-option value="其他">其他</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="联系人电话：" name="emergencyContactPhoen">
								<a-input
									v-model:value="formData.emergencyContactPhoen"
									placeholder="请输入紧急联系人电话"
									allow-clear
								/>
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>

				<!-- 教育信息 -->
				<a-tab-pane key="education" tab="教育信息">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="学历：" name="education">
								<a-select v-model:value="formData.education" placeholder="请选择学历" allow-clear>
									<a-select-option value="高中">高中</a-select-option>
									<a-select-option value="大专">大专</a-select-option>
									<a-select-option value="本科">本科</a-select-option>
									<a-select-option value="硕士">硕士</a-select-option>
									<a-select-option value="博士">博士</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="毕业院校：" name="college">
								<a-input v-model:value="formData.college" placeholder="请输入毕业院校" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="专业：" name="major">
								<a-input v-model:value="formData.major" placeholder="请输入专业" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>

				<!-- 工作信息 -->
				<a-tab-pane key="work" tab="工作信息">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="员工编号：" name="empNo">
								<a-input v-model:value="formData.empNo" placeholder="请输入员工编号" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="员工类型：" name="type">
								<a-select v-model:value="formData.type" placeholder="请选择员工类型" allow-clear>
									<a-select-option value="全职">全职</a-select-option>
									<a-select-option value="兼职">兼职</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="员工状态：" name="status">
								<a-select v-model:value="formData.status" placeholder="请选择员工状态" allow-clear>
									<a-select-option value="正式">正式</a-select-option>
									<a-select-option value="实习">实习</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="入职时间：" name="startDate">
								<a-date-picker
									v-model:value="formData.startDate"
									value-format="YYYY-MM-DD HH:mm:ss"
									show-time
									placeholder="请选择入职时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="邮箱地址：" name="email">
								<a-input v-model:value="formData.email" placeholder="请输入邮箱地址" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>

				<!-- 合同信息 -->
				<a-tab-pane key="contract" tab="合同信息">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="合同类型：" name="contractType">
								<a-select v-model:value="formData.contractType" placeholder="请选择合同类型" allow-clear>
									<a-select-option value="固定期限">固定期限</a-select-option>
									<a-select-option value="无固定期限">无固定期限</a-select-option>
									<a-select-option value="实习协议">实习协议</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item
								label="合同生效时间："
								name="contractStartTime"
								:label-col="{ span: 8 }"
								:wrapper-col="{ span: 16 }"
							>
								<a-date-picker
									v-model:value="formData.contractStartTime"
									value-format="YYYY-MM-DD"
									placeholder="请选择合同生效时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item
								label="合同结束时间："
								name="contractEndTime"
								:label-col="{ span: 8 }"
								:wrapper-col="{ span: 16 }"
							>
								<a-date-picker
									v-model:value="formData.contractEndTime"
									value-format="YYYY-MM-DD"
									placeholder="请选择合同结束时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>

				<!-- 银行信息 -->
				<a-tab-pane key="bank" tab="银行信息">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="银行卡号：" name="bankCard">
								<a-input v-model:value="formData.bankCard" placeholder="请输入银行卡号" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="开户行：" name="bankAddress">
								<a-input v-model:value="formData.bankAddress" placeholder="请输入开户行" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>

				<!-- 附件信息 -->
				<a-tab-pane key="attachments" tab="附件信息">
					<a-row :gutter="16">
						<a-col :span="8">
							<a-form-item label="身份证附件：" name="idCard">
								<a-upload
									v-model:file-list="idCardFileList"
									:action="uploadUrl"
									:before-upload="beforeUpload"
									@change="handleIdCardChange"
								>
									<a-button> <upload-outlined /> 上传文件 </a-button>
								</a-upload>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="学历证明：" name="degreeFile">
								<a-upload
									v-model:file-list="degreeFileList"
									:action="uploadUrl"
									:before-upload="beforeUpload"
									@change="handleDegreeFileChange"
								>
									<a-button> <upload-outlined /> 上传文件 </a-button>
								</a-upload>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="简历附件：" name="certificate">
								<a-upload
									v-model:file-list="certificateFileList"
									:action="uploadUrl"
									:before-upload="beforeUpload"
									@change="handleCertificateChange"
								>
									<a-button> <upload-outlined /> 上传文件 </a-button>
								</a-upload>
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>
			</a-tabs>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="handleSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="humanresourceRecordForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import humanresourceRecordApi from '@/api/biz/humanresourceRecordApi'
	import { UploadOutlined } from '@ant-design/icons-vue'
	import { message } from 'ant-design-vue'

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const activeTab = ref('basic')

	// 文件上传相关
	const uploadUrl = '/api/upload' // 替换为实际的上传接口
	const idCardFileList = ref([])
	const degreeFileList = ref([])
	const certificateFileList = ref([])

	const beforeUpload = (file) => {
		const isLt10M = file.size / 1024 / 1024 < 10
		if (!isLt10M) {
			message.error('文件大小不能超过10MB!')
		}
		return isLt10M
	}

	const handleIdCardChange = (info) => {
		if (info.file.status === 'done') {
			formData.value.idCard = info.file.response.url
			message.success('身份证附件上传成功')
		}
	}

	const handleDegreeFileChange = (info) => {
		if (info.file.status === 'done') {
			formData.value.degreeFile = info.file.response.url
			message.success('学历证明上传成功')
		}
	}

	const handleCertificateChange = (info) => {
		if (info.file.status === 'done') {
			formData.value.certificate = info.file.response.url
			message.success('简历附件上传成功')
		}
	}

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
		activeTab.value = 'basic'
	}

	// 表单验证规则
	const formRules = {
		name: [{ required: true, message: '请输入姓名' }],
		sex: [{ required: true, message: '请选择性别' }],
		phone: [{ required: true, message: '请输入手机号' }],
		idNumber: [{ required: true, message: '请输入身份证号' }]
	}

	// 处理表单提交
	const handleSubmit = () => {
		formRef.value
			.validateFields()
			.then((values) => {
				submitLoading.value = true
				const formDataParam = {
					...cloneDeep(values),
					id: formData.value.id
				}
				humanresourceRecordApi
					.humanresourceRecordSubmitForm(formDataParam, formDataParam.id)
					.then(() => {
						onClose()
						emit('successful')
					})
					.finally(() => {
						submitLoading.value = false
					})
			})
			.catch((errorInfo) => {
				// 获取第一个错误的字段名
				const firstErrorField = errorInfo.errorFields[0]?.name[0]
				if (firstErrorField) {
					// 根据字段名确定应该跳转到哪个标签页
					const fieldToTabMap = {
						name: 'basic',
						sex: 'basic',
						phone: 'basic',
						idNumber: 'basic',
						empNo: 'work'
					}
					const targetTab = fieldToTabMap[firstErrorField]
					if (targetTab) {
						activeTab.value = targetTab
					}
				}
			})
	}

	// 抛出函数
	defineExpose({
		onOpen
	})
</script>

<style scoped>
	.ant-upload-list {
		max-width: 300px;
	}
</style>
