<template>
	<a-modal
		v-model:open="visible"
		:title="modalTitle"
		:mask-closable="false"
		:destroy-on-close="true"
		:width="600"
		@ok="handleOk"
		@cancel="handleCancel"
	>
		<div class="form-field-table">
			<a-table
				ref="tableRef"
				:columns="columns"
				:data-source="dataSource"
				:row-key="(record) => record.model"
				:expand-row-by-click="true"
				:row-selection="{ selectedRowKeys: state.selectedRowKeys, onChange: onSelectChange, type: 'radio' }"
				:pagination="false"
				size="small"
				bordered
			/>
		</div>
	</a-modal>
</template>

<script setup name="formUserSelector">
	import workFlowUtils from '@/components/XnWorkflow/core/index'
	import { isEmpty } from 'lodash-es'
	import { message } from 'ant-design-vue'
	const visible = ref(false)

	const columns = [
		{
			title: '字段名',
			dataIndex: 'label'
		},
		{
			title: '字段',
			dataIndex: 'model'
		}
	]

	// 定义emit事件
	const emit = defineEmits({ click: null })
	const props = defineProps(['formFieldList'])
	const modalTitle = ref('表单数据选择')
	const dataSource = ref([])
	const selectedRowKeys = ref([])
	const selectorType = ref('')
	// 设置默认选中的
	const state = reactive({
		selectedRowKeys: selectedRowKeys.value,
		loading: false
	})
	const openModal = (data = '', type, title) => {
		selectorType.value = type
		const codefieldList = workFlowUtils.getListField(props.formFieldList)
		if (isEmpty(codefieldList)) {
			console.error('不受支持的使用')
			return
		}
		// 加载数据并筛选出对应的
		dataSource.value = codefieldList
			.filter((f) => {
				// 判断如果是人员类型的，就让列表显示
				if (f.type === type) {
					return f
				}
			})
			.map((m) => {
				return {
					label: m.label,
					model: m.model,
					field: m.model,
					type: m.type
				}
			})
		if (dataSource.value.length === 0) {
			message.warning('表单内暂无可选的审批字段！')
			return
		}
		// 动态弹框标题
		if (title) {
			modalTitle.value = title
		}
		if (dataSource.value.length === 1) {
			emit('click', dataSource.value[0], type)
			message.success('表单内仅有一条数据，默认选中！')
		} else {
			visible.value = true
			state.selectedRowKeys[0] = data.value
		}
	}
	// 点击复选框回调
	const onSelectChange = (selectedRowKeys) => {
		state.selectedRowKeys = selectedRowKeys
	}
	// 确定
	const handleOk = () => {
		const result = dataSource.value.filter((item) => state.selectedRowKeys[0] === item.model)
		emit('click', result[0], selectorType.value)
		visible.value = false
		state.selectedRowKeys = []
		selectorType.value = ''
	}
	// 关闭
	const handleCancel = () => {
		state.selectedRowKeys = []
		selectorType.value = ''
		visible.value = false
	}
	// 抛出方法，让上个界面使用
	defineExpose({
		openModal
	})
</script>

<style lang="less">
	.form-field-table {
		overflow: auto;
		max-height: 400px;
	}
</style>
