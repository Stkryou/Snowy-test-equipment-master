<template>
	<div id="BasicBar"></div>
</template>
<script setup name="BasicBar">
import { onMounted } from 'vue'
import * as echarts from 'echarts'

const props = defineProps({
	height: {
		type: String,
		default: '400px'
	},
	chartData: {
		type: Object,
		default: () => ({})
	}
})

onMounted(() => {
	let Echarts = echarts.init(document.getElementById('BasicBar'))
	const option = {
		tooltip: {
			trigger: 'item'
		},
		xAxis: {
			type: 'category',
			data: props.chartData.xAxisData || ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
		},
		yAxis: {
			type: 'value'
		},
		series: [
			{
				data: props.chartData.seriesData || [120, 200, 150, 80, 70, 110, 130],
				type: 'bar',
				// barWidth: '40%',
				showBackground: true,
				backgroundStyle: {
					color: 'rgba(220, 220, 220, 0.8)'
				}
			}
		]
	}
	// 绘制图表
	Echarts.setOption(option)
	// 自适应大小
	window.onresize = () => {
		Echarts.resize()
	}
})
</script>
