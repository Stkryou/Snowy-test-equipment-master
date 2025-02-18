<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="会议室名称" name="mtName">
                        <a-input v-model:value="searchFormState.mtName" placeholder="请输入会议室名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizMeetingRoomAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizMeetingRoomBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizMeetingRoom"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,text}">
                <template v-if="column.dataIndex ==='mtStatus'">
                    <a-tag :color="text === 1 ? '#f50' :'#87d068'">{{text ? '已启用' :'已禁用'}}</a-tag>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizMeetingRoomEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizMeetingRoomEdit', 'bizMeetingRoomDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizMeetingRoom(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizMeetingRoomDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="meetingroom">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizMeetingRoomApi from '@/api/biz/bizMeetingRoomApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '会议室名称',
            dataIndex: 'mtName',
            align: 'center',
        },
        {
            title: '会议室容纳人数',
            dataIndex: 'mtPeoplenum',
            align: 'center',
        },
        {
            title: '会议室地址',
            dataIndex: 'mtAddress',
            align: 'center',
        },
        {
            title: '会议室设备',
            dataIndex: 'mtFacility',
            align: 'center',
        },
        {
            title: '会议室描述',
            dataIndex: 'mtDes',
            align: 'center',
        },
        {
            title: '会议室状态',
            dataIndex: 'mtStatus',
            align: 'center',
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizMeetingRoomEdit', 'bizMeetingRoomDelete'])) {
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
        return bizMeetingRoomApi.bizMeetingRoomPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizMeetingRoom = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizMeetingRoomApi.bizMeetingRoomDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizMeetingRoom = (params) => {
        bizMeetingRoomApi.bizMeetingRoomDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
    // 开关状态切换
    const handleSwitchChange = (e, record) => {
        console.log(e, record)
        record.mtStatus = e
    }
</script>
