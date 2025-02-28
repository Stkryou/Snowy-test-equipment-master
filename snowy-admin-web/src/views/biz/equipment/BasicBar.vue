<template>
	<div id="BasicBar"></div>
</template>
<script setup name="BasicBar">
import { onMounted } from 'vue'
import * as echarts from 'echarts'
const props = defineProps({
	data: {
		type: Object,
		default: () => { }
	}
})
let Echarts = ref()
const option = ref({
	xAxis: {
		type: 'category',
		data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
	},
	yAxis: {
		type: 'value'
	},
	series: [
		{
			data: [120, 200, 150, 80, 70, 110, 130],
			type: 'bar'
		}
	]
})
watch(props, (newValue) => {
	if (props.data) {
		console.log(props.data)
		if (props && props.data) {
			option.value.xAxis.data = newValue.data.name
			option.value.series[0].data = newValue.data.value
			Echarts.value.setOption(option.value)
		}

	}
})
onMounted(() => {
	Echarts.value = echarts.init(document.getElementById('BasicBar'))
	if (props && props.data) {
		option.value.xAxis.data = props.data.name
		option.value.series[0].data = props.data.value
		Echarts.setOption(option.value)
	}

	// 绘制图表
	Echarts.value.setOption(option.value)
	// 自适应大小
	window.onresize = () => {
		Echarts.value.resize()
	}
})
</script>
