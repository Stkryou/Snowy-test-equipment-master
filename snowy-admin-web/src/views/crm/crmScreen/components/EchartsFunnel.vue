<template>
	<v-chart class="chart" :option="chartOption" autoresize />
</template>

<script setup>
	import { use } from 'echarts/core'
	import { CanvasRenderer } from 'echarts/renderers'
	import { FunnelChart } from 'echarts/charts'
	import { TitleComponent, TooltipComponent, LegendComponent } from 'echarts/components'
	import VChart from 'vue-echarts'

	use([CanvasRenderer, FunnelChart, TitleComponent, TooltipComponent, LegendComponent])

	const props = defineProps({
		data: {
			type: Array,
			default: () => []
		}
	})

	const chartOption = ref({
		tooltip: {
			trigger: 'item',
			// formatter: '{a} <br/>{b} : {c}%'
			formatter: function (params) {
				return params.name + '<br/>' + params.value + '%'
			}
		},
		legend: {
			data: props.data.map((item) => item.name), // 动态生成 legend.data
			// data: ['Show', 'Click', 'Visit', 'Inquiry', 'Order'],
			textStyle: { color: '#fff' }
			// bottom:0,
		},
		series: [
			{
				name: 'Funnel',
				type: 'funnel',
				left: '10%',
				bottom: 100,
				// left: '10%',
				// top: 60,
				// bottom: 60,
				width: '80%',
				// min: 0,
				// max: 100,
				// minSize: '0%',
				// maxSize: '100%',
				sort: 'descending',
				gap: 2,
				label: {
					show: true,
					color: '#fff',
					position: 'inside'
				},
				// itemStyle: {
				//   color: {
				//     type: 'linear',
				//     x: 0, y: 0, x2: 0, y2: 1,
				//     colorStops: [{
				//       offset: 0, color: '#00b3f5'
				//     }, {
				//       offset: 1, color: '#006dff'
				//     }]
				//   }
				// },
				data: props.data
			}
		]
	})

	// 监听数据变化
	watch(
		() => props.data,
		(newVal) => {
			chartOption.value.legend.data = newVal.map((item) => item.name) // 更新 legend.data
			chartOption.value.series[0].data = newVal
		}
	)
	// // 监听数据变化
	// watch(
	// 	() => props.data,
	// 	(newVal) => {
	// 		chartOption.value.series[0].data = newVal
	// 		newVal.forEach((item, index) => {
	// 			chartOption.value.legend.data[index] = item.name
	// 		})
	// 	}
	// )

	const EchartsFunnel = () => {
		chartOption.value.series[0].data = props.data
		props.data.forEach((item, index) => {
			chartOption.value.legend.data[index] = item.name
		})
	}

	EchartsFunnel()
</script>

<style scoped>
	.chart {
		height: 100%;
		width: 100%;
	}
</style>
