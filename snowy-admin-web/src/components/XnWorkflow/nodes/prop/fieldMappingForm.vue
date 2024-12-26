<template>
	<a-form ref="formRef" :model="formModel" layout="vertical">
		<a-table :data-source="formModel.dataSource" size="small" :pagination="false" :columns="columns">
			<template #headerCell="{ title, column }">
				<template v-if="column.dataIndex === 'action'">
					<div v-if="props.addButton">
						<a-button size="small" type="primary" @click="addRecord()">
							<PlusOutlined />
							新增
						</a-button>
					</div>
					<span v-else>{{ title }}</span>
				</template>
			</template>
			<template #bodyCell="{ record, column, index }">
				<div v-for="item in fieldList" :key="item.name">
					<template v-if="column.dataIndex.indexOf(item.name) > -1">
						<a-form-item :name="['dataSource', index, item.name]" :rules="item.rules" :key="index">
							<a-input v-if="item.type === 'input'" v-model:value="record[item.name]" :placeholder="item.placeholder" />
							<a-select
								v-if="item.type === 'select'"
								v-model:value="record[item.name]"
								:placeholder="item.placeholder"
								:options="item.options"
							/>
							<div v-if="item.type === 'text'">
								<span v-if="record[item.name]">{{ record[item.name] }}</span>
								<span v-else>-</span>
							</div>
						</a-form-item>
					</template>
				</div>
				<template v-if="column.dataIndex === 'action'">
					<a-form-item :name="['dataSource', index, 'action']">
						<div v-if="props.deleteButton">
							<a-button size="small" type="primary" danger ghost @click="deleteRecord(index)">
								<DeleteOutlined />
								移除
							</a-button>
						</div>
						<span v-else>-</span>
					</a-form-item>
				</template>
			</template>
		</a-table>
	</a-form>
</template>

<script setup name="fieldMappingForm">
	import { cloneDeep } from 'lodash-es'
	const addObjectModel = ref({})
	const formRef = ref()
	const formModel = ref({
		dataSource: []
	})
	const columns = ref([])
	const fieldList = ref([])
	const props = defineProps({
		addButton: {
			type: Boolean,
			default: () => true
		},
		deleteButton: {
			type: Boolean,
			default: () => true
		},
		formData: {
			type: Array,
			default: () => []
		},
		columnsListData: {
			type: Array,
			default: () => []
		}
	})
	// 监听增行表单数据
	watch(
		props.formData,
		(newValue) => {
			formModel.value.dataSource = newValue
		},
		{
			immediate: true
		}
	)
	watch(
		props.columnsListData,
		(newValue) => {
			fieldList.value = newValue
			cloneDeep(newValue).forEach((item) => {
				const obj = {
					title: item.label,
					dataIndex: item.name,
					key: item.key,
					width: item.width
				}
				columns.value.push(obj)
				let value = ''
				// 给模型加入默认的值
				if (item.type === 'select' && item.options && item.options[0]) {
					value = item.options[0].value
				}
				addObjectModel.value[item.name] = value
			})
			// 如果两个都设置了显示，才增加
			if (props.addButton && props.deleteButton) {
				columns.value.push({
					title: '操作',
					dataIndex: 'action',
					key: 'action',
					width: '10%'
				})
			}
		},
		{
			immediate: true
		}
	)
	// 增行
	const addRecord = () => {
		formModel.value.dataSource.push(cloneDeep(addObjectModel.value))
	}
	// 删除记录
	const deleteRecord = (index) => {
		formModel.value.dataSource.splice(index, 1)
	}
	// 校验
	const validate = () => {
		return formRef.value.validate()
	}
	// 获取数据
	const getData = () => {
		return formModel.value.dataSource
	}
	defineExpose({
		validate,
		getData
	})
</script>

<style lang="less" scoped>
	.ant-form-item {
		height: 8px !important;
	}
</style>
