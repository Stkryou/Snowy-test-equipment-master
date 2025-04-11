<template class="chart-template">
  <v-chart class="chart" :option="chartOption" autoresize />
</template>

<script setup>
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { LineChart } from 'echarts/charts'
import { GridComponent, TooltipComponent } from 'echarts/components'
import VChart from 'vue-echarts'

use([CanvasRenderer, LineChart, GridComponent, TooltipComponent])
const props = defineProps({
    data: {
        type: Array,
        default: () => []
    }
})
const chartOption = ref({
  legend: {
    data: ['2024年', '2025年'],
    textStyle: {
            color: '#fff' // 设置文字颜色
        }
  },
  xAxis: {
    name: '',
    data: ['1季度', '2季度', '3季度', '4季度'],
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
      name: '2024年',
      data: [10, 20, 30, 40],
      type: 'line',
      stack: 'a',
      fill: {
        show: true
      }
    },
    {
      name: '2025年',
      data: [],
      type: 'line',
      stack: 'a',
      smooth: true
    }
  ]
})

// 监听props变化
watch(() => props.data, () => {
    chartData()
}, { deep: true })

const chartData = () => {
    const data1 = []
    const data2 = []
    const xData1 = []
    const xData2 = []
    props.data.forEach(item => {
        if (item.name == '2025年') {
            chartOption.value.series[1].name = item.name
            if (item.value.length) {
                item.value.forEach(value => {
                    data2.push(value.amount)
                    xData2.push(value.quarter)
                })
            }

        } else {
            chartOption.value.series[0].name = item.name
            if (item.value.length) {
                if (item.value.length) {
                    item.value.forEach(value => {
                        data1.push(value.amount)
                        xData1.push(value.quarter)
                    })
                }
            }
        }
        chartOption.value.series[0].data = data1
        chartOption.value.series[1].data = data2
        chartOption.value.xAxis.data = xData1.concat(xData2)
    })
}

chartData()

</script>

<style scoped>
.chart {
  height: 95%;
  width: 95%;
  margin: auto;
}

.chart-template {
  padding-left: 30px;
}
</style>