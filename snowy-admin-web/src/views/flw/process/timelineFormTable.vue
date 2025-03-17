<template>
	<a-table
		class="mt-4"
		size="middle"
		:columns="columns"
		:data-source="copyCommentList"
		bordered
		:row-key="(record) => record.taskId"
		:pagination="false"
		:footer="null"
		:loading="loading"
	>
		<template #bodyCell="{ column, record }">
			<template v-if="column.dataIndex === 'userName'">
				<template v-if="record.signature">
					<img class="timeline-signature-img" :src="record.signature" alt="签章" />
				</template>
				<template v-else>
					<!-- <a-avatar v-if="record.avatar && record.userName !== '-'" :src="record.avatar" />
					<user-outlined v-else class="timeline-icon" /> -->
					{{ record.userName }}
				</template>
			</template>
			<template v-if="column.dataIndex === 'operateText'">
				<a-tag :color="getColor(record.operateType)">{{ record.operateText }}</a-tag>
			</template>
			<template v-if="column.dataIndex === 'attachmentList'">
				<a-popover title="附件列表" v-if="record.attachmentList && record.attachmentList.length > 0">
					<template #content>
						<a
							v-for="attachment in record.attachmentList"
							@click="previewFile(attachment, record.attachmentList)"
							:key="attachment.attachmentName"
						>
							<p><file-outlined />{{ attachment.attachmentName }}</p>
						</a>
					</template>
					<a-badge :count="record.attachmentList.length"> <file-outlined />附件</a-badge>
				</a-popover>
				<span v-else>无</span>
			</template>
		</template>
		<template #emptyText>
			<a-empty :description="'暂无数据'" />
		</template>
	</a-table>

	<timeline-form-file-preview ref="timelineFormFilePreviewRef" />
</template>

<script setup name="timelineForm">
	import { Empty } from 'ant-design-vue'
	import { cloneDeep } from 'lodash-es'
	import TimelineFormFilePreview from './timelineFormFilePreview.vue'
	import userCenterApi from '@/api/sys/userCenterApi'

	const activeKey = ref('timeline')
	const timelineFormFilePreviewRef = ref()
	const copyCommentList = ref([])
	const loading = ref(false)

	// 操作类型对应的颜色映射
	const OPERATION_TYPE_COLORS = {
		START: '#1677FF',
		PASS: '#52C41A',
		REJECT: '#FF4D4F',
		BACK: '#BFBFBF',
		REVOKE: '#BFBFBF',
		JUMP: '#BFBFBF',
		TURN: '#BFBFBF',
		END: '#FF4D4F',
		TRIGGER_WAIT: '#f52870',
		TRIGGER_COPY: '#1677FF',
		TRIGGER_CONDITION: '#4ac9b0'
	}

	const props = defineProps({
		commentList: {
			type: Array,
			default: () => [],
			required: true
		}
	})

	watch(
		() => props.commentList,
		async (newValue) => {
			if (newValue && newValue.length > 0) {
				loading.value = true
				try {
					copyCommentList.value = cloneDeep(newValue)

					// 提取需要查询的用户ID，避免重复
					const userIds = [...new Set(copyCommentList.value.filter((item) => item.userId).map((item) => item.userId))]

					if (userIds.length > 0) {
						const data = await userCenterApi.userCenterGetUserListByIdList({ idList: userIds })
						if (data && data.length > 0) {
							// 创建ID到用户信息的映射，包含头像和签名信息
							const userMap = Object.fromEntries(
								data.map((user) => [
									user.id,
									{
										avatar: user.avatar || '',
										signature: user.signature || ''
									}
								])
							)

							// 更新用户信息
							copyCommentList.value.forEach((item) => {
								if (item.userId && userMap[item.userId]) {
									item.avatar = userMap[item.userId].avatar
									item.signature = userMap[item.userId].signature
								}
							})
						}
					}
				} catch (error) {
					console.error('获取用户头像失败:', error)
				} finally {
					loading.value = false
				}
			} else {
				copyCommentList.value = []
			}
		},
		{ immediate: true }
	)

	const columns = [
		{
			title: '节点名称',
			dataIndex: 'taskName',
			ellipsis: true
		},
		{
			title: '操作人',
			dataIndex: 'userName',
			align: 'center',
			ellipsis: true
		},
		{
			title: '操作类型',
			dataIndex: 'operateText',
			align: 'center',
			ellipsis: true
		},
		{
			title: '意见',
			dataIndex: 'comment',
			ellipsis: true
		},
		{
			title: '附件',
			dataIndex: 'attachmentList',
			width: 80
		},
		{
			title: '操作时间',
			dataIndex: 'approveTime',
			width: 160
		}
	]

	// 预览文件
	const previewFile = (attachment, attachmentArray) => {
		const fileName = attachment.attachmentName
		const fileExtension = fileName.substring(fileName.lastIndexOf('.') + 1)
		const param = {
			downloadPath: attachment.attachmentUrl,
			suffix: fileExtension
		}
		timelineFormFilePreviewRef.value.onOpen(param, attachmentArray)
	}

	// 获取颜色
	const getColor = (value) => {
		return OPERATION_TYPE_COLORS[value] || '#1677FF'
	}
</script>

<style lang="less" scoped>
	.timeline-comment-task-name {
		font-weight: 700;
	}
	.timeline-icon {
		margin-right: 5px;
		margin-left: 5px;
	}
	.timeline-comment-div {
		border: 1px solid rgb(244 244 245);
		border-radius: 5px;
		background: rgb(244 244 245);
	}
	.timeline-comment-font {
		font-size: 12px;
	}
	.timeline-comment-datetime {
		color: rgb(188 189 190);
	}
</style>
