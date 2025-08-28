<template>
	<a-card :bordered="false">
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="用户" name="userName">
						<a-input v-model:value="searchFormState.userName" placeholder="请输入用户名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="打卡时间" name="clockTime">
						<a-range-picker v-model:value="searchFormState.clockTime" value-format="YYYY-MM-DD" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
				</a-col>
			</a-row>
		</a-form>
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
			:row-selection="options.rowSelection"
		>
			<template #operator class="table-operator">
				<!-- <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOaAttendanceRecordAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizOaAttendanceRecordBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizOaAttendanceRecord"
                    />
                </a-space> -->
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'lateFlag'">
					<a-tag v-if="record.lateFlag === 1" :color="record.lateFlag === 1 ? 'orange' : 'green'">{{
						record.lateFlag === 1 ? '迟到' : '正常'
					}}</a-tag>
				</template>
                <template v-if="column.dataIndex === 'recordType'">
					{{ record.recordType === 0 ? '上班打卡' : '下班打卡' }}
				</template>
                 <template v-if="column.dataIndex === 'attendanceType'">
					{{ record.recordType === 0?'正常打卡':record.recordType === 1?'调休':record.recordType === 2?'请假':record.recordType === 3?'外勤打卡':'异常' }}
				</template>
				<template v-if="column.dataIndex === 'action'">
					<!-- <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizOaAttendanceRecordEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizOaAttendanceRecordEdit', 'bizOaAttendanceRecordDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizOaAttendanceRecord(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizOaAttendanceRecordDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space> -->
				</template>
			</template>
		</s-table>
	</a-card>
</template>

<script setup name="oaattendancerecord">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'

	import bizOaAttendanceRecordApi from '@/api/biz/bizoaattendanceApi'
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()

	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '用户',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '打卡类型',
			dataIndex: 'recordType',
			align: 'center'
		},
        
        {
			title: '考勤日期',
			dataIndex: 'attendanceDate',
			align: 'center'
		},
		{
			title: '打卡时间',
			dataIndex: 'clockTime',
			align: 'center'
		},
		
		{
			title: '是否迟到',
			dataIndex: 'lateFlag',
			align: 'center'
		},
		{
			title: '打卡地址',
			dataIndex: 'clockAddress',
			align: 'center'
		}
		// {
		//     title: '扩展信息',
		//     dataIndex: 'extJson',
		//     align:'center'
		// },
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizOaAttendanceRecordEdit', 'bizOaAttendanceRecordDelete'])) {
		// columns.push({
		//     title: '操作',
		//     dataIndex: 'action',
		//     align: 'center',
		//     width: '150px'
		// })
	}
	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		},
		rowSelection: {
			onChange: (selectedRowKey, selectedRows) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		// clockTime范围查询条件重载
		if (searchFormParam.clockTime) {
			searchFormParam.attendanceDateStart = searchFormParam.clockTime[0]
			searchFormParam.attendanceDateEnd = searchFormParam.clockTime[1]
			delete searchFormParam.clockTime
		}
		return bizOaAttendanceRecordApi
			.bizOaAttendanceRecordPage(Object.assign(parameter, searchFormParam))
			.then((data) => {
				return data
			})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteBizOaAttendanceRecord = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		bizOaAttendanceRecordApi.bizOaAttendanceRecordDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchBizOaAttendanceRecord = (params) => {
		bizOaAttendanceRecordApi.bizOaAttendanceRecordDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
