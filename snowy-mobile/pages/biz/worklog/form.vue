<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur" labelWidth="auto">
            <uni-forms-item label="工作时间" name="workTime" :required="false" :rules="[{ required: false, errorMessage: '请选择工作时间' }]">
                <uni-datetime-picker type=date v-model="formData.workTime" > </uni-datetime-picker>
            </uni-forms-item>
            <uni-forms-item label="工作内容" name="workContent" :required="false" :rules="[{ required: false, errorMessage: '请输入工作内容' }]">
            	<uni-easyinput v-model="formData.workContent" placeholder="请输入工作内容"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="当天时间段(AM:上午 PM:下午)" name="dayType" :required="false" :rules="[{ required: false, errorMessage: '请输入当天时间段(AM:上午 PM:下午)' }]">
            	<uni-easyinput v-model="formData.dayType" placeholder="请输入当天时间段(AM:上午 PM:下午)"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="星期" name="week" :required="false" :rules="[{ required: false, errorMessage: '请输入星期' }]">
            	<uni-easyinput v-model="formData.week" placeholder="请输入星期"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="扩展信息" name="extJson" :required="false" :rules="[{ required: false, errorMessage: '请输入扩展信息' }]">
            	<uni-easyinput v-model="formData.extJson" placeholder="请输入扩展信息"></uni-easyinput>
            </uni-forms-item>
        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizWorkLogForm">
    import { onLoad } from "@dcloudio/uni-app"
    import bizWorkLogApi from '@/api/biz/biz-work-log-api'
    import { reactive, ref, getCurrentInstance } from "vue"
    import CallbackState from "@/enum/callback-state"

    const { proxy } = getCurrentInstance()
    const formRef = ref()
    const formData = ref({})
    // 常用正则规则大全：https://any86.github.io/any-rule/
    // 去pages/biz/user/form.vue中寻找示例
    const rules = reactive({
    })
    onLoad((option) => {
        if(!option.id){
            return
        }
        bizWorkLogApi.bizWorkLogDetail({
            id: option.id
        }).then(data => {
            formData.value = data
        })
    })
    const submit = () => {
        const submit = () => {
            formRef.value.validate().then(res => {
                bizWorkLogApi.bizWorkLogSubmitForm(formData.value, !formData.value.id).then(data => {
                    uni.$emit('formBack', {
                        data: data
                    })
                    uni.navigateBack({
                        delta: 1
                    })
                })
            })
        }
    }
</script>
<style lang="scss" scoped>
</style>
