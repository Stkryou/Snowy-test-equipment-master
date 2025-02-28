<template>
	<div id="DoughnutChartWithRoundedCorner"></div>
</template>
<script setup name="DoughnutChartWithRoundedCorner">
import { onMounted } from 'vue'
import * as echarts from 'echarts'
const props = defineProps({
	data: {
		type: Array,
		default: () => []
	}
})
let Echarts = ref()
watch(props, (newValue) => {
	if (props.data) {
		console.log(props.data)
		if (props && props.data) {
			option.value.series[0].data = props.data
			Echarts.value.setOption(option.value)
		}

	}
})
const option = ref({
	tooltip: {
		trigger: 'item'
	},
	legend: {
		top: '5%',
		left: 'center'
	},
	series: [
		{
			name: 'Access From',
			type: 'pie',
			radius: ['40%', '70%'],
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
					fontSize: '40',
					fontWeight: 'bold'
				}
			},
			labelLine: {
				show: false
			},
			data: [
				{ value: 1048, name: 'Search Engine' },
				{ value: 735, name: 'Direct' },
				{ value: 580, name: 'Email' },
				{ value: 484, name: 'Union Ads' },
				{ value: 300, name: 'Video Ads' }
			]
		}
	]
})

onMounted(() => {
	Echarts.value = echarts.init(document.getElementById('DoughnutChartWithRoundedCorner'))
	option.value.series[0].data = props.data
	// 绘制图表
	Echarts.value.setOption(option.value)
})
</script>
