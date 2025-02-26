<template>
	<xn-form-container :title="formData.id ? '编辑工资表' : '增加工资表'" :width="900" v-model:open="open"
		:destroy-on-close="true" @close="onClose">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
			:labelCol="{ style: { width: '100px' } }">
			<a-row :gutter="24">
				<a-col :span="12">
					<a-form-item label="用户：" name="userId">
						<a-select v-model:value="formData.userId" placeholder="请选择用户"
							@change="getUserInfo(formData.userId)" :disabled="formData.id ? true : false">
							<a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{
								item.name
							}}</a-select-option>
						</a-select>
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="部门" name="orgName">
						<a-input v-model:value="formData.orgName" placeholder="部门" readonly />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="岗位" name="positionName">
						<a-input v-model:value="formData.positionName" placeholder="岗位" readonly />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="手机号码" name="phone">
						<a-input v-model:value="formData.phone" placeholder="手机号码" readonly />

					</a-form-item>
				</a-col>

				<a-col :span="12">
					<a-form-item label="基本工资(元)：" name="baseSalary">
						<a-input-number v-model:value="formData.baseSalary" placeholder="请输入基本工资" allow-clear :min=0
							:precision=2 style="width: 100%" />

					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="绩效工资(元)：" name="performancePay">
						<a-input-number v-model:value="formData.performancePay" placeholder="请输入绩效工资" allow-clear :min=0
							:precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="加班工资(元)：" name="overtimePay">
						<a-input-number v-model:value="formData.overtimePay" placeholder="请输入加班工资" allow-clear :min=0
							:precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="津贴补贴(元)：" name="allowance">
						<a-input-number v-model:value="formData.allowance" placeholder="请输入津贴补贴" allow-clear :min=0
							:precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="社保(元)：" name="socialInsurance">
						<a-input-number v-model:value="formData.socialInsurance" placeholder="请输入社保扣款" allow-clear
							:min=0 :precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="公积金(元)：" name="housingFund">
						<a-input-number v-model:value="formData.housingFund" placeholder="请输入公积金扣款" allow-clear :min=0
							:precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="个人所得税(元) ：" name="incomeTax">
						<a-input-number v-model:value="formData.incomeTax" placeholder="请输入个人所得税" allow-clear :min=0
							:precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="其他扣款(元)：" name="otherDeduction">
						<a-input-number v-model:value="formData.otherDeduction" placeholder="请输入其他扣款" allow-clear :min=0
							:precision=2 style="width: 100%" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="工资发放日期：" name="paymentDate">
						<a-date-picker v-model:value="formData.paymentDate" value-format="YYYY-MM-DD"
							placeholder="请选择工资发放日期" style="width: 100%" />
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

<script setup name="bizSalaryForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizSalaryApi from '@/api/biz/bizSalaryApi'
import bizUserApi from '@/api/biz/bizUserApi'
import dayjs from 'dayjs'
// 获取用户列表
const userList = ref([])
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
	getUserList()
	if (record) {
		let recordData = cloneDeep(record)
		formData.value = Object.assign({}, recordData)
	}
}
const getUserList = () => {
	bizUserApi.userSelector().then((res) => {
		userList.value = res.records
		console.log(userList.value)
	})
}
// 关闭抽屉
const onClose = () => {
	formRef.value.resetFields()
	formData.value = {}
	open.value = false
}
// 默认要校验的
const formRules = {
	userId: [required("请选择用户")],
}
// 验证并提交数据
const onSubmit = () => {
	formRef.value.validate().then(() => {
		submitLoading.value = true
		const formDataParam = cloneDeep(formData.value)
		if (formDataParam.paymentDate) {
			formDataParam.paymentDate = dayjs(formDataParam.paymentDate).format('YYYY-MM-DD HH:mm:ss')
		}
		bizSalaryApi
			.bizSalarySubmitForm(formDataParam, formDataParam.id)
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
const getUserInfo = (value) => {
	bizUserApi.userDetail({ id: value }).then((res) => {
		formData.value.orgName = res.orgName
		formData.value.positionName = res.positionName

		formData.value.phone = res.phone

	})
}
</script>
