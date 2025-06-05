<template>
    <xn-form-container
        :title="formData.id ? '编辑人事管理-考勤记录表' : '增加人事管理-考勤记录表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="厂区：" name="factory">
                        <a-input v-model:value="formData.factory" placeholder="请输入厂区" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="姓名：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入姓名" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="人员编号：" name="personnelNo">
                        <a-input v-model:value="formData.personnelNo" placeholder="请输入人员编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="岗位：" name="position">
                        <a-input v-model:value="formData.position" placeholder="请输入岗位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="部门：" name="department">
                        <a-input v-model:value="formData.department" placeholder="请输入部门" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="打卡时间：" name="punchTime">
                        <a-date-picker v-model:value="formData.punchTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择打卡时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="考勤区域：" name="attendanceArea">
                        <a-input v-model:value="formData.attendanceArea" placeholder="请输入考勤区域" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="部门名称：" name="departmentName">
                        <a-input v-model:value="formData.departmentName" placeholder="请输入部门名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="考勤计算时间：" name="attendanceCalcTime">
                        <a-date-picker v-model:value="formData.attendanceCalcTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择考勤计算时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="年假时长规则：" name="annualLeaveRule">
                        <a-input v-model:value="formData.annualLeaveRule" placeholder="请输入年假时长规则" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="考勤时段：" name="attendancePeriod">
                        <a-input v-model:value="formData.attendancePeriod" placeholder="请输入考勤时段" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="打卡次数：" name="punchCount">
                        <a-input v-model:value="formData.punchCount" placeholder="请输入打卡次数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="假种名称：" name="leaveTypeName">
                        <a-input v-model:value="formData.leaveTypeName" placeholder="请输入假种名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应出勤天数：" name="shouldAttendanceDays">
                        <a-input v-model:value="formData.shouldAttendanceDays" placeholder="请输入应出勤天数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实际出勤天数：" name="actualAttendanceDays">
                        <a-input v-model:value="formData.actualAttendanceDays" placeholder="请输入实际出勤天数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="应签次数：" name="shouldSignCount">
                        <a-input v-model:value="formData.shouldSignCount" placeholder="请输入应签次数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实签次数：" name="actualSignCount">
                        <a-input v-model:value="formData.actualSignCount" placeholder="请输入实签次数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="欠签次数：" name="missingSignCount">
                        <a-input v-model:value="formData.missingSignCount" placeholder="请输入欠签次数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="未签到时间：" name="missSignTime">
                        <a-input v-model:value="formData.missSignTime" placeholder="请输入未签到时间" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="迟到次数：" name="lateCount">
                        <a-input v-model:value="formData.lateCount" placeholder="请输入迟到次数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="早退次数：" name="leaveEarlyCount">
                        <a-input v-model:value="formData.leaveEarlyCount" placeholder="请输入早退次数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="旷工时间（天）：" name="absentDays">
                        <a-input v-model:value="formData.absentDays" placeholder="请输入旷工时间（天）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="请假时间（天）：" name="leaveDays">
                        <a-input v-model:value="formData.leaveDays" placeholder="请输入请假时间（天）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="加班时间（天）：" name="overtimeDays">
                        <a-input v-model:value="formData.overtimeDays" placeholder="请输入加班时间（天）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="考勤日期：" name="attendanceDate">
                        <a-date-picker v-model:value="formData.attendanceDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择考勤日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="状态(正常|迟到|早退|缺勤|请假|休假)：" name="status">
                        <a-input v-model:value="formData.status" placeholder="请输入状态(正常|迟到|早退|缺勤|请假|休假)" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="humanresourceAttendanceRecordForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import humanresourceAttendanceRecordApi from '@/api/biz/humanresourceAttendanceRecordApi'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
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
            humanresourceAttendanceRecordApi
                .humanresourceAttendanceRecordSubmitForm(formDataParam, formDataParam.id)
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
