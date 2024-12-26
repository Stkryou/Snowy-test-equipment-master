<template>
	<div class="branch-wrap">
		<div class="branch-box-wrap">
			<div class="branch-box" style="margin-top: 0px">
				<div v-for="(item, index) in childNode.conditionNodeList" :key="index" class="col-box">
					<div class="condition-node">
						<div class="condition-node-box">
							<a-tooltip placement="left">
								<template #title v-if="item.properties && item.properties.commentList.length > 0">
									<div v-for="comment in item.properties.commentList" :key="comment.id">
										{{ comment.userName }}于{{ comment.approveTime }}
										<a-tag color="rgb(212, 212, 212)">{{ comment.operateText }}</a-tag
										>，意见：{{ comment.comment }}
									</div>
								</template>
								<div :class="getClassName(item)">
									<div class="auto-judge">
										<div class="title">
											<span class="node-title">{{ item.title }}</span>
											<span class="priority-title">包容{{ item.properties.configInfo.priorityLevel }}</span>
										</div>
										<div class="content">
											<span>{{ toText(childNode, index) }}</span>
										</div>
									</div>
								</div>
							</a-tooltip>
							<add-nodes v-model="item.childNode" />
						</div>
					</div>
					<slot v-if="item.childNode" :node="item"></slot>
					<div v-if="index == 0" class="top-left-cover-line"></div>
					<div v-if="index == 0" class="bottom-left-cover-line"></div>
					<div v-if="index == childNode.conditionNodeList.length - 1" class="top-right-cover-line"></div>
					<div v-if="index == childNode.conditionNodeList.length - 1" class="bottom-right-cover-line"></div>
				</div>
			</div>
			<add-nodes v-model="childNode.childNode" :parent-data="childNode" />
		</div>
	</div>
</template>

<script setup>
	import AddNodes from './cAddNode.vue'
	import core from '@/components/XnWorkflow/core'
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		formFieldListValue: { type: Array, default: () => [] },
		currentActivityId: { type: String, default: () => '' },
		currentActivityNames: { type: String, default: () => '' },
		selectorApiFunction: { type: Object, default: () => ({}) }
	})
	const childNode = ref({})
	const fieldList = ref([])
	const index = ref(0)
	const operatorList = [
		{
			label: '等于',
			value: '=='
		},
		{
			label: '不等于',
			value: '!='
		},
		{
			label: '大于',
			value: '>'
		},
		{
			label: '大于等于',
			value: '>='
		},
		{
			label: '小于',
			value: '<'
		},
		{
			label: '小于等于',
			value: '<='
		},
		{
			label: '包含',
			value: 'include'
		},
		{
			label: '不包含',
			value: 'notInclude'
		}
	]
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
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
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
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
	const getClassName = (node) => {
		if (node && node.properties && node.properties.commentList.length > 0) {
			return 'node-state-label'
		}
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
		}
	}
</script>

<style lang="less" scoped>
	.workflow-design .condition-node {
		min-height: 200px !important;
	}
</style>
