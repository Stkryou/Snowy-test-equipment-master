import { Graph, Dom, Node } from '@antv/x6'
import { register } from '@antv/x6-vue-shape'
import taskNode from '@/components/flow/customnode/taskNode.vue'
import startNode from '@/components/flow/customnode/startNode.vue'
import endNode from '@/components/flow/customnode/endNode.vue'
import { basicPorts, startEndPorts } from '@/components/flow/graph/ports.js'
//任务节点
register({
	shape: 'custom-node-task',
	width: 120,
	height: 100,
	component: taskNode,
	ports: {
		...basicPorts
	},
	// attrs: {
	//   // 这里给生成的节点的body加上透明的边框,一定要给边框宽度加上>0的值,否则节点将不能连线
	//   body: {
	//     stroke: "#f40",
	//     strokeWidth: 170, // 边框的粗细
	//     magnet: true, // 节点是否可以连线
	//   },
	// },
	portMarkup: {
		tagName: 'circle',
		selector: 'portBody',
		attrs: {
			fill: '#fff',
			stroke: '#5F95FF',
			strokeWidth: 1
		}
	}
})
//开始节点
register(
	{
		shape: 'custom-node-start',
		width: 60,
		height: 60,
		component: startNode,
		ports: {
			...startEndPorts
		}
	},
	true
)
//结束节点
register({
	shape: 'custom-node-end',
	width: 60,
	height: 60,
	component: endNode,
	ports: {
		...startEndPorts
	}
})
