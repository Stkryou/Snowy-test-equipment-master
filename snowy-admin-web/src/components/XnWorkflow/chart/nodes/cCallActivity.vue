<template>
	<div class="node-wrap">
		<a-tooltip placement="left">
			<template #title v-if="childNode.properties && childNode.properties.commentList.length > 0">
				<div v-for="comment in childNode.properties.commentList" :key="comment.id">
					{{ comment.userName }}于{{ comment.approveTime }}
					<a-tag color="rgb(212, 212, 212)">{{ comment.operateText }}</a-tag
					>，意见：{{ comment.comment }}
				</div>
			</template>
			<div :class="getClassName()">
				<div class="node-wrap-box" @click="clickChartOpen">
					<div class="title" style="background: #a83eff">
						<user-outlined class="icon" />
						<span>{{ childNode.title }}</span>
					</div>
					<div class="content">
						<span v-if="toText(childNode)">{{ toText(childNode) }}</span>
						<span v-else class="placeholder">请选择</span>
					</div>
				</div>
			</div>
		</a-tooltip>
		<add-nodes v-model="childNode.childNode" />
		<a-modal
			v-model:open="chartOpen"
			title="子流程流程图"
			:footer="null"
			@cancel="chartCancel"
			:width="800"
			style="top: 50px"
		>
			<flw-chart
				v-model="subProcessChildNode"
				:currentActivityId="currentActivityId"
				:currentActivityNames="currentActivityNames"
				:selector-api-function="selectorApiFunction"
				:styleWidth="780"
			/>
		</a-modal>
	</div>
</template>

<script setup name="callActivity">
	import { isEmpty } from 'lodash-es'
	import AddNodes from './cAddNode.vue'
	import FlwChart from './../index.vue'
	const childNode = ref({})
	const subProcessChildNode = ref({})
	const chartOpen = ref(false)
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		currentActivityId: { type: String, default: () => '' },
		currentActivityNames: { type: String, default: () => '' },
		selectorApiFunction: { type: Object, default: () => ({}) }
	})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
	const clickChartOpen = () => {
		nextTick(() => {
			chartOpen.value = true
			// 通过modelId查询子流程图形
			if (typeof props.selectorApiFunction.processDetailApi !== 'function') {
				return
			}
			const param = {
				id: childNode.value.properties.configInfo.subProcessModelId
			}
			props.selectorApiFunction.processDetailApi(param).then((data) => {
				subProcessChildNode.value = JSON.parse(data.processJson)
			})
		})
	}
	const chartCancel = () => {
		subProcessChildNode.value = {}
		chartOpen.value = false
	}
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const callActivityName = childNode.properties.subProcessModelName
			if (callActivityName) {
				return callActivityName
			} else {
				return false
			}
		} else {
			return false
		}
	}
	const getClassName = () => {
		if (childNode.value.properties && childNode.value.properties.commentList.length > 0) {
			return 'node-state-label'
		}
	}
</script>
