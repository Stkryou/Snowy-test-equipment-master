<template>
	<div class="node-wrap">
		<a-tooltip placement="left">
			<template #title v-if="childNode.properties && childNode.properties.commentList.length > 0">
				<div v-for="comment in childNode.properties.commentList" :key="comment.id">
					{{ comment.userName }}于{{ comment.approveTime }}
					<a-tag color="rgb(212, 212, 212)">{{ comment.operateText }}</a-tag
					>，意见：{{ comment.comment }}
				</div>
			</template>
			<div :class="getClassName()">
				<div class="node-wrap-box">
					<div class="title" style="background: #ff943e">
						<user-outlined class="icon" />
						<span>{{ childNode.title }}</span>
					</div>
					<div class="content">
						<span v-if="toText(childNode)">{{ toText(childNode) }}</span>
						<span v-else class="placeholder">未选择审批人</span>
					</div>
				</div>
			</div>
		</a-tooltip>
		<add-nodes v-model="childNode.childNode" />
	</div>
</template>

<script setup>
	import AddNodes from './cAddNode.vue'
	import { isEmpty } from 'lodash-es'
	const props = defineProps({
		modelValue: { type: Object, default: () => {} },
		currentActivityId: { type: String, default: () => '' },
		currentActivityNames: { type: String, default: () => '' },
		selectorApiFunction: { type: Object, default: () => ({}) }
	})
	const childNode = ref({})
	watch(props, (newValue) => {
		if (props.modelValue) {
			childNode.value = newValue.modelValue
		}
	})
	onMounted(() => {
		childNode.value = props.modelValue
	})
	const toText = (childNode) => {
		if (!isEmpty(childNode)) {
			const strArray = toTag(childNode.properties.participateInfo[0])
			let value = ''
			if (strArray.length > 0) {
				// eslint-disable-next-line no-plusplus
				for (let i = 0; i < strArray.length; i++) {
					if (strArray.length === i + 1) {
						value = value + strArray[i]
					} else {
						value = value + strArray[i] + '，'
					}
				}
			}
			if (childNode.properties && childNode.properties.commentList.length > 0) {
				return value
			} else {
				// 否则查询这个节点是否是即将要办理的，显示出人来
				if (props.currentActivityId && props.currentActivityNames) {
					// 顿号分割的，说明是多个点
					const activityIdArray = props.currentActivityId.split(',')
					const activityName = props.currentActivityNames.split(',')
					let result
					activityIdArray.forEach((activityId, index) => {
						if (activityId === childNode.id) {
							result = activityName[index]
						}
					})
					return result ? extractBracketsContent(result) : value
				} else {
					return value
				}
			}
		} else {
			return false
		}
	}
	const toTag = (participateInfo) => {
		// eslint-disable-next-line no-undefined
		if (participateInfo === undefined) {
			return []
		}
		if (participateInfo.label === '') {
			return []
		} else {
			let resultArray = []
			if (participateInfo.label.indexOf(',') !== -1) {
				resultArray = participateInfo.label.split(',')
			} else {
				resultArray.push(participateInfo.label)
			}
			return resultArray
		}
	}
	const getClassName = () => {
		if (childNode.value.properties && childNode.value.properties.commentList.length > 0) {
			if (childNode.value.properties.commentList.length === 1) {
				if (childNode.value.properties.commentList[0].operateType === 'PASS') {
					return 'node-state-label-pass'
				}
				if (childNode.value.properties.commentList[0].operateType === 'REJECT') {
					return 'node-state-label-reject'
				}
				if (childNode.value.properties.commentList[0].operateType === 'JUMP') {
					return 'node-state-label-jump'
				}
				if (childNode.value.properties.commentList[0].operateType === 'BACK') {
					return 'node-state-label-back'
				}
			}
			return 'node-state-label'
		} else {
			if (props.currentActivityId) {
				// 顿号分割的，说明是多个点
				const ActivityIdArray = props.currentActivityId.split(',')
				let result = false
				ActivityIdArray.forEach((activityId) => {
					if (activityId === childNode.value.id) {
						result = true
					}
				})
				return result ? 'node-state-label-activity' : undefined
			}
		}
	}
	const extractBracketsContent = (str) => {
		const regex = /\[([^\]]*)\]/g
		let match
		let content = ''
		while ((match = regex.exec(str)) !== null) {
			content += match[1] + ' '
		}
		// 去除尾部的空格并返回结果
		return content.trim()
	}
</script>
