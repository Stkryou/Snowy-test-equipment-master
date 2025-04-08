<template>
	<xn-form-container
		:title="formData.id ? '编辑销售订单' : '增加销售订单'"
		:width="1200"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<a-row :gutter="16">
				<!-- <a-col :span="12"> -->
				<!-- <a-form-item label="销售订单审核(0:未审核 1:审核中 2:通过 3：未通过)：" name="orderAudit">
						<a-input
							v-model:value="formData.orderAudit"
							placeholder="请输入销售订单审核(0:未审核 1:审核中 2:通过 3：未通过)"
							allow-clear
						/>
					</a-form-item> -->
				<!-- </a-col> -->
				<!-- <a-col :span="12">
					<a-form-item label="审核用户：" name="auditUser">
						<a-input v-model:value="formData.auditUser" placeholder="请输入审核用户" allow-clear />
					</a-form-item>
				</a-col> -->
				<!-- <a-col :span="12">
					<a-form-item label="审核结果：" name="result">
						<a-input v-model:value="formData.result" placeholder="请输入审核结果" allow-clear />
					</a-form-item>
				</a-col> -->
				<a-col :span="12">
					<!-- <a-form-item label="客户id：" name="customerId">
						<a-input v-model:value="formData.customerId" placeholder="请输入客户id" allow-clear />
					</a-form-item> -->
					<a-form-item label="选择用户：" name="customerId">
						<!-- <a-input v-model:value="formData.customerType" placeholder="请输入客户类型" allow-clear /> -->
						<a-select v-model:value="formData.customerId" placeholder="请选择客户类型">
							<a-select-option v-for="item in customersList" :key="item.id" :value="item.id">{{
								item.customerName
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同编号：" name="contractCode">
						<a-input v-model:value="formData.contractCode" placeholder="请输入合同编号" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="项目名称：" name="orderName">
						<a-input v-model:value="formData.orderName" placeholder="请输入项目名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="总金额：" name="amount">
						<a-input-number
							v-model:value="formData.amount"
							placeholder="请输入总金额"
							allow-clear
							:precision="2"
							min="0"
							:disabled="true"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="折扣金额：" name="discountAmount">
						<a-input-number
							v-model:value="formData.discountAmount"
							placeholder="请输入总金额"
							allow-clear
							:precision="2"
							min="0"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="要求交货日期：" name="requestDate">
						<a-date-picker
							v-model:value="formData.requestDate"
							value-format="YYYY-MM-DD HH:mm:ss"
							placeholder="请选择要求交货日期"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="签订日期：" name="conclusionDate">
						<a-date-picker
							v-model:value="formData.conclusionDate"
							value-format="YYYY-MM-DD HH:mm:ss"
							placeholder="请选择签订日期"
							style="width: 100%"
						/>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="业务员：" name="salesId">
						<a-select v-model:value="formData.salesId" placeholder="请选择业务员" show-search optionFilterProp="label">
							<a-select-option v-for="item in userInfoList" :value="item.id" :label="item.name">{{
								item.name
							}}</a-select-option>
						</a-select>
						<!-- <a-input v-model:value="formData.salesId" placeholder="请输入业务员" allow-clear /> -->
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="项目经理：" name="projectManager">
						<!-- <a-input v-model:value="formData.projectManager" placeholder="请输入项目经理" allow-clear /> -->

						<a-select
							v-model:value="formData.projectManager"
							placeholder="请选择业务员"
							show-search
							optionFilterProp="label"
						>
							<a-select-option v-for="item in userInfoList" :value="item.id" :label="item.name">{{
								item.name
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="合同附件：" name="contractAnnex">
						<a-upload
							v-model:file-list="formData.contractAnnex"
							:custom-request="customRequestLocal"
							:max-count="1"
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
				<a-col :span="12">
					<a-form-item label="备注：" name="notes">
						<a-input v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
					</a-form-item>
				</a-col>
				<!-- <a-col :span="12">
					<a-form-item label="排序码：" name="sortCode">
						<a-input v-model:value="formData.sortCode" placeholder="请输入排序码" allow-clear />
					</a-form-item>
				</a-col> -->
				<!-- <a-col :span="12">
					<a-form-item label="扩展信息：" name="extJson">
						<a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
					</a-form-item>
				</a-col> -->
			</a-row>
		</a-form>
		<a-card title="明细">
			<a-table
				ref="tableRef"
				:columns="columns"
				:dataSource="dataSource"
				bordered
				:row-key="(record) => record.materialCode"
				:pagination="false"
			>
				<template #bodyCell="{ column, record, index }">
					<template v-if="column.dataIndex === 'materialCode'">
						<a-input v-model:value="record.materialCode" readonly>
							<template #suffix>
								<a-tooltip title="点击查看物料/图纸信息">
									<SearchOutlined style="color: rgba(0, 0, 0, 0.45)" @click="editRawMaterialId(index)" />
								</a-tooltip>
							</template>
						</a-input>
					</template>

					<template v-if="column.dataIndex === 'num'">
						<a-input-number
							v-model:value="record.num"
							style="margin: -5px 0; width: 100%"
							:min="0"
							:precision="0"
							@blur="changeTotalPrice"
						/>
					</template>

					<template v-if="column.dataIndex === 'unitPrice'">
						<a-input-number
							v-model:value="record.unitPrice"
							style="margin: -5px 0; width: 100%"
							:min="0"
							:precision="2"
							@blur="changeTotalPrice"
						/>
					</template>
					<template v-if="column.dataIndex === 'action'">
						<a-space>
							<a-popconfirm title="确定要删除吗？" @confirm="deleteMaterial(index)">
								<DeleteOutlined />
							</a-popconfirm>
						</a-space>
					</template>
				</template>
			</a-table>
			<a-space>
				<a-button type="text" @click="addRow">
					<template #icon><plus-circle-outlined /></template>
					添加一行</a-button
				>
			</a-space>
		</a-card>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
	<baseMaterialForm ref="baseMaterialFormRef" @successful="getBaseMaterial" />
</template>

<script setup name="bizProjectOrderForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import { message } from 'ant-design-vue'
	import fileApi from '@/api/dev/fileApi'
	import baseMaterialForm from './basematerialform.vue'
	import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
	import bizUserApi from '@/api/biz/bizUserApi'
	import bizProjectOrderApi from '@/api/wms/bizProjectOrderApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const baseMaterialFormRef = ref()
	// 表单数据
	const formData = ref({})
	const dataSource = ref([])
	const customersList = ref([])
	const submitLoading = ref(false)
	const userInfoList = ref([])
	const columns = [
		{
			title: '序号',
			dataIndex: 'index',
			customRender: ({ index }) => index + 1,
			align: 'center'
		},
		{
			title: '物料编码',
			dataIndex: 'materialCode',
			align: 'center'
		},
		{
			title: '物料名称',
			dataIndex: 'materialName',
			align: 'center'
		},
		{
			title: '规格型号',
			dataIndex: 'materialSpecification',
			align: 'center'
		},

		{
			title: '数量',
			dataIndex: 'num',
			align: 'center'
		},
		{
			title: '单价(元)',
			dataIndex: 'unitPrice',
			align: 'center'
		},
		{
			title: '金额(元)',
			dataIndex: 'amount',
			align: 'center',
			customRender: ({ text, record }) => {
				let money = 0
				let recordData = cloneDeep(record)
				if (recordData.num && recordData.unitPrice) {
					money = Math.round(recordData.num * recordData.unitPrice * 100) / 100
				}
				console.log('money', money, record)
				return money
			}
		},
		// {
		//     title: '折扣率',
		//     dataIndex: 'rate'
		// },
		// {
		//     title: '应付金额',
		//     dataIndex: 'extJson'
		// },
		{
			title: '操作',
			dataIndex: 'action',
			align: 'center'
		}
	]
	// 打开抽屉
	const getUsers = () => {
		bizUserApi.userSelector().then((res) => {
			userInfoList.value = res.records
		})
	}
	const uploadLoading = ref(false)
	// 上传本地文件
	const customRequestLocal = (data) => {
		uploadLoading.value = true
		const fileData = new FormData()
		fileData.append('file', data.file)
		fileApi
			.fileUploadDynamicReturnUrl(fileData)
			.then((res) => {
				data.onSuccess(res, data.file)
				formData.value.contractAnnex = res
			})
			.catch((err) => {
				data.onError(err, err, data.file)
			})
			.finally(() => {
				uploadLoading.value = false
			})
	}
	const getCustomersList = () => {
		bizCrmCustomerApi.crmCustomerList().then((res) => {
			console.log(res, 'res')
			customersList.value = res
		})
	}
	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		getCustomersList()
		getUsers()
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
			if (recordData.bizProjectOrderProductList) {
				dataSource.value = cloneDeep(recordData.bizProjectOrderProductList)
			}
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	//删除
	const deleteMaterial = (key) => {
		dataSource.value.splice(key, 1)
		changeTotalPrice()
	}
	// 添加一行
	const addRow = () => {
		let row = {
			productId: '',
			num: '',
			unitPrice: ''
		}
		dataSource.value.push(row)
	}

	//选择物料
	const editRawMaterialId = (index) => {
		baseMaterialFormRef.value.onOpen(true)
	}
	const getBaseMaterial = (val) => {
		let arr = []
		// 过滤数组重复数据
		val.forEach((item) => {
			if (!dataSource.value.some((i) => i.materialCode === item.materialCode)) {
				arr.push(item)
			}
		})
		dataSource.value.splice(dataSource.value.length - 1, arr.length, ...arr)
	}
	//更改总价
	const changeTotalPrice = () => {
		let sum = 0
		console.log('sum', dataSource.value)

		sum = dataSource.value
			?.filter((item) => item.num && item.unitPrice)
			?.reduce((a, c) => {
				let total = 0
				if (c.num && c.unitPrice) {
					total = a + c.num * c.unitPrice
				}
				return total
			}, 0)
		console.log('sum', dataSource.value, sum)
		formData.value.amount = sum
	}

	// 默认要校验的
	const formRules = {
		customerId: [{ required: true, message: '请选择客户', trigger: 'blur' }],
		contractCode: [{ required: true, message: '请输入合同编号', trigger: 'blur' }],
		orderName: [{ required: true, message: '请选择项目名称', trigger: 'blur' }],
		amount: [{ required: true, message: '请选择总金额', trigger: 'blur' }],
		requestDate: [{ required: true, message: '请选择交货日期', trigger: 'blur' }],
		conclusionDate: [{ required: true, message: '请选择签订日期', trigger: 'blur' }]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			const formDataParam = cloneDeep(formData.value)
			let isCompleted = dataSource.value.every((item) => {
				return item.materialCode && item.num && item.unitPrice
			})
			console.log('dataSource', dataSource)
			if (!isCompleted) {
				return message.error('物料、物料单价、物料数量不能为空')
			}

			const data = cloneDeep(dataSource.value)?.map((item) => {
				let { productId, num, unitPrice, billId } = item
				let obj = {
					productId,
					num,
					unitPrice,
					billId
				}
				return obj
			})
			formDataParam.productList = data
			// formDataParam.contractAnnex = previewImage.value
			submitLoading.value = true
			bizProjectOrderApi
				.bizProjectOrderSubmitForm(formDataParam, formDataParam.id)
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
