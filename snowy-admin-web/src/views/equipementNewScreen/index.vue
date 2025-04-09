<template>
  <div class="equipementNewScreen">
      <div ref="equipmentContainer" class="dashboard-equipmentContainer">
          <!-- 全屏控制按钮 -->
          <div class="fullscreen-btn" @click="toggleFullscreen">
              <span style="color:white" v-if="!isFullscreen">
                  <svg t="1741336789315" class="icon" viewBox="0 0 1024 1024" version="1.1"
                      xmlns="http://www.w3.org/2000/svg" p-id="21008" width="40" height="40">
                      <path
                          d="M285.866667 810.666667H384v42.666666H213.333333v-170.666666h42.666667v98.133333l128-128 29.866667 29.866667-128 128z m494.933333 0l-128-128 29.866667-29.866667 128 128V682.666667h42.666666v170.666666h-170.666666v-42.666666h98.133333zM285.866667 256l128 128-29.866667 29.866667-128-128V384H213.333333V213.333333h170.666667v42.666667H285.866667z m494.933333 0H682.666667V213.333333h170.666666v170.666667h-42.666666V285.866667l-128 128-29.866667-29.866667 128-128z"
                          fill="currentColor" p-id="21009"></path>
                  </svg>
              </span>
              <span v-else>
                  <svg t="1741336854065" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="22150" width="40" height="40"><path d="M354.133333 682.666667H256v-42.666667h170.666667v170.666667H384v-98.133334L243.2 853.333333l-29.866667-29.866666L354.133333 682.666667z m358.4 0l140.8 140.8-29.866666 29.866666-140.8-140.8V810.666667h-42.666667v-170.666667h170.666667v42.666667h-98.133334zM354.133333 384L213.333333 243.2l29.866667-29.866667L384 354.133333V256h42.666667v170.666667H256V384h98.133333z m358.4 0H810.666667v42.666667h-170.666667V256h42.666667v98.133333L823.466667 213.333333l29.866666 29.866667L712.533333 384z" fill="currentColor" p-id="22151"></path></svg>
              </span>
          </div>
          <!-- 原有内容保持不变 -->
          <dv-decoration-2 style="height:5px;" />
          <ScreenHeader />
          <!-- 数据展示 -->
          <div class="dashboard-content">
              <!-- <DashboardContentLeft :width="'59%'" :data="dataLeft" /> -->
              <DashboardContentRight :width="'100%'" :data="dataRight" />
          </div>
          <!-- 图标展示 -->
          <div class="dashboard-content">
              <!-- <PublicBorderBox :width="'22.86%'" :height="data1.height" :title="'月度签约总额对比'" :data="data1.data">
                  <template #content>
                      <EchartsLinear :data="linearData" />
                  </template>
              </PublicBorderBox>
              <PublicBorderBox :width="'18.75%'" :height="data1.height" :title="'季度签约总额对比'" :data="data1.data">
                  <template #content>
                      <EchartsLine :data="lineData" />
                  </template>
              </PublicBorderBox> -->
              <PublicBorderBox :width="'49%'" :height="data1.height" :title="'设备故障维修工时'" :data="data1.data">
                  <template #content>
                      <EchartsLinear :type="'odd'" :data="equipmentHours" />
                  </template>
              </PublicBorderBox>
              <PublicBorderBox :width="'49%'" :height="data1.height" :title="'设备故障排行'" :data="data1.data">
                  <template #content>
                      <EchartsPie :data="pieData" />
                  </template>
              </PublicBorderBox>

          </div>
          <div class="dashboard-content">
              <!-- <PublicBorderBox :width="'22.86%'" :height="data1.height" :title="'商机转化率'">
                  <template #content>
                      <EchartsFunnel :data="conversionData" />
                  </template>
              </PublicBorderBox>
              <PublicBorderBox :width="'39%'" :height="data1.height" :title="'最新合同签订列表'">
                  <template #content>
                      <EchartsTable :headers="tableColumns" :data="formatTableData" />
                  </template>
              </PublicBorderBox> -->
              <PublicBorderBox :width="'49%'" :height="data1.height" :title="'设备巡检任务'">
                  <template #content>
                      <EchartsTable :headers="equipmentPollingColumns" :data="equipmentPollingData" />
                  </template>
              </PublicBorderBox>
              <PublicBorderBox :width="'49%'" :height="data1.height" :title="'设备维修时间'">
                  <template #content>
                      <EchartsTable :headers="repairColumns" :data="repairFormatData" />
                  </template>
              </PublicBorderBox>
          </div>
      </div>
  </div>
</template>

<script setup>
import ScreenHeader from './components/screenHeader.vue'
import DashboardContentLeft from './components/DashboardContentLeft.vue'
import DashboardContentRight from './components/DashboardContentRight.vue'
import PublicBorderBox from './components/publicBorderBox.vue'
import bizReportApi from '@/api/biz/bizReportApi'
import bizEquipmentReportApi from '@/api/biz/bizEquipmentReportApi'
import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
import EchartsLinear from './components/EchartsLinear.vue'
import EchartsLine from './components/EchartsLine.vue'
import EchartsPie from './components/EchartsPie.vue'
import EchartsTable from './components/EchartsTable.vue'
import EchartsFunnel from './components/EchartsFunnel.vue'
import dayjs from 'dayjs'
const equipmentContainer = ref(null)
const isFullscreen = ref(false)
// 月度签约总额对比
const linearData = ref([])
// 季度签约总额对比
const lineData = ref([])
// 年度签约总额对比
const yearData = ref([])
// 设备故障排行
const pieData = ref([])
// 合同签订列表
const tableData = ref([])
// 设备维修时间列表
const repairData = ref([])
// 商机转化率
const conversionData = ref([])

// 设备故障维修工时
const equipmentHours = ref([])
// 设备巡检任务
let equipmentPollingData = ref([])
const equipmentPollingColumns = ['任务编号','计划名称','任务类型','任务状态','开始时间','结束时间']

const tableColumns = ['合同名称', '合同编号', '合同类型', '总金额（元）', '签订时间']
const repairColumns = ['工单编号', '故障时间', '故障描述', '处理人', '处理时间']
let formatTableData = ref([])
let repairFormatData = ref([])



// const tableCoulumns = [
//     {
//         title:'序号',
//         dataIndex:'code',
//         width:60,
//         align:'center',
//         customRender:({index}) =>index+1
//     },
//     {
//         title:'合同名称',
//         dataIndex:'contractName',
//         align:'center'   
//     },
//     {
//         title:'合同编号',
//         dataIndex:'contractNumber',
//         align:'center',
//         ellipsis:true   
//     },
//     {
//         title:'合同类型',
//         dataIndex:'contractType',
//         align:'center'   
//     },
//     {
//         title:'总金额（元）',
//         dataIndex:'totalAmount',
//         align:'center'   
//     },
//     {
//         title:'签订时间',
//         dataIndex:'signingTime',
//         align:'center' ,
//         customRender:({signingTime}) =>{
//             return dayjs(signingTime).format('YYYY-MM-DD')
//         }  
//     }
// ]

const dataLeft = ref([
  { label: '客户数量', value: 568, 'color': '#FE7E01' },
  { label: '商机数量', value: 345, 'color': '#26E175' },
  { label: '合同数量', value: 234, 'color': '#22C0D5' },
  { label: '项目数量', value: 123, 'color': '#9776FF' },
  { label: '合同金额（万元）', value: 45, 'color': '#10CCC9' },
  { label: '线索数量', value: 34, 'color': '#CFE106' },
])

const dataRight = ref([
  { label: '设备总数', value: 20, 'color': '#FE7E01' },
  { label: '待点检数', value: 0, 'color': '#26E175' },
  { label: '待维修数', value: 2, 'color': '#22C0D5' },
  { label: '待处理工单数', value: 5, 'color': '#9776FF' },
  { label: '维修中设备数', value: 3, 'color': '#10CCC9' },
  { label: '待处理报修数', value: 8, 'color': '#CFE106' },
])

const data1 = ref({
  width: '300px',
  height: '390px',
  title: '123',
  data: {
      grid: {
          top: '25%',
          left: '10%',
          right: '10%',
          bottom: '15%'
      },
      tooltip: {
          trigger: 'axis',
          backgroundColor: 'rgba(0,0,0,0.7)'
      },
      xAxis: {
          type: 'category',
          axisLabel: { color: '#fff' },
          axisLine: { lineStyle: { color: '#4A90E2' } }
      },
      yAxis: {
          type: 'value',
          axisLabel: { color: '#fff' },
          splitLine: { lineStyle: { color: 'rgba(255,255,255,0.2)' } }
      },
      series: [{
          type: 'bar',
          data: [10, 20, 30, 40, 50, 60, 70],
      }]
  }

})

// 切换全屏状态
const toggleFullscreen = () => {
  if (!document.fullscreenElement) {
      const el = equipmentContainer.value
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
  getReportData();
  getEquipmentPollingData()
})

onUnmounted(() => {
  document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
  document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
})

// 读取大屏数据
const getData = async () => {
  const res = await bizReportApi.bizReportBigScreen()
  console.log(res)
  localStorage.setItem('bigScreenData', JSON.stringify(res))
  dataLeft.value[0].value = res.customerCount;
  dataLeft.value[1].value = res.businessCount;
  dataLeft.value[2].value = res.contractCount;
  dataLeft.value[3].value = res.projectCount;
  dataLeft.value[4].value = res.totalContractAmount;
  dataLeft.value[5].value = res.clueCount;
  dataRight.value[0].value = res.equipmentCount;
  dataRight.value[1].value = res.inspectionCount;
  dataRight.value[2].value = res.repairCount;
  dataRight.value[3].value = res.workOrderCount;
  dataRight.value[4].value = res.repairingCount;
  dataRight.value[5].value = res.repairingRepairCount;
  linearData.value = res.monthlySigningAmount;
  lineData.value = res.quarterlySigningAmount;
  yearData.value = res.annualSigningAmount;
  pieData.value = res.faultRank
  tableData.value = res.contractList
  repairData.value = res.repairTime
  conversionData.value = res.businessConversionRate
  console.log(tableData.value)
  if (tableData.value.length) {
      tableData.value.forEach((item, index) => {
          formatTableData.value[index] = [item.contractName, item.contractNumber, item.contractType, item.totalAmount, item.signingTime]

      })
  }
  if (repairData.value.length) {
      repairData.value.forEach((item, index) => {
          repairFormatData.value[index] = [item.code, item.createTime, item.breakDownDescription, item.repairUserName, item.duration]
      })
  }
}
// 新增
// 设备故障维修工时
const getReportData = () => {
  bizEquipmentReportApi.getHomeReportData().then((res) => {
    console.log(res);
    if(res.repairHour){
      let newArr = res.repairHour.name.map((item,index)=>{
        return {name:item,value:res.repairHour.value[index]}
      })
      equipmentHours.value = newArr;
      // console.log(equipmentHours.value);
      
    }
    
  })
}
// 设备巡检任务
const getEquipmentPollingData = () =>{
  let params = {
    taskType: '0,1'
  }
  bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskPage(params).then((data) => {
    console.log(data);
    if(data && data.records.length){
      data.records.forEach((item, index) => {
        if(item.taskType == '0'){
          item.taskType = '巡检';
        }
        else{
          item.taskType = '点检';
        }
        if(item.taskStatus == '0'){
          item.taskStatus = '待开始';
        }
        else if(item.taskStatus == '1'){
          item.taskStatus = '进行中';
        }
        else if(item.taskStatus == '2'){
          item.taskStatus = '完成';
        }
        else if(item.taskStatus == '3'){
          item.taskStatus = '作废';
        }
        else{
          item.taskStatus = '超期';
        }
        equipmentPollingData.value[index] = [item.taskNumber, item.scheduleName, item.taskType, item.taskStatus, item.startTime, item.endTime]
      })
    }else{
      equipmentPollingData.value = [];
    }
    // console.log(equipmentPollingData.value);
  })
}

</script>

<style scoped lang="less">
.dashboard-equipmentContainer {
  position: relative;
}

/* 新增全屏按钮样式 */
.fullscreen-btn {
  position: absolute;
  top: 4px;
  right: 4px;
  z-index: 999;
  cursor: pointer;
  color: rgba(255, 255, 255, 0.8);
  background: rgba(0, 0, 0, 0.3);
  padding: 8px;
  border-radius: 4px;
  transition: all 0.3s;
}

.fullscreen-btn:hover {
  background: rgba(0, 0, 0, 0.5);
  color: #fff;
}

/* 保持原有其他样式不变 */
.dashboard-equipmentContainer {
  height: auto;
  background-color: #063D55;
  overflow: hidden;
  position: relative;

  .dashboard-content {
      padding: 20px;
      box-sizing: border-box;
      display: flex;
      justify-content: space-between;
      align-items: center;
  }

}

.content-box {
  padding-left: 10px;
}
</style>