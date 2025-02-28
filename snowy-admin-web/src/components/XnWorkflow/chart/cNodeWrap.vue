<template>
	<start-events
		v-if="childNode && childNode.type === 'startEvent'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:selector-api-function="selectorApiFunction"
	/>
	<start-tasks
		v-if="childNode && childNode.type === 'startTask'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:selector-api-function="selectorApiFunction"
	/>
	<user-tasks
		v-if="childNode && childNode.type === 'userTask'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	/>
	<external-tasks
		v-if="childNode && childNode.type === 'externalTask'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	/>
	<service-tasks
		v-if="childNode && childNode.type === 'serviceTask'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:selector-api-function="selectorApiFunction"
	/>
	<call-activity
		v-if="childNode && childNode.type === 'callActivity'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	/>
	<intermediate-catch-event
		v-if="childNode && childNode.type === 'intermediateCatchEvent'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	/>
	<exclusive-gateways
		v-if="childNode && childNode.type === 'exclusiveGateway'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	>
		<template #default="slot">
			<c-node-wrap
				v-if="slot.node"
				v-model="slot.node.childNode"
				:currentActivityId="currentActivityId"
				:currentActivityNames="currentActivityNames"
				:selector-api-function="selectorApiFunction"
			/>
		</template>
	</exclusive-gateways>
	<inclusive-gateway
		v-if="childNode && childNode.type === 'inclusiveGateway'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	>
		<template #default="slot">
			<c-node-wrap
				v-if="slot.node"
				v-model="slot.node.childNode"
				:currentActivityId="currentActivityId"
				:currentActivityNames="currentActivityNames"
				:selector-api-function="selectorApiFunction"
			/>
		</template>
	</inclusive-gateway>
	<parallel-gateways
		v-if="childNode && childNode.type === 'parallelGateway'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	>
		<template #default="slot">
			<c-node-wrap
				v-if="slot.node"
				v-model="slot.node.childNode"
				:currentActivityId="currentActivityId"
				:currentActivityNames="currentActivityNames"
				:selector-api-function="selectorApiFunction"
			/>
		</template>
	</parallel-gateways>
	<parallel-call-activity
		v-if="childNode && childNode.type === 'parallelCallActivity'"
		v-model="childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	>
		<template #default="slot">
			<c-node-wrap
				v-if="slot.node"
				v-model="slot.node.childNode"
				:currentActivityId="currentActivityId"
				:currentActivityNames="currentActivityNames"
				:selector-api-function="selectorApiFunction"
			/>
		</template>
	</parallel-call-activity>
	<c-node-wrap
		v-if="childNode && childNode.childNode"
		v-model="childNode.childNode"
		:currentActivityId="currentActivityId"
		:currentActivityNames="currentActivityNames"
		:selector-api-function="selectorApiFunction"
	/>
</template>

<script setup>
	import StartEvents from './nodes/cStartEvent.vue'
	import StartTasks from './nodes/cStartTask.vue'
	import UserTasks from './nodes/cUserTask.vue'
	import ExternalTasks from './nodes/cExternalTask.vue'
	import ExclusiveGateways from './nodes/cExclusiveGateway.vue'
	import InclusiveGateway from './nodes/cInclusiveGateway.vue'
	import ParallelGateways from './nodes/cParallelGateway.vue'
	import ServiceTasks from './nodes/cServiceTask.vue'
	import CallActivity from './nodes/cCallActivity.vue'
	import ParallelCallActivity from './nodes/cParallelCallActivity.vue'
	import IntermediateCatchEvent from './nodes/cIntermediateCatchEvent.vue'
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		currentActivityId: { type: String, default: () => '' },
		currentActivityNames: { type: String, default: () => '' },
		selectorApiFunction: { type: Object, default: () => ({}) }
	})
	const emit = defineEmits(['update:modelValue'])
	const childNode = ref({})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	watch(childNode.value, (newValue) => {
		if (childNode.value) {
			emit('update:modelValue', newValue)
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
</script>
