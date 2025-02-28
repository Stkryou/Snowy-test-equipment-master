<template>
	<div class="node-wrap">
		<div class="node-wrap-box" @click="show">
			<div class="title" style="background: #ff943e">
				<user-outlined class="icon" />
				<span>{{ childNode.title }}</span>
				<close-outlined class="close" @click.stop="delNode()" />
			</div>
			<div class="content">
				<span v-if="toText(childNode)">{{ toText(childNode) }}</span>
				<span v-else class="placeholder">请选择</span>
			</div>
		</div>
		<add-node v-model="childNode.childNode" />

		<!-- 抽屉 -->
		<xn-form-container
			v-model:open="drawer"
			:destroy-on-close="true"
			:width="700"
			:body-style="{ 'padding-top': '0px' }"
		>
			<template #title>
				<div class="node-wrap-drawer__title">
					<label v-if="!isEditTitle" @click="editTitle">
						{{ form.title }}
						<edit-outlined class="node-wrap-drawer-title-edit" />
					</label>
					<span v-if="!isEditTitle"> <a-divider type="vertical" /> 节点ID：{{ form.id }} </span>
					<a-input
						v-if="isEditTitle"
						ref="nodeTitleRef"
						v-model:value="form.title"
						allow-clear
						@blur="saveTitle"
						@keyup.enter="saveTitle"
					/>
				</div>
			</template>
			<a-layout-content>
				<a-tabs v-model:activeKey="activeKey">
					<a-tab-pane key="1" tab="人员配置" force-render>
						<a-form layout="vertical" :model="userTypeForm" ref="userTypeFormRef">
							<div class="mb-3">
								<span class="left-span-label">选择审批人员类型</span>
							</div>
							<a-radio-group v-model:value="userSelectionType" style="width: 100%">
								<a-row style="padding-bottom: 10px">
									<a-col
										:span="8"
										v-for="userSelection in userSelectionTypeList"
										:key="userSelection.value"
										style="padding-bottom: 15px"
									>
										<a-radio :value="userSelection.value" @click="selectionClick(userSelection.value)">
											{{ userSelection.label }}
										</a-radio>
									</a-col>
								</a-row>
							</a-radio-group>
							<a-form-item
								class="mt-2"
								v-if="
									recordData.formType === 'DEFINE' &&
									(userSelectionType === 'FORM_USER' ||
										userSelectionType === 'FORM_USER_SUPERVISOR' ||
										userSelectionType === 'FORM_USER_MUL_LEVEL_SUPERVISOR' ||
										userSelectionType === 'FORM_ORG' ||
										userSelectionType === 'FORM_POSITION' ||
										userSelectionType === 'FORM_ROLE' ||
										userSelectionType === 'FORM_ORG_SUPERVISOR')
								"
								name="formUser"
								:rules="[{ required: true, message: '请输入字段变量' }]"
							>
								<template #label>
									<a-tooltip>
										<template #title>
											单个字段采用：字段名
											<br />
											多个字段采用：字段名1,字段名2
										</template>
										<question-circle-outlined />
										字段变量：
									</a-tooltip>
								</template>
								<a-input
									style="width: 50%"
									v-model:value="userTypeForm.formUser"
									allow-clear
									@input="customFormUser"
									@keyup.enter="customFormUser"
									placeholder="请输入字段变量"
								/>
							</a-form-item>
							<a-form-item
								class="mt-2"
								v-if="userSelectionType === 'PROVIDER'"
								name="formUser"
								:rules="[{ required: true, message: '请选择人员提供器' }]"
							>
								<template #label>
									<a-tooltip>
										<template #title> 该人员数据来源于自定义编写人员获取接口 </template>
										<question-circle-outlined />
										接口选择：
									</a-tooltip>
								</template>
								<a-select
									v-model:value="userTypeForm.formUser"
									:options="participateProviderSelectorForCustomArray"
									placeholder="请选择人员提供器"
									@change="providerSelectorForCustomChange"
								/>
							</a-form-item>
							<div v-if="seleType" class="mt-2">
								<a-button type="primary" @click="openSelector" size="small">
									<template #icon>
										<search-outlined />
									</template>
									选择
								</a-button>
							</div>
							<div class="mt-2">
								<div v-if="userSelectionType === 'USER'">
									<xn-user-selector
										:org-tree-api="selectorApiFunction.orgTreeApi"
										:user-page-api="selectorApiFunction.userPageApi"
										:data-is-converter-flw="true"
										v-model:value="form.properties.participateInfo[0]"
										@onBack="callBack"
									/>
								</div>
								<div v-else-if="userSelectionType === 'ROLE'">
									<xn-role-selector
										:org-tree-api="selectorApiFunction.orgTreeApi"
										:role-page-api="selectorApiFunction.rolePageApi"
										:data-is-converter-flw="true"
										v-model:value="form.properties.participateInfo[0]"
										@onBack="callBack"
									/>
								</div>
								<div v-else-if="userSelectionType === 'ORG' || userSelectionType === 'ORG_SUPERVISOR'">
									<xn-org-selector
										:org-tree-api="selectorApiFunction.orgTreeApi"
										:org-page-api="selectorApiFunction.orgPageApi"
										:data-is-converter-flw="true"
										:selector-converter-key="userSelectionType"
										v-model:value="form.properties.participateInfo[0]"
										@onBack="callBack"
									/>
								</div>
								<div v-else-if="userSelectionType === 'POSITION'">
									<xn-position-selector
										:org-tree-api="selectorApiFunction.orgTreeApi"
										:position-page-api="selectorApiFunction.posPageApi"
										:data-is-converter-flw="true"
										v-model:value="form.properties.participateInfo[0]"
										@onBack="callBack"
									/>
								</div>
								<div v-else-if="userSelectionType === 'USER_GROUP'">
									<xn-group-selector
										:data-page-api="selectorApiFunction.groupPageApi"
										:data-is-converter-flw="true"
										v-model:value="form.properties.participateInfo[0]"
										@onBack="callBack"
									/>
								</div>
								<div v-else>
									<prop-tag
										v-if="form.properties.participateInfo.length > 0 && form.properties.participateInfo[0].value !== ''"
										:tag-list="form.properties.participateInfo[0]"
									/>
								</div>
							</div>
							<a-form-item
								class="mt-2"
								v-if="
									userSelectionType === 'SUPERVISOR' ||
									userSelectionType === 'FORM_USER_SUPERVISOR' ||
									userSelectionType === 'MUL_LEVEL_SUPERVISOR' ||
									userSelectionType === 'FORM_USER_MUL_LEVEL_SUPERVISOR'
								"
								:label="
									userSelectionType === 'SUPERVISOR' || userSelectionType === 'FORM_USER_SUPERVISOR'
										? '上级主管级别'
										: '审批终点主管级别'
								"
								name="levelSupervisor"
								:rules="[{ required: true, message: '请选择主管级别' }]"
							>
								<a-select
									style="width: 50%"
									v-model:value="userTypeForm.levelSupervisor"
									placeholder="请选择主管级别"
									@change="levelSupervisorChange"
									:options="levelSupervisorList"
								/>
							</a-form-item>
							<a-row :gutter="12" v-if="userSelectionType === 'CUSTOM'">
								<a-col :span="12">
									<a-form-item
										class="mt-2"
										label="审批人数量"
										name="selectMode"
										:rules="[{ required: true, message: '请选择审批人数量' }]"
									>
										<a-select
											v-model:value="userTypeForm.selectMode"
											placeholder="请选择审批人数量"
											@change="selectModeChange"
											:options="selectModeList"
										/>
									</a-form-item>
								</a-col>
								<a-col :span="12">
									<a-form-item
										class="mt-2"
										label="选择类型"
										name="selectType"
										:rules="[{ required: true, message: '请选择可选人员类型' }]"
									>
										<a-select
											v-model:value="userTypeForm.selectType"
											placeholder="请选择可选人员类型"
											@change="selectTypeChange"
											:options="selectTypeList"
										/>
									</a-form-item>
								</a-col>
							</a-row>
						</a-form>
					</a-tab-pane>
					<a-tab-pane key="2" tab="审批配置" force-render>
						<span class="left-span-label">配置审批方式</span>
						<a-form label-position="top" layout="vertical" class="mt-2">
							<a-form-item label="任务节点类型">
								<a-radio-group v-model:value="form.properties.configInfo.userTaskType">
									<a-radio
										v-for="userTaskType in userTaskTypeList"
										:key="userTaskType.value"
										:value="userTaskType.value"
										>{{ userTaskType.label }}</a-radio
									>
								</a-radio-group>
							</a-form-item>
							<div v-show="form.properties.configInfo.userTaskType === 'ARTIFICIAL'">
								<a-form-item label="审批退回类型">
									<a-radio-group v-model:value="form.properties.configInfo.userTaskRejectType">
										<a-radio
											v-for="userTaskRejectType in userTaskRejectTypeList"
											:key="userTaskRejectType.value"
											:value="userTaskRejectType.value"
											>{{ userTaskRejectType.label }}
										</a-radio>
										<br />
									</a-radio-group>
								</a-form-item>
								<a-form-item label="多人审批类型">
									<a-radio-group v-model:value="form.properties.configInfo.userTaskMulApproveType">
										<a-radio
											v-for="userTaskMulApproveType in userTaskMulApproveTypeList"
											:key="userTaskMulApproveType.value"
											:value="userTaskMulApproveType.value"
											>{{ userTaskMulApproveType.label }}
										</a-radio>
										<br />
									</a-radio-group>
								</a-form-item>
								<a-form-item label="同意时指定审批人">
									<a-radio-group v-model:value="form.properties.configInfo.userTaskPassAppointApprove">
										<a-radio
											v-for="userTaskPassAppointApprove in userTaskPassAppointApproveList"
											:key="userTaskPassAppointApprove.value"
											:value="userTaskPassAppointApprove.value"
											>{{ userTaskPassAppointApprove.label }}
										</a-radio>
									</a-radio-group>
								</a-form-item>
								<a-form-item label="审批人员为空时">
									<a-radio-group v-model:value="form.properties.configInfo.userTaskEmptyApproveType">
										<a-radio
											v-for="userTaskEmptyApproveType in userTaskEmptyApproveTypeList"
											:key="userTaskEmptyApproveType.value"
											:value="userTaskEmptyApproveType.value"
											@change="userTaskEmptyApproveTypeChange"
											>{{ userTaskEmptyApproveType.label }}
										</a-radio>
									</a-radio-group>
								</a-form-item>
								<a-form-item
									v-if="form.properties.configInfo.userTaskEmptyApproveType === 'AUTO_TURN'"
									label="审批人为空时转交人"
								>
									<xn-user-selector
										:org-tree-api="selectorApiFunction.orgTreeApi"
										:user-page-api="selectorApiFunction.userPageApi"
										:radio-model="true"
										@onBack="callBack"
										v-model:value="form.properties.configInfo.userTaskEmptyApproveUser"
									/>
								</a-form-item>
								<a-form-item label="超时自动审批">
									<a-switch v-model:checked="form.properties.configInfo.userTaskOvertimeAutoApproveOpenFlag" />
								</a-form-item>
								<a-row :gutter="24" v-show="form.properties.configInfo.userTaskOvertimeAutoApproveOpenFlag">
									<a-col :span="12">
										<a-form-item label="审批期限（0为不生效）">
											<a-input-number
												style="width: 100%"
												v-model:value="form.properties.configInfo.userTaskOvertimeAutoApproveTimeValue"
												:min="0"
												:precision="0"
												placeholder="请输入超时审批期限"
												@change="ApproveTimeChange"
											/>
										</a-form-item>
									</a-col>
									<a-col :span="12">
										<a-form-item label="自动审批单位">
											<a-select
												v-model:value="form.properties.configInfo.userTaskOvertimeAutoApproveTimeUnit"
												:options="userTaskOvertimeAutoApproveTimeUnitList"
											/>
										</a-form-item>
									</a-col>
								</a-row>
								<a-form-item
									label="审批超限执行"
									v-show="form.properties.configInfo.userTaskOvertimeAutoApproveOpenFlag"
								>
									<a-radio-group v-model:value="form.properties.configInfo.userTaskOvertimeAutoApproveType">
										<a-radio
											v-for="userTaskOvertimeAutoApproveType in userTaskOvertimeAutoApproveTypeList"
											:key="userTaskOvertimeAutoApproveType.value"
											:value="userTaskOvertimeAutoApproveType.value"
											>{{ userTaskOvertimeAutoApproveType.label }}
										</a-radio>
										<br />
									</a-radio-group>
								</a-form-item>
							</div>
						</a-form>
					</a-tab-pane>
					<a-tab-pane key="3" tab="按钮配置" force-render>
						<prop-button-info
							ref="propButtonInfoRef"
							:button-info="selectedButtonInfo"
							:show-button="defaultButtonkey"
							:no-checked="userTaskNoCheckedButtonkey"
						/>
					</a-tab-pane>
					<a-tab-pane key="4" tab="字段配置" force-render v-if="recordData.formType === 'DESIGN'">
						<prop-field-info
							ref="propFieldInfoRef"
							:field-info="fieldInfo"
							:default-field-model="defaultFieldModel"
							:form-field-list-value="formFieldListValue"
						/>
					</a-tab-pane>
					<a-tab-pane key="5" tab="表单配置" force-render v-else>
						<div class="mb-2">
							<span class="left-span-label">参与者可以使用的表单</span>
						</div>
						<a-form ref="userTaskFormRef" :model="formData" layout="vertical">
							<a-form-item
								label="节点表单"
								name="FORM_URL"
								:rules="[{ required: true, message: '请输入节点表单组件地址' }]"
							>
								<a-input
									v-model:value="formData.FORM_URL"
									addon-before="src/views/"
									addon-after=".vue"
									placeholder="请输入节点表单组件地址"
									allow-clear
								>
									<template #suffix>
										<a-button
											v-if="formData.FORM_URL"
											type="primary"
											size="small"
											@click="$refs.previewCustomFormRef.onOpen(formData.FORM_URL)"
										>
											预览
										</a-button>
									</template>
								</a-input>
							</a-form-item>
							<a-form-item
								label="移动端节点表单"
								name="MOBILE_FORM_URL"
								:rules="[{ required: true, message: '请输入移动端节点表单组件地址' }]"
							>
								<a-input
									v-model:value="formData.MOBILE_FORM_URL"
									addon-before="pages/"
									addon-after=".vue"
									placeholder="请输入移动端节点表单组件地址"
									allow-clear
								/>
							</a-form-item>
						</a-form>
					</a-tab-pane>
					<a-tab-pane key="6" tab="执行监听" force-render>
						<prop-listener-info
							ref="propExecutionListenerInfoRef"
							:listener-value="form.properties.executionListenerInfo"
							:default-listener-list="executionListenerInfo"
							:listener-value-array="executionListenerArray"
						/>
					</a-tab-pane>
					<a-tab-pane key="7" tab="节点监听" force-render>
						<prop-listener-info
							ref="propTaskListenerInfoRef"
							:listener-value="form.properties.taskListenerInfo"
							:default-listener-list="taskListenerInfo"
							:listener-value-array="taskListenerArray"
						/>
					</a-tab-pane>
				</a-tabs>
			</a-layout-content>
			<template #footer>
				<a-button type="primary" style="margin-right: 8px" @click="save">保存</a-button>
				<a-button @click="drawer = false">取消</a-button>
			</template>
		</xn-form-container>
		<form-field-selector ref="formFieldSelectorRef" :form-field-list="formFieldListValue" @click="formFieldClick" />
		<preview-custom-form ref="previewCustomFormRef" :custom-form-load="customFormLoad" />
	</div>
</template>

<script setup>
	import { cloneDeep, isEmpty } from 'lodash-es'
	import { message } from 'ant-design-vue'
	import config from './config/config.js'
	import tool from '@/utils/tool'
	import core from '../core/index.js'
	import AddNode from './addNode.vue'
	import PropButtonInfo from './prop/propButtonInfo.vue'
	import PropFieldInfo from './prop/propFieldInfo.vue'
	import PropListenerInfo from './prop/propListenerInfo.vue'
	import FormFieldSelector from './prop/formFieldSelector.vue'
	import PropTag from './prop/propTag.vue'
	import PreviewCustomForm from './common/previewCustomForm.vue'
	import XnFormContainer from '@/components/XnFormContainer/index.vue'
	import XnUserSelector from '@/components/XnUserSelector/index.vue'
	import XnGroupSelector from '@/components/XnGroupSelector/index.vue'
	import XnOrgSelector from '@/components/XnOrgSelector/index.vue'
	import XnRoleSelector from '@/components/XnRoleSelector/index.vue'
	import XnPositionSelector from '@/components/XnPositionSelector/index.vue'

	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		formFieldListValue: { type: Array, default: () => [] },
		recordData: { type: Object, default: () => {} },
		processConfigInfo: { type: Object, default: () => {} },
		executionListenerArray: { type: Array, default: () => [] },
		taskListenerArray: { type: Array, default: () => [] },
		selectorApiFunction: { type: Object, default: () => {} },
		participateProviderSelectorForCustomArray: { type: Array, default: () => [] },
		customFormLoad: { type: Object, default: () => ({}) }
	})
	const emit = defineEmits(['update:modelValue', 'deleteParalle'])
	const nodeTitleRef = ref()
	const propButtonInfoRef = ref()
	const propFieldInfoRef = ref()
	const propExecutionListenerInfoRef = ref()
	const propTaskListenerInfoRef = ref()
	const userTaskFormRef = ref()
	const formFieldSelectorRef = ref()
	const previewCustomFormRef = ref()

	const nodeLegal = ref(false)
	const childNode = ref({})
	const drawer = ref(false)
	const isEditTitle = ref(false)
	const form = ref({})
	const selectedButtonInfo = ref([])
	const executionListenerInfo = cloneDeep(config.listener.userTaskExecutionListenerInfo)
	const taskListenerInfo = cloneDeep(config.listener.userTaskTaskListenerInfo)
	const activeKey = ref('1')
	const defaultButtonkey = cloneDeep(config.button.userTaskDefaultButtonkey)
	const userTaskNoCheckedButtonkey = cloneDeep(config.button.userTaskNoCheckedButtonkey)
	const defaultFieldModel = cloneDeep(config.field.userTaskFieldModel)
	const fieldInfo = ref([])
	const seleType = ref(false)
	// 新配置
	// 用户选择类型
	const userSelectionType = ref('')
	const userSelectionTypeList = cloneDeep(config.userTaskConfig.userSelectionTypeList)
	// 主管级别
	const levelSupervisorList = cloneDeep(config.userTaskConfig.levelSupervisorList)
	// 任务节点类型
	const userTaskTypeList = cloneDeep(config.userTaskConfig.userTaskTypeList)
	// 审批退回类型
	const userTaskRejectTypeList = cloneDeep(config.userTaskConfig.userTaskRejectTypeList)
	// 多人审批时类型
	const userTaskMulApproveTypeList = cloneDeep(config.userTaskConfig.userTaskMulApproveTypeList)
	// 审批人为空时类型
	const userTaskEmptyApproveTypeList = cloneDeep(config.userTaskConfig.userTaskEmptyApproveTypeList)
	// 同意时指定审批人
	const userTaskPassAppointApproveList = cloneDeep(config.userTaskConfig.userTaskPassAppointApproveList)
	// 自选审批人员是否单选
	const selectModeList = cloneDeep(config.userTaskConfig.selectModeList)
	// 自选审批人数据类型
	const selectTypeList = cloneDeep(config.userTaskConfig.selectTypeList)
	// 超时自动审批单位
	const userTaskOvertimeAutoApproveTimeUnitList = cloneDeep(
		config.userTaskConfig.userTaskOvertimeAutoApproveTimeUnitList
	)
	// 审批超限执行类型
	const userTaskOvertimeAutoApproveTypeList = cloneDeep(config.userTaskConfig.userTaskOvertimeAutoApproveTypeList)
	const formData = ref({})
	const userTypeForm = ref({
		levelSupervisor: '1',
		selectMode: 'SINGLE',
		selectType: 'USER'
	})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
	const show = () => {
		form.value = {}
		form.value = cloneDeep(childNode.value)
		selectedButtonInfo.value = form.value.properties.buttonInfo
		fieldInfo.value = form.value.properties.fieldInfo
		drawer.value = true
		// 设置默认选中的用户类型单选 userSelectionType
		if (form.value.properties.participateInfo.length > 0) {
			userSelectionType.value = form.value.properties.participateInfo[0].key
			// 如果包含数据
			if (form.value.properties.participateInfo[0]) {
				userTypeForm.value.formUser = form.value.properties.participateInfo[0].value
			}
			// 如果是直属主管或者连续多级审批的
			form.value.properties.participateInfo.forEach((item) => {
				// 如果只是普通的主管以及级别
				if (item.key === 'SUPERVISOR' || item.key === 'MUL_LEVEL_SUPERVISOR') {
					userTypeForm.value.levelSupervisor = item.value
				}
				// 如果是表单内的人的主管以及级别
				if (item.key === 'FORM_USER_SUPERVISOR' || item.key === 'FORM_USER_MUL_LEVEL_SUPERVISOR') {
					userTypeForm.value.levelSupervisor = item.value
					userTypeForm.value.formUser = JSON.parse(item.extJson).value
				}
				// 如果是发起人自选审批人
				if (item.key === 'CUSTOM') {
					userTypeForm.value.selectMode = item.extJson.selectMode
					userTypeForm.value.selectType = item.extJson.selectType
				}
				// 如果是人员提供器
				if (item.key === 'PROVIDER') {
					userTypeForm.value.formUser = item.value
				}
			})
		} else {
			// 设置发起人
			userSelectionType.value = 'INITIATOR'
			form.value.properties.participateInfo = [{ key: 'INITIATOR', label: '发起人', value: '发起人:${INITIATOR}' }]
		}
		// 校验状态
		isNodeLegal()
		// 设置第一个选项卡打开选择器的按钮是否展示
		if (
			userSelectionType.value === 'FORM_USER' ||
			userSelectionType.value === 'FORM_USER_SUPERVISOR' ||
			userSelectionType.value === 'FORM_USER_MUL_LEVEL_SUPERVISOR'
		) {
			seleType.value = true
		}
		// 初始化自定义表单字段值
		initFormInfo()
	}
	const initFormInfo = () => {
		const processConfigInfo = cloneDeep(props.processConfigInfo)
		if (!form.value.properties.formInfo.find((f) => f.key === 'FORM_URL')) {
			formData.value.FORM_URL = processConfigInfo.processUserTaskFormUrl
		} else {
			formData.value.FORM_URL = form.value.properties.formInfo.find((f) => f.key === 'FORM_URL').value
		}
		if (!form.value.properties.formInfo.find((f) => f.key === 'MOBILE_FORM_URL')) {
			formData.value.MOBILE_FORM_URL = processConfigInfo.processUserTaskMobileFormUrl
		} else {
			formData.value.MOBILE_FORM_URL = form.value.properties.formInfo.find((f) => f.key === 'MOBILE_FORM_URL').value
		}
	}
	const editTitle = () => {
		isEditTitle.value = true
		nextTick(() => {
			nodeTitleRef.value.focus()
		})
	}
	const saveTitle = () => {
		isEditTitle.value = false
	}
	const save = () => {
		if (isEmpty(form.value.id)) {
			form.value.id = tool.snowyUuid()
		}
		form.value.properties.buttonInfo = propButtonInfoRef.value.selectedButtonKeyList()
		if (props.recordData.formType === 'DESIGN') {
			form.value.properties.fieldInfo = propFieldInfoRef.value.selectedFieldList()
		}
		if (!isNodeLegal()) {
			message.warning('请配置节点相关人员！')
			return
		}
		form.value.properties.executionListenerInfo = propExecutionListenerInfoRef.value.selectedListenerList()
		form.value.properties.taskListenerInfo = propTaskListenerInfoRef.value.selectedListenerList()
		if (props.recordData.formType === 'DESIGN') {
			form.value.dataLegal = true
			emit('update:modelValue', form.value)
			drawer.value = false
		} else {
			userTaskFormRef.value
				.validate()
				.then((values) => {
					form.value.dataLegal = true
					form.value.properties.formInfo = cloneDeep(config.nodeModel.formInfo)
					form.value.properties.formInfo.find((f) => f.key === 'FORM_URL').value = values.FORM_URL
					form.value.properties.formInfo.find((f) => f.key === 'MOBILE_FORM_URL').value = values.MOBILE_FORM_URL
					emit('update:modelValue', form.value)
					drawer.value = false
				})
				.catch((err) => {})
		}
	}
	const selectionClick = (value) => {
		const type = value
		const result = []
		form.value.properties.participateInfo = []
		const obj = {}
		obj.key = type
		obj.label = ''
		obj.value = ''
		if (type === 'ORG_LEADER' || type === 'INITIATOR' || type === 'CUSTOM') {
			// 部门主管 发起人 发起人自选
			seleType.value = false
			obj.label = userSelectionTypeList.filter((item) => item.value === type)[0].label
			obj.value = userSelectionTypeList.filter((item) => item.value === type)[0].label + ':${' + type + '}'
			// 如果是发起人自选，设置它的默认值
			obj.extJson = {
				selectMode: userTypeForm.value.selectMode,
				selectType: userTypeForm.value.selectType
			}
		} else if (type === 'SUPERVISOR' || type === 'MUL_LEVEL_SUPERVISOR') {
			seleType.value = false
			// 直属主管 连续多级审批 默认选中直接主管
			obj.label = userSelectionTypeList.filter((item) => item.value === type)[0].label
			obj.value = userTypeForm.value.levelSupervisor
		} else if (
			type === 'FORM_USER' ||
			type === 'FORM_ORG' ||
			type === 'FORM_POSITION' ||
			type === 'FORM_ROLE' ||
			type === 'FORM_ORG_SUPERVISOR'
		) {
			seleType.value = props.recordData.formType === 'DESIGN'
		} else if (type === 'FORM_USER_SUPERVISOR' || type === 'FORM_USER_MUL_LEVEL_SUPERVISOR') {
			seleType.value = props.recordData.formType === 'DESIGN'
		} else {
			// 这里是排除另一个选择按钮，因为这些选择器有他们自己的选择按钮
			seleType.value = !(
				type === 'ROLE' ||
				type === 'ORG' ||
				type === 'ORG_SUPERVISOR' ||
				type === 'POSITION' ||
				type === 'USER' ||
				type === 'PROVIDER' ||
				type === 'USER_GROUP'
			)
		}
		result.push(obj)
		form.value.properties.participateInfo = result
		// 清空自定义表单内的人员输入框
		userTypeForm.value.formUser = undefined
		isNodeLegal()
	}
	// 打开各种选择器
	const openSelector = () => {
		let type = userSelectionType.value
		let data = form.value.properties.participateInfo
		if (type === 'FORM_USER' || type === 'FORM_USER_SUPERVISOR' || type === 'FORM_USER_MUL_LEVEL_SUPERVISOR') {
			formFieldSelectorRef.value.openModal(data[0], 'xnUserSelector', '表单人员选择')
		}
		if (type === 'FORM_ORG' || type === 'FORM_ORG_SUPERVISOR') {
			formFieldSelectorRef.value.openModal(data[0], 'xnOrgSelector', '表单机构选择')
		}
		if (type === 'FORM_POSITION') {
			formFieldSelectorRef.value.openModal(data[0], 'xnPosSelector', '表单职位选择')
		}
		if (type === 'FORM_ROLE') {
			formFieldSelectorRef.value.openModal(data[0], 'xnRoleSelector', '表单角色选择')
		}
	}
	const delNode = () => {
		emit('update:modelValue', childNode.value.childNode)
		emit('deleteParalle')
	}
	// 点击自动转交给某人单选时
	const userTaskEmptyApproveTypeChange = (value) => {
		const type = value.target.value
		if (type === 'AUTO_TURN') {
			// 赋值默认的管理员
			if (isEmpty(props.recordData.adminId)) {
				message.warning('未配置管理员')
			} else {
				form.value.properties.configInfo.userTaskEmptyApproveUser = props.recordData.adminId
			}
		}
	}
	// 校验节点是否合法
	const isNodeLegal = () => {
		if (form.value.properties.participateInfo.length > 0) {
			if (isEmpty(form.value.properties.participateInfo[0].label)) {
				nodeLegal.value = false
				return false
			} else {
				// 再看看默认转交人是否OK
				// eslint-disable-next-line no-lonely-if
				if (form.value.properties.configInfo.userTaskEmptyApproveType === 'AUTO_TURN') {
					if (!isEmpty(form.value.properties.configInfo.userTaskEmptyApproveUser)) {
						nodeLegal.value = true
						return true
					} else {
						nodeLegal.value = false
						return false
					}
				} else {
					nodeLegal.value = true
					return true
				}
			}
		} else {
			nodeLegal.value = false
			return false
		}
	}
	// 公共回调方法，因为它们返回的数据结构一致
	const callBack = (value) => {
		if (isEmpty(value.label)) {
			nodeLegal.value = false
		} else {
			form.value.properties.participateInfo[0] = callBackSpecial(value)
		}
		isNodeLegal()
	}
	// 对返回的label等特殊处理
	const callBackSpecial = (obj) => {
		if (isEmpty(obj.label)) {
			return
		}
		// 如果是指定机构的主管，那么它跟机构用的同一个机构选择器，机构选择返回的label需要特殊处理
		if (obj.key === 'ORG_SUPERVISOR') {
			obj.label = obj.label + ' 的机构主管'
		}
		return obj
	}
	// 表单内的人或其他字段选择器回调
	const formFieldClick = (value) => {
		if (value) {
			const result = core.formFieldChange(value, form.value, userSelectionTypeList, userTypeForm.value)
			if (result) {
				form.value.properties.participateInfo = result
			} else {
				console.error('未受支持的用法')
			}
		} else {
			nodeLegal.value = false
		}
		isNodeLegal()
	}
	// 监听自定义表单人员输入
	const customFormUser = () => {
		if (userTypeForm.value.formUser) {
			const participateInfo = form.value.properties.participateInfo[0].key
			const result = []
			const obj = {}
			obj.key = participateInfo
			obj.label = userSelectionTypeList.filter((item) => item.value === participateInfo)[0].label
			if (participateInfo === 'FORM_USER_SUPERVISOR' || participateInfo === 'FORM_USER_MUL_LEVEL_SUPERVISOR') {
				obj.value = userTypeForm.value.levelSupervisor
				const extJson = {
					key: 'FORM_USER',
					label: '表单内的人',
					value: userTypeForm.value.formUser
				}
				obj.extJson = JSON.stringify(extJson)
			} else {
				obj.value = userTypeForm.value.formUser
			}
			result.push(obj)
			form.value.properties.participateInfo = result
			nodeLegal.value = false
		} else {
			form.value.properties.participateInfo = []
			nodeLegal.value = true
		}
		isNodeLegal()
	}
	// 选择主管层级
	const levelSupervisorChange = (value) => {
		form.value.properties.participateInfo[0].value = value
	}
	// 自选人数是否单个
	const selectModeChange = (value) => {
		form.value.properties.participateInfo[0].extJson.selectMode = value
	}
	// 自选人类型
	const selectTypeChange = (value) => {
		form.value.properties.participateInfo[0].extJson.selectType = value
	}
	// 审批期限输入监听，这个不在检验表单中，这里给设为必须有值
	const ApproveTimeChange = (value) => {
		if (isEmpty(value) && value === null) {
			form.value.properties.configInfo.userTaskOvertimeAutoApproveTimeValue = 0
		}
	}
	// 自定义人员提供器选择
	const providerSelectorForCustomChange = () => {
		if (userTypeForm.value.formUser) {
			const participateInfo = form.value.properties.participateInfo[0].key
			const result = []
			const obj = {}
			obj.key = participateInfo
			obj.label = userSelectionTypeList.filter((item) => item.value === participateInfo)[0].label
			obj.value = userTypeForm.value.formUser
			result.push(obj)
			form.value.properties.participateInfo = result
			nodeLegal.value = false
		} else {
			form.value.properties.participateInfo = []
			nodeLegal.value = true
		}
		isNodeLegal()
	}
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const strArray = toTag(childNode.properties.participateInfo[0])
			if (strArray.length > 0) {
				let value = ''
				for (let i = 0; i < strArray.length; i++) {
					if (strArray.length === i + 1) {
						value = value + strArray[i]
					} else {
						value = value + strArray[i] + '，'
					}
				}
				return value
			} else {
				return false
			}
		} else {
			return false
		}
	}
	const toTag = (participateInfo) => {
		if (participateInfo === undefined) {
			return []
		}
		if (isEmpty(participateInfo.label)) {
			return []
		} else {
			let resultArray = []
			if (participateInfo.label.indexOf(',') !== -1) {
				resultArray = participateInfo.label.split(',')
			} else {
				resultArray.push(participateInfo.label)
			}
			return resultArray
		}
	}
</script>
