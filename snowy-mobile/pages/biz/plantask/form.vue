<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="计划年月" name="planTime" required
                :rules="[{ required: true, errorMessage: '请选择计划年月' }]">
                <uni-datetime-picker type=date v-model="formData.planTime"> </uni-datetime-picker>
            </uni-forms-item>
            <uni-forms-item label="计划类型" name="planType" required
                :rules="[{ required: true, errorMessage: '请输入计划类型' }]">

                <snowy-sel-picker v-model="formData.planType" @getOptData="getPlanTypeList"
                    placeholder="请输入计划类型"></snowy-sel-picker>
            </uni-forms-item>
            <uni-forms-item label="计划内容" name="planContent" required
                :rules="[{ required: true, errorMessage: '请输入计划内容' }]">
                <uni-easyinput v-model="formData.planContent" type=textarea placeholder="请输入计划内容"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="总结" name="sumUp" :required="false"
                :rules="[{ required: false, errorMessage: '请输入总结' }]">
                <uni-easyinput v-model="formData.sumUp" type=textarea placeholder="请输入总结"></uni-easyinput>
            </uni-forms-item>

        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizPlanTaskForm">
import { onLoad } from "@dcloudio/uni-app"
import dayjs from "dayjs"
import bizPlanTaskApi from '@/api/biz/biz-plan-task-api'
import { reactive, ref, getCurrentInstance } from "vue"
import CallbackState from "@/enum/callback-state"
const options = [
    {
        key: '个人周计划',
        label: '个人周计划'
    },
    {
        key: '个人月计划',
        label: '个人月计划'
    },
    {
        key: '小组周计划',
        label: '小组周计划'
    },
    {
        key: '小组月计划',
        label: '小组月计划'
    },
    {
        key: '部门周计划',
        label: '部门周计划'
    },
    {
        key: '部门月计划',
        label: '部门月计划'
    },
    {
        key: '公司年计划',
        label: '公司年计划'
    },
]
const getPlanTypeList = (param, callback) => callback({ state: CallbackState.SUCCESS, data: options })

const formRef = ref()
const formData = ref({})
// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({
})
onLoad((option) => {
    if (!option.id) {
        return
    }
    bizPlanTaskApi.bizPlanTaskDetail({
        id: option.id
    }).then(data => {
        formData.value = data
    })
})
const submit = () => {
    formRef.value.validate().then(res => {
        formData.value.planTime = dayjs(formData.value.planTime).format('YYYY-MM-DD HH:mm:ss')
        bizPlanTaskApi.bizPlanTaskSubmitForm(formData.value, !formData.value.id).then(data => {
            uni.$emit('formBack', {
                data: data
            })
            uni.navigateBack({
                delta: 1
            })
        })
    })
}
</script>
<style lang="scss" scoped></style>
