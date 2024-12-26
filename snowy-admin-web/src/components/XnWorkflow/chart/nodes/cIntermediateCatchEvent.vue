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
				<div class="node-wrap-box">
					<div class="title" style="background: #f52870">
						<FieldTimeOutlined class="icon" />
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
	</div>
</template>

<script setup name="cIntermediateCatchEvent">
	import { cloneDeep, isEmpty } from 'lodash-es'
	import AddNodes from './cAddNode.vue'
	import config from '@/components/XnWorkflow/nodes/config/config'
	const childNode = ref({})
	const form = ref({})
	const timeWaitUnitList = cloneDeep(config.intermediateCatchEventConfig.timeWaitUnitList)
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
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const timeWaitType = childNode.properties.configInfo.timeWaitType
			const timeWaitUnit = childNode.properties.configInfo.timeWaitUnit
			const timeWaitValue = childNode.properties.configInfo.timeWaitValue
			if (!timeWaitType) {
				return false
			}
			// 时长
			if (timeWaitType === 'FIXED_DURATION' && timeWaitUnit) {
				const timeWaitUnitLabel = timeWaitUnitList.find((f) => f.value === timeWaitUnit).label
				return '等待：' + timeWaitValue + timeWaitUnitLabel
			} else if (timeWaitType === 'FIXED_TIME' && timeWaitValue) {
				return '等至：' + timeWaitValue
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
