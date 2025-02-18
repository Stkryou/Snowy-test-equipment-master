<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="时间段(AM:上午 PM:下午 ALL:全天)" name="timePeriod">
                        <a-input v-model:value="searchFormState.timePeriod" placeholder="请输入时间段(AM:上午 PM:下午 ALL:全天)" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="会议主题" name="meetingSubject">
                        <a-input v-model:value="searchFormState.meetingSubject" placeholder="请输入会议主题" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="会议开始时间" name="meetingStartTime">
                        <a-range-picker v-model:value="searchFormState.meetingStartTime" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="会议结束时间" name="meetingEndTime">
                        <a-range-picker v-model:value="searchFormState.meetingEndTime" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <a @click="toggleAdvanced" style="margin-left: 8px">
                        {{ advanced ? '收起' : '展开' }}
                        <component :is="advanced ? 'up-outlined' : 'down-outlined'"/>
                    </a>
                </a-col>
            </a-row>
        </a-form>
        <s-table
            ref="tableRef"
            :columns="columns"
            :data="loadData"
            :alert="options.alert.show"
            bordered
            :row-key="(record) => record.id"
            :tool-config="toolConfig"
            :row-selection="options.rowSelection"
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizMeetingOrderAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizMeetingOrderBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizMeetingOrder"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizMeetingOrderEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizMeetingOrderEdit', 'bizMeetingOrderDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizMeetingOrder(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizMeetingOrderDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="meetingorder">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizMeetingOrderApi from '@/api/biz/bizMeetingOrderApi'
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
    const columns = [
        {
            title: '会议室ID',
            dataIndex: 'roomId'
        },
        {
            title: '时间段(AM:上午 PM:下午 ALL:全天)',
            dataIndex: 'timePeriod'
        },
        {
            title: '会议主题',
            dataIndex: 'meetingSubject'
        },
        {
            title: '会议内容',
            dataIndex: 'meetingContent'
        },
        {
            title: '会议开始时间',
            dataIndex: 'meetingStartTime'
        },
        {
            title: '会议结束时间',
            dataIndex: 'meetingEndTime'
        },
        {
            title: '是否进行通知(0:不通知 1:通知)',
            dataIndex: 'inform'
        },
        {
            title: '通知内容',
            dataIndex: 'informContent'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizMeetingOrderEdit', 'bizMeetingOrderDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '150px'
        })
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
</script>
