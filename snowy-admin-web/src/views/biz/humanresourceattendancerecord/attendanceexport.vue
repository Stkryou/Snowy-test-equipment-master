<template>
	<xn-form-container title="考勤事件导出" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<div class="export-container">
			<div class="section">
				<h3 class="section-title">选择导出类型</h3>
				<div class="export-type-options">
					<a-radio-group v-model:value="searchFormData.exportType" class="radio-group">
						<a-radio-button v-for="(option, index) in exportOptions" :key="index" :value="option.value">
							{{ option.label }}
						</a-radio-button>
					</a-radio-group>
				</div>
				<!-- 显示选中的导出类型标签 -->
				<div v-if="searchFormData.exportType" class="selected-label">
					<span class="label-text">已选择:</span>
					<span class="label-value">{{ getSelectedLabel(searchFormData.exportType) }}</span>
				</div>
			</div>
		</div>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="handleExport">导出</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="backpartexport">
	import { ref } from 'vue'
	import { cloneDeep } from 'lodash-es'
	import { message } from 'ant-design-vue'
	import downloadUtil from '@/utils/downloadUtil'
	import humanresourceAttendanceRecordApi from '@/api/biz/humanresourceAttendanceRecordApi'

	const open = ref(false)
	const searchFormData = ref({
		exportType: 'current',
		searchParams: {} // 新增参数接收搜索条件
	})

	const exportOptions = [
		{ label: '当前页', value: 'current' },
		{ label: '全部页', value: 'all_pages' }
	]

	// 打开抽屉并接收参数
	const onOpen = (params) => {
		open.value = true
		if (params) {
			searchFormData.value.searchParams = cloneDeep(params)
		}
	}

	const handleExport = () => {
		const params = {
			exportType: searchFormData.value.exportType,
			...searchFormData.value.searchParams, // 合并搜索参数
			pageSize: searchFormData.value.searchParams.pageSize,
			pageNo: searchFormData.value.searchParams.pageNo
		}

		humanresourceAttendanceRecordApi
			.attendanceExport(params)
			.then((res) => {
				downloadUtil.resultDownload(res)
				message.success('导出成功')
				onClose()
			})
			.catch((error) => {
				message.error('导出失败: ' + (error.message || '未知错误'))
			})
	}

	const onClose = () => {
		open.value = false
	}

	// 根据选中的值获取对应的标签
	const getSelectedLabel = (value) => {
		const option = exportOptions.find((opt) => opt.value === value)
		return option ? option.label : '未知'
	}

	// 抛出函数
	defineExpose({
		onOpen
	})
</script>

<style scoped>
	.export-container {
		padding: 16px;
	}

	.section {
		margin-bottom: 24px;
	}

	.section-title {
		font-size: 16px;
		font-weight: 500;
		color: rgba(0, 0, 0, 0.85);
		margin-bottom: 16px;
	}

	.export-type-options {
		margin-bottom: 16px;
	}

	.radio-group {
		width: 100%;
	}

	.radio-group :deep(.ant-radio-button-wrapper) {
		width: 50%;
		text-align: center;
	}

	.selected-label {
		padding: 8px 12px;
		background-color: #f5f5f5;
		border-radius: 4px;
		font-size: 14px;
	}

	.label-text {
		color: rgba(0, 0, 0, 0.45);
		margin-right: 8px;
	}

	.label-value {
		color: rgba(0, 0, 0, 0.85);
		font-weight: 500;
	}
</style>
