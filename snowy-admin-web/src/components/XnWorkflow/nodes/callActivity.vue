<template>
	<div class="node-wrap">
		<div class="node-wrap-box" @click="show">
			<div class="title" style="background: #a83eff">
				<SisternodeOutlined class="icon" />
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
			:width="900"
			:body-style="{ 'padding-top': '0px' }"
			@close="close"
		>
			<template #title>
				<div class="node-wrap-drawer__title">
					<label v-if="!isEditTitle" @click="editTitle"
						>{{ form.title }}<edit-outlined class="node-wrap-drawer-title-edit"
					/></label>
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
					<a-tab-pane key="1" tab="基础配置" force-render>
						<span class="left-span-label">配置子流程</span>
						<a-alert type="info" class="mt-3 mb-3">
							<template #message>
								当主流程到达子流程时，会自动跳过子流程的
								<a-tag color="rgb(87, 106, 149)">发起申请</a-tag>节点。
								<br />
								如果子流程的第二个节点如果为
								<a-tag color="rgb(255, 148, 62)">审核人</a-tag>
								节点，那么表单属性必须是可填写或者是不依赖于
								<a-tag color="rgb(87, 106, 149)">发起申请</a-tag>节点。
							</template>
						</a-alert>
						<a-form ref="callActivityFormRef" :model="formData" layout="vertical">
							<a-form-item
								label="流程选择"
								name="subProcessModelId"
								:rules="[{ required: true, message: '请选择流程' }]"
							>
								<xn-model-selector
									:model-page-api="selectorApiFunction.modelPageApi"
									:model-detail-by-id-list-api="selectorApiFunction.modelDetailByIdListApi"
									v-model:value="formData.subProcessModelId"
									:radioModel="true"
									:processModelId="recordData.id"
									resultDataType="stringIdInterval"
									@onChange="onBackArray"
								/>
							</a-form-item>
						</a-form>
						<div v-if="subProcessModelChartShow">
							<span class="left-span-label">子流程预览</span>
							<flow-chart
								:model-value="subProcessModelJson"
								:styleWidth="850"
								class="mt-3"
								:selector-api-function="selectorApiFunction"
							/>
						</div>
					</a-tab-pane>
					<a-tab-pane key="2" tab="映射配置" force-render>
						<span class="left-span-label">表单字段映射</span>
						<a-divider style="margin: 10px 0" />
						<field-mapping-form
							ref="fieldMappingFormRef"
							:form-data="fieldMappingFormData"
							:columns-list-data="nodeFormFieldConfigList"
							:add-button="fieldAddButton"
							:delete-button="fieldDeleteButton"
							class="mb-3"
						/>
						<span class="left-span-label">流程变量名</span>
						<a-divider style="margin: 10px 0" />
						<field-mapping-form
							ref="mappingFormRef"
							:form-data="mappingFormData"
							:columns-list-data="otherMappingConfigList"
							:add-button="true"
							:delete-button="true"
							class="mb-3"
						/>
					</a-tab-pane>
					<a-tab-pane key="3" tab="执行监听" force-render>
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
				<a-button @click="close">取消</a-button>
			</template>
		</xn-form-container>
	</div>
</template>

<script setup name="callActivity">
	import { cloneDeep, isEmpty } from 'lodash-es'
	import FlowChart from '../chart/index.vue'
	import FieldMappingForm from './prop/fieldMappingForm.vue'
	import PropListenerInfo from './prop/propListenerInfo.vue'
	import XnModelSelector from '@/components/XnModelSelector/index.vue'
	import tool from '@/utils/tool'
	import core from '../core/index.js'
	import config from './config/config.js'
	import AddNode from './addNode.vue'
	import XnFormContainer from '@/components/XnFormContainer/index.vue'

	const activeKey = ref('1')
	const childNode = ref({})
	const drawer = ref(false)
	const isEditTitle = ref(false)
	const form = ref({})
	const emit = defineEmits(['update:modelValue', 'deleteParalle'])
	const nodeTitleRef = ref()
	const callActivityFormRef = ref()
	const formData = ref({})
	const mappingFormRef = ref()
	const subProcessModelChartShow = ref(false)
	const subProcessModelJson = ref({})
	const fieldMappingFormRef = ref()
	const fieldMappingFormData = ref([])
	const mappingFormData = ref([])
	const propExecutionListenerInfoRef = ref()
	const executionListenerInfo = cloneDeep(config.listener.callActivityExecutionListenerInfo)
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		formFieldListValue: { type: Array, default: () => [] },
		recordData: { type: Object, default: () => {} },
		processConfigInfo: { type: Object, default: () => {} },
		executionListenerArray: { type: Array, default: () => [] },
		taskListenerArray: { type: Array, default: () => [] },
		selectorApiFunction: { type: Object, default: () => {} }
	})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
	const fieldAddButton = ref(true)
	const fieldDeleteButton = ref(true)
	const staticDesignFormMappingField = {
		type: 'input',
		label: '源字段名',
		name: 'source',
		placeholder: '请选择源字段名',
		rules: {
			required: true,
			message: ''
		},
		width: '35%'
	}
	const designFormMappingField = ref({})
	const otherFormMappingField = {
		type: 'input',
		label: '源变量名',
		name: 'source',
		placeholder: '请输入源变量名',
		rules: {
			required: true,
			message: ''
		},
		width: '35%'
	}
	const otherMappingConfigList = ref([])
	const nodeFormFieldConfigList = ref([])
	const staticNodeFormFieldConfigList = [
		{
			type: 'select',
			label: '映射类型',
			name: 'type',
			placeholder: '请选择映射类型',
			rules: {
				required: true,
				message: ''
			},
			options: [
				{
					label: '输入',
					value: 'IN'
				},
				{
					label: '输出',
					value: 'OUT'
				}
			]
		},
		{
			type: 'input',
			label: '目标字段名',
			name: 'target',
			placeholder: '请输入目标字段名',
			rules: {
				required: true,
				message: ''
			},
			width: '35%'
		}
	]
	const show = () => {
		drawer.value = true
		form.value = {}
		form.value = cloneDeep(childNode.value)
		// 回显流程模型ID
		formData.value.subProcessModelId = form.value.properties.configInfo.subProcessModelId
		selectorModel(form.value.properties.configInfo.subProcessModelId)
		// 为子流程创建字段列表
		if (props.formFieldListValue) {
			const cloneFieldList = cloneDeep(props.formFieldListValue)
			const codefieldList = core.getListField(cloneFieldList)
			fieldMappingFormData.value = codefieldList.map((m) => {
				return {
					label: m.label,
					source: props.recordData.writeDataTable === 'YES' || m.selectTable ? m.selectTable + '.' + m.key : m.key,
					type: 'IN',
					target: m.key
				}
			})
		}
		// 回显其他变量
		if (!isEmpty(form.value.properties.variableMappingInfo)) {
			mappingFormData.value = form.value.properties.variableMappingInfo
		}
		// 回显字段变量
		if (!isEmpty(form.value.properties.fieldMappingInfo)) {
			const fieldMappingInfo = form.value.properties.fieldMappingInfo
			fieldMappingInfo.forEach((item) => {
				const obj = fieldMappingFormData.value.find((f) => f.source === item.source)
				if (obj) {
					obj.type = item.type
					obj.target = item.target
					obj.label = item.label
				} else {
					fieldMappingFormData.value.push(item)
				}
			})
		}
		// 设置其他映射的 ---
		otherMappingConfigList.value = cloneDeep(staticNodeFormFieldConfigList)
		otherMappingConfigList.value.unshift(otherFormMappingField)
		otherMappingConfigList.value[2].label = '目标变量名'
		otherMappingConfigList.value[2].placeholder = '请输入目标变量名'
		// 设置字段映射的 ---
		nodeFormFieldConfigList.value = cloneDeep(staticNodeFormFieldConfigList)
		// 判断表单类型，让字段映射地方灵活配置
		if (props.recordData.formType === 'DESIGN') {
			// 给选择字段的下拉框赋值
			designFormMappingField.value = cloneDeep(staticDesignFormMappingField)
			nodeFormFieldConfigList.value.unshift(designFormMappingField.value)
			nodeFormFieldConfigList.value.unshift({
				type: 'text',
				label: '字段名',
				name: 'label',
				width: '15%'
			})
		} else {
			nodeFormFieldConfigList.value.unshift(staticDesignFormMappingField)
		}
	}
	const delNode = () => {
		emit('update:modelValue', childNode.value.childNode)
		emit('deleteParalle')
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
		callActivityFormRef.value
			.validate()
			.then((values) => {
				form.value.dataLegal = true
				form.value.properties.configInfo.subProcessModelId = values.subProcessModelId
				// 表单变量
				fieldMappingFormRef.value
					.validate()
					.then(() => {
						mappingFormRef.value
							.validate()
							.then(() => {
								// 执行监听
								form.value.properties.executionListenerInfo = propExecutionListenerInfoRef.value.selectedListenerList()
								// 字段与变量映射数据
								form.value.properties.fieldMappingInfo = fieldMappingFormRef.value.getData()
								form.value.properties.variableMappingInfo = mappingFormRef.value.getData()
								emit('update:modelValue', form.value)
								drawer.value = false
							})
							.catch((err) => {})
					})
					.catch((err) => {})
			})
			.catch((err) => {})
	}
	const close = () => {
		drawer.value = false
		formData.value = {}
		otherMappingConfigList.value = []
		designFormMappingField.value = {}
		fieldMappingFormData.value = []
		nodeFormFieldConfigList.value = []
	}
	const onBackArray = (array) => {
		form.value.properties.subProcessModelName = !isEmpty(array) ? array[0].name : ''
		selectorModel(!isEmpty(array) ? array[0].id : '')
	}
	// 通过id查询模型，并显示子流程的流程图
	const selectorModel = (modelId) => {
		if (!isEmpty(modelId)) {
			if (typeof props.selectorApiFunction.modelDetail !== 'function') {
				return
			}
			if (!isEmpty(modelId)) {
				// 查询模型
				const param = {
					id: modelId
				}
				props.selectorApiFunction.modelDetail(param).then((data) => {
					subProcessModelJson.value = JSON.parse(data.processJson)
					subProcessModelChartShow.value = true
				})
			}
		} else {
			// 将其隐藏
			subProcessModelJson.value = {}
			subProcessModelChartShow.value = false
		}
	}
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const callActivityName = childNode.properties.subProcessModelName
			if (!isEmpty(callActivityName)) {
				return callActivityName
			} else {
				return false
			}
		} else {
			return false
		}
	}
</script>
