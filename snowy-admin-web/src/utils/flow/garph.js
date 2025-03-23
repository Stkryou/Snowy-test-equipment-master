/**
 * antv x6 配置项
 */
//import { qtJSBridge } from "@/main.js";
import { Graph, Shape } from '@antv/x6'
import { Dnd } from '@antv/x6-plugin-dnd'
import { usePlugins } from '@/utils/flow/comBaseAction.js'
export const initGraph = (container, dndContainer, dataInfo) => {
	const myGraph = new Graph({
		container: container,
		panning: {
			enabled: true,
			modifiers: [],
			eventTypes: ['rightMouseDown']
		},
		background: {
			color: '#F5F7F9'
		},
		autoResize: true,
		mousewheel: {
			enabled: true,
			modifiers: ['ctrl', 'meta'],
			minScale: 0.1,
			maxScale: 2
		},
		connecting: {
			anchor: 'center',
			// connectionPoint: {
			//   name: 'boundary',
			//   // args: {
			//   //   sticky: true,
			//   // },
			// },
			connectionPoint: 'anchor',
			allowBlank: false,
			highlight: true,
			allowMulti: false,
			allowNode: true,
			snap: {
				radius: 30
			},
			router: {
				name: 'orth',
				args: {
					padding: 1
				}
			},
			createEdge() {
				return new Shape.Edge({
					attrs: {
						line: {
							stroke: '#7C7E7F',
							strokeWidth: 1,
							targetMarker: {
								name: 'classic',
								size: 8
							}
						}
					},

					connector: {
						name: 'rounded',
						args: {
							radius: 8
						}
					},
					zIndex: 0
				})
			},
			validateConnection({ sourceView, targetView, sourceMagnet, targetMagnet, sourceCell, targetCell }) {
				//限制所有的输出边数
				if (myGraph.getOutgoingEdges(sourceCell)?.length > 1) {
					return false
				}

				//限制所有的输入边数
				if (myGraph.getIncomingEdges(targetCell)?.length >= 1) {
					return false
				}
				if (sourceView === targetView) {
					return false
				}

				if (!targetMagnet) {
					return false
				}
				if (!sourceMagnet) {
					return false
				}
				return true
			}
		},
		highlighting: {
			magnetAvailable: {
				name: 'stroke',
				args: {
					padding: 4,
					attrs: {
						strokeWidth: 4,
						stroke: 'rgba(223,234,255)'
					}
				}
			}
		},
		snapline: true,
		history: true,
		clipboard: {
			enabled: true
		},
		keyboard: {
			enabled: true
		},
		embedding: {
			enabled: true,
			findParent({ node }) {
				const box = node.getBBox()
				return this.getNodes().filter((node) => {
					// 只有 data.parent 为 true 的节点才是父节点
					const data = node.getData()
					if (data && data.parent) {
						const targetBBox = node.getBBox()
						return box.isIntersectWithRect(targetBBox)
					}
					return false
				})
			}
		}
	})
	const myDnd = new Dnd({
		target: myGraph,
		scaled: false,
		dndContainer: dndContainer
	})
	usePlugins(myGraph)
	if (dataInfo && dataInfo != []) {
		myGraph.fromJSON(dataInfo)
	}
	myGraph.centerContent()
	let obj = { myGraph, myDnd }
	return obj
}
