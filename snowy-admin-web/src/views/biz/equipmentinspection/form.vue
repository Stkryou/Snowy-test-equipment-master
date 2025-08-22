<template>
    <xn-form-container :title="formData.id ? '编辑巡检计划' : '增加巡检计划'" :width="800" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <!-- <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划编号" name="scheduleNumber">
                        <a-input v-model:value="formData.scheduleNumber" placeholder="自动生成计划编号" disabled />
                    </a-form-item>
                </a-col>
            </a-row> -->
            <a-row :gutter="24">
                <a-col :span="24">

                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划名称：" name="scheduleName" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <a-input v-model:value="formData.scheduleName" placeholder="请输入计划名称" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划类型：" name="scheduleType" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <!-- <a-input v-model:value="formData.scheduleType" placeholder="请输入计划类型" allow-clear /> -->
                        <a-select v-model:value="formData.scheduleType" placeholder="请选择计划类型">
                            <a-select-option :value="0">巡检</a-select-option>
                            <a-select-option :value="1">点检</a-select-option>
                            <!-- <a-select-option :value="2">保养</a-select-option> -->
                        </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="计划状态：" name="status" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <!-- <a-input v-model:value="formData.status" placeholder="请输入状态" allow-clear /> -->
                        <a-switch v-model:checked="formData.status" />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="巡检班组：" name="inspectionClass" :labelCol="{ span: 3 }"
                        :wrapperCol="{ span: 21 }">
                        <!-- <a-input v-model:value="formData.inspectionClass" placeholder="请输入巡检班组" allow-clear /> -->
                        <a-select v-model:value="formData.inspectionClass" placeholder="请选择巡检班组">
                            <a-select-option v-for="item in equipmentClassList" :key="item.id" :value="item.id">{{
                                item.className }}</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="执行周期：" name="executionCycle" :labelCol="{ span: 3 }" :wrapperCol="{ span: 21 }">
                        <a-input v-model:value="formData.executionCycle" placeholder="请输入执行周期(天)" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="24">
                    <a-form-item label="截止时间：" name="scheduleDeadline" :labelCol="{ span: 3 }"
                        :wrapperCol="{ span: 21 }">
                        <!-- <a-input v-model:value="formData.scheduleDeadline" placeholder="请输入计划截止时间" allow-clear /> -->
                        <a-date-picker style="width: 100%" v-model:value="formData.scheduleDeadline"
                            format="YYYY-MM-DD" />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <a-table :columns="columns" :data-source="data" bordered :scroll="{ x: 800 }">
            <template #bodyCell="{ column, text, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a @click="data.splice(index, 1)">删除</a>
                </template>
            </template>
            <template #title>
                <div class="flex-x">
                    <div class="font18">巡检点设置</div>
                    <div @click="formPatorRef.onOpen()">添加</div>
                </div>
            </template>
        </a-table>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <FormPatrol ref="formPatorRef" @successful="onSuccessful" />
</template>

<script setup name="bizEquipmentInspectionForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentInspectionScheduleApi from '@/api/biz/bizEquipmentInspectionScheduleApi'
import bizEquipmentClassApi from '@/api/biz/bizEquipmentClassApi'
import FormPatrol from './formPatrol.vue'
import { message } from 'ant-design-vue'
import dayjs from 'dayjs'
// import  {formatDate} from '@/utils/format'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const formPatorRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        formData.value.status = recordData.status === 1 ? true : false
        data.value = formData.value.pointList || [];
        formData.value.scheduleDeadline = recordData.scheduleDeadline ? dayjs(recordData.scheduleDeadline) : ''
        console.log(formData.value.scheduleDeadline, 'sss')
    }
    getEquipmentClassList()
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
    data.value = []
}
// 默认要校验的
const formRules = {
    scheduleName: [{ required: true, message: '请输入计划名称', trigger: 'blur' }],
    scheduleType: [{ required: true, message: '请选择计划类型', trigger: 'blur' }],
    status: [{ required: true, message: '请选择计划状态', trigger: 'blur' }],
    inspectionClass: [{ required: true, message: '请选择巡检班组', trigger: 'blur' }],
    executionCycle: [{ required: true, message: '请输入执行周期', trigger: 'blur' }]
}
// 班组列表
const equipmentClassList = ref([])
// 获取班组列表
const getEquipmentClassList = () => {
    let data = {
        classType: '0,1'
    }
    bizEquipmentClassApi.bizEquipmentClassList(data).then(res => {
        console.log(res)
        equipmentClassList.value = res
    })
}
const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: 80,
    },
    {
        title: '巡检点编码',
        dataIndex: 'patrolInspectionPointNumber',
        width:120,
        align: 'center',
    },
    {
        title: '巡检点名称',
        dataIndex: 'patrolInspectionPointName',
        align: 'center',
    },
    {
        title: '操作',
        dataIndex: 'action',
        align: 'center',
    },
];
const data = ref([])
const onSuccessful = (res, arr) => {
    console.log(res)
    let arrData = []
    arrData = [...data.value, ...arr]

    // 过滤数组重复元素，通过id判断
    let newArr = arrData.filter((item, index) => {
        return arrData.findIndex(i => i.id === item.id) === index
    })
    data.value = newArr

}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        formDataParam.status = formDataParam.status ? 1 : 0

        formDataParam.scheduleDeadline = dayjs(formDataParam.scheduleDeadline).format('YYYY-MM-DD HH:ss:mm')
        console.log(formDataParam)
        if (data.value.length) {
            formDataParam.pointIdList = []
            data.value.forEach(item => {
                formDataParam.pointIdList.push(item.id)
            })
            bizEquipmentInspectionScheduleApi
                .bizEquipmentInspectionScheduleSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        } else {
            message.error('巡检点信息不能为空')
            submitLoading.value = false
        }

    })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
<style lang="less" scoped>
.flex-x {
    display: flex;
    justify-content: space-between;
    align-items: center;
}
</style>
