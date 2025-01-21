<template>
	<a-card :bordered="false">
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
		>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'avatar'">
					<a-avatar :src="record.avatar" style="margin-bottom: -5px; margin-top: -5px" />
				</template>
				<template v-if="column.dataIndex === 'userStatus'">
					<a-switch :checked="record.userStatus === 'ENABLE'" />
				</template>
			</template>
		</s-table>
	</a-card>
</template>

<script setup name="sysUser">
	import userApi from '@/api/sys/userApi'
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			headalign: 'center',
			title: '头像',
			dataIndex: 'avatar',
			align: 'center',
			width: '80px'
		},

		{ title: '姓名', dataIndex: 'name' },
		{
			title: '性别',
			dataIndex: 'genderName',
			width: '50px'
		},
		{
			title: '手机',
			dataIndex: 'phone',
			ellipsis: true
		},
		{
			title: '机构',
			dataIndex: 'orgName',
			ellipsis: true
		},
		{
			title: '职位',
			dataIndex: 'positionName',
			ellipsis: true
		},
		{
			title: '状态',
			dataIndex: 'userStatus',
			width: '80px'
		}
	]

	// 列表选择配置
	const options = {
		alert: {
			show: false,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		}
	}
	const searchFormState = ref({})

	const loadData = (parameter) => {
		return userApi.userPage(Object.assign(parameter, searchFormState.value)).then((res) => {
			return res
		})
	}
</script>
