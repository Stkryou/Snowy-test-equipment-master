<template>
    <div class="header-title">
        <div class="header-title-left">{{ userInfo?.orgName }}</div>
        <span class="title">企业数据可视化平台</span>
        <!-- <dv-decoration-11 style="width:50%;height:60px;font-size:24px">企业数据可视化平台</dv-decoration-11> -->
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
        height: 60px;
        background-color: #021722;
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 0 60px 0 20px;
        box-sizing: border-box;
        background-image:url("/img/top1.png");
        background-size:100% 120%;
        

        .header-title-left {
            color: #10ffe2;
            box-shadow: 0px 0px 2x 3px rgba(24, 8, 217, 1);
        }
        .title{
            font-size: 24px;
        }
    }
</style>