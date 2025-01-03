<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur" labelWidth="auto">
            <uni-forms-item label="状态" name="repairStatus" :required="false" :rules="[{ required: false, errorMessage: '请输入状态' }]">
            	<uni-easyinput v-model="formData.repairStatus" placeholder="请输入状态"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="维修优先级" name="repair priority" :required="false" :rules="[{ required: false, errorMessage: '请输入维修优先级' }]">
            	<uni-easyinput v-model="formData.repair priority" placeholder="请输入维修优先级"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="报修人" name="repairPersionId" :required="false" :rules="[{ required: false, errorMessage: '请输入报修人' }]">
            	<uni-easyinput v-model="formData.repairPersionId" placeholder="请输入报修人"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="手机号" name="phoneNumber" :required="false" :rules="[{ required: false, errorMessage: '请输入手机号' }]">
            	<uni-easyinput v-model="formData.phoneNumber" placeholder="请输入手机号"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="约定时间" name="appointeTime" :required="false" :rules="[{ required: false, errorMessage: '请选择约定时间' }]">
                <uni-datetime-picker type=date v-model="formData.appointeTime" > </uni-datetime-picker>
            </uni-forms-item>
            <uni-forms-item label="维修类型" name="repairType" :required="false" :rules="[{ required: false, errorMessage: '请输入维修类型' }]">
            	<uni-easyinput v-model="formData.repairType" placeholder="请输入维修类型"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="问题描述" name="breakDownDescription" :required="false" :rules="[{ required: false, errorMessage: '请输入问题描述' }]">
            	<uni-easyinput v-model="formData.breakDownDescription" placeholder="请输入问题描述"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="扩展信息" name="extJson" :required="false" :rules="[{ required: false, errorMessage: '请输入扩展信息' }]">
            	<uni-easyinput v-model="formData.extJson" placeholder="请输入扩展信息"></uni-easyinput>
            </uni-forms-item>
        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizEquipmentRepairForm">
    import { onLoad } from "@dcloudio/uni-app"
    import bizEquipmentRepairApi from '@/api/equipment/biz-equipment-repair-api'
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
        bizEquipmentRepairApi.bizEquipmentRepairDetail({
            id: option.id
        }).then(data => {
            formData.value = data
        })
    })
    const submit = () => {
        const submit = () => {
            formRef.value.validate().then(res => {
                bizEquipmentRepairApi.bizEquipmentRepairSubmitForm(formData.value, !formData.value.id).then(data => {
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
