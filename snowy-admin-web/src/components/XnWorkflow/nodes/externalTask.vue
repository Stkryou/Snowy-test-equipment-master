<template>
	<div class="node-wrap">
		<div class="node-wrap-box" @click="show">
			<div class="title" style="background: rgb(0 151 59)">
				<BoxPlotOutlined class="icon" />
				<span>{{ childNode.title }}</span>
				<close-outlined class="close" @click.stop="delNode()" />
			</div>
			<div class="content">
				<span v-if="toText(childNode)">{{ toText(childNode) }}</span>
				<span v-else class="placeholder">请选择</span>
			</div>
		</div>
		<add-node v-model="childNode.childNode" />
		<!-- 抽屉 -->
		<xn-form-container
			v-model:open="drawer"
			:destroy-on-close="true"
			:width="700"
			:body-style="{ 'padding-top': '0px' }"
			@close="close"
		>
			<template #title>
				<div class="node-wrap-drawer__title">
					<label v-if="!isEditTitle" @click="editTitle"
						>{{ form.title }}<edit-outlined class="node-wrap-drawer-title-edit"
					/></label>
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
					<a-tab-pane key="1" tab="基础配置" force-render>
						<span class="left-span-label">配置话题名称</span>
						<a-alert type="info" class="mt-3 mb-3">
							<template #message>通过业务代码触发完成此话题名称，流程即继续就转。</template>
						</a-alert>
						<a-form ref="externalTaskFormRef" :model="formData" label-position="top" layout="vertical" class="mt-2">
							<a-form-item label="话题名称" name="topicName" :rules="[{ required: true, message: '请输入话题名称' }]">
								<a-input style="width: 100%" v-model:value="formData.topicName" placeholder="请输入话题名称" />
							</a-form-item>
						</a-form>
					</a-tab-pane>
					<a-tab-pane key="2" tab="执行监听" force-render>
						<prop-listener-info
							ref="propExecutionListenerInfoRef"
							:listener-value="form.properties.executionListenerInfo"
							:default-listener-list="executionListenerInfo"
							:listener-value-array="executionListenerArray"
						/>
					</a-tab-pane>
				</a-tabs>
			</a-layout-content>
			<template #footer>
				<a-button type="primary" style="margin-right: 8px" @click="save">保存</a-button>
				<a-button @click="close">取消</a-button>
			</template>
		</xn-form-container>
	</div>
</template>

<script setup name="intermediateCatchEvent">
	import { cloneDeep, isEmpty } from 'lodash-es'
	import PropListenerInfo from './prop/propListenerInfo.vue'
	import tool from '@/utils/tool'
	import config from './config/config.js'
	import AddNode from './addNode.vue'
	import XnFormContainer from '@/components/XnFormContainer/index.vue'

	const activeKey = ref('1')
	const childNode = ref({})
	const drawer = ref(false)
	const isEditTitle = ref(false)
	const form = ref({})
	const emit = defineEmits(['update:modelValue'])
	const nodeTitleRef = ref()
	const formData = ref({})
	const externalTaskFormRef = ref()
	const propExecutionListenerInfoRef = ref()
	const executionListenerInfo = cloneDeep(config.listener.externalTaskExecutionListenerInfo)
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
	const show = () => {
		drawer.value = true
		form.value = {}
		form.value = cloneDeep(childNode.value)
		// 回显话题名称
		formData.value.topicName = form.value.properties.configInfo.topicName
	}
	const save = () => {
		if (isEmpty(form.value.id)) {
			form.value.id = tool.snowyUuid()
		}
		externalTaskFormRef.value.validate().then((values) => {
			form.value.properties.configInfo.topicName = values.topicName
			form.value.dataLegal = true
			// 执行监听
			form.value.properties.executionListenerInfo = propExecutionListenerInfoRef.value.selectedListenerList()
			emit('update:modelValue', form.value)
			drawer.value = false
		})
	}
	const close = () => {
		drawer.value = false
		formData.value = {}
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
	const delNode = () => {
		emit('update:modelValue', childNode.value.childNode)
	}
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
