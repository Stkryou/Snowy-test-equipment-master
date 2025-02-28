<template>
	<div class="mb-2">
		<span class="left-span-label">配置要执行的监听</span>
	</div>
	<a-table
		ref="tableRef"
		:columns="columns"
		:data-source="dataSource"
		:row-key="(record) => record.id"
		bordered
		:expand-row-by-click="true"
		:pagination="false"
		size="small"
		:scroll="{ x: 'max-content' }"
	>
		<template #headerCell="{ column }">
			<template v-if="column.dataIndex === 'action'">
				<a-button size="small" type="primary" @click="addEditListener">
					<PlusOutlined />
					新增
				</a-button>
			</template>
		</template>
		<template #bodyCell="{ column, record }">
			<template v-if="column.dataIndex === 'listenerType'">
				{{ listenerLabel(record.listenerType) }}
			</template>
			<template v-if="column.dataIndex === 'action'">
				<a-button type="link" size="small" @click="editListener(record)"><EditOutlined /></a-button>
				<a-popconfirm title="确定要删除此监听吗？" @confirm="deleteListener(record)" placement="topRight">
					<a-button type="link" danger size="small">
						<DeleteOutlined />
					</a-button>
				</a-popconfirm>
			</template>
		</template>
	</a-table>
	<a-modal v-model:open="modalVisible" :title="formData.id ? '编辑' : '新增'" @ok="handleOk" @cancel="handleCancel">
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-form-item label="监听类型：" name="listenerType">
				<a-select
					v-model:value="formData.listenerType"
					placeholder="请选择类型"
					:options="listenerTypeOptions"
					@change="listenerTypeChange"
				/>
			</a-form-item>
			<a-form-item label="JAVA监听器：" name="javaClass">
				<a-select
					v-model:value="formData.javaClass"
					placeholder="请选择JAVA监听器"
					:options="listenerValueArrayOptions"
				/>
			</a-form-item>
			<a-form-item label="扩展数据：" name="extJson">
				<a-textarea
					v-model:value="formData.extJson"
					placeholder="请输入扩展数据"
					:auto-size="{ minRows: 3, maxRows: 5 }"
				/>
			</a-form-item>
		</a-form>
	</a-modal>
</template>

<script setup name="PropListenerInfo">
	import { required } from '@/utils/formRules'
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'

	const tableRef = ref()
	const listenerValueArrayOptions = ref([])
	const columns = [
		{
			title: '名称',
			dataIndex: 'listenerType',
			width: 80
		},
		{
			title: 'JAVA监听器',
			dataIndex: 'javaClass',
			ellipsis: true
		},
		{
			title: '扩展数据',
			dataIndex: 'extJson',
			ellipsis: true
		},
		{
			title: '操作',
			dataIndex: 'action',
			width: 80,
			fixed: 'right'
		}
	]
	const dataSource = ref([])
	const props = defineProps([
		'listenerValue',
		'defaultListenerList',
		'listenerValueArray',
		'executionListenerSelectorForCustomEventArray',
		'listenerType'
	])
	if (props.listenerValue && props.listenerValue.length > 0) {
		// 转换到列表
		nextTick(() => {
			props.listenerValue.forEach((item) => {
				const obj = {
					listenerType: item.key,
					javaClass: item.value,
					id: tool.snowyUuid(),
					extJson: item.extJson
				}
				dataSource.value.push(obj)
			})
		})
	}
	// 加载
	if (props.listenerValueArray) {
		// eslint-disable-next-line vue/no-setup-props-destructure
		listenerValueArrayOptions.value = props.listenerValueArray
	}
	// 新增
	const addEditListener = () => {
		modalVisible.value = true
	}
	// 删除
	const deleteListener = (record) => {
		// 留下能用的
		dataSource.value = dataSource.value.filter((item) => item.id !== record.id)
	}
	// 转换监听数据
	const selectedListenerList = () => {
		return dataSource.value.map((item) => {
			return {
				key: item.listenerType,
				value: item.javaClass,
				label: listenerLabel(item.listenerType),
				extJson: item.extJson
			}
		})
	}
	// 通过key获得中文label
	const listenerLabel = (key) => {
		if (!props.defaultListenerList) {
			return '请重新打开'
		}
		if (key) {
			return props.defaultListenerList.find((f) => f.key === key).label
		} else {
			return '-'
		}
	}
	// 小对话框
	const modalVisible = ref(false)
	const formRef = ref()
	const formData = ref({})
	// 编辑
	const editListener = (record) => {
		modalVisible.value = true
		formData.value = cloneDeep(record)
	}
	const formRules = {
		listenerType: [required('请选择监听类型')],
		javaClass: [required('请选择JAVA监听器')]
	}
	const listenerTypeOptions = props.defaultListenerList.map((item) => {
		return {
			label: item.label,
			value: item.key
		}
	})
	// 选择器类型监听
	const listenerTypeChange = (value) => {
		// 只有在全局情况下，才会去加载这些自定义的类
		nextTick(() => {
			if (props.listenerType === 'global') {
				listenerValueArrayOptions.value = []
				// 退回、拒绝、终止、撤回、删除 这些类型的时候，加载自定义的到选择列表
				if (value === 'BACK' || value === 'REJECT' || value === 'CLOSE' || value === 'REVOKE' || value === 'DELETE') {
					if (props.executionListenerSelectorForCustomEventArray) {
						listenerValueArrayOptions.value = props.executionListenerSelectorForCustomEventArray
					}
				} else {
					if (props.listenerValueArray) {
						listenerValueArrayOptions.value = props.listenerValueArray
					}
				}
			}
		})
	}
	const handleOk = () => {
		formRef.value
			.validate()
			.then((result) => {
				if (formData.value.id) {
					result.id = formData.value.id
					const cloneResult = cloneDeep(result)
					const index = dataSource.value.findIndex((item) => item.id === cloneResult.id)
					dataSource.value[index] = cloneResult
				} else {
					result.id = tool.snowyUuid()
					dataSource.value.push(cloneDeep(result))
				}
				handleCancel()
			})
			.catch(() => {})
	}
	const handleCancel = () => {
		formData.value = {}
		formRef.value.resetFields()
		modalVisible.value = false
	}
	// 抛出方法，让上个界面使用
	defineExpose({
		selectedListenerList
	})
</script>
