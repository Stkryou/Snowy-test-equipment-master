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
        // data: ['2024年', '2025年'],
        right: '5%',    // 新增右侧定位
        top: '10%',     // 新增顶部定位
        // orient: 'vertical', // 改为垂直排列
        textStyle: {
            color: '#fff' // 设置文字颜色
        }
    },
    xAxis: {
        name: '',
        data: [],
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
            // name: '2024年',
            data: [],
            type: 'bar',
            itemStyle: {
                color: '#66CCCC',  // 新增颜色配置
                // borderRadius: [5, 5, 0, 0] // 可选圆角效果
            },
            barWidth: '15%',
            barGap: '0%',  // 新增间距控制  
        },
        {
            // name: '2025年',
            data: [],
            type: 'bar',
            itemStyle: {
                color: '#5386F9',  // 新增颜色配置
                // borderRadius: [5, 5, 0, 0] // 可选圆角效果
            },
            barWidth: '15%',
            barGap: '0%',  // 新增间距控制 
        }
    ]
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
        if (props.type !== 'odd') {
            chartOption.value.series[index].name = item.name
            chartOption.value.legend.data[index] = item.name
            if (item.value.length) {
                item.value.forEach(value => {
                    chartOption.value.series[index].data.push(value.amount)
                    chartOption.value.xAxis.data.push(value.month)
                })
            }
        }else{
            chartOption.value.xAxis.data.push(item.name)
            chartOption.value.series[0].data.push(item.value)
            chartOption.value.legend.show = false
        }


        // if (item.name == '2025年') {
        //     chartOption.value.series[index].name = item.name
        //     if (item.value.length) {
        //         item.value.forEach(value => {
        //             data2.push(value.amount)
        //             xData2.push(value.month)
        //         })
        //     } else {
        //         data2.push(item.value)
        //     }

        // } else {
        //     chartOption.value.series[0].name = item.name
        //     if (item.value.length) {
        //         if (item.value.length) {
        //             console.log(item.value, 'item.value')
        //             item.value.forEach(value => {
        //                 data1.push(value.amount)
        //                 xData1.push(value.month)
        //             })
        //         } else {
        //             data1.push(item.value)
        //         }
        //     }
        // }
        // chartOption.value.series[0].data = data1
        // chartOption.value.series[1].data = data2
        // chartOption.value.xAxis.data = xData1.concat(xData2)
    })
}

chartData()



</script>

<style scoped lang="less">
.chart {
    height: calc(100% - 40px);
    width: 100%;

}

.chart-template {
    padding-left: 20px;
}
</style>