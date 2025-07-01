<template>
	<a-card :bordered="false">
		<!-- 查询表单 -->
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="厂区" name="factory">
						<a-select
							v-model:value="searchFormState.factory"
							:options="factoryOptions"
							placeholder="请选择厂区"
							allow-clear
						/>
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="姓名" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入姓名" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="查询时间" name="date">
						<a-range-picker v-model:value="searchFormState.date" value-format="YYYY-MM-DD" show-time />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="handleSearch">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
					<a-button style="margin-left: 8px" type="dashed" @click="showSingleDayModal = true">单日考勤明细</a-button>
					<!-- <a-button style="margin-left: 8px" type="dashed" @click="showPersonalModal = true">月度统计</a-button> -->
				</a-col>
			</a-row>
		</a-form>
		<!-- 按厂区分组表格 -->
		<!-- <a-tabs v-model:activeKey="activeFactory">
			<a-tab-pane v-for="f in factoryGroup" :key="f.factory" :tab="f.factory"> -->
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
			<template #operator>
				<a-space>
					<a-button type="primary" @click="handleExport()" v-if="hasPerm('humanresourceAttendanceRecorExport')">
						<template #icon> <download-outlined /></template>
						导出
					</a-button>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('humanresourceAttendanceRecordAdd')">
						<template #icon><plus-outlined /></template>
						新增
					</a-button>
					<xn-batch-button
						v-if="hasPerm('humanresourceAttendanceRecordBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchHumanresourceAttendanceRecord"
					/>
					<span v-if="showDefaultDate" style="margin-left: 8px; color: black; font-size: large">
						当前日期: {{ defaultDate }}
					</span>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('humanresourceAttendanceRecordEdit')">编辑</a>
						<a-divider
							type="vertical"
							v-if="hasPerm(['humanresourceAttendanceRecordEdit', 'humanresourceAttendanceRecordDelete'], 'and')"
						/>
						<a-popconfirm title="确定要删除吗？" @confirm="deleteHumanresourceAttendanceRecord(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('humanresourceAttendanceRecordDelete')"
								>删除</a-button
							>
						</a-popconfirm>
					</a-space>
				</template>
				<!-- <template v-else-if="column.dataIndex === 'name'">
					<a-button type="link" @click="attendancetaskRef.onOpen(record)">{{ record.name }}</a-button>
				</template> -->
			</template>
		</s-table>
		<!-- </a-tab-pane>
		</a-tabs> -->
		<!-- 单日考勤分布饼图和明细弹窗 -->
		<a-modal v-model:open="showSingleDayModal" title="单日考勤分布及明细" width="900px" @open="onSingleDayModalOpen">
			<div style="margin-bottom: 12px">
				<a-date-picker
					v-model:value="singleDay"
					style="width: 180px"
					placeholder="请选择日期"
					format="YYYY-MM-DD"
					value-format="YYYY-MM-DD"
					@change="handleDateChange"
				/>
				<a-button style="margin-left: 8px" type="primary" @click="fetchAttendDayDetails">查询</a-button>
			</div>
			<a-spin :spinning="singleDayLoading">
				<div style="display: flex">
					<!-- <div style="width: 350px; height: 300px">
						<AttendancePie :data="singleDayPieData" />
					</div> -->
					<a-table
						:columns="todayColumns"
						:data-source="singleDayDetails"
						row-key="id"
						size="small"
						:pagination="false"
						style="flex: 1; margin-left: 12px"
					>
						<template #bodyCell="{ column, record }">
							<template v-if="column.dataIndex === 'status'">
								<a-tag :color="getStatusColor(record.status)">
									{{ record.status || '未打卡' }}
								</a-tag>
							</template>
						</template>
					</a-table>
				</div>
			</a-spin>
		</a-modal>
		<!-- 月度统计弹窗 -->
		<a-modal v-model:open="showPersonalModal" title="月度考勤统计" width="800px" @open="onPersonalModalOpen">
			<div style="margin-bottom: 12px">
				<a-date-picker
					v-model:value="personalMonth"
					picker="month"
					style="width: 180px"
					placeholder="请选择月份"
					@change="fetchPersonalDetails"
				/>
				<a-button style="margin-left: 8px" type="primary" @click="fetchPersonalDetails">查询</a-button>
			</div>
			<a-table :columns="personalColumns" :data-source="personalDetails" :pagination="false" row-key="id" />
		</a-modal>
		<!-- 个人数据详情
		<a-modal
			v-model:open="showPersonalIdModal"
			title="`${personalId.name}考勤清况`"
			width="800px"
			@open="onPersonalDetailsOpen"
		>
			 <div style="margin-bottom: 12px">
				<a-date-picker
					v-model:value="personalMonth"
					picker="month"
					style="width: 180px"
					placeholder="请选择月份"
					@change="fetchPersonalDetails"
				/>
			</div> -->
		<!-- <a-table :columns="personalColumns" :data-source="personalIdDetails" :pagination="false" row-key="id" /> -->
		<!-- </a-modal>-->
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<attendancetask ref="attendancetaskRef" />
	<attenanceexport ref="exportRef" @importSuccess="tableRef.refresh(true)" />
</template>

<script setup name="humanresourceattendancerecord">
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import { ref, computed } from 'vue'
	import Form from './form.vue'
	import dayjs from 'dayjs'
	import AttendancePie from './attendancepie.vue'
	import humanresourceAttendanceRecordApi from '@/api/biz/humanresourceAttendanceRecordApi'
	import { message } from 'ant-design-vue'
	import attendancetask from './attendancetask.vue'
	import attenanceexport from './attendanceexport.vue'

	const exportRef = ref()
	// 点击姓名显示详情按钮
	const attendancetaskRef = ref()
	// 显示当前时间样式
	const showDefaultDate = ref(true)
	const defaultDate = ref(dayjs().format('YYYY-MM-DD'))
	// 查询表单和工厂选项
	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const factoryOptions = [
		{ label: '焦化厂', value: '焦化厂' },
		{ label: '料场', value: '料厂' },
		{ label: '电厂', value: '电厂' },
		{ label: '烙铁厂', value: '烙铁厂' },
		{ label: '化验室', value: '化验室' }
	]
	const userPermissions = ref(new Set())
	// 当前工厂tab
	const activeFactory = ref(factoryOptions[0]?.value)
	const showSingleDayModal = ref(false)
	const showPersonalModal = ref(false)
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	// 表格字段
	const columns = [
		{ title: '姓名', dataIndex: 'name', align: 'center' },
		// { title: '岗位', dataIndex: 'position', align: 'center' },
		{ title: '打卡时间', dataIndex: 'punchTime', align: 'center' },
		{ title: '考勤区域', dataIndex: 'attendanceArea', align: 'center' },
		{ title: '部门名称', dataIndex: 'department', align: 'center' },
		{
			title: '考勤日期',
			dataIndex: 'attendanceDate',
			align: 'center',
			customRender: ({ text, record }) => {
				return record?.attendanceDate?.slice(0, 10) || '-'
			}
		}
		// { title: '打卡次数', dataIndex: 'punchCount', align: 'center' },
		// { title: '应出勤天数', dataIndex: 'shouldAttendanceDays', align: 'center' },
		// { title: '实际出勤天数', dataIndex: 'actualAttendanceDays', align: 'center' },
		// { title: '应签次数', dataIndex: 'shouldSignCount', align: 'center' },
		// { title: '实签次数', dataIndex: 'actualSignCount', align: 'center' },
		// { title: '欠签次数', dataIndex: 'missingSignCount', align: 'center' },
		// { title: '迟到次数', dataIndex: 'lateCount', align: 'center' },
		// { title: '早退次数', dataIndex: 'leaveEarlyCount', align: 'center' },
		// { title: '旷工时间（天）', dataIndex: 'absentDays', align: 'center' },
		// { title: '请假时间（天）', dataIndex: 'leaveDays', align: 'center' },
		// { title: '加班时间（天）', dataIndex: 'overtimeDays', align: 'center' }
	]
	if (hasPerm(['humanresourceAttendanceRecordEdit', 'humanresourceAttendanceRecordDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '150px'
		})
	}
	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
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
	// 分厂区分组
	// 计算属性 - 用户有权限的厂区选项
	// const factoryGroup = computed(() => {
	// 	return factoryOptions.filter((option) => userPermissions.value.includes(option.value))
	// })
	// 在查询前验证权限
	const handleSearch = () => {
		// 如果有选择日期范围，则隐藏默认日期显示
		if (searchFormState.value.date && searchFormState.value.date.length === 2) {
			showDefaultDate.value = false
		}
		// 清空旧权限
		userPermissions.value.clear()

		// 动态添加有权限的厂区
		if (hasPerm('焦化厂')) userPermissions.value.add('焦化厂')
		if (hasPerm('料场')) userPermissions.value.add('料场')
		if (hasPerm('电厂')) userPermissions.value.add('电厂')
		if (hasPerm('D')) userPermissions.value.add('D厂')
		if (hasPerm('E')) userPermissions.value.add('E厂')
		// 如果用户选择了厂区但没有权限
		if (searchFormState.value.factory && !userPermissions.value.has(searchFormState.value.factory)) {
			message.warning(`您没有权限查询${searchFormState.value.factory}的数据`)
			// 自动重置为有权限的厂区（第一个有权限的厂区）
			const firstAllowed = factoryOptions.find((option) => userPermissions.value.has(option.value))
			searchFormState.value.factory = firstAllowed?.value || null
			return
		}
		tableRef.value.refresh(true)
	}

	// 数据加载
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep({ ...searchFormState.value, ...parameter })
		// if (!havefactory.value.includes(searchFormParam.factory)) {
		// 	searchFormParam.factory = 'A厂'
		// }
		if (searchFormParam) tool.trim(searchFormParam)
		// date范围查询条件重载
		if (searchFormParam.date) {
			searchFormParam.startDate = searchFormParam.date[0]
			searchFormParam.endDate = searchFormParam.date[1]
			delete searchFormParam.date
		}
		return humanresourceAttendanceRecordApi.humanresourceAttendanceRecordPage(searchFormParam).then((data) => data)
	}

	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		// 重置为第一个有权限的厂区
		const firstAllowed = factoryOptions.find((opt) => userPermissions.value.has(opt.value))
		searchFormState.value.factory = firstAllowed?.value || null
		// 重置后显示默认日期
		showDefaultDate.value = true
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteHumanresourceAttendanceRecord = (record) => {
		let params = [{ id: record.id }]
		humanresourceAttendanceRecordApi.humanresourceAttendanceRecordDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 批量删除
	const deleteBatchHumanresourceAttendanceRecord = (params) => {
		humanresourceAttendanceRecordApi.humanresourceAttendanceRecordDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}

	//导出操作
	const handleExport = () => {
		// 获取搜索表单中的具体字段
		// const { number, name, specification } = cloneDeep(searchFormState.value)

		// 合并搜索表单参数和表格参数
		const exportParams = {
			// number,
			// name,
			// specification,
			// ...searchFormState.value,
			factory: searchFormState.value.factory ?? undefined,
			name: searchFormState.value.name ?? undefined,
			startDate: searchFormState.value.date[0] ?? undefined,
			endDate: searchFormState.value.date[1] ?? undefined,
			size: tableRef.value?.pagination?.pageSize || 10,
			current: tableRef.value?.pagination?.current || 1
		}

		// 传递给导出组件
		exportRef.value.onOpen(exportParams)
	}

	// 单日考勤明细和饼图数据
	const todayColumns = [
		{ title: '姓名', dataIndex: 'name', align: 'center' },
		// { title: '岗位', dataIndex: 'position', align: 'center' },
		{ title: '部门', dataIndex: 'departmentName', align: 'center' },
		{ title: '打卡时间', dataIndex: 'punchTime', align: 'center' }
		// { title: '状态', dataIndex: 'status', align: 'center' },
		// { title: '备注', dataIndex: 'remark', align: 'center' }
	]

	// 新增：单日选择
	const singleDay = ref(null) // 选择的日期
	const singleDayDetails = ref([])
	const singleDayLoading = ref(false) // 加载状态
	// 初始化模态框
	const initSingleDayModal = () => {
		// 清空之前的选择和数据
		selectedDate.value = null
		singleDayDetails.value = []
	}
	//获取当日考勤数据
	const fetchAttendDayDetails = async () => {
		if (!singleDay.value) {
			message.warning('请选择时间')
			return
		}
		try {
			singleDayLoading.value = true
			const date = dayjs(singleDay.value).isValid() ? dayjs(singleDay.value).format('YYYY-MM-DD') : singleDay.value
			const res = await humanresourceAttendanceRecordApi.humanresourceAttendanceRecordTestday({
				selectDate: date //.value
			})
			// 根据后端返回数据结构调整
			singleDayDetails.value = res || []
			if (singleDayDetails.value.length == 0) {
				message.info('所选日期没有考勤数据')
			}
		} catch (error) {
			message.error('获取考勤数据失败' + error.message)
			console.log('获取考勤数据失败' + error)
		} finally {
			singleDayLoading.value = false
		}
	}
	// 日期选择变化时触发数据加载
	const handleDateChange = (date) => {
		if (date) {
			fetchAttendDayDetails()
		}
	}

	// 打开弹窗时默认当天
	function onSingleDayModalOpen() {
		if (!singleDay.value) {
			singleDay.value = dayjs().format('YYYY-MM-DD')
		}
		fetchAttendDayDetails()
	}
	// function fetchSingleDayDetails() {
	// 	// 实际应向后端发请求获取选中日期的考勤明细，示例为静态数据
	// 	// 调用API：humanresourceAttendanceRecordApi.getAttendanceByDay(singleDay.value)
	// 	singleDayDetails.value = fetchAttendDayDetails // TODO: 替换为实际接口
	// }
	const singleDayPieData = computed(() => {
		const statusCount = { 正常: 0, 迟到: 0, 早退: 0, 缺勤: 0, 请假: 0, 休假: 0 }
		singleDayDetails.value.forEach((d) => (statusCount[d.status] = (statusCount[d.status] || 0) + 1))
		return Object.entries(statusCount)
			.filter(([_, v]) => v > 0)
			.map(([type, value]) => ({ type, value, color: getStatusColor(type) }))
	})
	// 获取状态对应的颜色
	const getStatusColor = (status) => {
		const colorMap = {
			正常: '#52c41a',
			迟到: '#f5222d',
			早退: '#fa8c16',
			缺勤: '#eb2f96',
			请假: '#1890ff',
			休假: '#13c2c2',
			未打卡: '#d9d9d9'
		}
		return colorMap[status] || '#d9d9d9'
	}
	// 个人月度统计
	const personalColumns = [
		{ title: '姓名', dataIndex: 'name', align: 'center' },
		{ title: '迟到天数', dataIndex: 'lateCount', align: 'center' },
		{ title: '实际出勤天数', dataIndex: 'actualAttendanceDays', align: 'center' },
		{ title: '请假天数', dataIndex: 'leaveDays', align: 'center' },
		{ title: '旷工天数', dataIndex: 'absentDays', align: 'center' },
		{ title: '加班天数', dataIndex: 'overtimeDays', align: 'center' }
	]
	// 新增：月份选择
	const personalMonth = ref()
	const personalDetails = ref([])
	const personalloading = ref(false)
	// 修改fetchPersonalDetails方法
	const fetchPersonalDetails = async () => {
		if (!personalMonth.value) {
			message.warning('请选择月份')
			return
		}

		try {
			personalloading.value = true
			const month = dayjs(personalMonth.value).format('YYYY-MM') // 格式化为年月格式
			const response = await humanresourceAttendanceRecordApi.humanresourceAttendanceRecordTestmonth({
				selectDate: month
				// 可以添加其他查询参数，如员工ID等
			})

			// 直接返回数组
			if (Array.isArray(response)) {
				personalDetails.value = response //.data
				return
			}

			throw new Error('API返回数据结构不符合预期')
		} catch (error) {
			message.error('获取月度统计失败: ' + error.message)
			console.error('月度统计错误:', error)
		} finally {
			personalloading.value = false
		}
	}
	function onPersonalModalOpen() {
		if (!personalMonth.value) {
			personalMonth.value = new Date()
		}
		fetchPersonalDetails()
	}
	// function fetchPersonalDetails() {
	// 	// 实际应向后端发请求获取选中月份的统计，示例为静态数据
	// 	// 调用API：humanresourceAttendanceRecordApi.getPersonalAttendanceByMonth(personalMonth.value)
	// 	personalDetails.value = defaultPersonalDetails // TODO: 替换为实际接口
	// }
</script>
