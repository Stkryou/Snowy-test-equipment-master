<template>
    <a-card>
        <template #title>
            设备信息
            <span class="time">统计时间：{{ time }}</span>
        </template>
        <a-row justify="space-between" align="bottom">
            <a-col :span="4">
                <a-statistic title="设备总数" :value="reportData.equipmentNum"
                    :value-style="{ color: '#3f8600', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="待点检数量" :value="reportData.pointCheckNum"
                    :value-style="{ color: '#f50', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="待维修数量" :value="reportData.repairNum"
                    :value-style="{ color: '#900', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="待处理工单" :value="reportData.workOrderNum"
                    :value-style="{ color: '#00a2ae', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="维修中设备数量" :value="reportData.repairingNum"
                    :value-style="{ color: '#675bba', 'font-weight': 'bold' }" />
            </a-col>
            <a-col :span="4">
                <a-statistic title="待处理报修数量" :value="reportData.repairReportNum"
                    :value-style="{ color: '#ff9900', 'font-weight': 'bold' }" />
            </a-col>
        </a-row>
    </a-card>
    <a-row :gutter="24" style="margin-top: 12px;">
        <a-col :span="8">
            <a-card title="设备故障排行">
                <!-- <DoughnutChartWithRoundedCorner class="xn-ht400" /> -->
                <!-- <DoughutChart class="xn-ht400" v-if="reportData.faultRank" :data="reportData.faultRank" /> -->
                <DoughutChart class="xn-ht400" :data="reportData.faultRank" v-if="reportData.faultRank" />
                <a-empty v-else />
            </a-card>
        </a-col>
        <a-col :span="8">
            <a-card title="设备故障维修工时">
                <!-- <BasicBar class="xn-ht400" v-if="reportData.repairHour" :data="reportData.repairHour"/> -->
                <BasicBar class="xn-ht400" v-if="reportData.repairHour" :data="reportData.repairHour" />
                <a-empty v-else />

            </a-card>
        </a-col>
        <a-col :span="8">
            <a-card title="设备维修记录">
                <!-- <ZheXianTu01 class="xn-ht400" /> -->
                <a-table :columns="columns" :data-source="reportData.repairRecordList" :pagination="false"
                    bordered></a-table>
            </a-card>
        </a-col>
    </a-row>
</template>

<script setup lang="js">
import { ref } from 'vue'
import DoughnutChartWithRoundedCorner from '@/components/Chart/eCBingZhuangTu/DoughnutChartWithRoundedCorner.vue'
// import BasicBar from '@/components/Chart/eCZhuZhuangTu/BasicBar.vue'
import ZheXianTu01 from '@/components/Chart/g2ZheXianTu/ZheXianTu01.vue'
import bizEquipmentReportApi from '@/api/biz/bizEquipmentReportApi'
import DoughutChart from './DoughutChart.vue'
import BasicBar from './BasicBar.vue'
import dayjs from 'dayjs'
const time = ref("")
const interval = ref(null)
const reportData = ref({})

const columns = [
    { title: '工单名称', dataIndex: 'repairNo', key: 'equipmentName' },
    { title: '故障时间', dataIndex: 'createTime', customRender: ({ text }) => text ? dayjs(text).format("YYYY-MM-DD") : '' },
    { title: '故障原因', dataIndex: 'breakDownDescription', ellipsis: true },
    { title: '处理人', dataIndex: 'repairPersonName', key: 'handlerName' },
    { title: '处理时间', dataIndex: 'startTime', customRender: ({ text }) => text ? dayjs(text).format("YYYY-MM-DD") : '' },
]

onMounted(() => {
    clearInterval(interval.value)
    interval.value = setInterval(() => {
        time.value = new Date().toLocaleString()
    }, 1000)

})

onUpdated(() => {
    getReportData();
})


const getReportData = () => {
    bizEquipmentReportApi.getHomeReportData().then(res => {
        reportData.value = res;
        console.log('reportData.value', reportData.value)
    })

}
getReportData();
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