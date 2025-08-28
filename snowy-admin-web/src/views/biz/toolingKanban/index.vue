<template>
    <a-row :gutter="[10, 10]">
        <a-col :span="12">
            <a-card title="领用统计" :bordered="false" v-if="barChartData.xAxisData.length">
                <BasicBar class="xn-ht400" :chartData="barChartData" />
            </a-card>
        </a-col>
        <a-col :span="12">
            <a-card title="月度领用统计" :bordered="false" v-if="chartData.length">
                <DoughnutChartWithRoundedCorner class="xn-ht400" :chartArr="chartData" />
            </a-card>
        </a-col>
        <a-col :span="24">
            <a-card title="领用台账" :bordered="false">
                <a-table :columns="columns" :dataSource="dataSource"></a-table>
            </a-card>
        </a-col>
    </a-row>
</template>

<script setup name="toolingKanban">
import { ref } from 'vue'
import BasicBar from './components/BasicBar.vue'
import DoughnutChartWithRoundedCorner from './components/DoughnutChartWithRoundedCorner.vue'
import workwearOutApi from '@/api/biz/workwearOutApi.js'

const chartData = ref([
])
const columns = [
    {
        title: '工装名称',
        dataIndex: 'name',
        key: 'name',
        align:'center'
    },
    {
        title: '工装编码',
        dataIndex: 'number',
        key: 'number',
        align:'center'
    },
    {
        title:'尺寸规格',
        dataIndex:'specification',
        key:'specification',
        align:'center'
    },
    {
        title: '领用人',
        dataIndex: 'outClerkName',
        key: 'outClerkName',
        align:'center',
        customRender: ({text, record}) => {
            return record.outClerkName || '-'
        }
    },
    {
        title: '领用时间',
        dataIndex: 'createTime',
        key: 'createTime',
        align:'center'
    },
]
const dataSource = ref([])

const barChartData = ref({
    xAxisData: [],
    seriesData: []

})

const getWorkwearNameAndCountByMonth = async () => {
    let res = await workwearOutApi.getWorkwearNameAndCountByMonth()
    console.log(res)
    chartData.value = res
}

const getWorkwearNameAndCount = async () => {
    let res = await workwearOutApi.getWorkwearNameAndCount()
    // barChartData.value = res
        barChartData.value.seriesData = res.map(item => item.value)
        barChartData.value.xAxisData = res.map(item => item.name)

        console.log(barChartData.value)
}

const getWorkwearOutCollectionParam = async () => {
    let res = await workwearOutApi.getWorkwearOutCollectionParam()
    console.log(res)
    dataSource.value = res;
}

onMounted(() => {
    getWorkwearNameAndCountByMonth()
    getWorkwearNameAndCount()
    getWorkwearOutCollectionParam()
})
</script>