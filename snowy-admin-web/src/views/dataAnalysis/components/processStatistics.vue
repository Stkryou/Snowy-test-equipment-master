<template>
  <div class="processStatistics-box">
    <div class="title">
      <SettingOutlined />
      <span>流程统计</span>
    </div>
    <div class="bar-container">
      <div class="bar-box">
        <!-- 近七日 -->
        <EchartsBar :options="chartOptions" style="width: 100%;height: 100%;"></EchartsBar>
      </div>
      <div class="bar-box">
        <!-- 近一个月 -->
        <EchartsBar :options="chartOptions2" style="width: 100%;height: 100%;"></EchartsBar>
      </div>
      <div class="bar-box">
        <!-- 近三个月 -->
        <EchartsBar :options="chartOptions3" style="width: 100%;height: 100%;"></EchartsBar>
      </div>
    </div>
    <!-- <div ref="chartRef" style="width: 600px; height: 400px;"></div> -->
    <div class="panel-footer"></div>
  </div>
</template>

<script setup>
import * as echarts from "echarts";
import EchartsBar from './EchartsBar.vue'

const chart1Ref = ref(null)
let myChart1 = null

const chartOptions = ref({
  title: {
    text: "近7天",
    textStyle: {
      color: '#0EE4F9', // 字体颜色
      fontSize: 14   // 字体大小
    }
  },
  color: ['#0EE4F9'],
  grid: {
    left: '2%',
    right: '3%',
    bottom: '1%',
    top: '20%',
    containLabel: true
  },
  xAxis: {
    type: 'category',
    data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
    axisLine: {
      show: true,
      lineStyle: {
        color: "#ccc",
        width: 0,
        type: "solid"
      }
    },
    axisLabel: {//x轴文字的配置
      show: true,
      color: "#fff",
      fontSize: 14
    },
  },
  yAxis: {
    type: 'value',
    axisLabel: {
      color: "#fff",
      margin: 15,
      formatter: '{value}'
    },
    axisTick: {
      show: false,
    },
    axisLine: {//y轴线的颜色以及宽度
      show: false,
      lineStyle: {
        color: "#CCCCCC",
        width: 1,
        type: "solid"
      },
    },
    splitLine: {//分割线配置
      // show:false,
      lineStyle: {
        color: "#CCCCCC",
      }
    },
  },
  series: [
    {
      data: [120, 200, 150, 80, 70, 110, 130],
      type: 'bar',
      label: {
        show: true, //开启显示数值
        position: 'top', //数值在上方显示
        color: '#FFF',   //字体颜色
        fontSize: 13  //字体大小
      },
    }
  ]
})

const chartOptions2 = ref({
  title: {
    text: "近一个月",
    textStyle: {
      color: '#0EE4F9', // 字体颜色
      fontSize: 14   // 字体大小
    }
  },
  color: ['#0EE4F9'],
  grid: {
    left: '2%',
    right: '3%',
    bottom: '1%',
    top: '20%',
    containLabel: true
  },
  xAxis: {
    type: 'category',
    data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
    axisLine: {
      show: true,
      lineStyle: {
        color: "#ccc",
        width: 0,
        type: "solid"
      }
    },
    axisLabel: {//x轴文字的配置
      show: true,
      color: "#fff",
      fontSize: 14
    },
  },
  yAxis: {
    type: 'value',
    axisLabel: {
      color: "#fff",
      margin: 15,
      formatter: '{value}'
    },
    axisTick: {
      show: false,
    },
    axisLine: {//y轴线的颜色以及宽度
      show: false,
      lineStyle: {
        color: "#CCCCCC",
        width: 1,
        type: "solid"
      },
    },
    splitLine: {//分割线配置
      // show:false,
      lineStyle: {
        color: "#CCCCCC",
      }
    },
  },
  series: [
    {
      data: [120, 200, 150, 80, 70, 110, 130],
      type: 'bar',
      label: {
        show: true, //开启显示数值
        position: 'top', //数值在上方显示
        color: '#FFF',   //字体颜色
        fontSize: 13  //字体大小
      },
    }
  ]
})


const chartOptions3 = ref({
  title: {
    text: "近三个月",
    textStyle: {
      color: '#0EE4F9', // 字体颜色
      fontSize: 14   // 字体大小
    }
  },
  color: ['#0EE4F9'],
  grid: {
    left: '2%',
    right: '3%',
    bottom: '1%',
    top: '20%',
    containLabel: true
  },
  xAxis: {
    type: 'category',
    data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
    axisLine: {
      show: true,
      lineStyle: {
        color: "#ccc",
        width: 0,
        type: "solid"
      }
    },
    axisLabel: {//x轴文字的配置
      show: true,
      color: "#fff",
      fontSize: 14
    },
  },
  yAxis: {
    type: 'value',
    axisLabel: {
      color: "#fff",
      margin: 15,
      formatter: '{value}'
    },
    axisTick: {
      show: false,
    },
    axisLine: {//y轴线的颜色以及宽度
      show: false,
      lineStyle: {
        color: "#CCCCCC",
        width: 1,
        type: "solid"
      },
    },
    splitLine: {//分割线配置
      // show:false,
      lineStyle: {
        color: "#CCCCCC",
      }
    },
  },
  series: [
    {
      data: [120, 200, 150, 80, 70, 110, 130],
      type: 'bar',
      label: {
        show: true, //开启显示数值
        position: 'top', //数值在上方显示
        color: '#FFF',   //字体颜色
        fontSize: 13  //字体大小
      },
    }
  ]
})

</script>

<style scoped lang="less">
.processStatistics-box {
  width: 98.3%;
  // height: 100px;
  position: relative;
  border: 1px solid #57C6F8;
  margin: 0px 15px;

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

.bar-container {
  display: flex;
  justify-content: space-between;
  padding: 10px 20px;

  .bar-box {
    width: 33%;
    height: 350px;
  }
}
</style>