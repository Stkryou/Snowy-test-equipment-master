<template>
	<div class="node-wrap">
		<div class="node-wrap-box">
			<div class="title" style="background: rgb(0 151 59)">
				<BoxPlotOutlined class="icon" />
				<span>{{ childNode.title }}</span>
			</div>
			<div class="content">
				<span v-if="toText(childNode)">{{ toText(childNode) }}</span>
				<span v-else class="placeholder">请选择</span>
			</div>
		</div>
		<add-nodes v-model="childNode.childNode" />
	</div>
</template>

<script setup name="intermediateCatchEvent">
	import { isEmpty } from 'lodash-es'
	import AddNodes from './cAddNode.vue'
	const activeKey = ref('1')
	const childNode = ref({})
	const drawer = ref(false)
	const form = ref({})
	const emit = defineEmits(['update:modelValue'])
	const formData = ref({})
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
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const topicName = childNode.properties.configInfo.topicName
			if (isEmpty(topicName)) {
				return false
			}
			return '话题：' + topicName
		} else {
			return false
		}
	}
</script>
