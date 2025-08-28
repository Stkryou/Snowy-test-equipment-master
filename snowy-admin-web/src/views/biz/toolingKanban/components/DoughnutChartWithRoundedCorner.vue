<template>
	<div id="DoughnutChartWithRoundedCorner"></div>
</template>
<!--ec官网：https://echarts.apache.org/zh/index.html-->
<script setup name="DoughnutChartWithRoundedCorner">
	import { onMounted } from 'vue'
	import * as echarts from 'echarts'
    const props = defineProps({
        height: {
            type: String,
            default: '400px'
        },
        chartArr: {
            type: Array,
            default: () => ([])
        }
    })

	onMounted(() => {
		let Echarts = echarts.init(document.getElementById('DoughnutChartWithRoundedCorner'))
		const option = {
			tooltip: {
				trigger: 'item'
			},
			legend: {
				top: '5%',
				left: 'center'
			},
			series: [
				{
					name: '领用数量',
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
					data: props.chartArr
				}
			]
		}
		// 绘制图表
		Echarts.setOption(option)
	})
</script>
