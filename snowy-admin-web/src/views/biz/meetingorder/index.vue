<template>
    <a-card :bordered="false">
        <a-row :gutter="24" style="margin-bottom: 16px">
            <a-col :span="18">
                <a-button type="primary" @click="prevWeek">上一周</a-button>
                <a-range-picker v-model:value="searchFormState.weekRange" disabled />
                <a-button type="primary" @click="nextWeek">下一周</a-button>
            </a-col>
            <a-col :span="6">
                <a-button type="primary" @click="getWorkData">刷新</a-button>
                <a-button style="margin: 0 8px" @click="reset">重置</a-button>
            </a-col>
        </a-row>
        <a-table ref="tableRef" :columns="columns" :data-source="workData" bordered>
            <template #bodyCell="{ column, record }">
                <template
                    v-if="['week1', 'week2', 'week3', 'week4', 'week5', 'week6', 'week7'].includes(column.dataIndex)">
                    
                    <!-- {{ record[column.dataIndex] }} -->
                    <template v-if="record[column.dataIndex] && record[column.dataIndex].am">
                        <!-- {{ record[column.dataIndex].am }} -->
                        <template v-for="(item,index) in record[column.dataIndex].am" :key="index">
                            
                            <!-- 【上午】{{ item.meetingSubject }} 会议时间:{{ item.meetingStartTime }} -->
                             <div>{{item.meetingSubject}}</div>
                             <div>{{ dayjs(item.meetingStartTime).format("HH:mm:ss") }} - {{dayjs(item.meetingEndTime).format("HH:mm:ss")}}</div>
                             <div>{{ item.participants }}</div>
                        </template>
                    </template><br/>
                    <template v-if="record[column.dataIndex] && record[column.dataIndex].pm">
                        <template v-for="(item,index) in record[column.dataIndex].pm" :key="index">
                            
                            <!-- 【下午】{{ item.meetingSubject }} 会议时间:{{ item.meetingStartTime }} -->
                            <div>{{item.meetingSubject}}</div>
                             <div>{{ dayjs(item.meetingStartTime).format("HH:mm:ss") }} - {{dayjs(item.meetingEndTime).format("HH:mm:ss")}}</div>
                             <div>{{ item.participants }}</div>
                        </template>
                    </template><br/>
                    <template v-if="record[column.dataIndex] && record[column.dataIndex].all">
                        <template v-for="(item,index) in record[column.dataIndex].all" :key="index">
                            <!-- 【全天】{{ item.meetingSubject }} 会议时间:{{ item.meetingStartTime }} -->
                             <div>{{item.meetingSubject}}</div>
                             <div>{{ dayjs(item.meetingStartTime).format("HH:mm:ss") }} - {{dayjs(item.meetingEndTime).format("HH:mm:ss")}}</div>
                             <div>{{ item.participants }}</div>
                        </template>
                    </template><br/>
                    <a-button type="primary" v-if="record[column.dataIndex].can_reser" @click="formRef.onOpen(record, column.dataIndex)">预约</a-button>
                </template>

            </template>
        </a-table>
        <!-- <a-table :columns="columns1" :data-source="data1" bordered>
            <template slot="name" slot-scope="text">
                <a>{{ text }}</a>
            </template>
        </a-table> -->
    </a-card>
    <Form ref="formRef" @successful="getWorkData()" />
</template>

<script setup name="meetingorder">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizMeetingOrderApi from '@/api/biz/bizMeetingOrderApi'
import bizMeetingRoomApi from '@/api/biz/bizMeetingRoomApi'
import dayjs from 'dayjs'
import 'dayjs/locale/zh-cn'
dayjs.locale('zh-cn');

const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
// 查询区域显示更多控制
const advanced = ref(false)
const toggleAdvanced = () => {
    advanced.value = !advanced.value
}


const columns = ref([{
    title: '会议室名称',
    align: 'center',
    dataIndex: 'mtName',
}])
// const columns = [
//     {
//         title: '会议室ID',
//         dataIndex: 'roomId'
//     },
//     {
//         title: '时间段(AM:上午 PM:下午 ALL:全天)',
//         dataIndex: 'timePeriod'
//     },
//     {
//         title: '会议主题',
//         dataIndex: 'meetingSubject'
//     },
//     {
//         title: '会议内容',
//         dataIndex: 'meetingContent'
//     },
//     {
//         title: '会议开始时间',
//         dataIndex: 'meetingStartTime'
//     },
//     {
//         title: '会议结束时间',
//         dataIndex: 'meetingEndTime'
//     },
//     {
//         title: '是否进行通知(0:不通知 1:通知)',
//         dataIndex: 'inform'
//     },
//     {
//         title: '通知内容',
//         dataIndex: 'informContent'
//     },
//     {
//         title: '扩展信息',
//         dataIndex: 'extJson'
//     },
// ]

const selectedRowKeys = ref([])
const workData = ref(
    [
        {
            mtName: '会议室1'
        }
    ]
)
// 列表选择配置
const options = {
    // columns数字类型字段加入 needTotal: true 可以勾选自动算账
    alert: {
        show: true,
        clear: () => {
            selectedRowKeys.value = ref([])
        }
    },
    rowSelection: {
        onChange: (selectedRowKey, selectedRows) => {
            selectedRowKeys.value = selectedRowKey
        }
    }
}
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    // meetingStartTime范围查询条件重载
    if (searchFormParam.meetingStartTime) {
        searchFormParam.startMeetingStartTime = searchFormParam.meetingStartTime[0]
        searchFormParam.endMeetingStartTime = searchFormParam.meetingStartTime[1]
        delete searchFormParam.meetingStartTime
    }
    // meetingEndTime范围查询条件重载
    if (searchFormParam.meetingEndTime) {
        searchFormParam.startMeetingEndTime = searchFormParam.meetingEndTime[0]
        searchFormParam.endMeetingEndTime = searchFormParam.meetingEndTime[1]
        delete searchFormParam.meetingEndTime
    }
    return bizMeetingOrderApi.bizMeetingOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}

// 切换上下一周
const prevWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    searchFormState.value.weekRange = [start, end];
    columns.value = [{
        title: '会议室名称',
        dataIndex: 'mtName',
        align: 'center'
    }]
    formatData();
    getWorkData();
}

const nextWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState.value.weekRange = [start, end];
    columns.value = [{
        title: '会议室名称',
        align: 'center',
        dataIndex: 'mtName',
    }]
    formatData();
    getWorkData();
}

// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizMeetingOrder = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizMeetingOrderApi.bizMeetingOrderDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizMeetingOrder = (params) => {
    bizMeetingOrderApi.bizMeetingOrderDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}

const spanMethod = ({ row, column, rowIndex, columnIndex }) => {
    console.log(row, column, rowIndex, columnIndex)
}

const getWorkData = () => {
    const params = {
        orderStartTime: searchFormState.value.weekRange[0] || "",
        orderEndTime: searchFormState.value.weekRange[1] || "",
    }
    bizMeetingRoomApi.bizMeetingRoomList(params).then((data) => {
        workData.value = data;
    })
}

const formatData = () => {
    // / 通过dyajs 计算2个日期相差的天数
    const days = dayjs(searchFormState.value.weekRange[1]).diff(dayjs(searchFormState.value.weekRange[0]), 'day');
    // workData.value = [];
    for (let i = 0; i <= days; i++) {
        const date = dayjs(searchFormState.value.weekRange[0]).add(i, 'days');
        const time = date.format('YYYY-MM-DD');

        // 获取星期几 
        const week = date.day();
        console.log(week, 'week')

        switch (week) {
            case 0:
                columns.value.push({
                    title: time + '（星期日）',
                    dataIndex: 'week7',
                    align: 'center',
                });
                break;
            case 1:
                columns.value.push({
                    title: time + '（星期一）',
                    dataIndex: 'week' + week,
                    align: 'center',
                })

                break;
            case 2:
                columns.value.push({
                    title: time + '（星期二）',
                    dataIndex: 'week' + (week),
                    align: 'center',
                })

                break;
            case 3:
                columns.value.push({
                    title: time + '（星期三）',
                    dataIndex: 'week' + (week),
                    align: 'center',
                })
                break;
            case 4:
                columns.value.push({
                    title: time + '（星期四）',
                    dataIndex: 'week' + (week),
                    align: 'center',
                })

                break;
            case 5:
                columns.value.push({
                    title: time + '（星期五）',
                    dataIndex: 'week' + (week),
                    align: 'center',
                })

                break;
            case 6:
                columns.value.push({
                    title: time + '（星期六）',
                    dataIndex: 'week' + (week),
                    align: 'center',
                })

                break;
            default:
                break;
        }

    }
}

onMounted(() => {
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
    formatData();
    getWorkData();

})

const renderContent = (value, row, index) => {
    const obj = {
        children: value,
        attrs: {}
    }
    if (index === 5) {
        obj.attrs.colspan = 0;
    }
    return obj;
}
const data1 = [
    {
        key: '1',
        name: '基础',
        age: '类型1',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    },
    {
        key: '2',
        name: '高级',
        age: '类型2',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    },
    {
        key: '3',
        name: '专业',
        age: '类型3',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    },
    {
        key: '4',
        name: 'VIP',
        age: '类型4',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    },
    {
        key: '5',
        name: '会议室1',
        age: '类型5',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    },
    {
        key: '6',
        name: '会议室2',
        age: '类型6',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    },
    {
        key: '7',
        name: '会议室3',
        age: '类型7',
        tel: '0571-2200000',
        phone: '13811111111',
        address: '北京市海淀区西二旗',
    }
]
const columns1 = [
    {
        title: '会议室名称',
        dataIndex: 'name',
        align: 'center',
        customRender: renderContent
    },
    {
        title: '会议室类型',
        dataIndex: 'age',
        align: 'center',
        customRender: ({ text }) => {
            return {
                children: text,
                attrs: {
                    rowSpan: record.skuCodeRowSpan
                }
            }
        }
    },
    {
        title: '联系电话',
        dataIndex: 'tel',
        align: 'center',
        customRender: renderContent
    },
    {
        title: '联系手机',
        dataIndex: 'phone',
        align: 'center',
        customRender: renderContent
    },
    {
        title: '地址',
        dataIndex: 'address',
        align: 'center',
        customRender: renderContent
    }
]

</script>
