<template>
	<div class="index-container">
		<div class="action-bar">
			<!-- “上一步”按钮 -->
			<a-button
				type="primary"
				:style="{
					backgroundColor: canUndo ? '#FFD600' : '#E4E4E4',
					color: canUndo ? '#0c0f17' : '#999999',
					marginRight: '10px'
				}"
				:disabled="!canUndo"
				@click="undoFlow"
				:loading="undoLoading"
			>
				撤销
			</a-button>
			<a-button
				type="primary"
				style="background-color: #13cca0; margin-right: 10px"
				@click="saveFlowData"
				:loading="submitLoading"
				>流程保存</a-button
			>
			<a-button
				type="primary"
				style="background-color: #1890ff"
				@click="commonData.graph.clearCells()"
				:loading="submitLoading"
				>清空数据</a-button
			>
		</div>
		<div class="flow-container">
			<!-- stencil面板 -->
			<div id="app-stencil" ref="dndContainerRef">
				<!-- 节点类型 -->
				<div class="stencil-content">
					<div class="action-left">
						<div class="action-icon">
							<stencil :info="basicNode" @toDrag="startDragCommonNode"></stencil>
						</div>
						<div class="action-process">
							<div class="search-input">
								<a-input-search
									v-model:value="commonData.searchName"
									placeholder="请输入工序搜索"
									style="width: 280px"
									@search="sendMsg"
									clearable
								/>
							</div>
							<a-list bordered :data-source="processNode" style="height: 600px; overflow-y: scroll">
								<template #renderItem="{ item }">
									<a-list-item style="color: '999999'" @mousedown="startDragCommonNode('other', $event, item)">
										{{ item.processName }}
									</a-list-item>
								</template>
							</a-list>
						</div>
					</div>
				</div>
			</div>
			<!-- 画布 -->
			<div id="app-content" ref="container"></div>
			<TeleportContainer />
			<!-- <node-info ref="nodeInfoRef" :info="commonData.nodeEditInfo" :graph="commonData.graph"></node-info> -->
			<!-- <uploadInfo ref="uploadInfoRef"  /> -->
			<uploadInfo ref="nodeInfoRef" :info="commonData.nodeEditInfo" :graph="commonData.graph" @successful="toSuccess">
			</uploadInfo>
		</div>
	</div>
</template>
<script setup name="flowIndex">
	import { cloneDeep } from 'lodash-es'
	import { FunctionExt } from '@antv/x6'
	import '@/components/flow/graph/shape'
	import { message } from 'ant-design-vue'
	import nodeInfo from '@/components/floweditor/nodeInfo.vue'
	import uploadInfo from '@/components/floweditor/uploadInfo.vue'
	import { register, getTeleport } from '@antv/x6-vue-shape'
	import stencil from '@/components/flow/stencil/stencil.vue'
	import { initGraph } from '@/utils/flow/garph.js'
	import { useRoute } from 'vue-router'
	import bizMesProcessFlowApi from '@/api/mes/bizMesProcessFlowApi'
	import bizMesProcessApi from '@/api/mes/bizMesProcessApi'
	import bizMesProcessDetailApi from '@/api/mes/bizMesProcessDetailApi'
	import {
		useShowPorts,
		useDragCommonNode,
		useDragCustomNode,
		findIntersectsEdge,
		adjustArrow,
		openNodeForm,
		openEdgeForm,
		goTo,
		remove,
		getObjInfo,
		getStartEndPort,
		getMinPort,
		getInsertNodePort,
		getMinMutilPort,
		copyNodes,
		pasteNodes,
		cutNodes
	} from '@/utils/flow/comBaseAction.js'
	const currentInstance = getCurrentInstance()
	const _this = getCurrentInstance().appContext.config.globalProperties
	const TeleportContainer = getTeleport()
	const submitLoading = ref(false)
	const route = useRoute()
	const nodeInfoRef = ref()
	const nodeRef = {
		nodeInfoRef
	}
	//恢复上一步
	const undoLoading = ref(false)
	const undoStack = ref([]) // 存储历史状态
	const canUndo = computed(() => undoStack.value.length > 0)

	const basicNode = ref([
		{
			name: '开始',
			type: 'icon',
			ico: 'icon-kaishi',
			node: 'custom-node-start'
		},
		{
			name: '结束',
			type: 'icon',
			ico: 'icon-jieshu',
			node: 'custom-node-end'
		}
	])
	const processNode = ref([])
	const getProcessList = () => {
		// let enabled = 1
		// bizMesProcessApi.bizMesProcessList({ enabled }).then(res => {
		//   console.log("res", res);
		//   processNode.value = res
		// })
		bizMesProcessApi.bizMesProcessListAll().then((res) => {
			console.log('res', res)
			processNode.value = res
		})
	}
	const processName = ref('')
	const processId = ref('')
	const processCode = ref('')
	const processUrl = ref('')
	getProcessList()
	let commonData = reactive({
		graph: null,
		dnd: null,

		x: '0',
		y: '0',
		style: {
			left: '0px',
			top: '0px'
		},

		dataInfo: [],

		position: {},
		isShowState: false,
		translateStyle: {
			transform: ''
		},
		nodeEditInfo: {},
		isGetInfo: false,
		customNode: null,
		//其他图片节点【延时器】
		isShowGate: false,
		isShowNode: false,
		userNodeLoaInFO: [], //加载时vue自定义节点页面数据
		websock: null,
		qtWebChannel: null,
		searchName: '',
		searchContent: {}, //搜索到的内容
		showBasic: false, //是否展开【基础节点】
		popoverOffset: '', //气泡显示偏移量
		isSHowSearchContent: false,
		unitInfo: [], //国际单位
		language: '',
		activeName: 'common', //节点类型切换
		isShowSearch: false, //是否显示搜索的tab
		tabIndex: 0,
		groupName: '', //分组名字

		isInit: true, //是否加载页面,
		storeNodeInfo: [], //store存出的流程节点数据
		// startId: "", //开始的id
		// endId: "", //结束的id
		subGroupsInfo: [], //子流程的选项
		subSignalInfo: [], //信号的选项
		nodeIsShow: false, //节点菜单
		blankIsShow: false, //空白区域菜单
		nodeStyle: {
			left: '0px',
			top: '0px'
		},
		width: document.body.clientWidth,
		height: document.body.clientHeight, //浏览器的宽高
		disableNodeInfo: {
			disableEdit: true, //禁用编辑
			disableGoto: true, //禁用跳转
			disablePaste: true, //禁用粘贴
			disabledCopy: true, //禁止复制
			disabledCut: true, //禁止剪切
			disableDelete: true //禁止删除
		},
		currentNode: null, //当前选择的节点
		isPaste: false, //是否可以粘贴
		currentNodePositon: {
			X: '',
			y: ''
		}, //当前节点的位置
		isConnetion: true, //是否连线
		action: '', //用户操作行为
		isShowTable: true, //是否打开表格
		pasteNodeInfo: null, //复制的节点数据
		pasteNode: null, //复制粘贴的多个节点
		isRubbered: false, //是否开启多选
		isdrag: true //是否开启拖拽
	})
	const formData = ref({})
	onMounted(() => {
		init()
		getDetail()
	})
	const getDetail = () => {
		let id = route.params.id
		// return bizMesProcessDetailApi.getEsop({ id })
		// return bizMesProcessFlowApi.bizMesProcessFlowDetail({ id })
		return bizMesProcessFlowApi.bizMesProcessFlowDetail({ id })
	}
	watch(
		route.params,
		(newValue) => {
			if (newValue.params.id) {
				init()
			}
		},
		{}
	)

	// 获取数据
	const toSuccess = (data) => {
		let currentRootNodes = commonData.graph.getRootNodes()[0]
		let cellData = commonData.graph.getSuccessors(currentRootNodes)
		cellData.find((item) => {
			if (item.id == data.uid) {
				const updateData = {
					fileUrl: data.fileUrl,
					file: data.file
				}

				// 处理多个 sopUrls
				if (data.files && data.files.length > 0) {
					updateData.sopUrls = data.files.map((file) => ({
						fileTitle: file.name,
						fileUrl: file.url,
						fileType: 2,
						fileSuffix: file.name.split('.').pop() || '.pdf'
					}))
				}
				item.updateData(updateData)
			}
		})
	}

	//拖拽节点
	const startDragCommonNode = (shape, e, item) => {
		console.log('shape', shape, e)
		let { graph, dnd } = commonData
		clearMenu()
		graph.cleanClipboard()
		if (shape == 'custom-node-start' || shape == 'custom-node-end') {
			useDragCommonNode(graph, dnd, shape, e)
		} else {
			let shape = 'custom-node-task'
			useDragCustomNode(graph, dnd, shape, e)
			processName.value = item.processName || '暂无数据'
			processId.value = item.id || '暂无数据'
			processCode.value = item.processCode || '暂无数据'
			processUrl.value = item.sopUrls || null

			//传递多个 sopUrls
			if (item.sopUrls) {
				processUrl.value = item.sopUrls.map((url) => ({
					...url,
					fileType: url.fileType || 2,
					fileSuffix: url.fileSuffix || '.pdf'
				}))
			}
		}
	}

	// 初始化
	const init = async () => {
		let res = await getDetail()
		if (res.cells) {
			commonData.dataInfo = JSON.parse(res.cells)
		}
		// 确保每个节点的 sopUrls 是数组格式
		// parsedCells.cells?.forEach((cell) => {
		// 	if (cell.data) {
		// 		// 将单个 sopUrl 转换为数组
		// 		if (cell.data.sopUrl && !Array.isArray(cell.data.sopUrl)) {
		// 			cell.data.sopUrls = [cell.data.sopUrl]
		// 			delete cell.data.sopUrl
		// 		}
		// 		// 确保 sopUrls 存在
		// 		if (!cell.data.sopUrls) {
		// 			cell.data.sopUrls = []
		// 		}
		// 	}
		// })
		// commonData.dataInfo = parsedCells
		formData.value = res
		let { dataInfo } = commonData
		let dndContainer = currentInstance.proxy.$refs.dndContainerRef
		let container = currentInstance.proxy.$refs.container
		let initValue = initGraph(container, dndContainer, dataInfo)
		commonData.graph = initValue.myGraph
		commonData.graph.getNodes()
		commonData.dnd = initValue.myDnd
		initEvent()
		//上一部
		listenGraphChanges()
		pushCanvasState()
	}
	const initEvent = () => {
		const { graph } = commonData
		const container = document.getElementById('app-content')
		graph.on('cell:click', ({ cell }) => {})

		graph.on(
			'node:mouseenter',
			FunctionExt.debounce(() => {
				const ports = container.querySelectorAll('.x6-port-body')
				useShowPorts(ports, true)
			}),
			500
		)
		graph.on('node:mouseleave', () => {
			const ports = container.querySelectorAll('.x6-port-body')
			useShowPorts(ports, false)
		})
		graph.on('cell:added', ({ cell }) => {
			if (graph.isNode(cell)) {
				if (cell.shape == 'custom-node-task') {
					cell.updateData({
						name: processName.value,
						id: processId.value,
						processCode: processName.value,
						sopUrls: processUrl.value
					})
				}

				const e = findIntersectsEdge(graph, cell)
				if (e) {
					if (e.store.data.source.cell) {
						let sourcePort = '' //起始点
						let targetPort = '' //结束点
						sourcePort = e.store.data.source.port
						targetPort = e.store.data.target.port

						let newNode = graph.getCellById(cell.id)
						const sourceNode = e.getSourceNode()
						const targetNode = e.getTargetNode()

						//创建一个元素
						// getLog(qtWebChannel, "执行创建");
						// createElementNode(newNode.id, newNode.shape, qtWebChannel);

						if (sourceNode && targetNode) {
							let positionSourceNode = sourceNode.getPosition()
							const webSourcePosition = graph.localToGraph(positionSourceNode.x, positionSourceNode.y)
							let positionTargetNode = targetNode.getPosition()
							const webTargetPosition = graph.localToGraph(positionTargetNode.x, positionTargetNode.y)
							let heightDif = Math.abs(webSourcePosition.y - webTargetPosition.y) //源节点和结束节点的高度差
							let widthDif = Math.abs(webSourcePosition.x - webTargetPosition.x) //源节点和结束节点的宽度差
							let height = newNode.size().height //新增节点的高度
							let width = newNode.size().width //新增节点的宽度
							const sourceGroup = sourceNode.getPort(sourcePort)
							const targetGroup = targetNode.getPort(targetPort)

							let newNodeSourcePort = {}
							let newNodeTargetPort = {}
							let sourcePortObj = {}
							sourcePortObj = getStartEndPort(sourceNode, sourceGroup, sourcePortObj)
							let targetPortObj = {}
							targetPortObj = getStartEndPort(targetNode, targetGroup, targetPortObj)
							let newNodeAllPorts = []
							let newNodeGroups = newNode.getPorts()

							newNodeAllPorts = getInsertNodePort(newNode, newNodeGroups)

							newNodeSourcePort = getMinPort(sourcePortObj, newNodeAllPorts)
							newNodeTargetPort = getMinPort(targetPortObj, newNodeAllPorts)

							if (widthDif - width < width && heightDif - height < height) {
								if (widthDif - width < width) {
									commonData.graph.getSuccessors(sourceNode).forEach((item) => {
										item.position(item.getPosition().x + width / 2, item.getPosition().y)
									})
									sourceNode.position(sourceNode.getPosition().x - 0, sourceNode.getPosition().y)
								} else {
									commonData.graph.getSuccessors(sourceNode).forEach((item) => {
										item.position(item.getPosition().x, item.getPosition().y + height / 2)
									})
									sourceNode.position(sourceNode.getPosition().x, sourceNode.getPosition().y - height / 2)
								}
							}

							//连线中的两个节点中插入一个新的节点
							e.clone()
								.setSource({
									cell: sourceNode.id,
									port: e.source.port
								})
								.setTarget({
									cell: cell.id,
									port: newNodeSourcePort.position
								})
								.addTo(graph)
							e.clone()
								.setSource({
									cell: cell.id,
									port: newNodeTargetPort.position
								})
								.setTarget({
									cell: targetNode.id,
									port: e.target.port
								})
								.addTo(graph)

							graph.removeEdge(e)
						}
					}
				}
			}
		})
		graph.on('edge:click', ({ e, x, y, edge, view }) => {
			// 先将所有的连线样式复原
			graph.getEdges().forEach((item) => {
				item.attr('line/strokeWidth', 1)
				item.attr('line/stroke', '#A2B1C3')
			})
			edge.attr('line/strokeWidth', 2)
			edge.attr('line/stroke', '#1b5bef')
			adjustArrow(graph, edge)
		})
		graph.on('edge:dblclick', ({ e, x, y, edge, view }) => {})
		graph.on('edge:connected', ({ isNew, edge, previousView, currentView }) => {})
		graph.on('node:collapse', ({ node, e }) => {
			e.stopPropagation()
			node.toggleCollapse()
			const collapsed = node.isCollapsed()
			const cells = node.getDescendants()
			cells.forEach((n) => {
				if (collapsed) {
					n.hide()
				} else {
					n.show()
				}
			})
		})
		graph.bindKey(['backspace', 'delete'], ({ cell }) => {
			const cells = graph.getSelectedCells()
			console.log('cells', cells)
			graph.removeCells(cells)
		})

		graph.on('node:click', ({ e, node, view }) => {
			let { shape } = node
			// let msgType = "selectElement";
			// let obj = {};
			// let data = {};
			//
			if (shape == 'text-block') {
				// const oldText = cell.attr("label/text");
				const elem = view.container.querySelector('[contenteditable = "true"]')
				let newText = ''
				if (elem) {
					newText = elem.innerText
					node.attr('label/text', newText)
				}
			}
			console.log(
				'节点',
				node.getPosition(),
				node.size(),
				e.clientX,
				e.clientY,
				graph.clientToLocal(e.clientX - node.size().width, e.clientY - node.size().height),
				graph.clientToLocal(e.clientX, e.clientY)
			)
		})

		// 单击空白区域关掉所有弹框
		graph.on('blank:click', ({ e, x, y }) => {
			clearMenu()
		})
		// 双击进入属性编辑页面
		graph.on('cell:dblclick', ({ e, x, y, cell, view }) => {
			const cells = graph.getSelectedCells()
			let { isShowTable } = commonData
			if (cells.length) {
				const cell = cells[0]
				isShowTable = true
				openNodeForm(cell, nodeRef, isShowTable)
				// }
			}
		})
		graph.on('node:moving', ({ e, x, y, node, view }) => {
			if (!graph.isRootNode(node) || !graph.isLeafNode(node)) {
				// console.log("移动呀");
				let currentNode = node
				let sourceCells = []
				let targetCells = []
				let currentNodePorts = []
				let sourceCellsPorts = []
				let targetCellsPorts = []
				let temp = []
				currentNodePorts = getInsertNodePort(currentNode, currentNode.getPorts())
				graph.getOutgoingEdges(currentNode)?.map((item, index) => {
					targetCells.push(graph.getCellById(item.target.cell))
					let obj = { item, index }
					temp.push(obj)
				})
				targetCells.map((item, index) => {
					// let obj = { id: index, info: getInsertNodePort(item, item.getPorts()) };
					targetCellsPorts.push(getInsertNodePort(item, item.getPorts()))
					// console.log("qew", targetCellsPorts);
				})
				targetCellsPorts.forEach((item) => {
					let nodePort = getMinMutilPort(currentNodePorts, item)
					item.nextPosition = nodePort.nextPosition
					item.previousPosition = nodePort.previousPosition
					graph.getOutgoingEdges(currentNode)?.map((targetItem) => {
						if (targetItem.target.cell == item.id) {
							// console.log("item", item, targetItem);
							targetItem.setTarget({
								cell: item.id,
								port: item.nextPosition
							})
							targetItem.setSource({
								cell: currentNode.id,
								port: item.previousPosition
							})
						}
					})
				})
				graph.getIncomingEdges(currentNode)?.map((item) => {
					sourceCells.push(graph.getCellById(item.source.cell))
				})
				sourceCells.map((item) => {
					sourceCellsPorts.push(getInsertNodePort(item, item.getPorts()))
				})
				sourceCellsPorts.forEach((item) => {
					let nodePort = getMinMutilPort(item, currentNodePorts)
					item.nextPosition = nodePort.nextPosition
					item.previousPosition = nodePort.previousPosition
					graph.getIncomingEdges(currentNode)?.map((sourceItem) => {
						if (sourceItem.source.cell == item.id) {
							// console.log("item", item, targetItem);
							sourceItem.setTarget({
								cell: currentNode.id,
								port: item.nextPosition
							})
							sourceItem.setSource({
								cell: item.id,
								port: item.previousPosition
							})
						}
					})
				})
			}
		})
	}

	//搜索图形
	// const sendMsg = () => {
	//   //
	//   commonData.isSHowSearchContent = true;
	//   let { searchName } = commonData;
	//   console.log(commonData,searchName,'searchname')
	//   let { stencilNode } = toRaw(JSON.parse(JSON.stringify(nodeData.value)));
	//   delete stencilNode.commonUsageMode;
	//   let allData = []; //所有数据
	//   for (let item in stencilNode) {
	//     allData.push(...stencilNode[item].info);
	//   }
	//   let searchContent = allData.filter((item) => {
	//     return item.name.includes(searchName);
	//   });
	//   commonData.activeName = "searchResult";
	//   commonData.isShowSearch = true;
	//   commonData.searchContent.info = searchContent;
	// };

	const sendMsg = () => {
		let { searchName } = commonData
		if (searchName) {
			processNode.value = processNode.value.filter((item) => {
				return item.processName.includes(searchName)
			})
		} else {
			getProcessList()
		}
	}

	const saveFlowData = () => {
		let rootNodes = commonData.graph.getRootNodes()
		let leafNodes = commonData.graph.getLeafNodes()
		let nodes = commonData.graph.getNodes()
		if (rootNodes.length > 1) {
			return message.error('只能有一个根节点')
		}
		if (leafNodes.length > 1) {
			return message.error('只能有一个根节点')
		}
		console.log('nodes', nodes)
		if (nodes?.filter((item) => item.shape == 'custom-node-start').length > 1) {
			return message.error('只能有一个开始节点')
		}
		if (nodes?.filter((item) => item.shape == 'custom-node-end').length > 1) {
			return message.error('只能有一个结束节点')
		}
		if (rootNodes[0].shape !== 'custom-node-start') {
			return message.error('必须以开始节点为起始节点')
		}
		if (leafNodes[0].shape !== 'custom-node-end') {
			return message.error('必须以结束节点为终止节点')
		}
		let currentRootNodes = commonData.graph.getRootNodes()[0]
		console.log('currentRootNodes', currentRootNodes)
		let cellData = commonData.graph.getSuccessors(currentRootNodes)
		// const formDataParam = cloneDeep(formData.value)
		// console.log('formDataParam', formDataParam, cellData)
		// formDataParam.cells = JSON.stringify(commonData.graph.toJSON().cells)
		let processFlowDetailList = []
		cellData?.map((item, index, arr) => {
			if (index < arr.length - 1) {
				let objData = {
					processId: item.data.id,
					processSort: index,
					processCode: item.data.processCode,
					flowChartId: item.id
				}

				// 处理 SOP 文件
				if (item.data.sopUrls && item.data.sopUrls.length > 0) {
					objData.sopUrls = item.data.sopUrls.map((url) => ({
						fileTitle: url.fileTitle || url.file?.name || '未命名文件',
						fileUrl: url.fileUrl || url.file?.url,
						fileType: url.fileType || 2,
						fileSuffix: url.fileSuffix || url.file?.name?.split('.').pop() || '.pdf'
					}))
				} else if (item.data.file) {
					objData.sopUrls = [
						{
							fileTitle: item.data.file.name,
							fileUrl: item.data.fileUrl,
							fileType: 2,
							fileSuffix: item.data.file.name.split('.').pop() || '.pdf'
						}
					]
				}

				processFlowDetailList.push(objData)
			}
		})

		const formDataParam = {
			...cloneDeep(formData.value),
			cells: JSON.stringify(commonData.graph.toJSON().cells),
			details: processFlowDetailList,
			id: route.params.id
		}

		bizMesProcessDetailApi
			.saveOrUpdate(formDataParam, true)
			.then(() => message.success('保存成功'))
			.finally(() => (submitLoading.value = false))
	}
	const clearMenu = () => {
		commonData.nodeIsShow = false
		commonData.disableNodeInfo.disabledCopy = true
		commonData.disableNodeInfo.disabledCut = true
		commonData.disableNodeInfo.disableDelete = true
	}
	// 保存快照
	function pushCanvasState() {
		if (commonData.graph) {
			// 保存整个 graph 的 json
			const snapshot = cloneDeep(commonData.graph.toJSON())
			// 如果和上一份一样则不重复push
			const last = undoStack.value[undoStack.value.length - 1]
			if (!last || JSON.stringify(last) !== JSON.stringify(snapshot)) {
				undoStack.value.push(snapshot)
				// 只保留20步
				if (undoStack.value.length > 20) {
					undoStack.value.shift()
				}
			}
		}
	}

	// 撤销
	function undoFlow() {
		if (!canUndo.value) return
		undoLoading.value = true
		const prevState = undoStack.value.pop()
		if (prevState && commonData.graph) {
			// 直接恢复整个快照
			commonData.graph.fromJSON(prevState)
		}
		setTimeout(() => {
			undoLoading.value = false
		}, 400)
	}

	// 监听所有关键操作事件，实时 pushCanvasState
	function listenGraphChanges() {
		const { graph } = commonData
		if (!graph) return
		if (graph._hasUndoListener) return
		graph._hasUndoListener = true

		// 新增节点
		graph.on('node:added', pushCanvasState)
		// 删除节点
		graph.on('node:removed', pushCanvasState)
		// 节点移动（拖拽）
		graph.on('node:moved', FunctionExt.debounce(pushCanvasState, 200))
		// 连线
		graph.on('edge:added', pushCanvasState)
		// 删除连线
		graph.on('edge:removed', pushCanvasState)
		// 连线重新连接
		graph.on('edge:connected', pushCanvasState)

		// 兼容部分方法（如X6有自定义事件名时）
		graph.on('cell:added', pushCanvasState)
		graph.on('cell:removed', pushCanvasState)

		// 其它你认为是“有意义操作”的地方也可以加 pushCanvasState()
	}
</script>
<style lang="less">
	.demo-tabs > .el-tabs__content {
		padding: 32px;
		color: #6b778c;
		font-size: 32px;
		font-weight: 600;
	}

	.x6-node foreignObject {
		overflow: auto;
	}

	.x6-node foreignObject > body {
		overflow: auto;
	}

	.index-container {
		height: 100%;
	}

	.stencil-content {
		display: flex;
		flex-direction: row;
		justify-content: center;
		height: 100%;
		width: 100%;
		box-sizing: border-box;
	}

	#app-stencil {
		// // width: 60px;
		// width: 160px;
		// min-width: 160px;
		// // height: 520px;
		// box-sizing: border-box;
		// display: flex;
		// flex-direction: column;
		// align-items: center;
		// // justify-content: space-around;
		// // border: 1px solid #f0f0f0;
		// position: relative;
		// background: #fff;
		// & > div {
		//   width: 100%;
		//   padding-left: 8px;
		//   padding-right: 8px;
		//   box-sizing: border-box;
		//   border-bottom: 1px solid #f3f4f5;
		// }
		// // span {
		// //   color: #1075f7;
		// //   font-size: 20px;
		// // }
		// .start-end {
		//   color: #42c57e;
		// }
	}

	.content {
		flex: 1;
		// height: 520px;
		margin-left: 8px;
		margin-right: 8px;
		box-shadow: 0 0 10px 1px #e9e9e9;
		// left: 218px !important;
		// top: 188px !important;
	}

	.x6-graph-scroller {
		width: auto !important;
		border: 1px solid #f0f0f0;
		margin-left: -1px;
	}

	.toolBar {
		position: fixed;
		width: 60px;
		height: 30px;
		background-color: #d4cfcf;

		// border-radius: 10px;
		.delete {
			width: 100%;
			height: 30px;
			line-height: 30px;
			font-size: 15px;
			cursor: pointer;
			text-align: center;
		}

		.delete:hover {
			color: #5f95ff;
		}

		.del:hover {
			color: red;
		}
	}

	.comment-margin {
		margin-right: 15px !important;
	}

	.x6-node foreignObject {
		overflow: hidden;
	}

	.state-info {
		width: 60px;
		height: 30px;
		color: #fff;
		line-height: 30px;
		background-color: #d08c8c;
		text-align: center;
		// border-radius: 10px;
	}

	.content-tool {
		height: 28px;
		// min-height: 52px;
		background: #fff;
		display: flex;
		flex-direction: row;
		justify-content: flex-start;
		box-sizing: border-box;
		align-items: center;

		// padding: 0 15px;
		span:first-child {
			margin-left: 5px;
		}

		span {
			margin-right: 20px;
		}

		.el-tooltip__trigger {
			display: block;
			width: 18px;
			height: 18px;

			&:hover {
				background: #eceef0;
			}
		}
	}

	.el-dialog__wrapper {
		background: transparent;
	}

	.my-icon {
		display: block;
		font-size: 30px;
		width: 30px;
		height: 30px;
	}

	.special-icon {
		display: block;
		font-size: 30px;
		width: 30px;
		height: 30px;
	}

	.el-tooltip__trigger {
		width: 38px;
		height: 38px;
		display: flex;
		justify-content: center;
		align-items: center;

		&:hover {
			background: #eceef0;
		}
	}

	.content-tool {
		.el-tooltip__trigger {
			width: 26px;
			height: 26px;
			display: block;

			&:hover {
				background: #eceef0;
			}
		}
	}
</style>
<style lang="less" scoped>
	#app-stencil {
		.search-input {
			text-align: center;
			padding-top: 8px;
			padding-bottom: 8px;
			width: 100%;
			box-sizing: border-box;

			i {
				color: #727e96;
				font-size: 16px;
			}

			input {
				font-size: 12px;
			}

			.a-input {
				height: 36px;
				background: #f5f7f9;
				color: #727e96;
				font-size: 12px;
				font-family: Microsoft YaHei;
				font-weight: 400;
				line-height: 36px;
				border-radius: 13px;
			}
		}
	}

	.my-style {
		position: relative;
	}

	.my-popver {
		position: absolute;
		background: #d08c8c;
	}

	.no-content {
		line-height: 54px;
		height: 54px;
		font-size: 12px;
		font-family: Microsoft YaHei;
		font-weight: 400;
		color: #727e96;
		text-align: center;
		padding-left: 8px;
	}

	.stencil-item-title {
		cursor: pointer;
		font-size: 12px;
		font-family: Microsoft YaHei;
		font-weight: 400;
		color: #0c0f17;
		line-height: 10px;
		height: 28px;
		line-height: 28px;
		width: 100%;
		box-sizing: border-box;
	}
</style>
<style lang="less">
	.index-container {
		font-size: 12px;
		color: #0c0f17;
		display: flex;
		flex-direction: column;
		min-width: 250px;
		width: 100%;
		height: 100%;

		#app-stencil {
			position: relative;

			.flow-contain {
				position: absolute;
				right: 8px;
				top: 44px;
			}
		}
	}
</style>
<style lang="less">
	.custom-menu {
		position: fixed;
	}

	.action-bar {
		// E7F7FE
		width: 100%;

		display: flex;
		justify-content: flex-end;
		background: #f5f7f9;
		padding: 12px 25px 12px 0px;
		background: #e7f7fe;
		;
	}

	.flow-container {
		display: flex;
		flex: 1;

		#app-stencil {
			width: 300px;
			border: 1px solid #E4E4E4;
			margin-right: 20px;

			// .action-left {
			//   display: flex;
			//   flex-direction: column;
			//   align-items: center;


			// }
		}

		#app-content {
			height: 100%;
			flex: 1 // width: 100%;
		}
	}
</style>
