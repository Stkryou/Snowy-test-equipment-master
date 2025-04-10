<template class="mg-t-10">
    <dv-scroll-board :config="config" style="width:100%;height:330px;margin-top:0px;" />
    <!-- <a-table :columns="config" :data-source="data"></a-table> -->
</template>

<script setup>
import dayjs from 'dayjs'
const props = defineProps({
    data: {
        type: Array,
        default: () => []
    },
    headers: {
        type: Array,
        default: () => []
    }
})
const config = {
    header: ['列1', '列2', '列3'],
    headerHeight: 40,
    indexHeader:35,
    rowHeight: 30, 
    align: [2],
    data: props.data,
    headerStyle: 'color: #fff; font-size: 14px;', // 表头样式
    rowStyle: 'color: rgba(255,255,255,0.8); font-size: 12px;' // 行文本样式
}

// 监听props变化
watch(() => props.data, () => {
    chartData()
}, { deep: true })

const chartData = () => {
    console.log(props.data)
    config.header = props.headers
    console.log(props.data)
    if (props.data.length) {
        config.data = props.data
        // props.data.forEach((item, index) => {
        //     config.data[index] = [item.contractName, item.contractNumber, item.contractType, item.totalAmount, item.signingTime]
        // })
    }

    // props.data.forEach((item,index)=>{
    //     config.data[index]=[item.contractName,item.contractNumber,item.contractType,item.totalAmount,item.signingTime]
    // })

    // props.data.forEach((item, index) => {


    // })
}

chartData()

</script>
<style scoped lang="less">
.mg-t-10 {
    margin-top: 10px;
}
</style>