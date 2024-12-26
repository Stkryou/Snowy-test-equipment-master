<template>
	<div class="branch-wrap">
		<div class="branch-box-wrap">
			<div class="branch-box">
				<a-button class="add-branch" type="primary" shape="round" @click="addTerm">添加并行</a-button>
				<div v-for="(item, index) in childNode.conditionNodeList" :key="index" class="col-box">
					<div class="condition-node">
						<div class="condition-node-box">
							<user-task
								v-model="childNode.conditionNodeList[index]"
								:form-field-list-value="formFieldListValue"
								:recordData="recordData"
								:processConfigInfo="processConfigInfo"
								:execution-listener-array="executionListenerArray"
								:task-listener-array="taskListenerArray"
								:selector-api-function="selectorApiFunction"
								:participate-provider-selector-for-custom-array="participateProviderSelectorForCustomArray"
								@deleteParalle="delTerm(index)"
							/>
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
	</div>
</template>

<script setup>
	import core from '@/components/XnWorkflow/core/index'
	import AddNode from './addNode.vue'
	import UserTask from './userTask.vue'
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		formFieldListValue: { type: Array, default: () => [] },
		recordData: { type: Object, default: () => {} },
		processConfigInfo: { type: Object, default: () => {} },
		executionListenerArray: { type: Array, default: () => [] },
		taskListenerArray: { type: Array, default: () => [] },
		selectorApiFunction: { type: Object, default: () => {} },
		participateProviderSelectorForCustomArray: { type: Array, default: () => [] }
	})
	const emit = defineEmits(['update:modelValue'])
	const childNode = ref({})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
	const addTerm = () => {
		const nodeModel = core.addTerm('userTask', childNode.value, '审批人')
		if (nodeModel) {
			childNode.value.conditionNodeList.push(nodeModel)
		}
	}
	const delTerm = (index) => {
		childNode.value.conditionNodeList.splice(index, 1)
		if (childNode.value.conditionNodeList.length === 1) {
			if (childNode.value.childNode) {
				// 这是{}
				if (JSON.stringify(childNode.value.conditionNodeList[0].childNode) !== '{}') {
					reData(childNode.value.conditionNodeList[0].childNode, childNode.value.childNode)
				} else {
					childNode.value.conditionNodeList[0].childNode = childNode.value.childNode
				}
			}
			emit('update:modelValue', childNode.value.conditionNodeList[0].childNode)
		}
	}
	const reData = (data, addData) => {
		if (JSON.stringify(data) !== '{}') {
			data.childNode = addData
		} else {
			reData(data.childNode, addData)
		}
	}
</script>
