<template>
    <a-card :bordered="false">
        <a-tabs v-model:activeKey="activeKey" @tab-click="handleTabClick">
            <a-tab-pane key="1" tab="添加日志">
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
                <a-table :columns="columns" :dataSource="workData" bordered :pagination="false">

                    <template #bodyCell="{ column, record }">
                        <template v-if="column.dataIndex === 'workTime'">
                            <span>{{ dayjs(record[column.dataIndex]).format('YYYY-MM-DD') }}</span><br />
                            <span v-if="record.week == 1">星期一</span>
                            <span v-if="record.week == 2">星期二</span>
                            <span v-if="record.week == 3">星期三</span>
                            <span v-if="record.week == 4">星期四</span>
                            <span v-if="record.week == 5">星期五</span>
                            <span v-if="record.week == 6">星期六</span>
                            <span v-if="record.week == 7">星期日</span>
                        </template>
                        <template v-if="column.dataIndex === 'am'">
                            <a-textarea v-model:value="record[column.dataIndex]" placeholder="请输入上午日志" allow-clear />
                        </template>
                        <template v-if="column.dataIndex === 'pm'">
                            <a-textarea v-model:value="record[column.dataIndex]" placeholder="请输入下午日志" allow-clear />
                        </template>
                    </template>
                </a-table>
                <a-space class="align-space">
                    <a-button type="primary" @click="onSave">保存</a-button>
                </a-space>
            </a-tab-pane>
            <a-tab-pane key="2" tab="日志汇总" force-render>
                <a-row :gutter="24" style="margin-bottom: 16px">
                    <a-col :span="6">
                        <a-tree-select v-model:value="orgId" show-search style="width: 100%" @change="getOrd"
                            :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请选择部门" allow-clear
                            tree-default-expand-all :tree-data="treeData" tree-node-filter-prop="label" :field-names="{
                                children: 'children',
                                label: 'name',
                                value: 'id'
                            }">
                        </a-tree-select>
                        <!-- <a-select style="width: 100%" v-model:value="searchFormState.type" placeholder="请选择公司部门">
                            <a-select-option value="1">公司部门1</a-select-option>
                            <a-select-option value="2">公司部门2</a-select-option>
                            <a-select-option value="3">公司部门3</a-select-option>
                        </a-select> -->
                        <!-- <a-input v-model:value="searchFormState.name" placeholder="请输入姓名" allow-clear /> -->
                    </a-col>
                    <a-col :span="7">
                        <a-button type="primary" @click="prevWeek1">上一周</a-button>
                        <a-range-picker v-model:value="searchFormState1.weekRange" disabled />
                        <a-button type="primary" @click="nextWeek1">下一周</a-button>
                    </a-col>
                    <a-col :span="6">
                        <a-button type="primary" @click="tableRef1.refresh(true)">刷新</a-button>
                        <a-button style="margin: 0 8px">重置</a-button>
                    </a-col>
                </a-row>
                <!-- <s-table :columns="columns1" :data="loadData" bordered > -->
                <s-table ref="tableRef1" :columns="columns1" :data="loadData" :alert="options.alert.show" bordered
                    :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
                    <template #bodyCell="{ column, record }">
                        <template v-if="['week1','week2','week3','week4','week5','week6','week7'].includes(column.dataIndex)">
                            <span v-if="record[column.dataIndex].am">【上午】{{ record[column.dataIndex].am }}</span><br/>
                            <span v-if="record[column.dataIndex].pm">【下午】{{ record[column.dataIndex].pm }}</span>
                        </template>
                    </template>
                </s-table>
            </a-tab-pane>
        </a-tabs>
    </a-card>
    <!-- <Form ref="formRef" @successful="tableRef.refresh(true)" /> -->
</template>

<script setup name="worklog">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizWorkLogApi from '@/api/biz/bizWorkLogApi'
import bizUserApi from '@/api/biz/bizUserApi'
import { message } from 'ant-design-vue'
import dayjs from 'dayjs'
import 'dayjs/locale/zh-cn'
dayjs.locale('zh-cn');

const tableRef = ref()
const tableRef1 = ref()
const formRef = ref()
const activeKey = ref('1')
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const workData = ref([])
const searchFormState = ref({})
const searchFormState1 = ref({})
const treeData = ref([])
const orgId = ref('')


const columns = [
    {
        title: '时间',
        dataIndex: 'workTime',
        align: 'center'
    },
    {
        title: '上午日志',
        dataIndex: 'am',
        align: 'center'
    },
    {
        title: '下午日志',
        dataIndex: 'pm',
        align: 'center'
    }
]

const columns1 = [
    {
        title: '名称',
        dataIndex: 'createUserName',
        align: 'center'
    },
    {
        title: '星期一',
        dataIndex: 'week1',
        align: 'center'
    },
    {
        title: '星期二',
        dataIndex: 'week2',
        align: 'center'
    },
    {
        title: '星期三',
        dataIndex: 'week3',
        align: 'center'
    },
    {
        title: '星期四',
        dataIndex: 'week4',
        align: 'center'
    },
    {
        title: '星期五',
        dataIndex: 'week5',
        align: 'center'
    },
    {
        title: '星期六',
        dataIndex: 'week6',
        align: 'center'
    },
    {
        title: '星期日',
        dataIndex: 'week7',
        align: 'center'
    }
]
const allWorkData = ref([])


// 切换上下一周
const prevWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    searchFormState.value.weekRange = [start, end];
    formatData();
    getWorkData();
}

const prevWeek1 = () => {
    const date = dayjs(searchFormState1.value.weekRange[0])
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    searchFormState1.value.weekRange = [start, end];

}

const nextWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState.value.weekRange = [start, end];
    formatData();
    getWorkData();
}

const nextWeek1 = () => {
    const date = dayjs(searchFormState1.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState1.value.weekRange = [start, end];

}

// 切换tab
const handleTabClick = (key) => {
    switch (key) {
        case '1':
            formatData();
            getWorkData();
            break;
        case '2':
            tableRef1.value.refresh(true);
            break;
        default:
            break;
    }
}

// 获取部门列表
const getOrdList = () => {
    bizUserApi.userOrgTreeSelector().then((res) => {
        if (res) {

            treeData.value = res
            orgId.value = treeData.value[0].id
            // formRules.ordId = [required(), { type: 'array', required: true, message: '请选择用车部门', trigger: 'change' }]
            // formRef.value.setFields([{ name: 'ordId', options: ordList }])
        }
    })
}

const formatData = () => {
    // / 通过dyajs 计算2个日期相差的天数
    const days = dayjs(searchFormState.value.weekRange[1]).diff(dayjs(searchFormState.value.weekRange[0]), 'day');
    workData.value = [];
    for (let i = 0; i <= days; i++) {
        const date = dayjs(searchFormState.value.weekRange[0]).add(i, 'days');
        const time = date.format('YYYY-MM-DD');
        // 获取星期几
        const week = date.day();
        switch (week) {
            case 0:
                workData.value.push({
                    time: time,
                    week: '星期日',
                    AM: '',
                    PM: ''
                })
                break;
            case 1:
                workData.value.push({
                    time: time,
                    week: '星期一',
                    AM: '',
                    PM: ''
                })
                break;
            case 2:
                workData.value.push({
                    time: time,
                    week: '星期二',
                    AM: '',
                    PM: ''
                })
                break;
            case 3:
                workData.value.push({
                    time: time,
                    week: '星期三',
                    AM: '',
                    PM: ''
                })
                break;
            case 4:
                workData.value.push({
                    time: time,
                    week: '星期四',
                    AM: '',
                    PM: ''
                })
                break;
            case 5:
                workData.value.push({
                    time: time,
                    week: '星期五',
                    AM: '',
                    PM: ''
                })
                break;
            case 6:
                workData.value.push({
                    time: time,
                    week: '星期六',
                    AM: '',
                    PM: ''
                })
                break;
            default:
                break;
        }

    }
}
const selectedRowKeys = ref([])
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
    // return bizWorkLogApi.bizWorkLogPage(parameter).then((data) => {
    //     return data
    // })
    if (searchFormState1.value.weekRange) {
        const searchParams = {
            orgId: orgId.value,
            startDate: dayjs(searchFormState1.value.weekRange[0]).format('YYYY-MM-DD HH:mm:ss'),
            endDate: dayjs(searchFormState1.value.weekRange[1]).format('YYYY-MM-DD HH:mm:ss')
        }
        return bizWorkLogApi.bizWorkLogSummary(Object.assign(parameter, searchParams)).then((res) => {
            console.log(res)
            let obj = {}
            res.records.forEach(item => {
                item.week.forEach((week, index) => {
                    item[`week${index + 1}`] = {
                        am: week.am,
                        pm: week.pm
                    };
                    // item[`week${index + 1}Am`] = week.am;
                    // item[`week${index + 1}Pm`] = week.pm;
                })
            })
            return res;
        })
    }

}
// 重置
// const reset = () => {
//     searchFormRef.value.resetFields()
//     tableRef.value.refresh(true)
// }
// 删除
const deleteBizWorkLog = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizWorkLogApi.bizWorkLogDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizWorkLog = (params) => {
    bizWorkLogApi.bizWorkLogDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}

// 刷新日志汇总
const searchWorkData = () => {
    const parameter = {
        current: 1,
        size: 10,
        orgId: orgId.value,
        startDate: dayjs(searchFormState1.value.weekRange[0]).format('YYYY-MM-DD HH:mm:ss'),
        endDate: dayjs(searchFormState1.value.weekRange[1]).format('YYYY-MM-DD HH:mm:ss')
    }
    bizWorkLogApi.bizWorkLogSummary(parameter).then((res) => {
        console.log(res)
    })
}

// 重置日志
const resetWorkData = () => {
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState1.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
}


// 保存
const onSave = () => {
    bizWorkLogApi.bizWorkLogSubmitForm(workData.value, true).then((res) => {
    })

}
const orgTree = ref([])
onMounted(() => {
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
    searchFormState1.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天

    formatData();
    getWorkData();

    // 获取机构树
    getOrdList();

})

const reset = () => {
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
    formatData();
    getWorkData();
}
const getWorkData = () => {
    const parameter = {
        current: 1,
        size: 10,
        sort: 'id,asc',
        startDate: dayjs(searchFormState.value.weekRange[0]).format('YYYY-MM-DD HH:mm:ss'),
        endDate: dayjs(searchFormState.value.weekRange[1]).format('YYYY-MM-DD HH:mm:ss')
    }
    bizWorkLogApi.bizWorkLogPage(parameter).then((data) => {
        console.log(data)
        workData.value = data.records
    })
}
</script>
<style lang="less" scoped>
.align-space {
    display: flex;
    justify-content: center;
    margin-top: 16px;
}
</style>