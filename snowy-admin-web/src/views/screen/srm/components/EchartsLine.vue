<template class="chart-template">
	<v-chart class="chart" :option="chartOption" autoresize />
</template>

<script setup>
	import { use } from 'echarts/core'
	import { CanvasRenderer } from 'echarts/renderers'
	import { BarChart } from 'echarts/charts'
	import { GridComponent, TooltipComponent, LegendComponent } from 'echarts/components'
	import VChart from 'vue-echarts'
	use([CanvasRenderer, BarChart, GridComponent, TooltipComponent, LegendComponent])

	const props = defineProps({
		data: {
			type: Array,
			default: () => []
		},
		type: {
			type: String,
			default: ''
		}
	})

	const chartOption = ref({
		grid: {
			top: '25%',
			left: '14%',
			right: '10%',
			bottom: '15%'
		},
		tooltip: {
			trigger: 'axis',
			backgroundColor: 'rgba(0,0,0,0.7)'
		},
		legend: {
			show: true,
			data: ['月度总额'],
			right: '5%',
			top: '10%',
			textStyle: {
				color: '#fff'
			}
		},
		xAxis: {
			name: '',
			data: ['第一季度', '第二季度', '第三季度', '第四季度'],
			axisLabel: { color: '#fff' },
			splitLine: { lineStyle: { color: 'rgba(255,255,255,0.2)' } }
		},
		yAxis: {
			type: 'value',
			axisLabel: { color: '#fff' },
			splitLine: { lineStyle: { color: 'rgba(255,255,255,0.2)' } }
		},
		series: [
			{
				name: '月度总额',
				data: ['1000879', '3400879', '2300879', '5400879'],
				type: 'bar',
				itemStyle: {
					color: '#66CCCC'
				},
				barWidth: '35%',
				barGap: '0%'
			}
		]
	})

	watch(
		() => props.data,
		() => {
			chartData()
		},
		{ deep: true }
	)

	const chartData = () => {
		props.data.forEach((item, index) => {
			if (item.name === '2024年' || item.name === '2025年') return

			if (props.type !== 'odd') {
				chartOption.value.series[index].name = item.name
				chartOption.value.legend.data[index] = item.name
				if (item.value?.length) {
					chartOption.value.series[index].data = item.value.map((v) => v.amount)
					chartOption.value.xAxis.data = item.value.map((v) => v.month)
				}
			} else {
				chartOption.value.xAxis.data.push(item.name)
				chartOption.value.series[0].data.push(item.value)
				chartOption.value.legend.show = false
			}
		})
	}

	chartData()
</script>

<style scoped lang="less">
	.chart {
		width: 100%;
		height: calc(100% - 40px);
	}

	.chart-template {
		padding-left: 20px;
	}
</style>
