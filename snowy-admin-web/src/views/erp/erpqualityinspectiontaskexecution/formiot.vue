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
                          <a-form-item label="设备名称" name="name">
                                  <a-input
                                          v-model:value="formData.name"
                                          :disabled="formData.id ? true : false"
                                          readonly
                                  >
                                  </a-input>
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="设备类型" name="deviceType">
                                  <a-input
                                          v-model:value="formData.deviceType.text"
                                          :disabled="formData.id ? true : false"
                                          readonly
                                  >
                                  </a-input>
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="产品名称" name="productName">
                                  <a-input v-model:value="formData.productName" allow-clear readonly />
                          </a-form-item>
                  </a-col>

                  
                  <a-col :span="12">
                          <a-form-item label="通讯协议" name="protocolName">
                                  <a-input v-model:value="formData.protocolName" readonly/>
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="地址" name="address">
                                  <a-input v-model:value="formData.address" readonly/>
                          </a-form-item>
                  </a-col>

                  
                  <a-col :span="12">
                          <a-form-item label="开机时间" name="onlineTime">
                                  <a-date-picker
                                          v-model:value="formData.onlineTime"
                                          value-format="YYYY-MM-DD"
                                          style="width: 100%"
                                          readonly
                                  />
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="关机时间" name="offlineTime">
                                  <a-date-picker
                                          v-model:value="formData.offlineTime"
                                          value-format="YYYY-MM-DD"
                                          style="width: 100%"
                                          readonly
                                  />
                          </a-form-item>
                  </a-col>
                  <a-col :span="12">
                          <a-form-item label="产品图片" name="photoUrl">
                                  <a-image :src="formData.photoUrl"/>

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
				<a-table :columns="columns" :dataSource="dataSources1" :row-key="record => record.id"
					:loading="submitLoading" :pagination="false"></a-table>
                                <div class="pagination">
                                                 <a-pagination
                                                        v-model:current="current"
                                                        v-model:page-size="pageSizeData"
                                                        :total="total"
                                                        showSizeChanger
                                                        @change="paginationChange"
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
import dayjs from 'dayjs'
const dataSources = ref([])
const dataSources1 = ref([])
const activeKey = ref('1')
const searchFormData = ref({})
const searchFormRef = ref()
const tableRef = ref()
const columns = [
	{
		title: '序号',
		dataIndex: 'code',
		align: 'center',
		customRender: ({ index }) => index + 1
	},
	{
		title: '时间',
		dataIndex: 'timestamp',
		align: 'center',
		customRender: ({ record }) => dayjs(record.timestamp).format('YYYY-MM-DD HH:mm:ss')

	},
         {
        title: '变量名称', //新增变量名称一列
        dataIndex: 'variableName',
        align: 'center',
        customRender: ({ record }) => record.propertyName || 'N/A'//默认值
    },
	{
		title: '属性名称',
		dataIndex: 'propertyName',
		align: 'center',
		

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
    const authToken =ref('')
    // 打开抽屉
const onOpen = () => {
        open.value = true
        getIOTData()
}
const getIOTData = async () => {
	const response = await axios.post(
          'http://113.250.162.61:8848/authorize/login',
          {
            username: 'open_user_01',
            password: 'Sd123456.com',
          },
          {
            headers: {
              'Content-type': 'application/json',
            }
          }
        );
	if (response.data.status == 200) {
		authToken.value = await response.data.result.token
		const res = await axios.get(
          'http://113.250.162.61:8848/open-api/device/FDTJ-CNC001/detail',
          {
            headers: {
              'Content-type': 'application/json',
              'Authorization': `Bearer ${authToken.value}`
            }
          }
		);
    if (res.data.status == 200) {
      formData.value = await res.data.result
      formData.value.onlineTime = dayjs(formData.value.onlineTime).format('YYYY-MM-DD')
		  formData.value.offlineTime = dayjs(formData.value.offlineTime).format('YYYY-MM-DD')
    }
    await getTableData();
		await getTableDataOld();
		timer.value = setInterval(async() => {
			await getTableData();
			//await tableRef.value.reload()
		},10000)
	}
}
const getTableData = async () => { 
  const res = await axios.get(
          'http://113.250.162.61:8848/open-api/device/FDTJ-CNC001/properties/latest',
          {
            headers: {
              'Content-type': 'application/json',
              'Authorization': `Bearer ${authToken.value}`
            }
          }
		);
    if (res.data.status == 200) {
//       dataSources.value = await res.data.result
  dataSources.value = res.data.result.map(item => ({
        ...item,
        labelName: item.propertyName // 新增变量名称`标签_${}`
    }));
    }
}
// 分页相关
const current = ref(1) // 当前页数
const pageSizeData = ref(10) // 每页条数
const total = ref(0) // 数据总数
// pageSize改变回调分页事件
const paginationChange =  (page, pageSize) => {
        current.value = page
        pageSizeData.value = pageSize
        getTableDataOld()
}
const getTableDataOld = async () => {
  let arr = JSON.parse(formData.value.metadata)
		let properties = []
		arr.properties.forEach(item => {
			properties.push(item.id)
    })
    //数组转字符串
		let data = {
			deviceId: formData.value.id,
			productId: properties.join(","),
		}
  if(searchFormData.value.time && searchFormData.value.time.length > 0){
    let startTime = dayjs(searchFormData.value.time[0]).valueOf()
    //获取时间戳格式,毫秒
    let endTime = dayjs(searchFormData.value.time[1]).valueOf()
    data.where = `timestamp > ${startTime} and timestamp < ${endTime}`
  }
  const res =await axios.post(
    `http://113.250.162.61:8848/open-api/device/FDTJ-CNC001/property/${data.productId}/_query`,
    {
      "where": data.where,
       "pageIndex": current.value,
      "pageSize": pageSizeData.value
          },
          {
            headers: {
              'Content-type': 'application/json',
              'Authorization': `Bearer ${authToken.value}`
            }
          },
		);
    if (res.data.status == 200) {
        // dataSources1.value = await res.data.result.data
         dataSources1.value = res.data.result.data.map(item => ({
        ...item,
        labelName: `标签_${item.propertyName}`
    }));
        total.value = await res.data.result.total
      
    }
}
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        open.value = false
        clearInterval(timer.value)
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
