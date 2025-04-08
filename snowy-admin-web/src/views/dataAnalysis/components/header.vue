<template>
  <div class="header-title">
    <div class="header-title-left"></div>
    <div class="header-title-center">
      <span class="title">{{ userInfo?.orgName }}</span>
      <span class="title-myCompany">Sichuan Tianji Yunlian Technology Co., Ltd</span>
    </div>
    <div class="header-title-right">
      <span>{{ dayjs().format('YYYY-MM-DD HH:mm:ss') }}</span>
    </div>
  </div>
</template>
<script setup>
import dayjs from 'dayjs'
import tool from '@/utils/tool'
const userInfo = tool.data.get('USER_INFO')

</script>

<style scoped lang="less">
.header-title {
  color: #ffffff;
  width: 100%;
  height: 80px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 60px 0 20px;
  box-sizing: border-box;
  


  .header-title-left,
  .header-title-right {
    width: 25%;
    margin-bottom: 24px;
  }
  .header-title-right{
    text-align: right;
    font-size: 15px;
  }

  .header-title-center{
    width: 50%;
    height: 80px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    background-image: url("/img/dataAnalysisHeaderLeft.png"),url("/img/dataAnalysisHeaderRight.png");
    background-repeat: no-repeat , no-repeat;
    background-position: left , right;
    background-size: auto 100%;
  }

  .title {
    font-size: 20px;
    font-weight: 700;
  }
  .title-myCompany{
    font-size: 11px;
  }
}
</style>