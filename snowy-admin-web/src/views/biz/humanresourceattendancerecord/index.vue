<template>
    <a-card :bordered="false">
        <!-- 查询表单 -->
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="厂区" name="factory">
                        <a-select v-model:value="searchFormState.factory" :options="factoryOptions" placeholder="请选择厂区" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="姓名" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入姓名" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="考勤月份" name="month">
                        <a-date-picker v-model:value="searchFormState.month" picker="month" style="width: 130px" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <a-button style="margin-left: 8px" type="dashed" @click="showSingleDayModal = true">单日考勤明细</a-button>
                    <a-button style="margin-left: 8px" type="dashed" @click="showPersonalModal = true">个人月度统计</a-button>
                </a-col>
            </a-row>
        </a-form>
        <!-- 按厂区分组表格 -->
        <a-tabs v-model:activeKey="activeFactory">
            <a-tab-pane v-for="f in factoryGroup" :key="f.factory" :tab="f.factory">
                <s-table
                    ref="tableRef"
                    :columns="columns"
                    :data="() => loadData({ factory: f.factory })"
                    :alert="options.alert.show"
                    bordered
                    :row-key="(record) => record.id"
                    :tool-config="toolConfig"
                    :row-selection="options.rowSelection"
                >
                    <template #operator>
                        <a-space>
                            <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('humanresourceAttendanceRecordAdd')">
                                <template #icon><plus-outlined /></template>
                                新增
                            </a-button>
                            <xn-batch-button
                                v-if="hasPerm('humanresourceAttendanceRecordBatchDelete')"
                                buttonName="批量删除"
                                icon="DeleteOutlined"
                                :selectedRowKeys="selectedRowKeys"
                                @batchCallBack="deleteBatchHumanresourceAttendanceRecord"
                            />
                        </a-space>
                    </template>
                    <template #bodyCell="{ column, record }">
                        <template v-if="column.dataIndex === 'action'">
                            <a-space>
                                <a @click="formRef.onOpen(record)" v-if="hasPerm('humanresourceAttendanceRecordEdit')">编辑</a>
                                <a-divider type="vertical" v-if="hasPerm(['humanresourceAttendanceRecordEdit', 'humanresourceAttendanceRecordDelete'], 'and')" />
                                <a-popconfirm title="确定要删除吗？" @confirm="deleteHumanresourceAttendanceRecord(record)">
                                    <a-button type="link" danger size="small" v-if="hasPerm('humanresourceAttendanceRecordDelete')">删除</a-button>
                                </a-popconfirm>
                            </a-space>
                        </template>
                        <template v-else-if="column.dataIndex === 'lateCount' && record.lateCount > 0">
                            <a-button type="link" @click="showLateDetail(record)">迟到明细</a-button>
                        </template>
                    </template>
                </s-table>
            </a-tab-pane>
        </a-tabs>
        <!-- 单日考勤分布饼图和明细弹窗 -->
        <a-modal v-model:open="showSingleDayModal" title="单日考勤分布及明细" width="900px" footer={null} @open="onSingleDayModalOpen">
            <div style="margin-bottom: 12px;">
                <a-date-picker v-model:value="singleDay" style="width: 180px;" placeholder="请选择日期" @change="fetchSingleDayDetails" />
                <a-button style="margin-left: 8px;" type="primary" @click="fetchSingleDayDetails">查询</a-button>
            </div>
            <div style="display: flex;">
                <div style="width: 350px; height: 300px;">
                    <AttendancePie :data="singleDayPieData" />
                </div>
                <a-table
                    :columns="todayColumns"
                    :data-source="singleDayDetails"
                    row-key="id"
                    size="small"
                    :pagination="false"
                    style="flex:1;margin-left:12px;"
                >
                    <template #bodyCell="{ column, record }">
                        <template v-if="column.dataIndex === 'status'">
                            <a-tag v-if="record.status==='迟到'" color="red">迟到</a-tag>
                            <a-tag v-else-if="record.status==='早退'" color="orange">早退</a-tag>
                            <a-tag v-else-if="record.status==='缺勤'" color="magenta">缺勤</a-tag>
                            <a-tag v-else-if="record.status==='请假'" color="blue">请假</a-tag>
                            <a-tag v-else-if="record.status==='休假'" color="green">休假</a-tag>
                            <a-tag v-else>正常</a-tag>
                        </template>
                    </template>
                </a-table>
            </div>
        </a-modal>
        <!-- 个人月度统计弹窗 -->
        <a-modal v-model:open="showPersonalModal" title="个人月度考勤统计" width="800px" footer={null} @open="onPersonalModalOpen">
            <div style="margin-bottom: 12px;">
                <a-date-picker v-model:value="personalMonth" picker="month" style="width: 180px;" placeholder="请选择月份" @change="fetchPersonalDetails"/>
                <a-button style="margin-left: 8px;" type="primary" @click="fetchPersonalDetails">查询</a-button>
            </div>
            <a-table
                :columns="personalColumns"
                :data-source="personalDetails"
                :pagination="false"
                row-key="id"
            />
        </a-modal>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="humanresourceattendancerecord">
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import { ref, computed } from 'vue'
import Form from './form.vue'
import AttendancePie from './attendancepie.vue'
import humanresourceAttendanceRecordApi from '@/api/biz/humanresourceAttendanceRecordApi'

// 查询表单和工厂选项
const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const factoryOptions = [
    { label: 'A厂', value: 'A厂' },
    { label: 'B厂', value: 'B厂' },
    { label: 'C厂', value: 'C厂' }
]
// 当前工厂tab
const activeFactory = ref(factoryOptions[0]?.value)
const showSingleDayModal = ref(false)
const showPersonalModal = ref(false)
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
// 表格字段
const columns = [
    { title: '姓名', dataIndex: 'name', align: 'center' },
    { title: '岗位', dataIndex: 'position', align: 'center' },
    { title: '打卡时间', dataIndex: 'punchTime', align: 'center' },
    { title: '考勤区域', dataIndex: 'attendanceArea', align: 'center' },
    { title: '部门名称', dataIndex: 'departmentName', align: 'center' },
    { title: '考勤时段', dataIndex: 'attendancePeriod', align: 'center' },
    { title: '打卡次数', dataIndex: 'punchCount', align: 'center' },
    { title: '应出勤天数', dataIndex: 'shouldAttendanceDays', align: 'center' },
    { title: '实际出勤天数', dataIndex: 'actualAttendanceDays', align: 'center' },
    { title: '应签次数', dataIndex: 'shouldSignCount', align: 'center' },
    { title: '实签次数', dataIndex: 'actualSignCount', align: 'center' },
    { title: '欠签次数', dataIndex: 'missingSignCount', align: 'center' },
    { title: '迟到次数', dataIndex: 'lateCount', align: 'center' },
    { title: '早退次数', dataIndex: 'leaveEarlyCount', align: 'center' },
    { title: '旷工时间（天）', dataIndex: 'absentDays', align: 'center' },
    { title: '请假时间（天）', dataIndex: 'leaveDays', align: 'center' },
    { title: '加班时间（天）', dataIndex: 'overtimeDays', align: 'center' },
]
if (hasPerm(['humanresourceAttendanceRecordEdit', 'humanresourceAttendanceRecordDelete'])) {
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
// 分厂区分组
const factoryGroup = computed(() => {
    // 假设 loadData 拿到所有数据后分组（这里用后端分页建议直接请求当前厂区数据即可）
    return factoryOptions.map(opt => ({
        factory: opt.value,
        data: [] // 这里实际应填loadData({ factory: opt.value })返回的数据
    }))
})

// 数据加载
const loadData = (parameter) => {
    const searchFormParam = cloneDeep({ ...searchFormState.value, ...parameter })
    if (searchFormParam) tool.trim(searchFormParam)
    return humanresourceAttendanceRecordApi.humanresourceAttendanceRecordPage(searchFormParam).then((data) => data)
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteHumanresourceAttendanceRecord = (record) => {
    let params = [{ id: record.id }]
    humanresourceAttendanceRecordApi.humanresourceAttendanceRecordDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchHumanresourceAttendanceRecord = (params) => {
    humanresourceAttendanceRecordApi.humanresourceAttendanceRecordDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
// 迟到明细
const showLateDetail = (record) => {
    // 这里你可以弹出modal或者message，展示该员工迟到明细
    // 例如：message.info(`${record.name} 迟到明细：${record.lateDetail}`)
}

// 单日考勤明细和饼图数据
const todayColumns = [
    { title: '姓名', dataIndex: 'name', align: 'center' },
    { title: '岗位', dataIndex: 'position', align: 'center' },
    { title: '部门', dataIndex: 'departmentName', align: 'center' },
    { title: '打卡时间', dataIndex: 'punchTime', align: 'center' },
    { title: '状态', dataIndex: 'status', align: 'center' },
    { title: '备注', dataIndex: 'remark', align: 'center' }
]

// 新增：单日选择
const singleDay = ref() // 选择的日期
const singleDayDetails = ref([])
// 实际应由后端返回
const defaultSingleDayDetails = [
    { id: 1, name: '张三', position: '操作工', departmentName: '生产部', punchTime: '2025-06-05 08:02', status: '迟到', remark: '迟到2分钟' },
    { id: 2, name: '李四', position: '质检员', departmentName: '质检部', punchTime: '2025-06-05 07:59', status: '正常', remark: '' },
    { id: 3, name: '王五', position: '仓库员', departmentName: '仓储部', punchTime: '2025-06-05 08:30', status: '早退', remark: '早退10分钟' }
]
// 打开弹窗时默认当天
function onSingleDayModalOpen() {
    if (!singleDay.value) {
        singleDay.value = new Date()
    }
    fetchSingleDayDetails()
}
function fetchSingleDayDetails() {
    // 实际应向后端发请求获取选中日期的考勤明细，示例为静态数据
    // 调用API：humanresourceAttendanceRecordApi.getAttendanceByDay(singleDay.value)
    singleDayDetails.value = defaultSingleDayDetails // TODO: 替换为实际接口
}
const singleDayPieData = computed(() => {
    const statusCount = { '正常': 0, '迟到': 0, '早退': 0, '缺勤': 0, '请假': 0, '休假': 0 }
    singleDayDetails.value.forEach(d => statusCount[d.status] = (statusCount[d.status] || 0) + 1)
    return Object.entries(statusCount).filter(([k, v]) => v > 0).map(([type, value]) => ({ type, value }))
})

// 个人月度统计
const personalColumns = [
    { title: '姓名', dataIndex: 'name', align: 'center' },
    { title: '迟到天数', dataIndex: 'lateCount', align: 'center' },
    { title: '实际出勤天数', dataIndex: 'actualAttendanceDays', align: 'center' },
    { title: '请假天数', dataIndex: 'leaveDays', align: 'center' },
    { title: '旷工天数', dataIndex: 'absentDays', align: 'center' },
    { title: '加班天数', dataIndex: 'overtimeDays', align: 'center' }
]
// 新增：月份选择
const personalMonth = ref()
const personalDetails = ref([])
// 实际应由后端返回
const defaultPersonalDetails = [
    { id: 1, name: '张三', lateCount: 1, actualAttendanceDays: 20, leaveDays: 1, absentDays: 0, overtimeDays: 2 },
    { id: 2, name: '李四', lateCount: 0, actualAttendanceDays: 21, leaveDays: 0, absentDays: 0, overtimeDays: 1 }
]
function onPersonalModalOpen() {
    if (!personalMonth.value) {
        personalMonth.value = new Date()
    }
    fetchPersonalDetails()
}
function fetchPersonalDetails() {
    // 实际应向后端发请求获取选中月份的统计，示例为静态数据
    // 调用API：humanresourceAttendanceRecordApi.getPersonalAttendanceByMonth(personalMonth.value)
    personalDetails.value = defaultPersonalDetails // TODO: 替换为实际接口
}
</script>
