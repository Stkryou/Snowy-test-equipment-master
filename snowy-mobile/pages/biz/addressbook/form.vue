<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="姓名" name="name" required :rules="[{ required: true, errorMessage: '请输入姓名' }]">
                <uni-easyinput v-model="formData.name" placeholder="请输入姓名"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="性别" name="sex" required :rules="[{ required: true, errorMessage: '请选择性别' }]">
                <uni-data-checkbox v-model="formData.sex" :localdata="genderOptions" />
            </uni-forms-item>
            <uni-forms-item label="地址" name="address">
                <uni-easyinput v-model="formData.address" placeholder="请输入地址"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="电话" name="phone">
                <uni-easyinput v-model="formData.phone" placeholder="请输入电话"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="手机号" name="mobilePhone">
                <uni-easyinput v-model="formData.mobilePhone" placeholder="请输入手机号"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="职位" name="position">
                <uni-easyinput v-model="formData.position" placeholder="请输入职位"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="工作单位" name="org">
                <uni-easyinput v-model="formData.org" placeholder="请输入工作单位"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="身份证号" name="idCard">
                <uni-easyinput v-model="formData.idCard" placeholder="请输入身份证号"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="备注" name="remark">
                <uni-easyinput v-model="formData.remark" placeholder="请输入备注"></uni-easyinput>
            </uni-forms-item>
        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizAddressBookForm">
import { onLoad } from "@dcloudio/uni-app"
import bizAddressBookApi from '@/api/biz/biz-address-book-api'
import { reactive, ref, getCurrentInstance } from "vue"
// 性别
const genderOptions = [{ "value": 0, "text": "男" }, { "value": 1, "text": "女" }]
const formRef = ref()
const formData = ref({})
// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({
    mobilePhone: {
        rules: [{
            pattern: /^(13[0-9]|14[579]|15[0-3,5-9]|16[6]|17[0135678]|18[0-9]|19[89])\d{8}$/,
            errorMessage: '请填写符合要求的11位手机号',
            required: false,
        }]
    },

    idCard: {
        rules: [{
            pattern:
                /(^\d{8}(0\d|10|11|12)([0-2]\d|30|31)\d{3}$)|(^\d{6}(18|19|20)\d{2}(0[1-9]|10|11|12)([0-2]\d|30|31)\d{3}(\d|X|x)$)/,
            errorMessage: '请填写符合要求的身份证号',
            required: false,
        }]
    },

})
onLoad((option) => {
    if (!option.id) {
        return
    }
    bizAddressBookApi.bizAddressBookDetail({
        id: option.id
    }).then(data => {
        formData.value = data
    })
})
const submit = () => {

    formRef.value.validate().then(res => {
        bizAddressBookApi.bizAddressBookSubmitForm(formData.value, !formData.value.id).then(data => {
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
