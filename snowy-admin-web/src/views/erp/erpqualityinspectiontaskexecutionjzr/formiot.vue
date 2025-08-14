<template>
    <xn-form-container
        title="IOT数据"
        :width="1200"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" layout="horizontal">
          <a-row :gutter="16">
                  <a-col :span="12">
                          <a-form-item label="设备名称" name="cusdeviceName">
                                  <a-input
                                          v-model:value="formData.cusdeviceName"
                                          :disabled="true"
                                          readonly
                                  >
                                  </a-input>
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="设备编号" name="cusdeviceNo">
                                  <a-input
                                          v-model:value="formData.cusdeviceNo"
                                          :disabled="true"
                                          readonly
                                  >
                                  </a-input>
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="所属组织" name="projectName">
                                  <a-input v-model:value="formData.projectName" allow-clear readonly />
                          </a-form-item>
                  </a-col>

                  
                  <a-col :span="12">
                          <a-form-item label="设备模板" name="templateName">
                                  <a-input v-model:value="formData.templateName" readonly/>
                          </a-form-item>
                  </a-col>
          </a-row>
        </a-form>
        <a-divider></a-divider>
		<a-tabs v-model:activeKey="activeKey">
			<a-tab-pane tab="实时数据" key="1">
				<a-table :columns="columns" ref="tableRef" :dataSource="dataSources" :row-key="record => record.id"
					:loading="submitLoading"></a-table>
			</a-tab-pane>
			<a-tab-pane tab="历史数据" key="2">
				<a-form ref="searchFormRef" :model="searchFormData" :label-col="{style: {width: '100px'}}">
                                        <a-form-item label="日期查询" name="time">
                                                <a-range-picker v-model:value="searchFormData.time" show-time @change="getTableDataOld"></a-range-picker>
                                        </a-form-item>   
				</a-form>
				<a-table :columns="columns" :dataSource="currentPageData" :row-key="record => record.id"
					:loading="submitLoading" :pagination="false"></a-table>
                                <div class="pagination">
                                        <a-pagination
                                        v-model:current="currentPage"
                                        v-model:pageSize="pageSize"
                                        :total="total"
                                        @change="handlePageChange"
                                        @showSizeChange="handleSizeChange"
                                        show-size-changer
                                        :page-size-options="['10', '20', '30', '40']"
                                        />
                                </div>
			</a-tab-pane>
		</a-tabs>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
        </template>
    </xn-form-container>
</template>
<script setup name="qmsCommonIqcItemForm">
import axios from 'axios';
import dayjs from 'dayjs';
const dataSources = ref([])
const dataSources1 = ref([])
const activeKey = ref('1')
const searchFormData = ref({})
const searchFormRef = ref()
const tableRef = ref()
const statusDict = {
  HD0:'左加热时间',
  HD1: 'A延迟吹泡',
  HD2:'A延迟下模',
  HD3: 'A吹堡泡时间',
  HD4:'A延迟真空',
  HD5: 'A真空时间',
  HD6:'A延迟冷风',
  HD7: 'A冷风时间',
  HD8:'A模具冷风时间',
  HD9: 'A底风时间',
  HD10:'A延迟底风',
  HD11: 'A延迟下模下',
  HD12:'A慢真空时间',
  HD13: 'A延迟上压框上',
  HD14:'A延迟冷模具',
  HD15: 'A延迟上压框',
  HD16:'A二次底风时间',
  HD17: 'A智能加热时间',
  HD18:'B二次底风时间',
  HD19: 'B智能加热时间',
  HD20:'右加热时间',
  HD21: 'B延迟吹泡',
  HD22:'B延迟下模',
  HD23: 'B吹泡时间',
  HD24:'B延迟真空',
  HD25: 'B真空时间',
  HD26:'A延迟冷风',
  HD27: 'B冷风时间',
  HD28:'B模具冷风时间',
  HD29: 'B底风时间',
  HD30:'B延迟上压框上',
  HD31: 'B延迟底风',
  HD32:'B延迟下模下',
  HD33: 'B慢真空时间',
  HD34:'B延迟冷模具',
  HD35: 'B延迟上压框',
  HD36:'A延时推框',
  HD37: 'B延时推框',
  HD38: 'A加热保护延时',
  HD39:'B加热保护延时',
  HD40: 'A原点时间',
  HD41:'B原点时间',
};
const columns = [
	{
		title: '序号',
		dataIndex: 'code',
		align: 'center',
		customRender: ({ index }) => index + 1
	},
	{
		title: '时间',
		dataIndex: 'time',
		align: 'center',
		customRender: ({ record }) => dayjs(record.timestamp).format('YYYY-MM-DD HH:mm:ss')

	},
  {
        title: '变量名称', //新增变量名称一列
        dataIndex: 'labelName',
        align: 'center',
        customRender: ({ record }) => record.labelName || 'N/A'//默认值
    },
	{
		title: '属性名称',
		dataIndex: 'variableName',
		align: 'center',
		customRender: ({ record }) => statusDict[record.variableName] || record.variableName

	},
	{
		title: '值',
		dataIndex: 'value',
		align: 'center',

	},
]
  let timer = ref()
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
    const authToken = ref('')
    // 计算7天时间范围
        const getLast24HoursRange = () => {
          const end = dayjs(); // 当前时间
          const start = end.subtract(7, 'days'); // 7天前
          return [start, end];
        };
    // 打开抽屉
const onOpen = () => {
        open.value = true
        searchFormData.value.time = getLast24HoursRange()
        dataSources.value =[]
        getIOTData()
}
const getIOTData = async () => {
	const response = await axios.post(
          'https://openapi.mp.usr.cn/usrCloud/V6/user/getAuthToken',
          {
            appKey: 'Toqh0Nja',
            appSecret: 'a6bx9p9y4i468511b7wxpfwniks5843z',
          },
          {
            headers: {
              'Content-type': 'application/json',
            }
          }
        );
	if (response.status == 200) {
		authToken.value = await response.data.data['X-Access-Token']
                const res = await axios.post('https://openapi.mp.usr.cn/usrCloud/V6/cusdevice/getCusdeviceInfo',
                        {
                        cusdeviceNo:"0000278668000001",
                        },
                        {
                        headers: {
                        'Content-type': 'application/json',
                        'X-Access-Token': authToken.value
                        }
                        }
                );
    if (res.status == 200) {
            formData.value = await res.data.data  
      
        }
        await getHistoryServerAddress();
        await getDataPointInfoForCusdeviceNo();
        await getTableData();
        await getTableDataOld();
        timer.value = setInterval(async() => {
                await getTableData();
        },20000)
	}
}
const url = ref('')
const getHistoryServerAddress = async () => { 
  const res = await axios.post(
          'https://openapi.mp.usr.cn/usrCloud/V6/ucloudSdk/getHistoryServerAddress',{},
          {
            headers: {
              'Content-type': 'application/json',
              'X-Access-Token': authToken.value
            }
          }
        );
   
    if (res.status == 200) {
            url.value = await res.data.data.historyServerAddr
            
    }
}
const cusdeviceDataPointList=ref([])
const variableList = ref([])
//获取设备变量列表
const getDataPointInfoForCusdeviceNo = async () => { 
  const res = await axios.post(
          'https://openapi.mp.usr.cn/usrCloud/V6/cusdevice/getDataPointInfoForCusdeviceNo',
          {
                cusdeviceNo: "0000278668000001",
                pageNo: 1,
                pageSize: 9999,
          },
          {
            headers: {
              'Content-type': 'application/json',
              'X-Access-Token': authToken.value
            }
          }
		);
    if (res.status == 200) {
            const data = await res.data.data.cusdeviceDataPointList
            let list = []
            cusdeviceDataPointList.value =[]
            if (data.length > 0) {
                data.forEach(item => {
               cusdeviceDataPointList.value.push({cusdeviceNo:item.cusdeviceNo, dataPointId:item.dataPointRelId })
               list.push({name:item.name, dataPointId:item.dataPointRelId,cusdeviceNo: "0000278668000001" })
            })
            }
             variableList.value = list.slice(6, 12);
    }
}
//获取历史记录最新数据
const getTableData = async () => { 
  const res = await axios.post(
          `${url.value}/history/cusdevice/lastDataPoint`,
          {
                dataPoints:cusdeviceDataPointList.value
          },
          {
            headers: {
              'Content-type': 'application/json',
              'X-Access-Token': authToken.value
            }
          }
        );
        if (res.status == 200) {
            // dataSources.value = await res.data.data.list
            dataSources.value = res.data.data.list.map(item => ({
        ...item,
        labelName: item.variableName // 新增变量名称`标签_${}`
    }));
    }
}
const startTime=ref('')
const endTime = ref('')
// 当前显示的分页数据
const currentPageData = ref([]);
// 当前页码
const currentPage = ref(1);
// 每页条数
const pageSize = ref(10);
// 更新当前页数据的方法
const updatePageData = () => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  currentPageData.value = dataSources1.value.slice(start, end)
};
// 页码改变的回调
const handlePageChange = (page, pageSize) => {
  currentPage.value = page
  // 注意：pageSize参数在这里可能没有用，因为我们已经通过v-model绑定了pageSize
  // 但可以在这里调用updatePageData，不过我们也可以通过watch来监听currentPage和pageSize的变化
};
// 每页条数改变的回调
const handleSizeChange = (current, size) => {
  pageSize.value = size
  currentPage.value = 1 // 每页条数改变时，重置到第一页
};
// 监听currentPage和pageSize的变化，执行更新数据
watch([currentPage, pageSize], () => {
  updatePageData()
});
const total =ref(0)
//获取历史数据
const getTableDataOld = async () => {
  if(searchFormData.value.time && searchFormData.value.time.length > 0){
    startTime.value = dayjs(searchFormData.value.time[0]).valueOf()
    //获取时间戳格式,毫秒
    endTime.value = dayjs(searchFormData.value.time[1]).valueOf()
  }
  const res =await axios.post(
    `${url.value}/history/cusdevice/dataPoint`,
        {
                dataPoints:variableList.value,
                pageIndex: currentPage.value,
                pageSize: pageSize.value,
                start: startTime.value,
                end: endTime.value,
                timeSort: "desc"
          },
          {
            headers: {
              'Content-type': 'application/json',
              'X-Access-Token': authToken.value
            }
          },
		);
        if (res.status == 200) {
                let listData = []
                res.data.data.list.forEach(item => {
                item.list.forEach(arr => {
                        listData.push({
                        time: arr.time,                        
                        labelName: item.variableName,//添加变量标签
                        variableName:item.variableName,
                        value:arr.value
                      })  
                })
           })
                dataSources1.value = listData
                total.value = await res.data.data.total
                await updatePageData()
      
    }
}
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        searchFormData.value = {}
        dataSources.value =[]
        dataSources1.value =[]
        open.value = false
        clearInterval(timer.value)
        activeKey.value ='1'
    }

   // 抛出函数
defineExpose({
	onOpen
})
</script>
<style lang="less">
.pagination{
  display: flex;
  flex-direction: row-reverse;
  margin-top:16px;
}
</style>
