<template>
	<view>
		<tui-time-axis>
			<tui-timeaxis-item backgroundColor="transparent" v-for="(node,index) in resultNodeData" :key="node.id">
				<template v-slot:node>
					<uni-icons type="person-filled" size="25" :color="getIconColor(node)"></uni-icons>
				</template>
				<template v-slot:content>
					<view>
						<!--头部标题-->
						<view
							v-if="node.title && node.type !== 'parallelGateway' && node.type !== 'exclusiveGateway'"
							class="st-title snowy-flex-v-center"
							:class="{
								'is-required': node.properties.participateInfo[0]?.key === 'CUSTOM' && (!node.userInfo || node.userInfo?.length === 0)
							}"
						>
							{{ node.title }}
						</view>
						<!--并行路由/条件路由-->
						<view v-if="node.type === 'parallelGateway' || node.type === 'exclusiveGateway'">
							<uni-data-checkbox
								mode="tag"
								v-model="node.checkedValue"
								:localdata="node.conditionNodeList"
								:map="{
									text:'title',
									value:'id'
								}"
								@change="(evt) => handleRadioChange(node, evt)"
							>
							</uni-data-checkbox>
						</view>
						<view v-if="node.properties?.participateInfo[0]?.key === 'CUSTOM'" style="margin-top: 45rpx;">
							<snowy-user-picker
								v-if="node.properties.participateInfo[0]?.extJson?.selectType === 'USER'"
								v-model="node.userInfo"
								dataType="array"
								:map="{key: 'id', label: 'name'}"
								@getOptData="selectorFunction.user.getOptData"
								:isPage="true"
								@getSelData="selectorFunction.user.getSelData"
								:isMultiple="node.properties.participateInfo[0]?.extJson?.selectMode !== 'SINGLE'"
								@confirm="({curSelDataKey, curSelData}) => handleChange(node, curSelDataKey)">
							</snowy-user-picker>
							<snowy-sel-picker
								v-if="node.properties.participateInfo[0]?.extJson?.selectType === 'ROLE'"
								:searchEnabled="true"
								v-model="node.userInfo"
								dataType="array"
								:map="{key: 'id', label: 'name'}"
								@getOptData="selectorFunction.role.getOptData"
								:isPage="true"
								@getSelData="selectorFunction.role.getSelData"
								:isMultiple="!node.properties.participateInfo[0]?.extJson?.selectMode !== 'SINGLE'"
								@confirm="({curSelDataKey, curSelData}) => handleChange(node, curSelDataKey)">
							</snowy-sel-picker>
							<snowy-sel-picker
								v-if="node.properties.participateInfo[0]?.extJson?.selectType === 'ORG'"
								:searchEnabled="true"
								v-model="node.userInfo"
								dataType="array"
								:map="{key: 'id', label: 'name'}"
								@getOptData="selectorFunction.org.getOptData"
								:isPage="true"
								@getSelData="selectorFunction.org.getSelData"
								:isMultiple="!node.properties.participateInfo[0]?.extJson?.selectMode !== 'SINGLE'"
								@confirm="({curSelDataKey, curSelData}) => handleChange(node, curSelDataKey)">
							</snowy-sel-picker>
							<snowy-sel-picker
								v-if="node.properties.participateInfo[0]?.extJson?.selectType === 'POSITION'"
								:searchEnabled="true"
								v-model="node.userInfo"
								dataType="array"
								:map="{key: 'id', label: 'name'}"
								@getOptData="selectorFunction.pos.getOptData"
								:isPage="true"
								:isMultiple="!node.properties.participateInfo[0]?.extJson?.selectMode !== 'SINGLE'"
								@getSelData="selectorFunction.pos.getSelData">
							</snowy-sel-picker>
						</view>
					</view>
				</template>
			</tui-timeaxis-item>
			<tui-timeaxis-item backgroundColor="transparent">
				<template v-slot:node>
					<uni-icons type="smallcircle" size="25" color="#5677fc"></uni-icons>
				</template>
				<template v-slot:content>
					<view>
						<view class="st-title">
							结束
						</view>
					</view>
				</template>
			</tui-timeaxis-item>
		</tui-time-axis>
	</view>
</template>
<script setup>
	import CallbackState from "@/enum/callback-state"
	import taskApi from '@/api/flw/task-api'
	import userCenterApi from '@/api/sys/user-center-api'
	import { nextTick, reactive, ref, getCurrentInstance, watch } from "vue"
	const rootNodeData = ref([])
	const resultNodeData = ref([]) //页面渲染数据
	const resultNodeDataBk = ref([])
	const selectedNodeId = ref(null)
	const parentIds = ref([])
	// 这些参数，上个界面必传
	const props = defineProps({
		modelDesignData: {
			type: Object,
			default: () => {}
		},
		orgTreeApi: {
			type: Function
		},
		userPageApi: {
			type: Function
		},
		orgPageApi: {
			type: Function
		},
		positionPageApi: {
			type: Function
		},
		rolePageApi: {
			type: Function
		}
	})
	// 传递用户选择器需要的API
	const selectorFunction = {
		// 用户
		user: {
			getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
				const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
				const data = await taskApi.taskUserSelector(parameter)
				callback({ state: CallbackState.SUCCESS, data: data?.records })
			},
			getSelData: async (curSelDataKey, callback) => {
				if (uni.$snowy.tool.isNotEmpty(curSelDataKey)) {
					const data = await userCenterApi.userCenterGetUserListByIdList({
						idList: curSelDataKey
					})
					callback({ state: CallbackState.SUCCESS, data: data })					
				}
			}
		},
		// 组织
		org: {
			getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
				const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
				const data = await taskApi.taskOrgSelector(parameter)
				callback({ state: CallbackState.SUCCESS, data: data?.records })
			},
			getSelData: async (curSelDataKey, callback) => {
				if (uni.$snowy.tool.isNotEmpty(curSelDataKey)) {
					const data = await userCenterApi.userCenterGetOrgListByIdList({
						idList: curSelDataKey
					})
					callback({ state: CallbackState.SUCCESS, data: data })
				}
			}
		},
		// 职位
		pos: {
			getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
				const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
				const data = await taskApi.taskPositionSelector(parameter)
				callback({ state: CallbackState.SUCCESS, data: data?.records })
			},
			getSelData: async (curSelDataKey, callback) => {
				if (uni.$snowy.tool.isNotEmpty(curSelDataKey)) {
					const data = await userCenterApi.userCenterGetPositionListByIdList({
						idList: curSelDataKey
					})
					callback({ state: CallbackState.SUCCESS, data: data })
				}
			}
		},
		// 角色
		role: {
			getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
				const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
				const data = await taskApi.taskRoleSelector(parameter)
				callback({ state: CallbackState.SUCCESS, data: data?.records })
			},
			getSelData: async (curSelDataKey, callback) => {
				if (uni.$snowy.tool.isNotEmpty(curSelDataKey)) {
					const data = await userCenterApi.userCenterGetRoleListByIdList({
						idList: curSelDataKey
					})
					callback({ state: CallbackState.SUCCESS, data: data })
				}
			}
		},
	}
	// 初始化数据
	const initData = (rootNode) => {
		// resultNodeDataBk.value = []
		rootNode.parentId = null
		rootNodeData.value = rootNode
		// 递归给节点添加parentId
		handleParent(rootNode)
		renderData(rootNode)
		resultNodeData.value = resultNodeDataBk.value
	}
	// 根据id查找节点
	const findNodeById = (node, id) => {
		if (node.id === id) {
			return node
		}
		for (let i = 0; i < (node.conditionNodeList || []).length; i++) {
			const found = findNodeById(node.conditionNodeList[i], id)
			if (found) {
				return found
			}
		}
		if (node.childNode) {
			return findNodeById(node.childNode, id)
		}
		return null
	}
	// 查找所有父节点
	const findParentIds = (node, id, parents = []) => {
		if (node.checkedValue === id) {
			return parents
		}
		if (node.childNode) {
			const result = findParentIds(node.childNode, id, [...parents, node.id])
			if (result) return result
		}
		if (node.conditionNodeList) {
			for (let conditionNode of node.conditionNodeList) {
				const result = findParentIds(conditionNode, id, [...parents, conditionNode.id])
				if (result) return result
			}
		}
		return null
	}
	// 处理change事件
	const handleRadioChange = async (node, evt) => {
		selectedNodeId.value = evt.detail.value
		node.checkedValue = evt.detail.value
		resultNodeDataBk.value = []
		// 循环找到所有父节点
		parentIds.value = findParentIds(rootNodeData.value, evt.detail.value)
		await nextTick()
		renderData(rootNodeData.value)
		resultNodeData.value = resultNodeDataBk.value
	}
	// 扁平化数据渲染
	const renderData = (sourceData) => {
		if (sourceData?.conditionNodeList?.length > 0) {
			let conditionNodeListElement = null
			sourceData.conditionNodeList.forEach((item) => {
				if (parentIds.value?.findIndex((pItem) => pItem === item.id) !== -1 || selectedNodeId.value === item.id) {
					sourceData.checkedValue = item.id
					conditionNodeListElement = item
				}
			})
			if (!conditionNodeListElement) {
				conditionNodeListElement = sourceData.conditionNodeList.find((item) => item.id === sourceData.checkedValue)
			}
			renderData(conditionNodeListElement)
		}
		// 自定义节点
		if (sourceData.properties.participateInfo[0]?.key === 'CUSTOM') {
			const parentNode = resultNodeDataBk.value.find((item) => item.id === sourceData.parentId)
			if (parentNode?.type !== 'exclusiveGateway' && parentNode?.conditionNodeList.length > 0) {
				const node = parentNode?.conditionNodeList?.find((item) => item.id === parentNode.checkedValue)
				const obj = {
					id: node.id + '-custom',
					parentId: node.id,
					title: node.title,
					properties: node.properties,
					type: node.type,
					userInfo: node.properties.participateInfo[0]?.extJson?.customSelectedValue || []
				}
				resultNodeDataBk.value.push(obj)
			}
		}
		// 子节点
		if (sourceData?.childNode && sourceData?.childNode.id) {
			if (sourceData?.childNode?.type !== 'startEvent') {
				resultNodeDataBk.value.push(sourceData.childNode)
			}
			renderData(sourceData.childNode)
		}
	}
	// 给节点添加parentId
	const handleParent = (rootNode) => {
		if (rootNode.childNode && Object.keys(rootNode.childNode).length > 0) {
			rootNode.childNode.parentId = rootNode.id
			if (rootNode.childNode.properties.participateInfo[0]?.key === 'CUSTOM') {
				rootNode.childNode.properties.participateInfo[0].title = rootNode.childNode.title
			}
			handleParent(rootNode.childNode)
		}
		if (rootNode.conditionNodeList) {
			if (rootNode.conditionNodeList[0]) {
				rootNode.checkedValue = rootNode.conditionNodeList[0]?.id
			}
			rootNode.conditionNodeList.forEach((item) => {
				item.parentId = rootNode.id
				handleParent(item)
			})
		}
	}
	const extractCustomNodes = (node, accumulator = []) => {
		if (node.properties.participateInfo[0]?.key === 'CUSTOM') {
			accumulator.push(node)
		}
		if (node?.conditionNodeList?.length > 0) {
			node.conditionNodeList.forEach((item) => {
				extractCustomNodes(item, accumulator)
			})
		}
		// 子节点
		if (node.childNode && Object.keys(node.childNode).length > 0) {
			extractCustomNodes(node.childNode, accumulator)
		}
		return accumulator
	}
	// 	获取自定义节点下人员选择数据
	const getDataInfo = () => {
		let customNodeList = extractCustomNodes(rootNodeData.value).map((node) => {
			const parentNode = findNodeById(rootNodeData.value, node.parentId)
			return {
				id: node.id,
				label: parentNode.type !== 'parallelGateway' ? `${parentNode.title} - ${node.title}` : node.title,
				type: node.properties.participateInfo[0]?.extJson?.selectType,
				value: node.properties.participateInfo[0]?.extJson?.customSelectedValue || []
			}
		})
		// 校验自选条件下是否已选择
		let isValidate = customNodeList.every((node) => node.value && node.value.length > 0)
		if (!isValidate) {
			for (let i = 0; i < customNodeList.length; i++) {
				if (!customNodeList[i].value || customNodeList[i].value.length === 0) {
					return uni.$snowy.modal.alert(`【${customNodeList[i].label}】未选择${getTypeName(customNodeList[i].type)}`)
				}
			}
		} else {
			return customNodeList
		}
	}
	// 获取节点图标颜色
	const getIconColor = (node) => {
		switch (node.type) {
			case 'startTask':
				return 'rgb(87, 106, 149)'
			case 'endTask':
				return '#dbdcdc'
			case 'userTask':
				return 'rgb(255, 148, 62)'
			case 'serviceTask':
				return 'rgb(50, 150, 250)'
			default:
				return 'var(--primary-color)'
		}
	}
	// 获取节点类型名
	const getTypeName = (type) => {
		switch (type) {
			case 'ROLE':
				return '角色'
			case 'ORG':
				return '机构'
			case 'USER':
				return '人员'
			case 'POSITION':
				return '职位'
			default:
				return ''
		}
	}
	// 自定义选择组件数据返回事件
	const handleChange = (node, curSelDataKey) => {
		let nodeData = {}
		if (node.id.indexOf('custom') > -1) {
			nodeData = findNodeById(rootNodeData.value, node.parentId)
		} else {
			nodeData = findNodeById(rootNodeData.value, node.id)
		}
		let { properties: { participateInfo: [firstInfo] = [] } = {} } = nodeData || {}
		firstInfo.extJson.customSelectedValue = curSelDataKey
	}
	// 监听设计器数据变化
	watch(() => props.modelDesignData, (newValue, oldValue) => {
		if (newValue !== oldValue) {
			initData(uni.$xeu.clone(props.modelDesignData))
		}
	}, {
		deep: true,
		immediate: true
	})
	defineExpose({
		getDataInfo
	})
</script>
<style lang="scss" scoped>
	.is-required {
		position: relative;

		&::before {
			color: #ff4d4f;
			// font-size: 14rpx;
			font-family: SimSun, sans-serif;
			line-height: 1.2;
			content: '*';
			position: absolute;
			left: -20rpx;
			top: 0;
			width: 10rpx;
			height: 1rpx;
		}
	}
	
	.st-title {
		padding: 5rpx;
		font-size: 30rpx;
		color: #333;
	}
</style>