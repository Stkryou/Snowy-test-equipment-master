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
    data:{
        type: Array,
        default: () => []
    }
  })
  const chartOption = ref({
    tooltip: { trigger: 'item' },
    legend: {
      // orient: 'vertical',
      bottom:0,
      textStyle: { color: '#fff' }
    },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      center: ['50%', '50%'],
      label: { color: '#fff' },
      data: [
        { value: 0, name: '暂无数据' },
        { value: 0, name: '暂无数据1' }
      ],
      emphasis: {
        itemStyle: {
          shadowBlur: 5,
          shadowOffsetX: 0,
          shadowColor: 'rgba(0, 0, 0, 0.5)'
        }
      }
    }]
  })

  // 监听props变化
watch(() => props.data, () => {
    chartData()
}, { deep: true })

const chartData = () => {
    // const data1 = []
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