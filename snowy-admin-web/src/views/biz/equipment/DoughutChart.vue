<template>
	<div id="DoughnutChartWithRoundedCorner" class="doughnut-chart"></div>
</template>

<script setup name="DoughnutChartWithRoundedCorner">
	import { ref, onMounted, watch, onUnmounted } from 'vue'
	import * as echarts from 'echarts'

	// Props 定义
	const props = defineProps({
		data: {
			type: Array,
			default: () => [],
			required: true
		},
		title: {
			type: String,
			default: ''
		},
		theme: {
			type: String,
			default: 'default'
		}
	})

	// Chart 实例
	let chartInstance = ref(null)

	// 图表配置
	const option = ref({
		title: {
			text: props.title,
			left: 'center',
			top: '3%',
			textStyle: {
				fontSize: 16,
				fontWeight: 'normal'
			}
		},
		tooltip: {
			trigger: 'item',
			formatter: '{a} <br/>{b}: {c} ({d}%)',
			backgroundColor: 'rgba(255, 255, 255, 0.9)',
			borderColor: '#ccc',
			borderWidth: 1,
			textStyle: {
				color: '#333'
			}
		},
		legend: {
			bottom: '5%',
			left: 'center',
			itemWidth: 10,
			itemHeight: 10,
			textStyle: {
				fontSize: 12
			}
		},
		series: [
			{
				name: '设备故障排行',
				type: 'pie',
				radius: ['45%', '70%'],
				center: ['50%', '50%'],
				avoidLabelOverlap: false,
				itemStyle: {
					borderRadius: 10,
					borderColor: '#fff',
					borderWidth: 2
				},
				label: {
					show: false,
					position: 'center'
				},
				emphasis: {
					label: {
						show: true,
						fontSize: '28',
						fontWeight: 'bold'
					},
					itemStyle: {
						shadowBlur: 10,
						shadowOffsetX: 0,
						shadowColor: 'rgba(0, 0, 0, 0.5)'
					}
				},
				labelLine: {
					show: false
				},
				data: props.data
			}
		]
	})

	// 监听数据变化
	watch(
		() => props.data,
		(newData) => {
			if (newData && chartInstance.value) {
				option.value.series[0].data = newData
				chartInstance.value.setOption(option.value)
			}
		},
		{ deep: true }
	)

	// 初始化图表
	onMounted(() => {
		const chartDom = document.getElementById('DoughnutChartWithRoundedCorner')
		chartInstance.value = echarts.init(chartDom, props.theme)
		chartInstance.value.setOption(option.value)

		// 添加响应式调整
		window.addEventListener('resize', handleResize)
	})

	// 组件销毁时清理
	onUnmounted(() => {
		if (chartInstance.value) {
			chartInstance.value.dispose()
		}
		window.removeEventListener('resize', handleResize)
	})

	// 响应式处理
	const handleResize = () => {
		chartInstance.value && chartInstance.value.resize()
	}
</script>

<style scoped>
	.doughnut-chart {
		width: 100%;
		height: 400px;
		margin: 0 auto;
	}
</style>
