<template>
  <div class="dataAnalysis">
    <div ref="container" class="dashboard-container">
      <!-- 全屏控制按钮 -->
      <div class="fullscreen-btn" @click="toggleFullscreen">
        <span style="color:white" v-if="!isFullscreen">
          <svg t="1741336789315" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg"
            p-id="21008" width="40" height="40">
            <path
              d="M285.866667 810.666667H384v42.666666H213.333333v-170.666666h42.666667v98.133333l128-128 29.866667 29.866667-128 128z m494.933333 0l-128-128 29.866667-29.866667 128 128V682.666667h42.666666v170.666666h-170.666666v-42.666666h98.133333zM285.866667 256l128 128-29.866667 29.866667-128-128V384H213.333333V213.333333h170.666667v42.666667H285.866667z m494.933333 0H682.666667V213.333333h170.666666v170.666667h-42.666666V285.866667l-128 128-29.866667-29.866667 128-128z"
              fill="currentColor" p-id="21009"></path>
          </svg>
        </span>
        <span v-else>
          <svg t="1741336854065" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg"
            p-id="22150" width="40" height="40">
            <path
              d="M354.133333 682.666667H256v-42.666667h170.666667v170.666667H384v-98.133334L243.2 853.333333l-29.866667-29.866666L354.133333 682.666667z m358.4 0l140.8 140.8-29.866666 29.866666-140.8-140.8V810.666667h-42.666667v-170.666667h170.666667v42.666667h-98.133334zM354.133333 384L213.333333 243.2l29.866667-29.866667L384 354.133333V256h42.666667v170.666667H256V384h98.133333z m358.4 0H810.666667v42.666667h-170.666667V256h42.666667v98.133333L823.466667 213.333333l29.866666 29.866667L712.533333 384z"
              fill="currentColor" p-id="22151"></path>
          </svg>
        </span>
      </div>
      <dv-decoration-2 style="height:5px;" />
      <Header />
      <!-- 数据信息 -->
      <StatisticalData />
      
      <!-- 流程统计 -->
      <ProcessStatistics/>

      <!-- 转化率、访问来源、成交占比 -->
      <ConversionData/>

      <div class="footer-box">
        <div>软件支持：天基云联信息技术有限公司   软件版本：2.0   更新日期：2025年4月8日    联系电话：15892617783</div>
      </div>

    </div>
  </div>
</template>

<script setup>
import Header from './components/header.vue'
import StatisticalData from './components/statisticalData.vue'
import ProcessStatistics from './components/processStatistics.vue'
import ConversionData from './components/conversionData.vue'
import dayjs from 'dayjs'

const container = ref(null)
const isFullscreen = ref(false)

// 切换全屏状态
const toggleFullscreen = () => {
  if (!document.fullscreenElement) {
    const el = container.value
    if (el.requestFullscreen) el.requestFullscreen()
    else if (el.webkitRequestFullscreen) el.webkitRequestFullscreen()
  } else {
    if (document.exitFullscreen) document.exitFullscreen()
    else if (document.webkitExitFullscreen) document.webkitExitFullscreen()
  }
}

// 监听全屏状态变化
const fullscreenChangeHandler = () => {
  isFullscreen.value = !!document.fullscreenElement
}

onMounted(() => {
  document.addEventListener('fullscreenchange', fullscreenChangeHandler)
  document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
  getData();
})

onUnmounted(() => {
  document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
  document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
})
</script>

<style scoped lang="less">
.dashboard-container {
  // height: 100vh;
  height: auto;
  position: relative;
  overflow: hidden;
  background-color: #072D91;

  /* 新增全屏按钮样式 */
.fullscreen-btn {
    position: absolute;
    top: 4px;
    right: 4px;
    z-index: 999;
    cursor: pointer;
    color: #89A3CC;
    // background: #89A3CC;
    padding: 8px;
    border-radius: 4px;
    transition: all 0.3s;
}

.fullscreen-btn:hover {
    // background: #94b4e6;
    color: #73a6f9;
}
.footer-box{
  width: 100%;
  height: 35px;
  line-height: 35px;
  text-align: center;
  color: #fff;
  font-size: 14px;
  margin-top: 20px;
  background-color: #031e64;
}
}
</style>