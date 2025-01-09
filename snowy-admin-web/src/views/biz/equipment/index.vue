<template>
    <a-card>
        <template #title>
            设备信息
            <span class="time">统计时间：{{ time }}</span>
        </template>
        <a-row justify="space-between" align="bottom">
            <a-col :span="4">
                <a-statistic title="设备总数" value="100" :value-style="{ color: '#3f8600', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="维修设备" value="100" :value-style="{ color: '#f50', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="停用设备" value="100" :value-style="{ color: '#900', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="正常设备" value="100" :value-style="{ color: '#00a2ae', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="空闲设备" value="100" :value-style="{ color: '#675bba', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="排期设备" value="100" :value-style="{ color: '#ff9900', 'font-weight': 'bold' }" />
            </a-col>
        </a-row>
    </a-card>
    <a-row :gutter="24" style="margin-top: 12px;">
        <a-col :span="8">
            <a-card title="设备故障排行">
                <DoughnutChartWithRoundedCorner class="xn-ht400" />
            </a-card>
        </a-col>
        <a-col :span="8">
            <a-card title="设备故障趋势">
                <BasicBar class="xn-ht400" />
            </a-card>
        </a-col>
        <a-col :span="8">
            <a-card title="设备运行趋势">
                <ZheXianTu01 class="xn-ht400" />
            </a-card>
        </a-col>
    </a-row>
</template>

<script setup lang="js">
import DoughnutChartWithRoundedCorner from '@/components/Chart/eCBingZhuangTu/DoughnutChartWithRoundedCorner.vue'
import BasicBar from '@/components/Chart/eCZhuZhuangTu/BasicBar.vue'
import ZheXianTu01 from '@/components/Chart/g2ZheXianTu/ZheXianTu01.vue'
const time = ref("")
const interval = ref(null)

onMounted(() => {
    clearInterval(interval.value)
    interval.value = setInterval(() => {
        time.value = new Date().toLocaleString()
    }, 1000)
})
</script>

<style lang="less" scoped>
.time {
    font-size: 12px;
    color: #999;
    font-weight: normal;
}

.ant-statistic {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
}
</style>