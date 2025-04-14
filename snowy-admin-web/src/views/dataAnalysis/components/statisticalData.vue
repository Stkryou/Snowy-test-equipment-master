<template>
  <div class="statisticalData-box">
    <div class="data-box first-data-box">
      <span class="dataTitle">历史任务数</span>
      <span class="dataQty">59</span>
    </div>
    <div class="data-box second-data-box">
      <span class="dataTitle">当前任务总数</span>
      <span class="dataQty">112</span>
    </div>
    <div class="data-box third-data-box">
      <span class="dataTitle">历史流程实例</span>
      <span class="dataQty">10</span>
    </div>
    <div class="data-box four-data-box">
      <span class="dataTitle">运行的流程实例</span>
      <span class="dataQty">19</span>
    </div>
  </div>
</template>

<script setup>

</script>

<style scoped lang="less">
.statisticalData-box{
  width: 100%;
  padding: 15px 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  .data-box{
    width: 24%;
    height: 110px;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    border-radius: 5px;
    font-weight: bold;
    text-align: left;
    color: #ffffff;
    .dataTitle{
      font-size: 16px;
    }
    .dataQty{
      font-size: 22px;
    }
  }
  .first-data-box{
    background: linear-gradient(90deg,#00e5ff, #36cece 97%);
  }
  .second-data-box{
    background: linear-gradient(90deg,#5f9bff, #615dff);
  }
  .third-data-box{
    background: linear-gradient(90deg,#b39ef9 1%, #8776fa 100%);
  }
  .four-data-box{
    background: linear-gradient(89deg,#ff8f8a 2%, #ff4e7b 100%);
  }
}
</style>