<template>
	<xn-form-container
		:title="formData.id ? '编辑售后工单' : '新增售后工单'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<a-col :span="12">
					<a-form-item label="合同编号" name="contractNumber">
						<a-select
							v-model:value="formData.contractNumber"
							placeholder="请选择合同编号"
							:loading="loading"
							:options="contractOptions"
							@change="handleContractChangea"
							show-search
							option-filter-prop="label"
						>
							<template v-if="!contractOptions.length">
								<a-select-option disabled>暂无合同数据</a-select-option>
							</template>
						</a-select>
					</a-form-item>
				</a-col>
				<!-- <a-col :span="12">
					<a-form-item label="合同编号" name="contractCode">
						<a-select v-model:value="formData.contractCode" placeholder="请选择合同编号" >
							<a-select-option v-for="item in customerList" :key="item.id" :value="item.id">{{
								item.contractCode
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col> -->
				<a-col :span="12">
					<a-form-item label="合同名称：" name="contractTitle">
						<a-input v-model:value="formData.contractTitle" placeholder="自动带入" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="客户名称：" name="customerName">
						<a-input v-model:value="formData.customerName" placeholder="自动带入" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同签订时间：" name="signingData">
						<a-input v-model:value="formData.signingData" placeholder="自动带入" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同开始时间：" name="startData">
						<a-input v-model:value="formData.startData" placeholder="自动带入" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同结束时间：" name="endData">
						<a-input v-model:value="formData.endData" placeholder="自动带入" disabled />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="售后问题记录：" name="salesProblem">
						<a-input v-model:value="formData.salesProblem" placeholder="请输入售后问题记录" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="影响程度：" name="incidence">
						<a-input v-model:value="formData.incidence" placeholder="请输入影响程度" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="问题时间：" name="problemTime">
						<a-date-picker
							v-model:value="formData.problemTime"
							value-format="YYYY-MM-DD HH:mm:ss"
							show-time
							placeholder="请选择问题时间"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<!-- <a-col :span="12">
					<a-form-item label="负责人：" name="responsiblePerson">
						<a-select
							v-model:value="formData.responsiblePerson"
							placeholder="请选择负责人"
							show-search
							option-filter-prop="label"
							:options="personOptions"
						></a-select>
					</a-form-item>
				</a-col> -->
				<a-col :span="12">
					<!-- <a-input v-model:value="formData.responsiblePerson" placeholder="请输入负责人" allow-clear /> -->
					<a-form-item label="负责人：" name="internalManager">
						<!-- <a-input v-model:value="formData.userId" placeholder="请输入用户ID" allow-clear /> -->
						<a-select
							v-model:value="formData.internalManager"
							placeholder="请选择班组人员"
							show-search
							optionFilterProp="label"
							@change="handleManagerChange"
						>
							<a-select-option v-for="item in userInfoList" :key="item.id" :value="item.id" :label="item.name">
								{{ item.name }}
							</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<!-- <a-form-item label="负责部门：" name="responsibleDepartment">
						<a-select
							v-model:value="formData.responsibleDepartment"
							placeholder="请选择负责部门"
							show-search
							option-filter-prop="label"
							:options="departmentOptions"
						></a-select> -->
					<a-form-item label="负责部门：" name="responsibleDepartment">
						<a-select
							v-model:value="formData.responsibleDepartment"
							placeholder="请选择部门"
							show-search
							optionFilterProp="label"
							@change="handleManagerChange"
						>
							<a-select-option v-for="item in userInfoList" :key="item.id" :value="item.id" :label="item.name">
								{{ item.orgName || '无部门' }}
							</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="服务类型：" name="serviceType">
						<a-select v-model:value="formData.serviceType" placeholder="请选择服务类型" allow-clear>
							<!-- :options="serviceTypeOptions" -->
							<a-select-option v-for="item in getserviceType" :key="item.dictValue" :value="item.dictLabel">{{
								item.dictLabel
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<!-- <a-col :span="8">
                    <a-form-item label="客户级别：" name="customLevel">
                        <a-select v-model:value="formData.customLevel" placeholder="请选择客户级别" allow-clear>
                            <a-select-option v-for="item in getCustomLevel" :key="item.dictValue"
                                :value="item.dictValue">{{
                                    item.name
                                }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col> -->
				<a-col :span="12">
					<a-form-item label="服务地点：" name="serviceLocation">
						<a-input v-model:value="formData.serviceLocation" placeholder="请输入服务地点" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="解决时间：" name="maintenanceTime">
						<a-date-picker
							v-model:value="formData.maintenanceTime"
							value-format="YYYY-MM-DD HH:mm:ss"
							show-time
							placeholder="请选择解决时间"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="解决方式：" name="resolutionWays">
						<a-input v-model:value="formData.resolutionWays" placeholder="请输入解决方式" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="客户反馈：" name="customerFeedback">
						<a-input v-model:value="formData.customerFeedback" placeholder="请输入客户反馈" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="工单结果：" name="workResult">
						<a-select v-model:value="formData.workResult" placeholder="请选择工单结果">
							<!-- :options="ticketResultOptions" -->
							<a-select-option v-for="item in getformResult" :key="item.dictValue" :value="item.dictLabel">{{
								item.dictLabel
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="售后问题分析：" name="afterSalesIssues">
						<a-textarea
							v-model:value="formData.afterSalesIssues"
							placeholder="请输入售后问题分析"
							:rows="4"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="24">
					<a-form-item label="上传附件：" name="attachments">
						<a-upload
							v-model:file-list="formData.attachments"
							:custom-request="customRequestLocal"
							:show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }"
						>
							<a-button>
								<upload-outlined></upload-outlined>
								选择文件
							</a-button>
							<template #removeIcon>
								<DeleteOutlined @click="handleClick" />
							</template>
						</a-upload>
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
	import { message } from 'ant-design-vue'
	import { UploadOutlined } from '@ant-design/icons-vue'
	import tool from '@/utils/tool'
	import fileApi from '@/api/dev/fileApi'
	import bizUserApi from '@/api/biz/bizUserApi'
	import dayjs from 'dayjs'
	//人员选择
	const userInfoList = ref([])
	const userTypeOptions = tool.dictList('CONTRACT_USER_TYPE')
	// 修改 getUsers 方法，确保数据格式正确
	const getUsers = async () => {
		try {
			const res = await bizUserApi.userSelector()
			// console.log('用户选择器原始响应:', res)
			const userData = res.data?.records || res.records || res.data || res
			if (Array.isArray(userData)) {
				userInfoList.value = userData.map((user) => ({
					...user,
					// 确保有 id 和 name 字段
					id: user.id || user.userId || user.value,
					name: user.name || user.realName || user.username || user.label,
					// 确保有 orgName 项目部字段
					orgName: user.orgName || user.departmentName || user.orgTitle || user.deptName
				}))
				// console.log('处理后的用户列表:', userInfoList.value)
			} else {
				console.error('用户数据格式错误:', userData)
				userInfoList.value = []
			}
		} catch (error) {
			console.error('加载用户列表失败:', error)
			userInfoList.value = []
		}
	}
	// 添加选择器变化事件处理
	const handleManagerChange = (value, option) => {
		if (option) {
			const selectedUser = userInfoList.value.find((user) => user.id === value)
			// console.log('选中的用户信息:', selectedUser);
			if (selectedUser) {
				// 保存部门名称
				formData.value.responsibleDepartment = selectedUser.orgName
			}
		}
	}
	//获取线索来源
	const getserviceType = tool.dictTypeList('SERVICE_TYPE') //服务类型
	const getformResult = tool.dictTypeList('WORKFORM_RESULT') //工单结果
	// 上传本地文件
	const uploadLoading = ref(false)
	const customRequestLocal = (data) => {
		uploadLoading.value = true
		const fileData = new FormData()
		fileData.append('file', data.file)
		fileApi
			.fileUploadDynamicReturnUrl(fileData)
			.then((res) => {
				data.onSuccess(res, data.file)
			})
			.catch((err) => {
				data.onError(err, err, data.file)
			})
			.finally(() => {
				uploadLoading.value = false
			})
	}
	const handleClick = (file) => {
		console.log(file, 'file')
		// fileApi.fileDelete(file.url).then(() => {
		const index = formData.value.attachments.findIndex((item) => item.url === file.url)
		formData.value.attachments.splice(index, 1)
		// })
	}
	// 负责部门下拉框选项
	const departmentOptions = ref([])
	// 合同编号下拉框相关
	const contractOptions = ref([])
	const contractLoading = ref(false)
	// 合同列表和加载状态
	const contractList = ref([])
	const loading = ref(false)
	// 加载合同列表（获取contractNumber列表数据）
	const loadContractList = async () => {
		try {
			loading.value = true
			const res = await crmContractApi.crmContractListName({})
			const rawData = res.data?.data || res.data || res
			if (!rawData) {
				throw new Error('API返回空数据')
			}
			contractOptions.value = Array.isArray(rawData)
				? rawData.map((item) => ({
						value: item.contractNumber,
						label: `${item.contractNumber}`,
						data: item
					}))
				: []
		} catch (error) {
			console.error('加载合同列表失败:', error)
		} finally {
			loading.value = false
		}
	}
	// 根据contractNumber选择后获取详情
	const handleContractChangea = async (selectedNumber) => {
		if (!selectedNumber) return
		try {
			loading.value = true
			// 调用详情API
			const response = await bizAfterSalesTicketApi.bizAfterSalesTicketData({
				contractCode: selectedNumber
			})
			// console.log('完整API响应:', response)
			// 检查response是否存在必要字段
			if (response && response.contractName) {
				// 映射API字段到表单字段
				formData.value = {
					...formData.value, // 保留原有数据
					contractNumber: selectedNumber, // 确保合同编号正确
					contractTitle: response.contractName,
					customerName: response.customerName,
					signingData: response.signingTime,
					startData: response.startTime,
					endData: response.endTime
				}
				// console.log('更新后的表单数据:', formData.value)
			} else {
				console.warn('API返回数据缺少必要字段', response)
				message.warning('获取的合同数据不完整')
			}
		} catch (error) {
			console.error('加载合同详情失败:', error)
			message.error(`加载失败: ${error.message}`)
		} finally {
			loading.value = false
		}
	}
	// 初始化加载合同列表
	onMounted(() => {
		loadContractList()
	})

	// // 上传文件前的处理
	// const beforeUpload = (file) => {
	// 	return true
	// }

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = async (record) => {
		open.value = true
		getUsers()
		// 确保合同列表已加载
		if (contractOptions.value.length === 0) {
			await loadContractList()
		}
		// 在onOpen方法中，确保正确处理contractCode到contractNumber的映射
		if (record) {
			let recordData = cloneDeep(record)
			// 确保合同编号字段正确映射 - 修复这里
			if (recordData.contractCode && !recordData.contractNumber) {
				recordData.contractNumber = recordData.contractCode
			}
			formData.value = Object.assign({}, recordData)
			// 如果是编辑模式且有合同编号，尝试加载合同详情
			if (formData.value.contractNumber) {
				await handleContractChangea(formData.value.contractNumber)
			}
		}
	}

	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 表单验证规则
	const formRules = {
		contractNumber: [{ required: true, message: '请选择合同编号', trigger: ['blur', 'change'] }],
		salesProblem: [{ required: true, message: '请输入售后问题记录', trigger: ['blur', 'change'] }],
		internalManager: [{ required: true, message: '请选择负责人', trigger: ['blur', 'change'] }],
		serviceType: [{ required: true, message: '请选择服务类型', trigger: ['blur', 'change'] }]
	}
	// 提交表单
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			// 确保合同编号字段正确映射到后端需要的字段名
			if (formDataParam.contractNumber && !formDataParam.contractCode) {
				formDataParam.contractCode = formDataParam.contractNumber
			}
			// 处理负责人字段 - 查找对应的用户信息
			if (formDataParam.internalManager) {
				const selectedUser = userInfoList.value.find((user) => user.id === formDataParam.internalManager)
				if (selectedUser) {
					// 保存负责人信息
					formDataParam.internalManager = selectedUser.name
					// 自动设置负责部门信息
					if (selectedUser.orgId && !formDataParam.responsibleDepartment) {
						formDataParam.responsibleDepartmentName = selectedUser.orgName
					}
				}
			}
			//选择附件上传
			let arr = formDataParam.attachments || []
			formDataParam.attachments = []
			arr.forEach((item) => {
				formDataParam.attachments.push({ name: item.name, url: item.response })
			})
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

	// 暴露方法
	defineExpose({
		onOpen
	})
</script>
