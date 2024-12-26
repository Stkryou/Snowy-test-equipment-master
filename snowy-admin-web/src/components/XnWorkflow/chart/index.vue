<template>
	<a-card>
		<div class="workflow-design">
			<div class="work-flow-design-btn">
				<a-space>
					<a-tooltip>
						<template #title>放大</template>
						<a-button @click="handleZoom(true)" :disabled="zoom > 2">
							<template #icon><plus-outlined /></template>
						</a-button>
					</a-tooltip>
					<a-tooltip>
						<template #title>缩小</template>
						<a-button @click="handleZoom(false)" :disabled="zoom < 1">
							<template #icon><minus-outlined /></template>
						</a-button>
					</a-tooltip>
				</a-space>
			</div>
			<div id="div1">
				<div class="box-scale" :style="style">
					<node-wrap-chart
						v-if="childNode"
						v-model="childNode.childNode"
						:currentActivityId="currentActivityId"
						:currentActivityNames="currentActivityNames"
						:selector-api-function="selectorApiFunction"
					/>
					<div class="end-node">
						<div class="end-node-circle"></div>
						<div class="end-node-text">流程结束</div>
					</div>
				</div>
			</div>
		</div>
	</a-card>
</template>

<script setup>
	import NodeWrapChart from '@/components/XnWorkflow/chart/cNodeWrap.vue'
	import FullscreenPreviewHelper from './zoom_helper'
	const FullScreenRightSpace = 20
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		currentActivityId: { type: String, default: () => '' },
		currentActivityNames: { type: String, default: () => '' },
		selectorApiFunction: { type: Object, default: () => ({}) },
		styleWidth: { type: Number }
	})
	const emit = defineEmits(['update:modelValue'])
	const childNode = ref(props.modelValue)
	const style = ref({})
	const zoom = ref(1)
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
	const handleGetStyle = (zoom) => {
		return FullscreenPreviewHelper.getZoomStyles(zoom, 1, 0, FullScreenRightSpace, props.styleWidth)
	}
	const handleZoom = (zoomIn) => {
		const zoomData = FullscreenPreviewHelper.getZoomData(zoomIn, zoom.value, props.styleWidth)
		style.value = handleGetStyle(zoomData.zoom)
		zoom.value = zoomData.zoom
	}
</script>
<style lang="less">
	@import '../flowIndex.less';
	.work-flow-design-btn {
		width: 100px;
	}
	.branch-box-wrap {
		min-height: auto !important;
	}
	.branch-box {
		min-height: auto !important;
		margin-top: 0 !important;
	}
	.node-wrap-box:hover:after {
		border: none !important;
	}
	.auto-judge:hover:after {
		border: none !important;
	}
	.node-state-label {
		padding: 1px;
		border: 3px solid #1677ff;
		border-radius: 2px;
	}
	.node-state-label-pass {
		padding: 1px;
		border: 3px solid #52c41a;
		border-radius: 2px;
	}
	.node-state-label-reject {
		padding: 1px;
		border: 3px solid #ff4d4f;
		border-radius: 2px;
	}
	.node-state-label-jump {
		padding: 1px;
		border: 3px solid #bfbfbf;
		border-radius: 2px;
	}
	.node-state-label-back {
		padding: 1px;
		border: 3px solid #bfbfbf;
		border-radius: 2px;
	}
	.node-state-label-activity {
		padding: 1px;
		border: 3px dashed #00e97c;
		border-radius: 2px;
	}
</style>
