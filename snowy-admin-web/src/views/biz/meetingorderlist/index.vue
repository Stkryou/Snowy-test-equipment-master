<template>
    <a-card :bordered="false">
        <a-tabs>
            <a-tab-pane key="1" tab="我的会议">
                <a-row :gutter="24" style="margin-bottom: 16px">
                    <a-col :span="18">
                        <a-button type="primary" @click="prevWeek">上一周</a-button>
                        <a-range-picker v-model:value="searchFormState.weekRange" disabled />
                        <a-button type="primary" @click="nextWeek">下一周</a-button>
                    </a-col>
                    <a-col :span="6">
                        <a-button type="primary" @click="tableRef.refresh(true)">刷新</a-button>
                        <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    </a-col>
                </a-row>
                <s-table ref="tableRef" :columns="columns" :data="loadData" bordered :row-key="(record) => record.id"
                    :tool-config="toolConfig">
                    <!-- <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizSealAdd')">
                        <template #icon><plus-outlined /></template>
新增
</a-button>
<xn-batch-button v-if="hasPerm('bizMeetingOrderListBatchDelete')" buttonName="批量删除" icon="DeleteOutlined"
    :selectedRowKeys="selectedRowKeys" @batchCallBack="deleteBatchBizSeal" />
</a-space>
</template> -->
                    <template #bodyCell="{ column, record, index }">
                        <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                        <template v-if="column.dataIndex === 'timePeriod'">
                            <a-tag v-if="record.timePeriod === 'AM'" color="#f50">上午</a-tag>
                            <a-tag v-if="record.timePeriod === 'PM'" color="#87d068">下午</a-tag>
                            <a-tag v-if="record.timePeriod === 'ALL'" color="#108ee9">全天</a-tag>
                        </template>
                        <template v-if="column.dataIndex === 'action'">
                            <a-space>
                                <a @click="formRef.onOpen(record)" v-if="hasPerm('bizMeetingOrderListEdit')">编辑</a>
                                <a-divider type="vertical"
                                    v-if="hasPerm(['bizMeetingOrderListEdit', 'bizMeetingOrderListDelete'], 'and')" />
                                <a-popconfirm title="确定要删除吗？" @confirm="deleteBizSeal(record)">
                                    <a-button type="link" danger size="small"
                                        v-if="hasPerm('bizMeetingOrderListDelete')">删除</a-button>
                                </a-popconfirm>
                            </a-space>
                        </template>
                    </template>
                </s-table>
            </a-tab-pane>
            <a-tab-pane key="2" tab="会议汇总">
                <a-row :gutter="24" style="margin-bottom: 16px">
                    <a-col :span="18">
                        <a-button type="primary" @click="prevWeek1">上一周</a-button>
                        <a-range-picker v-model:value="searchFormState1.weekRange" disabled />
                        <a-button type="primary" @click="nextWeek1">下一周</a-button>
                    </a-col>
                    <a-col :span="6">
                        <a-button type="primary" @click="tableRef1.refresh(true)">刷新</a-button>
                        <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    </a-col>
                </a-row>
                <s-table ref="tableRef1" :columns="columns1" :data="loadData1" bordered :row-key="(record) => record.id"
                    :tool-config="toolConfig">

                    <template #bodyCell="{ column, record, index }">
                        <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                        <template v-if="column.dataIndex === 'timePeriod'">
                            <a-tag v-if="record.timePeriod === 'AM'" color="#f50">上午</a-tag>
                            <a-tag v-if="record.timePeriod === 'PM'" color="#87d068">下午</a-tag>
                            <a-tag v-if="record.timePeriod === 'ALL'" color="#108ee9">全天</a-tag>
                        </template>
                    </template>
                </s-table>
            </a-tab-pane>
        </a-tabs>

    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="seal">
import { cloneDeep } from 'lodash-es'
import Form from './form.vue'
import bizMeetingOrderApi from '@/api/biz/bizMeetingOrderApi'
import dayjs from 'dayjs'
import { globalStore } from '@/store'
const store = globalStore()
const userInfo = computed(() => {
    return store.userInfo
})
console.log(userInfo.value)
const tableRef = ref()
const tableRef1 = ref()
const formRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const searchFormState = ref({})
const searchFormState1 = ref({})
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 80,
    },
    {
        title: '会议主题',
        dataIndex: 'meetingSubject',
        align: 'center'
    },
    {
        title: '会议室名称',
        dataIndex: 'rootName',
        align: 'center'
    },
    {
        title: '会议段',
        dataIndex: 'timePeriod',
        align: 'center'
    },
    {
        title: '会议开始时间',
        dataIndex: 'meetingStartTime',
        align: 'center'
    },
    {
        title: '会议结束时间',
        dataIndex: 'meetingEndTime',
        align: 'center'
    },
    {
        title: '参会人员',
        dataIndex: 'participants',
        align: 'center'
    }
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizMeetingOrderListEdit', 'bizMeetingOrderListDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '150px'
    })
}
const columns1 = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 80,
    },
    {
        title: '会议主题',
        dataIndex: 'meetingSubject',
        align: 'center'
    },
    {
        title: '会议室名称',
        dataIndex: 'rootName',
        align: 'center'
    },
    {
        title: '会议段',
        dataIndex: 'timePeriod',
        align: 'center'
    },
    {
        title: '会议开始时间',
        dataIndex: 'meetingStartTime',
        align: 'center'
    },
    {
        title: '会议结束时间',
        dataIndex: 'meetingEndTime',
        align: 'center'
    },
    {
        title: '参会人员',
        dataIndex: 'participants',
        align: 'center'
    }
]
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

onMounted(() => {
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
    searchFormState1.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
})
const loadData = (parameter) => {
    const searchParam = {
        type: 1,
        startMeetingTime: searchFormState.value.weekRange && searchFormState.value.weekRange.length > 0 ? searchFormState.value.weekRange[0] : dayjs().startOf('week'),
        endMeetingTime: searchFormState.value.weekRange && searchFormState.value.weekRange.length > 0 ? searchFormState.value.weekRange[1] : dayjs().endOf('week')
    }

    return bizMeetingOrderApi.bizMeetingRoomGetList(Object.assign(searchParam, parameter)).then((data) => {
        return data
    })
}

const loadData1 = (parameter) => {
    const searchParam = {
        startMeetingTime: searchFormState1.value.weekRange && searchFormState1.value.weekRange.length > 0 ? searchFormState1.value.weekRange[0] : dayjs().startOf('week'),
        endMeetingTime: searchFormState1.value.weekRange && searchFormState1.value.weekRange.length > 0 ? searchFormState1.value.weekRange[1] : dayjs().endOf('week')
    }

    return bizMeetingOrderApi.bizMeetingRoomGetList(Object.assign(searchParam, parameter)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizSeal = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizMeetingOrderApi.bizMeetingOrderDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}


// 切换上下一周
const prevWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    searchFormState.value.weekRange = [start, end];
    tableRef.value.refresh(true)
}

const nextWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState.value.weekRange = [start, end];
    tableRef.value.refresh(true)
}

// 切换上下一周
const prevWeek1 = () => {
    const date = dayjs(searchFormState1.value.weekRange[0])
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    searchFormState1.value.weekRange = [start, end];
    tableRef1.value.refresh(true)
}

const nextWeek1 = () => {
    const date = dayjs(searchFormState1.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState1.value.weekRange = [start, end];
    tableRef1.value.refresh(true)
}

</script>
