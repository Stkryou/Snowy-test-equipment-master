<template>
	<div class="node-wrap">
		<div class="node-wrap-box" @click="show">
			<div class="title" style="background: #3296fa">
				<send-outlined class="icon" />
				<span>{{ childNode.title }}</span>
				<close-outlined class="close" @click.stop="delNode()" />
			</div>
			<div class="content">
				<span v-if="toText(childNode)">{{ toText(childNode) }}</span>
				<span v-else class="placeholder">请选择人员</span>
			</div>
		</div>
		<add-node v-model="childNode.childNode"></add-node>
		<xn-form-container
			v-model:open="drawer"
			:destroy-on-close="true"
			:width="700"
			:body-style="{ 'padding-top': '0px' }"
		>
			<template #title>
				<div class="node-wrap-drawer__title">
					<label v-if="!isEditTitle" @click="editTitle"
						>{{ form.title }}<edit-outlined class="node-wrap-drawer-title-edit" />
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
					<a-tab-pane key="1" tab="抄送配置" force-render>
						<a-form layout="vertical" :model="userTypeForm">
							<div class="mb-2">
								<span class="left-span-label">选择要抄送的人员</span>
							</div>
							<a-radio-group v-model:value="userSelectionType" style="width: 100%">
								<a-row style="padding-bottom: 10px">
									<a-col
										:span="8"
										v-for="selectionType in userSelectionTypeList"
										:key="selectionType.value"
										style="padding-bottom: 10px"
									>
										<a-radio :value="selectionType.value" @click="selectionClick(selectionType.value)">
											{{ selectionType.label }}
										</a-radio>
									</a-col>
								</a-row>
							</a-radio-group>
							<div v-if="userSelectionType === 'CUSTOM'">
								<prop-tag
									v-if="form.properties.participateInfo.length > 0 && form.properties.participateInfo[0].value !== ''"
									:tag-list="form.properties.participateInfo[0]"
								/>
								<a-row :gutter="12" class="mt-2">
									<a-col :span="12">
										<a-form-item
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
							</div>
							<a-form-item v-if="userSelectionType === 'USER' || userSelectionType === 'USER_GROUP'">
								<a-button class="mt-2" type="primary" size="small" round @click="openSelector">
									<template #icon>
										<search-outlined />
									</template>
									选择
								</a-button>
								<p />
								<xn-user-selector
									ref="userSelectorPlusRef"
									:org-tree-api="selectorApiFunction.orgTreeApi"
									:user-page-api="selectorApiFunction.userPageApi"
									:data-is-converter-flw="true"
									:add-show="false"
									v-model:value="form.properties.participateInfo[0]"
									@onBack="callClick"
								/>
								<xn-group-selector
									ref="groupSelectorRef"
									:data-page-api="selectorApiFunction.groupPageApi"
									:data-is-converter-flw="true"
									:add-show="false"
									v-model:value="form.properties.participateInfo[0]"
									@onBack="callClick"
								/>
							</a-form-item>
							<a-form-item
								v-if="
									recordData.formType === 'DESIGN' &&
									(userSelectionType === 'FORM_USER' ||
										userSelectionType === 'FORM_ORG' ||
										userSelectionType === 'FORM_POSITION' ||
										userSelectionType === 'FORM_ROLE')
								"
							>
								<div class="mt-2">
									<a-button type="primary" @click="openSelector" size="small">
										<template #icon>
											<search-outlined />
										</template>
										选择
									</a-button>
								</div>
								<div class="mt-2">
									<prop-tag
										v-if="form.properties.participateInfo.length > 0 && form.properties.participateInfo[0].value !== ''"
										:tag-list="form.properties.participateInfo[0]"
									/>
								</div>
							</a-form-item>
							<a-form-item
								class="mt-2"
								v-if="
									recordData.formType === 'DEFINE' &&
									(userSelectionType === 'FORM_USER' ||
										userSelectionType === 'FORM_ORG' ||
										userSelectionType === 'FORM_POSITION' ||
										userSelectionType === 'FORM_ROLE')
								"
								name="formUserData"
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
									v-model:value="userTypeForm.formUserData"
									allow-clear
									@input="customFormUser"
									@keyup.enter="customFormUser"
									placeholder="请输入字段变量"
								/>
							</a-form-item>
						</a-form>
					</a-tab-pane>
					<a-tab-pane key="2" tab="执行监听" force-render>
						<prop-listener-info
							ref="propExecutionListenerInfoRef"
							:listener-value="form.properties.executionListenerInfo"
							:default-listener-list="executionListenerInfo"
							:listener-value-array="executionListenerArray"
						/>
					</a-tab-pane>
				</a-tabs>
			</a-layout-content>
			<template #footer>
				<a-button type="primary" style="margin-right: 8px" @click="save">保存</a-button>
				<a-button @click="drawer = false">取消</a-button>
			</template>
		</xn-form-container>
		<form-field-selector ref="formFieldSelectorRef" :form-field-list="formFieldListValue" @click="callClick" />
	</div>
</template>

<script setup>
	import { cloneDeep, isEmpty } from 'lodash-es'
	import { message } from 'ant-design-vue'
	import config from './config/config.js'
	import AddNode from './addNode.vue'
	import FormFieldSelector from './prop/formFieldSelector.vue'
	import PropTag from './prop/propTag.vue'
	import PropListenerInfo from './prop/propListenerInfo.vue'
	import XnFormContainer from '@/components/XnFormContainer/index.vue'
	import XnUserSelector from '@/components/XnUserSelector/index.vue'
	import XnGroupSelector from '@/components/XnGroupSelector/index.vue'

	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		recordData: { type: Object, default: () => {} },
		executionListenerArray: { type: Array, default: () => [] },
		selectorApiFunction: { type: Object, default: () => {} },
		formFieldListValue: { type: Array, default: () => [] },
		participateProviderSelectorForCustomArray: { type: Array, default: () => [] }
	})
	const emit = defineEmits(['update:modelValue'])
	const nodeTitleRef = ref()
	const propExecutionListenerInfoRef = ref()
	const userSelectorPlusRef = ref()
	const groupSelectorRef = ref()
	const formFieldSelectorRef = ref()
	const childNode = ref({})
	const drawer = ref(false)
	const isEditTitle = ref(false)
	const activeKey = ref('1')
	const form = ref({})
	const nodeLegal = ref(false)
	const userTypeForm = ref({
		selectMode: 'SINGLE',
		selectType: 'USER'
	})
	const executionListenerInfo = cloneDeep(config.listener.serviceTaskExecutionListenerInfo)
	// 用户选择类型
	const userSelectionType = ref('')
	const userSelectionTypeList = cloneDeep(config.serviceTaskConfig.userSelectionTypeList)
	// 自选审批人员是否单选
	const selectModeList = cloneDeep(config.userTaskConfig.selectModeList)
	// 自选审批人数据类型
	const selectTypeList = cloneDeep(config.userTaskConfig.selectTypeList)
	watch(props, (newValue) => {
		if (newValue.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		// eslint-disable-next-line vue/no-mutating-props
		childNode.value = props.modelValue
	})
	const show = () => {
		form.value = {}
		form.value = cloneDeep(childNode.value)
		nodeLegal.value = form.value.dataLegal
		drawer.value = true
		if (!isEmpty(form.value.properties.participateInfo)) {
			userSelectionType.value = form.value.properties.participateInfo[0].key
			userTypeForm.value.formUserData = form.value.properties.participateInfo[0].value
			// 如果是发起人自选或其他形式的
			form.value.properties.participateInfo.forEach((item) => {
				// 如果是发起人自选审批人
				if (item.key === 'CUSTOM') {
					userTypeForm.value.selectMode = item.extJson.selectMode
					userTypeForm.value.selectType = item.extJson.selectType
				}
			})
		} else {
			userSelectionType.value = 'USER'
			userTypeForm.value = {}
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
		if (!nodeLegal.value) {
			message.warning('请选择抄送人员！')
			return
		}
		form.value.properties.executionListenerInfo = propExecutionListenerInfoRef.value.selectedListenerList()
		form.value.dataLegal = true
		emit('update:modelValue', form.value)
		drawer.value = false
	}
	const delNode = () => {
		emit('update:modelValue', childNode.value.childNode)
	}
	// 选择器回调
	const callClick = (value) => {
		nodeLegal.value = !isEmpty(value.label)
		if (userSelectionType.value === 'USER' || userSelectionType.value === 'USER_GROUP') {
			form.value.properties.participateInfo[0] = value
		} else {
			const result = []
			const obj = {}
			obj.key = userSelectionType.value
			obj.label = userSelectionTypeList.filter((item) => item.value === userSelectionType.value)[0].label
			obj.value = value.model
			result.push(obj)
			form.value.properties.participateInfo = result
		}
	}
	// 选择抄送人员类型
	const selectionClick = (value) => {
		// 当这个动作发生的时候，清空自定义表单中的输入值
		userTypeForm.value.formUserData = ''
		userSelectionType.value = value
		// 选择了发起人自选后
		if (value === 'CUSTOM') {
			const result = []
			const obj = {}
			obj.key = userSelectionType.value
			obj.label = userSelectionTypeList.filter((item) => item.value === userSelectionType.value)[0].label
			obj.value = value.model
			obj.extJson = {
				selectMode: userTypeForm.value.selectMode,
				selectType: userTypeForm.value.selectType
			}
			result.push(obj)
			form.value.properties.participateInfo = result
			nodeLegal.value = true
			return
		}
		form.value.properties.participateInfo = []
		nodeLegal.value = false
	}
	// 打开选择器
	const openSelector = () => {
		let data = form.value.properties.participateInfo
		if (userSelectionType.value === 'USER') {
			if (typeof props.selectorApiFunction.orgTreeApi !== 'function') {
				message.warning('未配置选择器需要的orgTreeApi接口')
				return
			}
			if (typeof props.selectorApiFunction.userPageApi !== 'function') {
				message.warning('未配置选择器需要的userPageApi接口')
				return
			}
			userSelectorPlusRef.value.showUserPlusModal(data)
		} else if (userSelectionType.value === 'USER_GROUP') {
			if (typeof props.selectorApiFunction.groupPageApi !== 'function') {
				message.warning('未配置选择器需要的groupPageApi接口')
				return
			}
			groupSelectorRef.value.showModel(data)
		} else if (userSelectionType.value === 'FORM_USER') {
			formFieldSelectorRef.value.openModal(data[0], 'xnUserSelector', '表单人员选择')
		} else if (userSelectionType.value === 'FORM_ORG') {
			formFieldSelectorRef.value.openModal(data[0], 'xnOrgSelector', '表单机构选择')
		} else if (userSelectionType.value === 'FORM_POSITION') {
			formFieldSelectorRef.value.openModal(data[0], 'xnPosSelector', '表单职位选择')
		} else if (userSelectionType.value === 'FORM_ROLE') {
			formFieldSelectorRef.value.openModal(data[0], 'xnRoleSelector', '表单角色选择')
		}
	}
	// 监听自定义表单人员输入
	const customFormUser = () => {
		if (userTypeForm.value.formUserData) {
			form.value.properties.participateInfo = [
				{
					key: userSelectionType.value,
					label: userSelectionTypeList.filter((item) => item.value === userSelectionType.value)[0].label,
					value: userTypeForm.value.formUserData
				}
			]
			nodeLegal.value = true
		} else {
			nodeLegal.value = false
		}
	}
	// 自选人数是否单个
	const selectModeChange = (value) => {
		form.value.properties.participateInfo[0].extJson.selectMode = value
	}
	// 自选人类型
	const selectTypeChange = (value) => {
		form.value.properties.participateInfo[0].extJson.selectType = value
	}
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const participateInfo = childNode.properties.participateInfo
			if (participateInfo.length > 0) {
				let resultArray = []
				if (participateInfo[0].label.indexOf(',') !== -1) {
					resultArray = participateInfo[0].label.split(',')
				} else {
					resultArray.push(participateInfo[0].label)
				}
				return resultArray.toString()
			} else {
				// return '未选择抄送人';
				return false
			}
		} else {
			return false
		}
	}
</script>
