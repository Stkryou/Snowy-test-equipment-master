<template>
	<div class="branch-wrap">
		<div class="branch-box-wrap">
			<div class="branch-box">
				<div v-for="(item, index) in childNode.conditionNodeList" :key="index" class="col-box">
					<div class="condition-node">
						<div class="condition-node-box">
							<call-activitys
								v-model="childNode.conditionNodeList[index]"
								:currentActivityId="currentActivityId"
								:currentActivityNames="currentActivityNames"
								:selector-api-function="selectorApiFunction"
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
			<add-nodes v-model="childNode.childNode" :parent-data="childNode" />
		</div>
	</div>
</template>

<script setup>
	import CallActivitys from './cCallActivity.vue'
	import AddNodes from './cAddNode.vue'
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		currentActivityId: { type: String, default: () => '' },
		currentActivityNames: { type: String, default: () => '' },
		selectorApiFunction: { type: Object, default: () => ({}) }
	})
	const childNode = ref({})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
</script>
