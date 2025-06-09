<template>
	<xn-form-container
		:title="formData.name ? `${formData.name}的个人考勤情况` : '个人考勤情况'"
		:width="800"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<!-- <div class="form-title">{{ formData.name }}</div> -->
		<!-- <a-table ref="tableRef" :columns="columns" :dataSource="pointList" bordered>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'pointResult'">
					<span v-if="record.pointResult === 0">正常</span>
					<span v-if="record.pointResult > 1">异常项{{ record.pointResult }}</span>
				</template>
				<template v-if="column.dataIndex === 'operation'">
					<a-button type="link" @click="taskRef.onOpen(record)">查看巡检明细</a-button>
				</template>
			</template>
		</a-table> -->
		<a-table :columns="columns" :data-source="pointList" :pagination="false" row-key="personnelNo" />
		<taskForm ref="taskRef" @successful="getResultList" />
	</xn-form-container>
</template>

<script setup name="humanresourceAttendanceTaskForm">
	import { cloneDeep } from 'lodash-es'
	// import { required } from '@/utils/formRules'
	import humanresourceAttendanceRecordApi from '@/api/biz/humanresourceAttendanceRecordApi'
	import { ref, watch } from 'vue'
	import { message } from 'ant-design-vue'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const taskRef = ref()
	const tableRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	const pointList = ref([])
	const columns = [
		{ title: '姓名', dataIndex: 'name', align: 'center' },
		{ title: '迟到天数', dataIndex: 'lateCount', align: 'center' },
		{ title: '实际出勤天数', dataIndex: 'actualAttendanceDays', align: 'center' },
		{ title: '请假天数', dataIndex: 'leaveDays', align: 'center' },
		{ title: '旷工天数', dataIndex: 'absentDays', align: 'center' },
		{ title: '加班天数', dataIndex: 'overtimeDays', align: 'center' }
	]

	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
			console.log(formData.value.personnelNo)
			if (formData.value.personnelNo) {
				fetchResultList(formData.value.personnelNo)
			}
		}
	}
	// 关闭抽屉
	const onClose = () => {
		// formRef.value.resetFields()
		formData.value = {}
		pointList.value = []
		open.value = false
	}
	// 默认要校验的
	const formRules = {}
	// 通过id获取data
	// 封装接口请求（确保响应式更新）
	const fetchResultList = async (personnelNo) => {
		console.log('调用接口参数:', { personnelNo })

		// 参数校验
		if (!personnelNo) {
			console.error('参数为空:', personnelNo)
			pointList.value = []
			message.warning('缺少人员编号')
			return
		}

		try {
			const res = await humanresourceAttendanceRecordApi.humanresourceAttendanceRecordLate({
				personnelNo
			})

			console.log('接口原始响应:', res) // 打印完整响应

			// 优化数据格式判断
			if (Array.isArray(res)) {
				pointList.value = res
			} else if (res && Array.isArray(res.data)) {
				pointList.value = res.data
			} else if (res && res.data) {
				pointList.value = [res.data] // 将单个对象转为数组
			} else {
				console.warn('接口返回数据格式异常:', res)
				pointList.value = []
				message.warning('获取数据失败')
			}
		} catch (error) {
			console.error('获取数据失败:', error)
			pointList.value = []
			message.error('接口请求失败')
		}
	}
	// 监听 taskForm 成功事件
	const getResultList = () => {
		if (formData.value.personnelNo) {
			fetchResultList(formData.value.personnelNo) // 重新拉取数据
		}
	}

	// 抛出函数
	defineExpose({
		onOpen
	})
</script>

<style lang="less" scoped>
	.form-title {
		margin-bottom: 20px;
	}
</style>
