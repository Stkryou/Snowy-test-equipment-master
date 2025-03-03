<template>
	<div class="branch-wrap">
		<div class="branch-box-wrap">
			<div class="branch-box">
				<a-button class="add-branch" type="primary" shape="round" @click="addTerm"> 添加包容 </a-button>
				<div v-for="(item, index) in childNode.conditionNodeList" :key="index" class="col-box">
					<div class="condition-node">
						<div class="condition-node-box">
							<div class="auto-judge" @click="show(index)">
								<div v-if="index != 0" class="sort-left" @click.stop="arrTransfer(index, -1)">
									<left-outlined />
								</div>
								<div class="title">
									<span class="node-title">{{ item.title }}</span>
									<span class="priority-title">包容{{ item.properties.configInfo.priorityLevel }}</span>
									<close-outlined class="close" @click.stop="delTerm(index)" />
								</div>
								<div class="content">
									<span v-if="toText(childNode, index, 'verify')">{{ toText(childNode, index) }}</span>
									<span v-else class="placeholder">请设置条件</span>
								</div>
								<div
									v-if="index !== childNode.conditionNodeList.length - 1"
									class="sort-right"
									@click.stop="arrTransfer(index)"
								>
									<right-outlined />
								</div>
							</div>
							<add-node v-model="item.childNode" :node-item="item" />
						</div>
					</div>
					<slot v-if="item.childNode" :node="item" />
					<div v-if="index === 0" class="top-left-cover-line" />
					<div v-if="index === 0" class="bottom-left-cover-line" />
					<div v-if="index === childNode.conditionNodeList.length - 1" class="top-right-cover-line" />
					<div v-if="index === childNode.conditionNodeList.length - 1" class="bottom-right-cover-line" />
				</div>
			</div>
			<add-node v-model="childNode.childNode" :parent-data="childNode" />
		</div>

		<xn-form-container
			v-model:open="drawer"
			:destroy-on-close="true"
			:width="800"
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
					<a-tab-pane key="1" tab="条件配置" force-render>
						<a-form layout="vertical">
							<div class="mb-2">
								<span class="left-span-label">配置要执行的条件</span>
							</div>
							<p style="margin-bottom: 2px">
								<a-button type="primary" round @click="addDynamicValidateForm" size="small">
									<plus-outlined />
									增加条件组
								</a-button>
							</p>
							<a-form-item v-for="(domain, index) in dynamicValidateForm" :key="index">
								<a-divider style="margin: 10px 0" />
								<a-row>
									<a-col :span="22">
										<a-table :data-source="domain" size="small" :pagination="false">
											<a-table-column data-index="field" title="条件字段" :width="140">
												<template #default="{ record }">
													<a-select
														v-model:value="record.field"
														placeholder="请选择"
														v-if="recordData.formType === 'DESIGN'"
													>
														<a-select-option
															v-for="formField in fieldList"
															:key="formField.model"
															:value="formField.model"
															@click="fieldItemSelectClick(record, formField)"
														>
															{{ formField.label }}
														</a-select-option>
													</a-select>
													<a-input v-model:value="record.field" placeholder="条件" v-else />
												</template>
											</a-table-column>
											<a-table-column data-index="label" title="描述">
												<template #default="{ record }">
													<a-input v-model:value="record.label" placeholder="描述" />
												</template>
											</a-table-column>
											<a-table-column data-index="operator" :width="140">
												<template #title>
													<a-tooltip>
														<template #title
															>注：自定义表单模式下条件选择完全放开，中文字段不可以使用大于、大于等于、小于、小于等于！</template
														>
														<question-circle-outlined />
														运算符
													</a-tooltip>
												</template>
												<template #default="{ record }">
													<a-select v-model:value="record.operator" placeholder="请选择">
														<a-select-option value="==" v-if="isSelectOption(record, '==')">等于</a-select-option>
														<a-select-option value="!=" v-if="isSelectOption(record, '!=')">不等于</a-select-option>
														<a-select-option value=">" v-if="isSelectOption(record, '>')">大于</a-select-option>
														<a-select-option value=">=" v-if="isSelectOption(record, '>=')">大于等于</a-select-option>
														<a-select-option value="<" v-if="isSelectOption(record, '<')">小于</a-select-option>
														<a-select-option value="<=" v-if="isSelectOption(record, '<=')">小于等于</a-select-option>
														<a-select-option value="include" v-if="isSelectOption(record, 'include')">
															包含
														</a-select-option>
														<a-select-option value="notInclude" v-if="isSelectOption(record, 'notInclude')">
															不包含
														</a-select-option>
													</a-select>
												</template>
											</a-table-column>
											<a-table-column data-index="value" :width="140">
												<template #title>
													<a-tooltip>
														<template #title>中文字段需判断等于，值必须加入英文双引号</template>
														<question-circle-outlined />
														值
													</a-tooltip>
												</template>
												<template #default="{ record }">
													<xn-user-selector
														v-if="record.type === 'xnUserSelector'"
														:org-tree-api="selectorApiFunction.orgTreeApi"
														:user-page-api="selectorApiFunction.userPageApi"
														:radioModel="true"
														dataType="string"
														v-model:value="record.value"
													/>
													<xn-org-selector
														v-else-if="record.type === 'xnOrgSelector'"
														:org-tree-api="selectorApiFunction.orgTreeApi"
														:org-page-api="selectorApiFunction.orgPageApi"
														:radioModel="true"
														dataType="string"
														v-model:value="record.value"
													/>
													<xn-position-selector
														v-else-if="record.type === 'xnPosSelector'"
														:org-tree-api="selectorApiFunction.orgTreeApi"
														:position-page-api="selectorApiFunction.posPageApi"
														:radioModel="true"
														dataType="string"
														v-model:value="record.value"
													/>
													<xn-role-selector
														v-else-if="record.type === 'xnRoleSelector'"
														:org-tree-api="selectorApiFunction.orgTreeApi"
														:role-page-api="selectorApiFunction.rolePageApi"
														:radioModel="true"
														dataType="string"
														v-model:value="record.value"
													/>
													<xn-group-selector
														v-else-if="record.type === 'xnGroupSelector'"
														:data-page-api="selectorApiFunction.groupPageApi"
														:radioModel="true"
														dataType="string"
														v-model:value="record.value"
													/>
													<a-select
														v-else-if="
															record.type === 'select' || record.type === 'checkbox' || record.type === 'radio'
														"
														v-model:value="record.value"
														placeholder="请选择参数"
														:options="selectOptions(record.key)"
														@change="recordSelectClick(record)"
													/>
													<div v-else>
														<a-input v-model:value="record.value" placeholder="值" />
													</div>
												</template>
											</a-table-column>
											<a-table-column data-index="value" :width="55">
												<template #title>
													<a-button type="primary" size="small" @click="addConditionList(index)"> 增加 </a-button>
												</template>
												<template #default="{ index }">
													<a-button
														size="small"
														type="primary"
														danger
														ghost
														@click="deleteConditionList(index, domain)"
													>
														移除
													</a-button>
												</template>
											</a-table-column>
										</a-table>
									</a-col>
									<a-col :span="2" class="deleteIcon">
										<minus-circle-two-tone class="minusCircle" @click="delDomains(index)" />
									</a-col>
								</a-row>
							</a-form-item>
						</a-form>
					</a-tab-pane>
					<a-tab-pane key="2" tab="执行监听" force-render>
						<prop-listener-info
							ref="propExecutionListenerInfoRef"
							:listenerValue="form.properties.executionListenerInfo"
							:defaultListenerList="executionListenerInfo"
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
	</div>
</template>

<script setup name="inclusiveGateway">
	import { cloneDeep, isEmpty } from 'lodash-es'
	import { message } from 'ant-design-vue'
	import config from './config/config.js'
	import core from '../core/index.js'
	import AddNode from './addNode.vue'
	import PropListenerInfo from './prop/propListenerInfo.vue'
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
		executionListenerArray: { type: Array, default: () => [] },
		taskListenerArray: { type: Array, default: () => [] },
		selectorApiFunction: { type: Object, default: () => {} },
		participateProviderSelectorForCustomArray: { type: Array, default: () => [] }
	})
	const emit = defineEmits(['update:modelValue'])
	const nodeTitleRef = ref()
	const propExecutionListenerInfoRef = ref()
	const childNode = ref({})
	const drawer = ref(false)
	const isEditTitle = ref(false)
	const index = ref(0)
	const form = ref({})
	const dynamicValidateForm = ref([])
	const fieldList = ref([])
	const activeKey = ref('1')
	const executionListenerInfo = cloneDeep(config.listener.exclusiveGatewayExecutionListenerInfo)
	const operatorList = cloneDeep(config.exclusiveGatewayConfig.operatorList)
	watch(props, (newValue) => {
		if (newValue.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
		const codefieldList = core.getListField(props.formFieldListValue)
		// 把字段给掏出来
		fieldList.value = codefieldList.map((m) => {
			let type = m.type //slider rate number
			if (type === 'slider' || type === 'rate' || type === 'number') {
				m.type = 'number'
			}
			return {
				key: m.key,
				label: m.label,
				model: props.recordData.writeDataTable === 'YES' || m.selectTable ? m.selectTable + '.' + m.model : m.model,
				type: m.type,
				options: m.options.options ? m.options.options : []
			}
		})
	})
	const show = (value) => {
		index.value = value
		form.value = {}
		form.value = cloneDeep(childNode.value.conditionNodeList[value])
		drawer.value = true
		dynamicValidateForm.value = form.value.properties.conditionInfo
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
		form.value.properties.conditionInfo = dynamicValidateForm.value
		form.value.properties.executionListenerInfo = propExecutionListenerInfoRef.value.selectedListenerList()
		if (!isNodeLegal(form.value)) {
			message.warning('请填写完所有项！')
			form.value.dataLegal = false
			return
		}
		form.value.dataLegal = true
		childNode.value.conditionNodeList[index.value] = form.value
		setCalibration()
		drawer.value = false
	}
	const isSelectOption = (record, value) => {
		const numberArray = ['number']
		const stringArray = ['input', 'textarea', 'time', 'editor', 'radio']
		const arrayArray = [
			'date',
			'select',
			'checkbox',
			'uploadFile',
			'uploadImg',
			'treeSelect',
			'xnUserSelector',
			'xnOrgSelector',
			'xnPosSelector',
			'xnRoleSelector',
			'xnGroupSelector'
		]
		// 数字、数组、字符串
		// 大于、小于、等于 | 包含、不包含 | 等于、包含、不包含
		const formType = props.recordData.formType
		if (formType === 'DESIGN') {
			const fieldType = record.type
			let resultBoolean = false
			if (record.field) {
				// 匹配组件类型
				const numberType = numberArray.find((f) => f === fieldType)
				const stringType = stringArray.find((f) => f === fieldType)
				const arrayType = arrayArray.find((f) => f === fieldType)
				// 匹配条件类型
				const numberValue = value === '>=' || value === '<=' || value === '=='
				const stringValue = value === 'include' || value === 'notInclude'
				const arrayValue = value === 'include' || value === 'notInclude'
				if (arrayType && arrayValue) {
					resultBoolean = true
					return resultBoolean
				}
				if (stringType && stringValue) {
					resultBoolean = true
					return resultBoolean
				}
				if (numberType && numberValue) {
					resultBoolean = true
					return resultBoolean
				}
			}
			return resultBoolean
		} else {
			return true
		}
	}
	// 校验此条件是否通过
	const isNodeLegal = (data) => {
		const priorityLevel = data.properties.configInfo.priorityLevel
		const len = childNode.value.conditionNodeList.length
		const priorityLevelMax = childNode.value.conditionNodeList[len - 1].properties.configInfo.priorityLevel
		// 如果往其他条件的分支中增加，那我们一视同仁
		if (priorityLevelMax === priorityLevel) {
			if (dynamicValidateForm.value.length > 0) {
				for (let i = 0; i < dynamicValidateForm.value.length; i++) {
					const obj = dynamicValidateForm.value[i]
					if (obj.length > 0) {
						return isNodeLegalItem()
					}
				}
			} else {
				return true
			}
		} else {
			return isNodeLegalItem()
		}
	}
	// 行内条件选择时触发
	const fieldItemSelectClick = (record, formField) => {
		record.key = formField.key
		record.label = formField.label
		record.type = formField.type
		record.operator = undefined
		record.value = undefined
	}
	// 设置校验
	const setCalibration = () => {
		// 在数据返回更新之前，我要顺手吧优先级最后的条件校验设置为 true，管他设没设
		for (let i = 0; i < childNode.value.conditionNodeList.length; i++) {
			let conditionNode = childNode.value.conditionNodeList[i]
			// 取到优先级
			const priorityLevel = conditionNode.properties.configInfo.priorityLevel
			// 如果是最高的
			if (priorityLevel === childNode.value.conditionNodeList.length) {
				// 给成通过，不管他的条件，本身优先级最后的就是其他条件进入，一般也不设
				conditionNode.dataLegal = true
			} else {
				// 其他地方的，判断是否有条件，无条件的统统给 false
				if (conditionNode.properties.conditionInfo.length === 0) {
					conditionNode.dataLegal = false
				}
			}
		}
	}
	const isNodeLegalItem = () => {
		let objNum = 0
		let successNum = 0
		if (dynamicValidateForm.value.length > 0) {
			for (let i = 0; i < dynamicValidateForm.value.length; i++) {
				const obj = dynamicValidateForm.value[i]
				let objNumItem = 0
				if (!isEmpty(obj)) {
					for (let a = 0; a < obj.length; a++) {
						objNumItem++
						if (isObjLegal(obj[a])) {
							successNum++
						}
					}
					objNum = objNum + objNumItem
				} else {
					objNum++
				}
			}
		}
		if (successNum !== 0) {
			if (objNum === successNum) {
				return true
			}
		}
		return false
	}
	// 校验对象中是否有空值
	const isObjLegal = (obj) => {
		let a = 0
		for (let b in obj) {
			if (!obj[b] && b !== 'valueLabel') {
				a++
			}
		}
		return a === 0
	}
	// 增加条件组
	const addDynamicValidateForm = () => {
		dynamicValidateForm.value.push([])
	}
	// 删除条件组
	const delDomains = (index) => {
		dynamicValidateForm.value.splice(index, 1)
	}
	const addTerm = () => {
		const condition = core.addExclusiveTerm('sequenceFlow', childNode.value, '条件')
		if (condition) {
			childNode.value.conditionNodeList.push(condition)
		}
	}
	const delTerm = (index) => {
		childNode.value.conditionNodeList.splice(index, 1)
		if (childNode.value.conditionNodeList.length === 1) {
			if (childNode.value.childNode) {
				// 如果有子项
				if (!isEmpty(childNode.value.conditionNodeList[0].childNode)) {
					reData(childNode.value.conditionNodeList[0].childNode, childNode.value.childNode)
				} else {
					childNode.value.conditionNodeList[0].childNode = childNode.value.childNode
				}
			}
			emit('update:modelValue', childNode.value.conditionNodeList[0].childNode)
		}
	}
	const reData = (data, addData) => {
		if (!isEmpty(data)) {
			data.childNode = addData
		} else {
			reData(data.childNode, addData)
		}
	}
	const arrTransfer = (index, type = 1) => {
		childNode.value.conditionNodeList[index] = childNode.value.conditionNodeList.splice(
			index + type,
			1,
			childNode.value.conditionNodeList[index]
		)[0]
		childNode.value.conditionNodeList.map((item, index) => {
			item.properties.configInfo.priorityLevel = index + 1
		})
		setCalibration()
		emit('update:modelValue', childNode.value)
	}
	const addConditionList = (index) => {
		const domainsObj = {
			label: '',
			key: '',
			operator: undefined,
			value: undefined,
			valueLabel: '',
			type: null
		}
		dynamicValidateForm.value[index].push(domainsObj)
	}
	const deleteConditionList = (index, domain) => {
		domain.splice(index, 1)
	}
	const toText = (childNode, index, verify) => {
		const conditionList = childNode.conditionNodeList[index].properties.conditionInfo
		const priorityLevel = childNode.conditionNodeList[index].properties.configInfo.priorityLevel
		const len = childNode.conditionNodeList.length
		const priorityLevelMax = childNode.conditionNodeList[len - 1].properties.configInfo.priorityLevel
		if (JSON.stringify(conditionList) !== undefined && conditionList.length > 0) {
			let text = ''
			for (let i = 0; i < conditionList.length; i++) {
				for (let j = 0; j < conditionList[i].length; j++) {
					// 转换value的label属性
					initValueLabel(conditionList[i][j], verify)
					if (j + 1 !== conditionList[i].length) {
						text =
							text +
							conditionList[i][j].label +
							getOperatorLabel(conditionList[i][j].operator) +
							getValueLabel(conditionList[i][j]) +
							' 且 '
					} else {
						text =
							text +
							conditionList[i][j].label +
							getOperatorLabel(conditionList[i][j].operator) +
							getValueLabel(conditionList[i][j])
					}
				}
				if (i + 1 !== conditionList.length) {
					text = text + ' 或 '
				}
			}
			return text
		} else if (conditionList.length === 0 && priorityLevel < priorityLevelMax) {
			return false
		} else {
			return '其他条件进入此流程'
		}
	}
	// 通过value 获取界面显示的label汉字
	const getOperatorLabel = (value) => {
		return operatorList.find((item) => item.value === value).label
	}
	// 获得下拉数据
	const selectOptions = (key) => {
		return fieldList.value.find((f) => f.key === key).options
	}
	// 下拉框赋值
	const recordSelectClick = (record) => {
		const key = record.key
		const options = fieldList.value.find((f) => f.key === key).options
		record.valueLabel = options.find((f) => f.value === record.value).label
	}
	// 获得显示文字
	const getValueLabel = (condition) => {
		const type = condition.type
		const value = condition.value
		const valueLabel = condition.valueLabel
		if (
			type === 'xnUserSelector' ||
			type === 'xnOrgSelector' ||
			type === 'xnRoleSelector' ||
			type === 'xnPosSelector' ||
			type === 'xnGroupSelector' ||
			type === 'select' ||
			type === 'redio' ||
			type === 'checkbox'
		) {
			return valueLabel
		} else {
			return value
		}
	}
	// 翻译用户
	const initValueLabel = (condition, verify) => {
		const type = condition.type
		const value = condition.value
		if (!value) {
			condition.valueLabel = ''
			return
		}
		if (!verify) {
			if (type === 'xnUserSelector') {
				if (value) {
					const searchParam = {
						idList: [value]
					}
					props.selectorApiFunction.getUserListByIdList(searchParam).then((data) => {
						condition.valueLabel = data[0] ? data[0].name : ''
					})
				}
			}
			if (type === 'xnOrgSelector') {
				if (value) {
					const searchParam = {
						idList: [value]
					}
					props.selectorApiFunction.getOrgListByIdList(searchParam).then((data) => {
						condition.valueLabel = data[0] ? data[0].name : ''
					})
				}
			}
			if (type === 'xnRoleSelector') {
				if (value) {
					const searchParam = {
						idList: [value]
					}
					props.selectorApiFunction.getRoleListByIdList(searchParam).then((data) => {
						condition.valueLabel = data[0] ? data[0].name : ''
					})
				}
			}
			if (type === 'xnPosSelector') {
				if (value) {
					const searchParam = {
						idList: [value]
					}
					props.selectorApiFunction.getPositionListByIdList(searchParam).then((data) => {
						condition.valueLabel = data[0] ? data[0].name : ''
					})
				}
			}
			if (type === 'xnGroupSelector') {
				if (value) {
					const searchParam = {
						idList: [value]
					}
					props.selectorApiFunction.getGroupListByIdList(searchParam).then((data) => {
						condition.valueLabel = data[0] ? data[0].name : ''
					})
				}
			}
		}
	}
</script>
<style scoped>
	.deleteIcon {
		display: flex;
		justify-content: center;
		align-items: center;
	}
	.minusCircle {
		font-size: 25px;
	}
</style>
