<template class="chart-template">
	<v-chart class="chart" :option="chartOption" autoresize />
</template>

<script setup>
	import { use } from 'echarts/core'
	import { CanvasRenderer } from 'echarts/renderers'
	import { PieChart } from 'echarts/charts'
	import { TitleComponent, LegendComponent, TooltipComponent } from 'echarts/components'
	import VChart from 'vue-echarts'

	use([CanvasRenderer, PieChart, TitleComponent, LegendComponent, TooltipComponent])

	const props = defineProps({
		data: {
			type: Array,
			default: () => []
		}
	})
	const chartOption = ref({
		tooltip: { trigger: 'item' },
		legend: {
			// orient: 'vertical',
			bottom: 0,
			textStyle: { color: '#fff' }
		},
		series: [
			{
				type: 'pie',
				radius: ['40%', '70%'],
				center: ['50%', '50%'],
				label: { color: '#fff' },
				data: [
					{ value: 0.1987, name: '供销部' },
					{ value: 0.0662, name: '总经办' },
					{ value: 0.2254, name: '财务部' },
					{ value: 0.1523, name: '安全部' },
					{ value: 0.3576, name: '技术部' }
				],
				emphasis: {
					itemStyle: {
						shadowBlur: 5,
						shadowOffsetX: 0,
						shadowColor: 'rgba(0, 0, 0, 0.5)'
					}
				}
			}
		]
	})

	// 监听props变化
	watch(
		() => props.data,
		() => {
			chartData()
		},
		{ deep: true }
	)

	const chartData = () => {
		// const dsrc/views/equipementNewScreen/components/EchartsPie.vueata1 = []
		// const data2 = []
		// const xData1 = []
		// const xData2 = []

		props.data.forEach((item, index) => {
			chartOption.value.series[0].data[index].value = item.value
			chartOption.value.series[0].data[index].name = item.name
			// chartOption.value.series[index].name = item.name
			// chartOption.value.legend.data[index] = item.name
			// if (item.value.length) {
			//     item.value.forEach(value => {
			//         chartOption.value.series[index].data.push(value.amount)
			//         chartOption.value.xAxis.data.push(value.month)
			//     })
			// }
		})
	}

	chartData()
</script>

<style scoped>
	.chart {
		height: 86%;
		width: 90%;
	}
</style>
