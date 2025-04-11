<template>
    <div class="public-border-box" :style="{width:width}">
        <dv-border-box-7 :style="{'width':'100%','height':height,color:'#ffffff',border:'1px solid #57C6F8'}" backgroundColor="transparent" :color="['transparent','#7AEAF9']">
            <div class="title">
              <SettingOutlined />
              <span class="mg-l-5">{{title}}</span>
            </div>
            <!-- <dv-charts :option="publics" /> -->
            <!-- <v-chart class="chart" :option="chartOption" autoresize /> -->
             <!-- 插槽 -->
              <slot name="content"></slot>
        </dv-border-box-7>
    </div>
</template>
<script setup>
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { BarChart } from 'echarts/charts'
import { GridComponent, TooltipComponent } from 'echarts/components'
import VChart from 'vue-echarts'
use([CanvasRenderer, BarChart, GridComponent, TooltipComponent])

const props = defineProps({
    width:{
        type: String,
        default: "330px"
    },
    height:{
        type: String,
        default: "300px"
    },
    data:{
        type: Object,
        default: () => {}
    },
    title:{
        type: String,
        default: ""
    }
})

const chartOption = ref({
  grid: {
    top: '25%',
    left: '10%',
    right: '10%',
    bottom: '15%'
  },
  tooltip: {
    trigger: 'axis',
    backgroundColor: 'rgba(0,0,0,0.7)'
  },
  xAxis: {
    type: 'category',
    axisLabel: { color: '#fff' },
    axisLine: { lineStyle: { color: '#4A90E2' } }
  },
  yAxis: {
    type: 'value',
    axisLabel: { color: '#fff' },
    splitLine: { lineStyle: { color: 'rgba(255,255,255,0.2)' } }
  },
  series: [{
    type: 'bar',
    data: [10, 20, 30, 40, 50, 60, 70],
  }]
})
</script>

<style scoped>
.chart {
  height: calc(100% - 40px);
  width: 100%;
  
}
.title{
  height:45px;
  border-bottom:1px solid #57C6F8;
  display:flex;
  align-items:center;
  padding-left:10px;
}
.mg-l-5{
  margin-left:5px;
}
</style>