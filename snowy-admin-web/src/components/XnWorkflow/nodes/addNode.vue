<template>
	<div class="add-node-btn-box">
		<div class="add-node-btn">
			<a-popover v-model:open="open" placement="rightTop" trigger="click" :width="270">
				<template #content>
					<div class="add-node-popover-body">
						<ul>
							<li>
								<a-button shape="circle" size="large" @click="addType('userTask')">
									<template #icon>
										<user-outlined style="color: #ff943e; font-size: 18px" />
									</template>
								</a-button>
								<p>审批节点</p>
							</li>
							<li>
								<a-button shape="circle" size="large" @click="addType('serviceTask')">
									<template #icon>
										<send-outlined style="color: #3296fa; font-size: 18px" />
									</template>
								</a-button>
								<p>抄送节点</p>
							</li>
							<li v-if="addExclusiveGateway">
								<a-button shape="circle" size="large" @click="addType('exclusiveGateway')">
									<template #icon>
										<share-alt-outlined style="color: #15bc83; font-size: 18px" />
									</template>
								</a-button>
								<p>条件分支</p>
							</li>
							<li v-if="addParallelGateway">
								<a-button shape="circle" size="large" @click="addType('parallelGateway')">
									<template #icon>
										<partition-outlined :rotate="180" style="color: #ff943e; font-size: 18px" />
									</template>
								</a-button>
								<p>并行分支</p>
							</li>
							<li>
								<a-button shape="circle" size="large" @click="addType('callActivity')">
									<template #icon>
										<SisternodeOutlined style="color: #ac28f5; font-size: 18px" />
									</template>
								</a-button>
								<p>子流程</p>
							</li>
							<li>
								<a-button shape="circle" size="large" @click="addType('parallelCallActivity')">
									<template #icon>
										<ClusterOutlined style="color: #ac28f5; font-size: 18px" />
									</template>
								</a-button>
								<p>并行子流程</p>
							</li>
							<li>
								<a-button shape="circle" size="large" @click="addType('intermediateCatchEvent')">
									<template #icon>
										<FieldTimeOutlined style="color: #f52870; font-size: 18px" />
									</template>
								</a-button>
								<p>计时等待</p>
							</li>
							<li>
								<a-button shape="circle" size="large" @click="addType('inclusiveGateway')">
									<template #icon>
										<GatewayOutlined style="color: #4ac9b0; font-size: 18px" />
									</template>
								</a-button>
								<p>包容网关</p>
							</li>
							<li>
								<a-button shape="circle" size="large" @click="addType('externalTask')">
									<template #icon>
										<BoxPlotOutlined style="color: rgb(0 151 59); font-size: 18px" />
									</template>
								</a-button>
								<p>外部任务</p>
							</li>
						</ul>
					</div>
				</template>
				<a-button type="primary" shape="circle">
					<!--  @click="addNodeButton" -->
					<template #icon><plus-outlined /></template>
				</a-button>
			</a-popover>
		</div>
	</div>
</template>

<script setup>
	import core from '@/components/XnWorkflow/core/index'
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		parentData: { type: Object, default: () => {} },
		nodeItem: { type: Object, default: () => {} }
	})
	const emit = defineEmits(['update:modelValue'])
	const open = ref(false)
	const addExclusiveGateway = ref(true)
	const addParallelGateway = ref(true)
	const addNodeButton = () => {
		// 他的上级是条件分支或并行分支，将其不在添加 // 控制节点下面
		if (!props.parentData) {
			disabledChildren()
		} else {
			if (props.parentData.type === 'exclusiveGateway' || props.parentData.type === 'parallelGateway') {
				addExclusiveGateway.value = false
				addParallelGateway.value = false
			}
		}
	}
	const disabledChildren = () => {
		// 如果下级是条件分支或并行分支，将其不在添加 // 控制节点上面
		if (props.modelValue && props.modelValue.type) {
			if (props.modelValue.type === 'exclusiveGateway' || props.modelValue.type === 'parallelGateway') {
				addExclusiveGateway.value = false
				addParallelGateway.value = false
			}
		}
		// 不管其他的，如果是条件分支的项，那么他的下面无法添加条件
		if (props.nodeItem) {
			addExclusiveGateway.value = false
		}
	}
	const addType = (type) => {
		const nodeModel = core.addNode(type, props.modelValue)
		if (nodeModel) {
			open.value = false
			emit('update:modelValue', nodeModel)
		} else {
			console.error('不支持的使用方式')
		}
	}
</script>
<style lang="less" scoped>
	.ant-btn.ant-btn-circle.ant-btn-lg {
		min-width: 60px !important;
		border-radius: 2px !important;
	}
</style>
