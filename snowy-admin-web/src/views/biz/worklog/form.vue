<template>
    <xn-form-container :title="formData.id ? '编辑工作日志' : '增加工作日志'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">

        <a-row :gutter="24" style="margin-bottom: 16px">
            <a-col :span="18">
                <a-button type="primary" @click="prevWeek">上一周</a-button>
                <a-range-picker v-model:value="searchFormState.weekRange" />
                <a-button type="primary" @click="nextWeek">下一周</a-button>
            </a-col>
            <a-col :span="6">
                <a-button type="primary" @click="()=>console.log(searchFormState.weekRange)">刷新</a-button>
                <a-button style="margin: 0 8px">重置</a-button>
            </a-col>
        </a-row>

        <a-table :columns="column" :dataSource="workData" bordered :pagination="false">
            
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'time'">
                    <span>{{ record[column.dataIndex] }}</span><br />
                    <span>{{ record.week }}</span>
                </template>
                <template v-if="column.dataIndex === 'AM'">
                    <a-input v-model:value="record[column.dataIndex]" placeholder="请输入上午日志" allow-clear />
                </template>
                <template v-if="column.dataIndex === 'PM'">
                    <a-input v-model:value="record[column.dataIndex]" placeholder="请输入下午日志" allow-clear />
                </template>
            </template>
        </a-table>
        <!-- <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="工作时间：" name="workTime">
                <a-date-picker v-model:value="formData.workTime" value-format="YYYY-MM-DD HH:mm:ss" show-time
                    placeholder="请选择工作时间" style="width: 100%" />
            </a-form-item>
            <a-form-item label="工作内容：" name="workContent">
                <a-input v-model:value="formData.workContent" placeholder="请输入工作内容" allow-clear />
            </a-form-item>
            <a-form-item label="当天时间段(AM:上午 PM:下午)：" name="dayType">
                <a-input v-model:value="formData.dayType" placeholder="请输入当天时间段(AM:上午 PM:下午)" allow-clear />
            </a-form-item>
            <a-form-item label="星期：" name="week">
                <a-input v-model:value="formData.week" placeholder="请输入星期" allow-clear />
            </a-form-item>
            <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item>
        </a-form> -->
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizWorkLogForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizWorkLogApi from '@/api/biz/bizWorkLogApi'
import moment from 'moment'
import dayjs from 'dayjs'

// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const searchFormState = ref({})
const searchFormRef = ref()
const workData = ref([])
// 切换上下一周
const prevWeek = ()=>{
    const date = dayjs(searchFormState.value.weekRange[0])
    console.log(date,'data')
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    console.log(start,end,'eee')
    searchFormState.value.weekRange = [start,end];
    formatData();
}

const nextWeek = ()=>{
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState.value.weekRange = [start,end];
    formatData();
}





// 表格数据
const column = [
    {
        title: '时间',
        dataIndex: 'time',
        align: 'center'
    },
    {
        title: '上午日志',
        dataIndex: 'AM',
        align: 'center'
    },
    {
        title: '下午日志',
        dataIndex: 'PM',
        align: 'center'
    }
]
const formatData = () => {
    // / 通过dyajs 计算2个日期相差的天数
    const days = dayjs(searchFormState.value.weekRange[1]).diff(dayjs(searchFormState.value.weekRange[0]), 'day');
    workData.value = [];
    for(let i=0;i<=days;i++){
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
        // workData.value.push({
        //     time: time,
        //     AM: '',
        //     PM: ''
        // })

    }
}
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    // 获取当前周的起始时间（周一）
    // const today = moment();
    // const start = today.clone().startOf('week'); // 获取当前周的起始时间（周一）并返回Date对象
    // const end = today.clone().endOf('week'); // 获取当前周的结束时间（周日）并返回Date对象
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start,end]; // 默认情况下，周一为每周的第一天
    
    formatData()
    


    
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)


    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizWorkLogApi
            .bizWorkLogSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
