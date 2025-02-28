<template>
	<div id="BasicBar" class="chart-container"></div>
</template>

<script setup name="BasicBar">
	import { onMounted, onUnmounted, ref, watch } from 'vue'
	import * as echarts from 'echarts'

	const props = defineProps({
		data: {
			type: Object,
			default: () => ({
				name: [],
				value: []
			})
		}
	})

	let chartInstance = ref(null)

	// 图表配置项
	const option = ref({
		tooltip: {
			trigger: 'axis',
			axisPointer: {
				type: 'shadow'
			}
		},
		grid: {
			left: '3%',
			right: '4%',
			bottom: '3%',
			containLabel: true
		},
		xAxis: {
			type: 'category',
			data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
			axisLine: {
				lineStyle: {
					color: '#666'
				}
			},
			axisLabel: {
				interval: 0,
				rotate: 30
			}
		},
		yAxis: {
			type: 'value',
			splitLine: {
				lineStyle: {
					type: 'dashed'
				}
			}
		},
		series: [
			{
				data: [120, 200, 150, 80, 70, 110, 130],
				type: 'bar',
				barWidth: '40%',
				itemStyle: {
					color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
						{ offset: 0, color: '#83bff6' },
						{ offset: 0.5, color: '#188df0' },
						{ offset: 1, color: '#188df0' }
					])
				},
				emphasis: {
					itemStyle: {
						color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
							{ offset: 0, color: '#2378f7' },
							{ offset: 0.7, color: '#2378f7' },
							{ offset: 1, color: '#83bff6' }
						])
					}
				}
			}
		]
	})

	// 更新图表数据
	const updateChart = (newData) => {
		if (!newData || !chartInstance.value) return

		option.value.xAxis.data = newData.name
		option.value.series[0].data = newData.value
		chartInstance.value.setOption(option.value)
	}

	// 监听数据变化
	watch(
		() => props.data,
		(newValue) => {
			updateChart(newValue)
		},
		{ deep: true }
	)

	// 响应式调整图表大小
	const handleResize = () => {
		chartInstance.value?.resize()
	}

	onMounted(() => {
		chartInstance.value = echarts.init(document.getElementById('BasicBar'))
		updateChart(props.data)
		window.addEventListener('resize', handleResize)
	})

	onUnmounted(() => {
		window.removeEventListener('resize', handleResize)
		chartInstance.value?.dispose()
	})
</script>

<style scoped>
	.chart-container {
		width: 100%;
		height: 400px;
		margin: 0 auto;
	}
</style>
