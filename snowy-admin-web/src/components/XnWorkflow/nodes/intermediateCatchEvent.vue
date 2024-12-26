<template>
	<div class="node-wrap">
		<div class="node-wrap-box" @click="show">
			<div class="title" style="background: #f52870">
				<FieldTimeOutlined class="icon" />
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
					<a-tab-pane key="1" tab="计时配置" force-render>
						<span class="left-span-label">配置计时等待</span>
						<a-form label-position="top" layout="vertical" class="mt-2">
							<a-form-item label="等待类型">
								<a-radio-group v-model:value="form.properties.configInfo.timeWaitType" @change="timeWaitTypeChange">
									<a-radio v-for="timeWait in timeWaitTypeList" :key="timeWait.value" :value="timeWait.value"
										>{{ timeWait.label }}
									</a-radio>
								</a-radio-group>
							</a-form-item>
							<a-row :gutter="24" v-if="form.properties.configInfo.timeWaitType === 'FIXED_DURATION'">
								<a-col :span="12">
									<a-form-item label="等待值（0为不生效）">
										<a-input-number
											style="width: 100%"
											v-model:value="form.properties.configInfo.timeWaitValue"
											:min="0"
											:precision="0"
											placeholder="请输入等待值"
											@change="timeWaitValueChange"
										/>
									</a-form-item>
								</a-col>
								<a-col :span="12">
									<a-form-item label="等待单位">
										<a-select v-model:value="form.properties.configInfo.timeWaitUnit" :options="timeWaitUnitList" />
									</a-form-item>
								</a-col>
							</a-row>
							<a-form-item label="等待值（具体时间）" v-if="form.properties.configInfo.timeWaitType === 'FIXED_TIME'">
								<a-date-picker
									v-model:value="form.properties.configInfo.timeWaitValue"
									format="YYYY-MM-DD HH:mm:ss"
									value-format="YYYY-MM-DD HH:mm:ss"
									:disabled-date="disabledDate"
									:show-time="true"
									:allowClear="false"
									style="width: 50%"
								/>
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
	import dayjs from 'dayjs'
	import PropListenerInfo from './prop/propListenerInfo.vue'
	import tool from '@/utils/tool'
	import config from '@/components/XnWorkflow/nodes/config/config'
	const activeKey = ref('1')
	const childNode = ref({})
	const drawer = ref(false)
	const isEditTitle = ref(false)
	const form = ref({})
	const emit = defineEmits(['update:modelValue'])
	const nodeTitleRef = ref()
	const formData = ref({})
	const propExecutionListenerInfoRef = ref()
	const executionListenerInfo = cloneDeep(config.listener.intermediateCatchEventExecutionListenerInfo)
	const timeWaitTypeList = cloneDeep(config.intermediateCatchEventConfig.timeWaitTypeList)
	const timeWaitUnitList = cloneDeep(config.intermediateCatchEventConfig.timeWaitUnitList)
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
	const range = (start, end) => {
		const result = []
		for (let i = start; i < end; i++) {
			result.push(i)
		}
		return result
	}
	const disabledDate = (current) => {
		return current && current < dayjs().endOf('day')
	}
	const show = () => {
		drawer.value = true
		form.value = {}
		form.value = cloneDeep(childNode.value)
	}
	const save = () => {
		if (isEmpty(form.value.id)) {
			form.value.id = tool.snowyUuid()
		}
		form.value.dataLegal = true
		// 执行监听
		form.value.properties.executionListenerInfo = propExecutionListenerInfoRef.value.selectedListenerList()
		emit('update:modelValue', form.value)
		drawer.value = false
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
	// 根据类型设定值
	const timeWaitTypeChange = (change) => {
		if (change.target.value === 'FIXED_DURATION') {
			form.value.properties.configInfo.timeWaitValue = 0
		}
		if (change.target.value === 'FIXED_TIME') {
			form.value.properties.configInfo.timeWaitValue = dayjs().format('YYYY-MM-DD HH:mm:ss')
		}
	}
	// 等待时长，这个不在检验表单中，这里给设为必须有值
	const timeWaitValueChange = (value) => {
		if (isEmpty(value) && value === null) {
			form.value.properties.configInfo.timeWaitValue = 0
		}
	}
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
				return '等至：' + dayjs(timeWaitValue).format('YYYY-MM-DD HH:mm:ss')
			} else {
				return false
			}
		} else {
			return false
		}
	}
</script>
