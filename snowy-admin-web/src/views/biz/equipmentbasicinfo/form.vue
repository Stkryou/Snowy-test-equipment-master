<template>
	<xn-form-container
		:title="formData.id ? '编辑设备信息' : '增加设备信息'"
		:width="1100"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form
			ref="formRef"
			:model="formData"
			:rules="formRules"
			layout="horizontal"
			:labelCol="{ style: { width: '100px' } }"
		>
			<a-tabs v-model:activeKey="activeKey" tab-position="top">
				<a-tab-pane :key="0" tab="设备属性">
					<a-row :gutter="24">
						<a-col :span="8">
							<a-form-item label="设备编号：" name="equipmentNumber">
								<a-input v-model:value="formData.equipmentNumber" placeholder="设备编号自动生成" disabled allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="设备名称：" name="equipmentName">
								<a-input v-model:value="formData.equipmentName" placeholder="请输入设备名称" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="设备分类：" name="equipmentCategoryId">
								<a-select
									v-model:value="formData.equipmentCategoryId"
									placeholder="请选择设备分类"
									:options="categoryData"
									allow-clear
								/>
							</a-form-item>
						</a-col>
					</a-row>
					<a-row :gutter="24">
						<a-col :span="8">
							<!-- <a-form-item label="设备状态：" name="status">
								<a-select v-model:value="formData.status" placeholder="请选择设备状态">
									<a-select-option value="在用">在用</a-select-option>
									<a-select-option value="闲置">闲置</a-select-option>
									<a-select-option value="封存">封存</a-select-option>
									<a-select-option value="维修">维修</a-select-option>
								</a-select>
							</a-form-item> -->
								<a-form-item label="设备状态：" name="status">
								<a-select
									v-model:value="formData.status"
									:options="StatusOptions"
									placeholder="请选择状态">
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="设备供应商：" name="equipmentSupplier">
								<a-input v-model:value="formData.equipmentSupplier" placeholder="请输入设备供应商" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="购买时间：" name="buyTime">
								<a-date-picker
									v-model:value="formData.buyTime"
									value-format="YYYY-MM-DD HH:mm:ss"
									placeholder="请选择购买时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
					</a-row>
					<a-row :gutter="24">
						<a-col :span="8">
							<a-form-item label="设备规格：" name="equipmentSpecification">
								<a-input v-model:value="formData.equipmentSpecification" placeholder="请输入设备规格" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="管理等级：" name="managementLevel">
								<a-input v-model:value="formData.managementLevel" placeholder="请输入管理等级" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="归属部门：" name="ascription">
								<a-input v-model:value="formData.ascription" placeholder="请输入归属组织" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
					<a-row :gutter="24">
						<a-col :span="8" v-if="!formData.id">
							<a-form-item label="设备制造商：" name="equipmentManufacturer">
								<a-input v-model:value="formData.equipmentManufacturer" placeholder="请输入设备制造商" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8" v-if="!formData.id">
							<a-form-item label="使用年限" name="usefulLife">
								<a-input-number
									v-model:value="formData.usefulLife"
									placeholder="请输入使用年限"
									addon-after="年"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="出厂时间：" name="outFactoryTime">
								<a-date-picker
									v-model:value="formData.outFactoryTime"
									value-format="YYYY-MM-DD HH:mm:ss"
									placeholder="请选择出厂时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
					</a-row>
					<a-row :gutter="24">
						<a-col :span="8">
							<a-form-item label="启用时间：" name="enableTime">
								<a-date-picker
									v-model:value="formData.enableTime"
									value-format="YYYY-MM-DD HH:mm:ss"
									placeholder="请选择启用时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="设备责任人：" name="equipmentLaibel">
								<a-input v-model:value="formData.equipmentLaibel" placeholder="请输入设备责任人" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="设备责任单位：" name="equipmentLaibelDept">
								<a-input v-model:value="formData.equipmentLaibelDept" placeholder="请输入设备责任单位" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
					<a-row :gutter="24">
						<a-col :span="8">
							<a-form-item label="设备备注：" name="equipmentRemark">
								<a-input v-model:value="formData.equipmentRemark" placeholder="请输入设备备注" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="设备条码：" name="equipmentBillCode">
								<a-input v-model:value="formData.equipmentBillCode" placeholder="请输入设备条码" allow-clear />
							</a-form-item>
						</a-col>
					</a-row>
					<!-- 新增条件性校准信息区域 -->
					<template v-if="isTestEquipment && hasPerm('CALIBRATION')">
						<a-divider orientation="left">校准信息(提前15天预警)</a-divider>
						<a-row :gutter="24">
							<a-col :span="8">
								<a-form-item label="是否需要校准：" name="needCalibration">
									<a-select v-model:value="formData.needCalibration" placeholder="请选择">
										<a-select-option :value="true">是</a-select-option>
										<a-select-option :value="false">否</a-select-option>
									</a-select>
								</a-form-item>
							</a-col>
							<a-col :span="8" v-if="formData.needCalibration">
								<a-form-item label="校准周期：" name="calibrationCycle">
									<a-input-number
										v-model:value="formData.calibrationCycle"
										placeholder="请输入校准周期"
										:min="1"
										addon-after="月"
										style="width: 100%"
									/>
								</a-form-item>
							</a-col>
							<a-col :span="8" v-if="formData.needCalibration">
								<a-form-item label="上次校准日期：" name="calibrationDate">
									<a-date-picker
										v-model:value="formData.calibrationDate"
										value-format="YYYY-MM-DD HH:mm:ss"
										placeholder="请选择上次校准日期"
										style="width: 100%"
									/>
								</a-form-item>
							</a-col>
						</a-row>
						<a-row :gutter="24" v-if="formData.needCalibration">
							<a-col :span="8">
								<a-form-item label="下次校准日期：" name="scheduledCalibrationDate">
									<a-date-picker
										v-model:value="formData.scheduledCalibrationDate"
										value-format="YYYY-MM-DD HH:mm:ss"
										placeholder="自动计算"
										style="width: 100%"
										disabled
									/>
								</a-form-item>
							</a-col>
							<a-col :span="8">
								<a-form-item label="校准预警：" name="calibrationWarning">
									<a-tag :color="getCalibrationWarningColor(formData.calibrationWarning)">
										{{ formData.calibrationWarning || '未设置' }}
									</a-tag>
									<span v-if="formData.scheduledCalibrationDate && formData.calibrationDaysDiff !== null">
										{{ formatCalibrationDaysText(formData.calibrationDaysDiff) }}
									</span>
								</a-form-item>
							</a-col>
						</a-row>
					</template>
				</a-tab-pane>
				<a-tab-pane :key="1" tab="出厂信息" v-if="formData.id">
					<a-row :gutter="24">
						<a-col :span="8">
							<a-form-item label="设备制造商：" name="equipmentManufacturer">
								<a-input v-model:value="formData.equipmentManufacturer" placeholder="请输入设备制造商" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8"
							><a-form-item label="使用年限：" name="usefulLife">
								<a-input-number
									v-model:value="formData.usefulLife"
									placeholder="请输入使用年限"
									addon-after="年"
								/> </a-form-item
						></a-col>
						<a-col :span="8">
							<a-form-item label="出厂时间：" name="outFactoryTime">
								<a-date-picker
									v-model:value="formData.outFactoryTime"
									value-format="YYYY-MM-DD HH:mm:ss"
									placeholder="请选择出厂时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
					</a-row>
					<a-row :gutter="24">
						<a-col :span="8">
							<a-form-item label="设备供应商：" name="equipmentSupplier">
								<a-input v-model:value="formData.equipmentSupplier" placeholder="请输入设备制造商" allow-clear />
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="购买时间：" name="buyTime">
								<a-date-picker
									v-model:value="formData.buyTime"
									value-format="YYYY-MM-DD HH:mm:ss"
									placeholder="请选择购买时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="8">
							<a-form-item label="启用时间：" name="enableTime">
								<a-date-picker
									v-model:value="formData.enableTime"
									value-format="YYYY-MM-DD HH:mm:ss"
									placeholder="请选择启用时间"
									style="width: 100%"
								/>
							</a-form-item>
						</a-col>
					</a-row>
				</a-tab-pane>
				<a-tab-pane :key="2" tab="设备参数" v-if="formData.id">
					<equipmentparameter @change="changeParameter" :equipmentInfoId="formData.id" />
				</a-tab-pane>
				<a-tab-pane :key="3" tab="设备文件" v-if="formData.id">
					<equipmentfile :equipmentInfoId="formData.id" />
				</a-tab-pane>
				<a-tab-pane :key="4" tab="保养项目" v-if="formData.id">
					<mainanceform :equipmentInfoId="formData.id" />
				</a-tab-pane>
				<a-tab-pane :key="5" tab="调拨迁移" v-if="formData.id">
					<transferform :equipmentInfo="formData" />
				</a-tab-pane>
			</a-tabs>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizEquipmentBasicInfoForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import tool from '@/utils/tool'
	import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
	import bizEquipmentCategoryApi from '@/api/biz/bizEquipmentCategoryApi'
	import bizEquipmentParameterApi from '@/api/biz/bizEquipmentParameterApi'
	import equipmentparameter from '../equipmentparameter/index.vue'
	import equipmentfile from './equipmentfile/index.vue'
	import mainanceform from './mainanceform.vue'
	import transferform from './equipmenttransfer/transferform.vue'
	import { computed, watch } from 'vue'
	import dayjs from 'dayjs'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const activeKey = ref(0)
	const props = defineProps({
		paramsRecord: {
			type: Array,
			default: () => []
		}
	})

	// 计算属性：判断是否为测试设备
	const isTestEquipment = computed(() => {
		if (!formData.value.equipmentCategoryId || !categoryData.value.length) return false

		const selectedCategory = categoryData.value.find((item) => item.value === formData.value.equipmentCategoryId)

		// 假设测试设备的分类名称为"测试设备"，可根据实际情况调整
		return selectedCategory?.label === '测试设备'
	})

	// 表单数据
	const formData = ref({
		equipmentName: '',
		equipmentCategoryId: '',
		managementLevel: '',
		equipmentManufacturer: '',
		usefulLife: '',
		outFactoryTime: '',
		buyTime: '',
		enableTime: '',
		equipmentSupplier: '',
		equipmentLaibel: '',
		equipmentLaibelDept: '',
		equipmentRemark: '',
		equipmentBillCode: '',

		//校准特有
		needCalibration: false,
		calibrationCycle: null,
		calibrationDate: '',
		scheduledCalibrationDate: '',
		calibrationWarning: '',
		calibrationDaysDiff: null
	})
	const submitLoading = ref(false)
	const categoryData = ref([])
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

	// 计算校准预警状态
	const calculateCalibrationWarning = () => {
		if (!formData.value.needCalibration || !formData.value.scheduledCalibrationDate) {
			formData.value.calibrationWarning = ''
			formData.value.calibrationDaysDiff = null
			return
		}

		const now = dayjs()
		const scheduledCalibrationDate = dayjs(formData.value.scheduledCalibrationDate)
		formData.value.calibrationDaysDiff = scheduledCalibrationDate.diff(now, 'day')

		if (formData.value.calibrationDaysDiff < 0) {
			formData.value.calibrationWarning = '已过期'
		} else if (formData.value.calibrationDaysDiff <= 15) {
			formData.value.calibrationWarning = '即将到期'
		} else {
			formData.value.calibrationWarning = '正常'
		}
	}

	// 添加格式化天数文本的方法
	const formatCalibrationDaysText = (daysDiff) => {
		if (daysDiff > 0) {
			return `(剩余${daysDiff}天)`
		} else if (daysDiff < 0) {
			return `(已超${Math.abs(daysDiff)}天)`
		} else {
			return '(今天到期)'
		}
	}

	// 获取预警标签颜色
	const getCalibrationWarningColor = (warning) => {
		switch (warning) {
			case '已过期':
				return 'red'
			case '即将到期':
				return 'orange'
			case '正常':
				return 'green'
			default:
				return 'gray'
		}
	}

	// 监听相关字段变化
	watch(
		() => [formData.value.calibrationDate, formData.value.calibrationCycle, formData.value.needCalibration],
		([date, cycle, needCalibration]) => {
			if (needCalibration && date && cycle) {
				// 计算下次校准日期
				const nextDate = dayjs(date).add(cycle, 'month').format('YYYY-MM-DD HH:mm:ss')
				formData.value.scheduledCalibrationDate = nextDate

				// 立即计算天数差
				const now = dayjs()
				const scheduledDate = dayjs(nextDate)
				formData.value.calibrationDaysDiff = scheduledDate.diff(now, 'day')
			} else {
				formData.value.scheduledCalibrationDate = ''
				formData.value.calibrationDaysDiff = null
			}
			// 计算预警状态
			calculateCalibrationWarning()
		},
		{ deep: true, immediate: true }
	)

	// 监听设备分类变化，重置校准信息
	watch(
		() => formData.value.equipmentCategoryId,
		(newVal, oldVal) => {
			if (!isTestEquipment.value) {
				formData.value.needCalibration = false
				formData.value.calibrationCycle = null
				formData.value.calibrationDate = ''
				formData.value.scheduledCalibrationDate = ''
				formData.value.calibrationWarning = ''
			}
		}
	)
	// 默认要校验的
	const formRules = {
		equipmentName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }],
		equipmentCategoryId: [{ required: true, message: '请选择设备分类', trigger: 'blur' }],
		status: [{ required: true, message: '请输入设备状态', trigger: 'blur' }],
		buyTime: [{ required: true, message: '请选择购买时间', trigger: 'blur' }],
		equipmentSupplier: [{ required: true, message: '请输入设备供应商', trigger: 'blur' }],
		calibrationCycle: [
			{
				validator: (rule, value) => {
					if (isTestEquipment.value && formData.value.needCalibration && !value) {
						return Promise.reject('请输入校准周期')
					}
					return Promise.resolve()
				},
				trigger: 'blur'
			}
		],
		calibrationDate: [
			{
				validator: (rule, value) => {
					if (isTestEquipment.value && formData.value.needCalibration && !value) {
						return Promise.reject('请选择上次校准日期')
					}
					return Promise.resolve()
				},
				trigger: 'blur'
			}
		]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizEquipmentBasicInfoApi
				.bizEquipmentBasicInfoSubmitForm(formDataParam, formDataParam.id)
				.then(() => {
					onClose()
					emit('successful')
				})
				.finally(() => {
					submitLoading.value = false
				})
		})
	}
			//状态类型
			const StatusOptions = tool.dictTypeList('EQUIPMENT_STATUS').map((item) => {
				return {
					value: item['dictValue'],
					label: item['name']
				}
		})

	// 获取设备分类列表
	const getEquipmentCategoryList = () => {
		bizEquipmentCategoryApi.bizEquipmentCategoryList().then((res) => {
			const categoryList = res.map((item) => {
				return {
					label: item.categoryName,
					value: item.id
				}
			})
			categoryData.value = categoryList
		})
	}
	const changeParameter = (data) => {
		formData.value.bizEquipmentParameterList = data.records
	}
	onMounted(() => {
		getEquipmentCategoryList()
	})
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
