<template>
  <!-- <div ref="chartRef" :style="{ width: width + 'px', height: height + 'px' }"></div> -->
  <div ref="chartRef"></div>
</template>

<script setup>
import { onMounted, ref, onUnmounted, defineProps } from 'vue';
import * as echarts from 'echarts';

const props = defineProps({
  width: { type: Number, default: 300 },
  height: { type: Number, default: 350 },
  options: { type: Object, default: () => ({}) } // ECharts配置项
});

const chartRef = ref(null);
let myChart = null;

onMounted(() => {
  if (chartRef.value) {
    myChart = echarts.init(chartRef.value);
    myChart.setOption(props.options); // 使用传入的配置项初始化图表
    myChart.resize()
  }
});

window.addEventListener("resize",()=>{
  myChart && myChart.resize()
})

onUnmounted(() => {
  if (myChart !== null && myChart !== undefined) {
    myChart.dispose(); // 销毁实例，释放资源
  }
});
</script>