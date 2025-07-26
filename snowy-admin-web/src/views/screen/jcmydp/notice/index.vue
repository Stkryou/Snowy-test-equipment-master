<template>
	<a-card :bordered="false" class="table-container">
		<!-- <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="标题" name="title">
						<a-input v-model:value="searchFormState.title" placeholder="请输入标题" />
					</a-form-item>
				</a-col> -->
		<!-- <a-col :span="6">
					<a-form-item label="类型" name="type">
						<a-select v-model:value="searchFormState.type" placeholder="请选择类型" :options="typeOptions" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="发布位置" name="place">
						<a-select v-model:value="searchFormState.place" placeholder="请选择发布位置" :options="placeOptions" />
					</a-form-item>
				</a-col>
				<a-col :span="6" v-show="advanced">
					<a-form-item label="状态" name="status">
						<a-select v-model:value="searchFormState.status" placeholder="请选择状态" :options="statusOptions" />
					</a-form-item>
				</a-col>
				<a-col :span="6" v-show="advanced">
					<a-form-item label="创建时间" name="createTime">
						<a-range-picker v-model:value="searchFormState.createTime" show-time />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
					<a-button style="margin: 0 8px" @click="reset">重置</a-button>
					<a @click="toggleAdvanced" style="margin-left: 8px">
						{{ advanced ? '收起' : '展开' }}
						<component :is="advanced ? 'up-outlined' : 'down-outlined'" />
					</a>
				</a-col>-->
		<!-- </a-row>
		</a-form> -->

		<!-- class="table-operator" -->
		<!-- 自定义表格容器，分离操作栏和内容 -->
		<!-- <div class="table-actions">
			<a-space>
				<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizNoticeAdd')">
					<template #icon><plus-outlined /></template>
					新增
				</a-button>
				<xn-batch-button
					v-if="hasPerm('bizNoticeBatchDelete')"
					buttonName="批量删除"
					icon="DeleteOutlined"
					buttonDanger
					:selectedRowKeys="selectedRowKeys"
					@batchCallBack="deleteBatchBizNotice"
				/>
			</a-space>
		</div> -->

		<div class="scrollable-table">
			<s-table
				ref="tableRef"
				:columns="columns"
				:data="loadData"
				:alert="options.alert.show"
				bordered
				:row-key="(record) => record.id"
				:tool-config="{ ...toolConfig, pagination: false }"
				:row-selection="options.rowSelection"
				class="auto-scroll-table"
			>
				<template #bodyCell="{ column, record }">
					<template v-if="column.dataIndex === 'content'">
						<div class="content-cell">{{ record.content }}</div>
					</template>
					<template v-else-if="column.dataIndex === 'action'">
						<a-space>
							<a-button type="primary" size="small" @click="formRef.onOpen()" v-if="hasPerm('bizNoticeAdd')">
								<template #icon><plus-outlined /></template>
								新增
							</a-button>
							<xn-batch-button
								v-if="hasPerm('bizNoticeBatchDelete')"
								buttonName="批量删除"
								icon="DeleteOutlined"
								buttonDanger
								size="small"
								:selectedRowKeys="selectedRowKeys"
								@batchCallBack="deleteBatchBizNotice"
							/>
						</a-space>
					</template>
				</template>
				<!-- <template #bodyCell="{ column, record }"> -->
				<!-- <template v-if="column.dataIndex === 'image'">
						<div v-if="record.image">
						<a-image :src="record.image" style="width: 30px; height: 30px" />
					</div>
					<span v-else>未上传</span>
					</template> -->
				<!-- <template v-if="column.dataIndex === 'type'">
					<a-tag :bordered="false" color="success" v-if="record.type === 'NOTICE'">
						{{ $TOOL.dictTypeData('BIZ_NOTICE_TYPE', record.type) }}
					</a-tag>
					<a-tag :bordered="false" color="processing" v-else-if="record.type === 'ANNOUNCEMENT'">
						{{ $TOOL.dictTypeData('BIZ_NOTICE_TYPE', record.type) }}
					</a-tag>
					<a-tag :bordered="false" color="warning" v-else-if="record.type === 'WARNING'">
						{{ $TOOL.dictTypeData('BIZ_NOTICE_TYPE', record.type) }}
					</a-tag>
					<span v-else>无</span>
				</template> -->
				<!-- <template v-if="column.dataIndex === 'place'">
					<a-tag v-for="textValue in JSON.parse(record.place)" :key="textValue" color="processing">
						{{ $TOOL.dictTypeData('BIZ_NOTICE_PLACE', textValue) }}
					</a-tag>
				</template> -->
				<!-- <template v-if="column.dataIndex === 'status'">
					<a-switch
						:loading="loading"
						:checked="record.status === 'ENABLE'"
						@change="editStatus(record)"
						v-if="hasPerm('bizNoticerUpdateStatus')"
					/>
					<span v-else>{{ $TOOL.dictTypeData('BIZ_NOTICE_STATUS', record.status) }}</span>
				</template> -->
				<!-- <template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="detailRef.onOpen(record.id)" v-if="hasPerm('bizNoticeDetail')">详情</a>
						<a-divider type="vertical" v-if="hasPerm(['bizNoticeEdit', 'bizNoticeDetail'], 'and')" />
						<a @click="formRef.onOpen(record)" v-if="hasPerm('bizNoticeEdit')">编辑</a>
						<a-divider type="vertical" v-if="hasPerm(['bizNoticeEdit', 'bizNoticeDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteBizNotice(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('bizNoticeDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template> -->
				<!-- </template>-->
				<!-- <template #bodyCell="{ column, record }">
					<template v-if="column.dataIndex === 'content'">
						<div class="content-cell">{{ record.content }}</div>
					</template>
				</template> -->
				<!-- </template> -->
			</s-table>
		</div>
	</a-card>
	<Form ref="formRef" @successful="tableRef.refresh()" />
	<detail ref="detailRef" />
</template>

<script setup name="notice">
	import { ref, computed, onMounted, onUnmounted } from 'vue'
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import Detail from './detail.vue'
	import bizNoticeApi from '@/api/biz/bizNoticeApi'
	const searchFormState = ref({})
	const tableRef = ref()
	const formRef = ref()
	const detailRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const loading = ref(false)
	// 表格滚动
	let scrollInterval = null

	// const startAutoScroll = () => {
	// 	const tableBody = tableRef.value?.$el?.querySelector('.ant-table-body')
	// 	if (!tableBody) return

	// 	// 确保内容高度大于容器高度才启用滚动
	// 	if (tableBody.scrollHeight <= tableBody.clientHeight) return

	// 	let scrollTop = 0
	// 	const scrollStep = 1
	// 	const scrollSpeed = 30 // 毫秒

	// 	scrollInterval = setInterval(() => {
	// 		scrollTop += scrollStep
	// 		if (scrollTop >= tableBody.scrollHeight - tableBody.clientHeight) {
	// 			scrollTop = 0 // 滚动到底部后回到顶部
	// 		}
	// 		tableBody.scrollTop = scrollTop
	// 	}, scrollSpeed)

	// 	// 鼠标悬停暂停
	// 	tableBody.addEventListener('mouseenter', () => {
	// 		clearInterval(scrollInterval)
	// 	})

	// 	// 鼠标离开恢复
	// 	tableBody.addEventListener('mouseleave', () => {
	// 		startAutoScroll()
	// 	})
	// }

	onMounted(() => {
		// 延迟执行以确保表格已渲染
		setTimeout(() => {
			startAutoScroll()
		}, 1000)
	})

	onUnmounted(() => {
		if (scrollInterval) clearInterval(scrollInterval)
	})
	// 查询区域显示更多控制
	const advanced = ref(false)
	const toggleAdvanced = () => {
		advanced.value = !advanced.value
	}
	const columns = [
		// {
		// 	title: '标题',
		// 	dataIndex: 'title',
		// 	width: '10%'
		// },
		{
			title: '内容',
			dataIndex: 'content',
			width: '80%'
		}
		//, {
		// 	title: '类型',
		// 	dataIndex: 'type'
		// },
		// {
		// 	title: '发布位置',
		// 	dataIndex: 'place'
		// },
		// {
		// 	title: '排序',
		// 	dataIndex: 'sortCode',
		// 	sorter: true
		// },
		// {
		// 	title: '状态',
		// 	dataIndex: 'status'
		// },
		// {
		// 	title: '操作',
		// 	dataIndex: 'action',
		// 	width: '10%'
		// }
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['bizNoticeAdd', 'bizNoticeDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '10%'
		})
	}
	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: false,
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
		// createTime范围查询条件重载
		// if (searchFormParam.createTime) {
		// 	searchFormParam.startCreateTime = searchFormParam.createTime[0]
		// 	searchFormParam.endCreateTime = searchFormParam.createTime[1]
		// 	delete searchFormParam.createTime
		// }
		return bizNoticeApi.bizNoticePage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	// const reset = () => {
	// 	searchFormRef.value.resetFields()
	// 	tableRef.value.refresh(true)
	// }
	// 删除
	// const deleteBizNotice = (record) => {
	// 	let params = [
	// 		{
	// 			id: record.id
	// 		}
	// 	]
	// 	bizNoticeApi.bizNoticeDelete(params).then(() => {
	// 		tableRef.value.refresh(true)
	// 	})
	// }
	// 批量删除
	const deleteBatchBizNotice = (params) => {
		bizNoticeApi.bizNoticeDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
	// 修改状态
	const editStatus = (record) => {
		loading.value = true
		if (record.status === 'ENABLE') {
			bizNoticeApi
				.bizNoticeDisableStatus(record)
				.then(() => {
					tableRef.value.refresh()
				})
				.finally(() => {
					loading.value = false
				})
		} else {
			bizNoticeApi
				.bizNoticeEnableStatus(record)
				.then(() => {
					tableRef.value.refresh()
				})
				.finally(() => {
					loading.value = false
				})
		}
	}
	// const typeOptions = tool.dictList('BIZ_NOTICE_TYPE')
	// const placeOptions = tool.dictList('BIZ_NOTICE_PLACE')
	// const statusOptions = tool.dictList('BIZ_NOTICE_STATUS')
</script>
<style scoped>
	:deep(.ant-card),
	:deep(.ant-card-body) {
		padding: 0px;
		margin: 0px;
	}

	:deep(.ant-pagination) {
		display: none !important; /*取消分页器*/
	}
	:deep(.anticon) {
		display: none !important;
	}
	/* 表格容器样式 */
	.table-container {
		display: flex;
		flex-direction: column;
		width: 100%;
		height: 100%; /* 或指定固定高度如600px */
		border-radius: 10px;
		/* display: none !important; */
	}

	/* 固定操作按钮区域 */
	.table-actions {
		z-index: 1;
	}
	:deep(.table-wrapper) {
		border-radius: 15px;
		padding: 0px;
	}
	/* 内容单元格样式 - 确保内容完全显示不换行 */
	.content-cell {
		white-space: normal;
		word-break: break-word;
		padding: 8px 16px;
		max-width: 100%;
		display: inline-block;
	}
	/* 可滚动表格区域 */
	.scrollable-table {
		flex: 1;
		overflow: auto;
		display: flex;
		flex-direction: column;
		position: relative;
		height: 300px; /* 添加固定高度 */
		width: 100%;
		border-radius: 10px;
	}

	/* 自动滚动动画 */
	/* 关键样式调整 */
	.auto-scroll-table {
		width: 100% !important;
		table-layout: fixed !important; /* 固定表格布局 */
	}
	.auto-scroll-table:deep(.ant-table) {
		width: 100% !important;
		/* background-color: aqua; */
		border-radius: 10px;
	}
	.auto-scroll-table :deep(.ant-table-container) {
		height: 100%;
		width: 100% !important;
		display: flex;
		flex-direction: column;
		overflow: hidden !important;
		/* background-color: beige; */
	}
	.auto-scroll-table :deep(.ant-table-body) {
		flex: 1;
		/* overflow-y: hidden !important; */
		will-change: transform; /* 优化动画性能 */
		overflow: hidden !important;
		animation: scroll 30s linear infinite;
		/* background-color: rgb(159, 159, 163); */
	}
	/* 调整表格列宽 */
	.auto-scroll-table :deep(.ant-table-cell) {
		white-space: normal !important;
		word-break: break-word !important;
		overflow: hidden !important;
		max-width: 20vw; /* 防止内容溢出 */
	}
	/* 鼠标悬停时暂停滚动 */
	.auto-scroll-table:hover :deep(.ant-table-body) {
		animation-play-state: paused;
	}
	/* 隐藏水平滚动条 */
	.auto-scroll-table :deep(.ant-table-body)::-webkit-scrollbar:horizontal {
		height: 0 !important;
		display: none !important;
	}

	/* 垂直滚动条样式 */
	.auto-scroll-table :deep(.ant-table-body)::-webkit-scrollbar {
		width: 6px;
	}
	.auto-scroll-table :deep(.ant-table-body)::-webkit-scrollbar-track {
		background: rgba(152, 152, 152, 0.1);
		border-radius: 3px;
	}
	.auto-scroll-table :deep(.ant-table-body)::-webkit-scrollbar-thumb {
		background-color: rgba(247, 248, 247, 0.2);
		border-radius: 3px;
	}
	/* 滚动动画定义 */
	@keyframes scroll {
		0% {
			transform: translateY(0);
		}
		100% {
			transform: translateY(calc(-100% + 500px)); /* 500px应与容器高度一致 */
		}
	}
	/* 表格样式调整 */
	.scrollable-table :deep(.ant-table-container) {
		border-radius: 10px;
		flex: 1;
		overflow-y: auto;
		/* background-color: blueviolet; */
	}

	/* 表头固定 */
	.auto-scroll-table :deep(.ant-table-thead > tr > th) {
		position: sticky;
		top: 0;
		/* background: rgb(116, 33, 33); */
		z-index: 1;
	}

	/* 隐藏原生滚动条（可选） */
	.scrollable-table :deep(.ant-table-body)::-webkit-scrollbar {
		width: 6px;
		height: 6px;
	}
	.scrollable-table :deep(.ant-table-body)::-webkit-scrollbar-thumb {
		background-color: rgba(0, 0, 0, 0.2);
		border-radius: 3px;
	}
</style>
