<template>
  <div class="conversionData-box">
    <div class="funnel-box">
      <div class="title">
        <SettingOutlined />
        <span>转化率</span>
      </div>
      <EchartsFunnel :options="chartOptions" style="width: 100%;height: 100%;"></EchartsFunnel>
      <div class="panel-footer"></div>
    </div>

    <div class="pie-box">
      <div class="title">
        <SettingOutlined />
        <span>访问来源</span>
      </div>
      <EchartsPie :options="chartPieOption" style="width: 100%;height: 88%;"></EchartsPie>
      <div class="panel-footer"></div>
    </div>

    <div class="pie-box">
      <div class="title">
        <SettingOutlined />
        <span>成交占比</span>
      </div>
      <EchartsPie :options="chartPieOption" style="width: 100%;height: 88%;"></EchartsPie>
      <div class="panel-footer"></div>
    </div>

  </div>
</template>

<script setup>
import * as echarts from "echarts";
import EchartsFunnel from "./EchartsFunnel.vue";
import EchartsPie from "./EchartsPie.vue";

const chart1Ref = ref(null)
let myChart1 = null

// funnel
const chartOptions = ref({
  // title: {
  //   text: 'Funnel'
  // },
  tooltip: {
    trigger: 'item',
    formatter: '{a} <br/>{b} : {c}%'
  },
  // toolbox: {
  //   feature: {
  //     dataView: { readOnly: false },
  //     restore: {},
  //     saveAsImage: {}
  //   }
  // },
  legend: {
    data: ['展现', '访问', '咨询', '订单', '点击'],
    textStyle: { color: '#fff' }
  },
  series: [
    {
      name: 'Funnel',
      type: 'funnel',
      left: '10%',
      top: 30,
      // bottom: 60,
      width: '80%',
      // min: 0,
      // max: 100,
      // minSize: '0%',
      // maxSize: '100%',
      sort: 'ascending',
      gap: 2,
      label: {
        show: true,
        normal: {
          position: 'inside',     // 标签的位置:'left'漏斗图的左侧）、'right'(右侧)、'inside'(内部) [ default: 'outside' ]
          formatter: '{c}%',      // 标签文本
          textStyle: {
            color: '#fff'
          }
        },
        emphasis: {         // 本系列每个数据项中特定的 tooltip 设定
          position: 'inside',
          formatter: '{b}: {c}%'
        },
        // normal: {
	      //   formatter: '{b}'    // 金字塔外标签
        // }
      },
      labelLine: {
        normal: {
          show: true,      // 是否显示引导线
          length: 30		// 视觉引导线第一段的长度。
        }
        // length: 10,
        // lineStyle: {
        //   width: 1,
        //   type: 'solid'
        // }
      },
      // itemStyle: {
      //   borderColor: '#fff',
      //   borderWidth: 1
      // },
      // emphasis: {
      //   label: {
      //     fontSize: 20
      //   }
      // },
      data: [
        { value: 60, name: '展现' },
        { value: 40, name: '访问' },
        { value: 20, name: '咨询' },
        { value: 80, name: '订单' },
        { value: 100, name: '点击' }
      ]
    }
  ]
})


// pie
const chartPieOption = ref({
    tooltip: { trigger: 'item' },
    legend: {
      // orient: 'vertical',
      bottom:0,
      textStyle: { color: '#fff' }
    },
    series: [{
      type: 'pie',
      radius: ['40%', '60%'],
      center: ['50%', '50%'],
      label: { color: '#fff' },
      data: [
        { value: 0, name: '数据1' },
        { value: 0, name: '数据2' }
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
</script>

<style scoped lang="less">
.conversionData-box {
  width: 100%;
  display: flex;
  justify-content: start;
  margin: 15px 15px;

  .funnel-box,
  .pie-box {
    width: 32.25%;
    height: 350px;
    position: relative;
    border: 1px solid #57C6F8;
    .title {
      width: 100%;
      height: 40px;
      line-height: 40px;
      color: #ffffff;
      font-weight: 700;
      font-size: 14px;
      border-bottom: 1px solid #57C6F8;
      padding-left: 20px;
    }

    &::before {
      width: 10px;
      height: 10px;
      content: "";
      position: absolute;
      top: 0;
      left: 0;
      border-top: 2px solid #7AEAF9;
      border-left: 2px solid #7AEAF9;
    }

    &::after {
      width: 10px;
      height: 10px;
      content: "";
      position: absolute;
      top: 0;
      right: 0;
      border-top: 2px solid #7AEAF9;
      border-right: 2px solid #7AEAF9;
    }

    // 新加一个盒子的before和after制作下面两个角
    .panel-footer {
      position: absolute;
      bottom: 0;
      left: 0;
      width: 100%;

      &::before {
        width: 10px;
        height: 10px;
        position: absolute;
        bottom: 0;
        left: 0;
        border-bottom: 2px solid #7AEAF9;
        border-left: 2px solid #7AEAF9;
        content: "";
      }

      &::after {
        width: 10px;
        height: 10px;
        position: absolute;
        bottom: 0;
        right: 0;
        border-bottom: 2px solid #7AEAF9;
        border-right: 2px solid #7AEAF9;
        content: "";
      }
    }
  }
  .pie-box{
    margin-left: 15px;
  }
}

.chart-container {
  display: flex;
  justify-content: space-between;
  padding: 10px 20px;

  .bar-box {
    width: 28%;
    height: 300px;
  }
}
</style>