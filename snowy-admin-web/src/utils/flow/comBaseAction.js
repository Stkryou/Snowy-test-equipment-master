/**
 * 节点公用操作方法
 *
 */
import { Keyboard } from '@antv/x6-plugin-keyboard'
import { Selection } from '@antv/x6-plugin-selection'
import { Snapline } from '@antv/x6-plugin-snapline'
// import { sortNode } from '@/utils/flow/utils.js'
import { Clipboard } from '@antv/x6-plugin-clipboard'
/**
 * 插件使用
 */
export const usePlugins = (graph) => {
	graph
		.use(
			new Keyboard({
				enabled: true
			})
		)
		.use(
			new Selection({
				enabled: true,
				multiple: true,
				rubberband: true,
				movable: true,
				showNodeSelectionBox: true
				// showEdgeSelectionBox:true,
				// filter(node){
				//   return node.shape!='custom-nodet-switch'
				// }
			})
		)
		.use(
			new Snapline({
				enabled: true
			})
		)
		.use(
			new Clipboard({
				enabled: true
			})
		)
}
/**
 * 显示节点桩位
 */
export const useShowPorts = (ports, show) => {
	for (let i = 0, len = ports.length; i < len; i = i + 1) {
		ports[i].style.visibility = show ? 'visible' : 'hidden'
	}
}
/**
 * 开始节点和结束节点
 */
export const useDragCommonNode = (graph, dnd, shape, e) => {
	const node = graph.createNode({
		shape,
		attrs: {
			body: {
				rx: 15,
				ry: 15,
				stroke: '#42c57e',
				strokeWidth: 1,
				fill: shape == 'custom-node-start' ? 'rgba(95,149,255,0.05)' : '#42c57e'
			}
		}
	})
	dnd.start(node, e)
}
/**
 * 拖拽自定义节点
 */
export const useDragCustomNode = (graph, dnd, shape, e) => {
	const node = graph.createNode({
		shape
	})
	console.log('node', shape)
	dnd.start(node, e)
}

/**
 *
 * 将节点拖入两节点之间自动插入【找相交的边】
 * date 2023-07-19
 */
export const findIntersectsEdge = (graph, node) => {
	const edges = graph.getEdges()
	const bbox = node.getBBox()
	const lines = [bbox.leftLine, bbox.rightLine, bbox.topLine, bbox.bottomLine]
	let res = null
	edges.forEach((edge) => {
		const view = graph.findViewByCell(edge)
		lines.forEach((line) => {
			if (view) {
				if (view.path.intersectsWithLine(line)) {
					res = edge
				}
			}
		})
	})
	return res
}
/**
 * 创建节点
 *
 */
export const createElementNode = (uid, shape) => {
	let msgType = 'createElement'
	// let data = sortNode(uid, shape)
	let data = { uid, shape }
	let obj = {}
	if (data) {
		obj = { msgType, data }
	}
}
/**
 * 节点连线
 */
export const connectElementNode = (from, to, sourceNode, targetNode, qtWebChannel, edge) => {
	let msgType = 'connectElement'
	let data = { from, to }
	let sourceShape = ''
	let targetShape = ''
	if (sourceNode) {
		sourceShape = sourceNode.shape
	}
	if (targetNode) {
		targetShape = targetNode.shape
	}
	if (
		sourceShape == 'custom-nodet-input' ||
		targetShape == 'custom-nodet-output' ||
		sourceShape == 'custom-nodet-sensor'
	) {
		if (edge) {
			edge.attr('line/strokeDasharray', 5)
		}
	}
	let obj = {}
	if (data) {
		obj = { msgType, data }
		qtWebChannel.sendMessageToQt(JSON.stringify(obj))
	}
}
/**
 * 断开连线
 */
export const disConnectElementNode = (from, to, qtWebChannel) => {
	let msgType = 'disConnectElement'
	let data = { from, to }
	let obj = {}
	if (data) {
		obj = { msgType, data }
		qtWebChannel.sendMessageToQt(JSON.stringify(obj))
	}
}
/**
 * 清空所有的状态和进度值
 */
export const clearAllStatusInfo = (graph) => {
	let getNodes = graph.getNodes()
	getNodes.map((item) => {
		if (item.shape !== 'custom-node-start' && item.shape !== 'custom-node-end') {
			item.updateData({
				progress: 0,
				state: 0
			})
		}
	})
}
/**
 *
 * 保存图形数据
 */
export const savePageData = (chartData, groupID, groupName, qtWebChannel) => {
	let msgType = 'saveData'
	let data = {}
	let obj = {}
	data = { chartData, groupID, groupName }
	obj = { data, msgType }
	qtWebChannel.sendMessageToQt(JSON.stringify(obj))
}
/**
 * 调节连线的箭头
 */
export const adjustArrow = (graph, edge) => {
	edge.addTools([
		{
			name: 'source-arrowhead'
		},
		{
			name: 'target-arrowhead',
			args: {
				attrs: {
					fill: 'red'
				}
			}
		}
	])
	// });
	graph.on('edge:mouseleave', ({ cell }) => {
		cell.removeTools()
	})
}

/**
 * 默认生成开始和结束节点
 */
export const createInitGarph = (graph) => {
	// let nodeInfo={}
	const source = graph.addNode({
		shape: 'custom-node-start',
		x: 30,
		y: 100
	})
	const target = graph.addNode({
		shape: 'custom-node-end',
		x: 30,
		y: 700
	})
	graph.addEdge({
		// shape: 'data-processing-curve',
		attrs: {
			line: {
				// strokeDasharray: '5 5',
				stroke: '#7C7E7F',
				strokeWidth: 1,
				targetMarker: {
					name: 'classic',
					size: 8
				}
			}
		},
		connector: { name: 'smooth' },
		source: {
			cell: source.id,
			port: 'port-bottom'
			// connectionPoint: {
			//   name: "boundary",
			//   args: {
			//     sticky: true,
			//   },
			// },
		},
		target: {
			cell: target.id,
			port: 'port-top'
			// connectionPoint: {
			//   name: "boundary",
			//   args: {
			//     sticky: true,
			//   },
			// },
		},
		zIndex: -1
	})
	// nodeInfo={startId:source.id,endId:target.id}
	// return nodeInfo;
}

/**
 * 打开node表单
 */

export const openNodeForm = (cell, nodeRef, isShow = true) => {
	if (isShow) {
		let msgType = 'selectElement'
		let obj = {}
		let data = {}
		const uid = cell.id
		let { shape } = cell
		if (
			shape === 'custom-node-task' 
		
		) {
			data = { uid }
			
					nodeRef.nodeInfoRef.value.showDiag(uid, cell)
				
			
			} else {
				return
			}
		}
	}
/**
 * 打开线条
 * @param {*} edge
 */
export const openEdgeForm = (edge, edgeRef, graph, qtWebChannel) => {
	let msgType = 'selectElement'
	let obj = {}
	let data = {}
	if (graph.getCellById(edge.source.cell).shape == 'custom-nodet-judgment') {
		// let { id: uid } = event.node;
		data = { uid: edge.source.cell }
		obj = { msgType, data }
		qtWebChannel.sendMessageToQt(JSON.stringify(obj))
		edgeRef.showDiag(edge.source.cell, edge.target.cell)
	}
}
/**
 * 跳转
 */
export const goTo = (groupID, qtWebChannel) => {
	let msgType = 'loadDataReq'
	let obj = {}
	let data = {}
	data = { groupID }
	obj = { msgType, data }
	qtWebChannel.sendMessageToQt(JSON.stringify(obj))
}
/**
 * 保存数据
 */
export const save = (groupID, groupName, graph, qtWebChannel, store) => {
	//
	let msgType = 'saveData'

	let chartData = graph.toJSON().cells
	// console.log("chartData",chartData)
	let data = {}
	let obj = {}
	let tabObj = {}
	tabObj = {
		name: groupID,
		title: groupName,
		chartData: chartData
		// isPaste: commonData.isPaste,
	}

	store.commit('addItem', tabObj)
	data = { chartData, groupID, groupName }
	obj = { data, msgType }
	graph.getEdges()?.forEach((item) => {
		item.attr('line/strokeWidth', 1)
		item.attr('line/stroke', '#A2B1C3')
	})
	qtWebChannel.sendMessageToQt(JSON.stringify(obj))
}

export const remove = (currentNode, graph, disableNodeInfo, qtWebChannel, groupID, groupName, store) => {
	console.log('currentNode', currentNode)
	if (currentNode.length) {
		// let removeCellInfo = [currentNode];
		// let nodeEdges = graph.getConnectedEdges(currentNode);
		// if(currentNode.shape=='custom-node-start' || currentNode.shape=='custom-node-end'){
		//   return;
		// }
		// removeCellInfo.push(...nodeEdges);
		// cells.push(currentNode);
		let newNode = currentNode.filter((item) => {
			return item.shape !== 'custom-node-start' && item.shape !== 'custom-node-end'
		})
		graph.cut(newNode)
		console.log('newNode', newNode)
		deleteElement(newNode, graph, qtWebChannel, groupID, groupName, store, 'cut')
		disableNodeInfo.disablePaste = false
	}
}
/**
 * 删除元素
 */
export const deleteElement = (cells, graph, qtWebChannel, groupID, groupName, store, isCut) => {
	let shape = ''
	let msgType = 'deleteElement'
	let uid = ''
	let data = {}
	let obj = {}
	let from = ''
	let to = ''
	let uids = []
	let newsINFO = []
	let removeCells = cells
	let removeEdges = cells.filter((item) => {
		return item.shape == 'edge'
	})
	let removeCellNoEdge = cells.filter((item) => {
		return item.shape != 'edge'
	})
	let allCells = graph.getCells()
	let newNode = allCells
		.filter((itemA) => !removeCells.some((itemB) => itemA.id === itemB.id))
		.filter((item) => {
			return item.shape != 'edge'
		})

	let connectionCell = []
	newNode.map((item) => {
		if (item.shape == 'custom-node-start') {
			connectionCell = [...graph.getSuccessors(item)]
			// console.log(graph.getNeighbors())
		} else {
			return
		}
	})
	let sourceCells = []
	let targetCells = []
	if (!isCut && cells.length == 1) {
		graph.getOutgoingEdges(cells[0])?.map((item) => {
			targetCells.push(graph.getCellById(item.target.cell))
		})
		graph.getIncomingEdges(cells[0])?.map((item) => {
			sourceCells.push(graph.getCellById(item.source.cell))
		})
	}

	const nodeRoot = graph.getRootNodes()[0] //根节点

	if (cells.length) {
		console.log('删除', cells)
		//删除前排除开始和结束
		cells.map((item) => {
			if (item.shape != 'custom-node-start' && item.shape != 'custom-node-end') {
				newsINFO.push(item)
			}
		})
		graph.removeCells(newsINFO)
		if (newsINFO.length <= 0) {
			return
		} else if (newsINFO.length <= 1) {
			shape = newsINFO[0].shape
			if (shape == 'edge') {
				from = newsINFO[0].source.cell
				to = newsINFO[0].target.cell
				msgType = 'disConnectElement'
				data = { from, to }
			} else {
				uid = newsINFO[0].id
				data = { uid }
			}
		} else {
			msgType = 'deleteMultiple'
			newsINFO.map((item) => {
				uids.push(item.id)
			})
			if (uids.length) {
				data = { uids }
			}
		}
	}

	if (data) {
		obj = { msgType, data }
		qtWebChannel.sendMessageToQt(JSON.stringify(obj))
	}
	//如果边都断开，重新连接开始和结束
	let edges = graph.getEdges()
	// let { startId, endId } = commonData;
	let nodes = graph.getNodes()
	let sourceNode = nodes.find((item) => item.shape == 'custom-node-start')

	let endNode = nodes.find((item) => item.shape == 'custom-node-end')
	if (edges.length == 0) {
		let previousNodeAllPorts = []
		previousNodeAllPorts = getInsertNodePort(sourceNode, sourceNode.getPorts())
		let nextNodeAllPorts = []
		nextNodeAllPorts = getInsertNodePort(endNode, endNode.getPorts())

		let nodePort = getMinMutilPort(previousNodeAllPorts, nextNodeAllPorts)
		graph.addEdge({
			attrs: {
				line: {
					// strokeDasharray: '5 5',
					stroke: '#7C7E7F',
					strokeWidth: 1,
					targetMarker: {
						name: 'classic',
						size: 8
					}
				}
			},
			connector: { name: 'smooth' },
			source: {
				cell: sourceNode.id,
				port: nodePort.previousPosition
			},
			target: {
				cell: endNode.id,
				port: nodePort.nextPosition
			},
			zIndex: 1
		})
	}
	//目前的节点
	let currentCells = graph.getCells().filter((item) => {
		return item.shape != 'edge'
	})

	//根节点
	let currentRootNodes = graph.getRootNodes()
	//叶子节点
	let currentLeafNodes = graph.getLeafNodes()
	let nodeNoEdeg = [] //没有连线的节点
	nodeNoEdeg = currentCells.filter((item) => {
		return graph.isLeafNode(item) && graph.isRootNode(item)
	})
	let iscompleteLine = graph.isSuccessor(sourceNode, endNode) //是否是一条完整的线
	// removeEdges.map((item)=>{
	//   item.source
	// })
	if (!iscompleteLine) {
		let isStart = nodeNoEdeg.filter((item) => {
			return item.shape == 'custom-node-start'
		}).length
		let isEnd = nodeNoEdeg.filter((item) => {
			return item.shape == 'custom-node-end'
		}).length
		console.log(isStart, isEnd)
	}
	if (currentRootNodes) {
	}
	if (currentLeafNodes) {
	}
	if (!isCut && cells.length == 1 && !iscompleteLine && removeCellNoEdge?.length) {
		// graph.getOutgoingEdges(cells[0])?.map((item)=>{
		//   targetCells.push(graph.getCellById(item.target.cell))
		// })
		// graph.getIncomingEdges(cells[0])?.map((item)=>{
		//   sourceCells.push(graph.getCellById(item.source.cell))
		// })
		// console.log("sourceCells",sourceCells,targetCells)
		// if(cells.length=0 && !iscompleteLine){
		//   let startsSuccessors=graph.getSuccessors(sta)
		// }
		// console.log("12",removeCells,allCells,currentCells)
		let previousNodeAllPorts = []
		// if(sourceCells.length){
		previousNodeAllPorts = getInsertNodePort(sourceCells[0], sourceCells[0].getPorts())
		let nextNodeAllPorts = []
		nextNodeAllPorts = getInsertNodePort(targetCells[0], targetCells[0].getPorts())
		// }

		// previousNodeAllPorts.forEach((item)=>item.name="previous")
		// nextNodeAllPorts.forEach((item)=>{item.name="next"})
		let nodePort = getMinMutilPort(previousNodeAllPorts, nextNodeAllPorts)
		graph.addEdge({
			// shape: 'data-processing-curve',
			attrs: {
				line: {
					// strokeDasharray: '5 5',
					stroke: '#7C7E7F',
					strokeWidth: 1,
					targetMarker: {
						name: 'classic',
						size: 8
					}
				}
			},
			connector: { name: 'smooth' },
			source: {
				cell: sourceCells[0].id,
				port: nodePort.previousPosition
			},
			target: {
				cell: targetCells[0].id,
				port: nodePort.nextPosition
			},
			zIndex: 1
		})
	}
	save(groupID, groupName, graph, qtWebChannel, store)
}

/**
 * 获取数据
 */
export const getObjInfo = (uid, qtWebChannel) => {
	let msgType = 'getObjProperty'
	let data = { uid }
	let obj = { msgType, data }
	qtWebChannel.sendMessageToQt(JSON.stringify(obj))
}
// /**
//  * 粘贴节点
//  */
// export const pasteNode=(nodeInfo,groupID,groupName,pasteInfo,graph,store,qtWebChannel )=>{
//   let timer= setTimeout(() => {
//     if (nodeInfo) {
//       nodeInfo.uid = pasteInfo[0].id;
//       let msgType = "setObjProperty";
//       let data = nodeInfo;
//       let obj = {};
//       obj = { msgType, data };
//       qtWebChannel.sendMessageToQt(JSON.stringify(obj));
//       save(groupID, groupName, graph, qtWebChannel, store);
//     }
//   }, 100);
//   clearTimeout(timer)
// }
/**
 * 获取最短路径的桩位【1-m】
 */
export const getMinPort = (previousPort, insertNode) => {
	const d = (point) => {
		return Math.pow(Math.abs(point.x - previousPort.x), 2) + Math.pow(Math.abs(point.y - previousPort.y), 2)
	}
	insertNode.forEach((item) => {
		item.distance = d(item)
	})
	let minValue = insertNode[0].distance
	let closest = insertNode[0]
	for (let i = 0; i < insertNode.length; i++) {
		if (insertNode[i].distance < minValue) {
			minValue = insertNode[i].distance
			closest = insertNode[i]
		}
	}
	return closest
}
/**
 * 获取最短路径的桩位【n-m】
 */
export const getMinMutilPort = (previousNode, nextNode) => {
	previousNode = JSON.parse(
		JSON.stringify(previousNode)
			.replace(/x/g, 'previousX')
			.replace(/y/g, 'previousY')
			.replace(/position/g, 'previousPosition')
	)
	nextNode = JSON.parse(
		JSON.stringify(nextNode)
			.replace(/x/g, 'nextX')
			.replace(/y/g, 'nextY')
			.replace(/position/g, 'nextPosition')
	)
	let allPortsData = []
	const d = (prPoint, nextPoint) => {
		return (
			Math.pow(Math.abs(prPoint.previousX - nextPoint.nextX), 2) +
			Math.pow(Math.abs(prPoint.previousY - nextPoint.nextY), 2)
		)
	}
	previousNode.map((preItem) => {
		nextNode.map((nextItem) => {
			let obj = {}
			let distance = ''
			distance = d(preItem, nextItem)
			obj = { distance, ...preItem, ...nextItem }
			allPortsData.push(obj)
		})
	})

	let minValue = allPortsData[0].distance
	let closest = allPortsData[0]
	for (let i = 0; i < allPortsData.length; i++) {
		if (allPortsData[i].distance < minValue) {
			minValue = allPortsData[i].distance
			closest = allPortsData[i]
		}
	}
	return closest
}
/**
 * 开始节点和结束节点的连接桩位坐标
 */
export const getStartEndPort = (node, group, coord) => {
	let width = node.size().width
	let height = node.size().height
	let positionX = node.getPosition().x
	let positionY = node.getPosition().y
	let xy = Number(Math.sqrt(width * width)) //x、y的值【旋转45%】

	if (node.shape == 'custom-nodet-judgment') {
		//网关模块
		let x = '',
			y = ''
		if (group.id == 'port-top') {
			x = positionX + xy
			y = positionY
		} else if (group.id == 'port-bottom') {
			x = positionX + xy
			y = positionY + height
		} else if (group.id == 'port-left') {
			x = positionX
			y = positionY + xy
		} else {
			x = positionX + width
			y = positionY + xy
		}
		coord = { x, y }
	} else {
		coord = {
			x: positionX + width * group.args.x.replace('%', '') * 0.01,
			y: positionY + height * group.args.y.replace('%', '') * 0.01
			// };
		}
	}
	return coord
}
/**
 * 计算新插入的节点的所有桩位坐标
 */
export const getInsertNodePort = (newNode, newNodeGroups) => {
	let newNodeAllPorts = []
	let width = newNode.size().width
	let height = newNode.size().height
	let positionX = newNode.getPosition().x
	let positionY = newNode.getPosition().y
	let id = newNode.id
	let xy = parseInt(Math.sqrt((width * width) / 2)) //x、y的值【旋转45%】
	// console.log("positionX",positionX,positionY,xy)
	if (newNode.shape == 'custom-nodet-judgment') {
		newNodeGroups?.map((item) => {
			let x = '',
				y = '',
				position = '',
				obj = {}
			if (item.id == 'port-top') {
				x = positionX + xy
				y = positionY
			} else if (item.id == 'port-bottom') {
				x = positionX + xy
				y = positionY + height
			} else if (item.id == 'port-left') {
				x = positionX
				y = positionY + xy
			} else {
				x = positionX + width
				y = positionY + xy
			}

			position = item.id
			obj = { x, y, position }
			newNodeAllPorts.push(obj)
		})
	} else {
		newNodeGroups?.map((item) => {
			let x = '',
				y = '',
				position = '',
				obj = {}
			// console.log(":item",item)
			x = positionX + width * item.args.x.replace('%', '') * 0.01
			y = positionY + height * item.args.y.replace('%', '') * 0.01
			position = item.id
			obj = { x, y, position }
			newNodeAllPorts.push(obj)
		})
	}
	newNodeAllPorts.id = id
	return newNodeAllPorts
}
/**
 * 复制
 */
export const copyNodes = (currentNode, graph) => {
	let currentNodeInfo = []
	if (currentNode) {
		currentNodeInfo.push(currentNode)
	}
	const cells = currentNodeInfo.length >= 1 ? currentNodeInfo : graph.getSelectedCells()
	let newCell = cells.filter((item) => {
		return item.shape !== 'custom-node-start' && item.shape !== 'custom-node-end'
	})
	graph.copy(newCell)
	console.log('复制', cells, newCell)
}
/**
 * 剪切
 */
export const cutNodes = (groupID, groupName, currentNode, disableNodeInfo, graph, qtWebChannel, store) => {
	let ctrlCell = [currentNode ? currentNode : null]
	const cells = graph.getSelectedCells() || ctrlCell
	console.log('--', cells)
	// pasteNode = cells;
	remove(cells, graph, disableNodeInfo, qtWebChannel, groupID, groupName, store)
}
/**
 * 粘贴
 */
export const pasteNodes = (
	groupID,
	groupName,
	currentNode,
	pasteNode,
	pasteNodeInfo,
	isConnetion,
	isShowTable,
	store,
	graph,
	qtWebChannel
) => {
	let msgType = 'copyCellListReq'
	let data = {}
	let obj = {}
	// let uid = currentNode?.id;
	let nodeInfo = JSON.parse(JSON.stringify(pasteNodeInfo))
	// getObjInfo(uid, qtWebChannel);
	if (!graph.isClipboardEmpty()) {
		let pasteInfo = graph.paste({ offset: pasteNode })
		console.log('graph.getCellsInClipboard()', graph.getCellsInClipboard(), pasteInfo)
		let copyList = []
		let srcUid = [] //原始ID
		let destUid = [] //新的iD
		graph.getCellsInClipboard()?.map((item) => {
			if (item.Shape !== 'edge') {
				srcUid.push(item.id)
			}
		})
		pasteInfo?.map((item) => {
			if (item.Shape !== 'edge') {
				destUid.push(item.id)
			}
		})

		let size = destUid.length
		for (let i = 0; i < size; i++) {
			let a = {}
			a.srcUid = srcUid[i]
			a.destUid = destUid[i]
			copyList.push(a)
		}
		data = { copyList }
		obj = { msgType, data }
		qtWebChannel.sendMessageToQt(JSON.stringify(obj))
		console.log('粘贴', obj)
		graph.cleanSelection()
		graph.select(pasteInfo)
		isConnetion = false
		isShowTable = false
		// pasteNode(
		//   nodeInfo,
		//   groupID,
		//   groupName,
		//   pasteInfo,
		//   graph,
		//   store,
		//   qtWebChannel
		// );
		// setTimeout(() => {
		//   if (nodeInfo) {
		//     nodeInfo.uid = pasteInfo[0].id;
		//     let msgType = "setObjProperty";
		//     let data = nodeInfo;
		//     let obj = {};
		//     obj = { msgType, data };
		//     qtWebChannel.sendMessageToQt(JSON.stringify(obj));
		save(groupID, groupName, graph, qtWebChannel, store)
		//   }
		// }, 100);
	}
	// r
}
