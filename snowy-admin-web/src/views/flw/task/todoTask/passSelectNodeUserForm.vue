<template>
	<div class="mb-3">
		<a-form ref="formRef" :model="form">
			<a-table
				:dataSource="form.dataSource"
				:columns="columns"
				size="small"
				:row-key="(record) => record.nodeId"
				:pagination="false"
			>
				<template #bodyCell="{ record, column, index }">
					<template v-if="column.dataIndex === 'nodeName'">
						<a-tag color="rgb(255, 148, 62)">
							{{ record.nodeName }}
						</a-tag>
					</template>
					<template v-if="column.dataIndex === 'nodeUserIdList'">
						<a-form-item :name="['dataSource', index, 'nodeUserIdList']">
							<xn-user-selector
								:org-tree-api="selectorApiFunction.orgTreeApi"
								:user-page-api="selectorApiFunction.userPageApi"
								dataType="object"
								v-model:value="record.nodeUserIdList"
							/>
						</a-form-item>
					</template>
				</template>
			</a-table>
		</a-form>
	</div>
</template>

<script setup name="passSelectNodeUserForm">
	import taskApi from '@/api/flw/taskApi'
	const props = defineProps({
		dataSource: {
			type: Array,
			default: () => []
		}
	})
	const form = reactive({
		dataSource: []
	})
	watch(
		() => props.dataSource,
		(newValue) => {
			form.dataSource = newValue
		},
		{
			immediate: true
		}
	)
	const columns = [
		{
			title: '节点',
			dataIndex: 'nodeName',
			key: 'nodeName',
			width: '150px'
		},
		{
			title: '用户',
			dataIndex: 'nodeUserIdList',
			key: 'nodeUserIdList'
		}
	]
	const formRef = ref()
	// 表单校验
	const validate = () => {
		return formRef.value.validate()
	}
	// 获取表单值
	const getData = () => {
		return toRaw(form.dataSource)
	}
	// 传递设计器需要的API
	const selectorApiFunction = {
		orgTreeApi: (param) => {
			return taskApi.taskOrgTreeSelector(param).then((orgTree) => {
				return Promise.resolve(orgTree)
			})
		},
		userPageApi: (param) => {
			return taskApi.taskUserSelector(param).then((data) => {
				return Promise.resolve(data)
			})
		}
	}
	defineExpose({
		validate,
		getData
	})
</script>

<style scoped lang="less">
	.ant-form-item {
		margin-bottom: 0 !important;
	}
	:deep(.ant-form-item-row) {
		flex-direction: unset !important;
	}
</style>
