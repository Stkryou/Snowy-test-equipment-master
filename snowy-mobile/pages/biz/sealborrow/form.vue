<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="印章" name="sealId" required :rules="[{ required: true, errorMessage: '请选择印章' }]">
                <snowy-sel-picker v-model="formData.sealId" placeholder="请选择印章" :map="{ key: 'id', label: 'sealName' }"
                    @getOptData="selectorFunction.getSealList">
                </snowy-sel-picker>
            </uni-forms-item>
            <uni-forms-item label="借用人" name="borrowId" required :rules="[{ required: true, errorMessage: '请选择借用人' }]">
                <snowy-user-picker v-model="formData.borrowId" placeholder="请选择借用人" :map="{ key: 'id', label: 'name' }"
                    @getOptData="selectorFunction.user.getOptData" :isPage="true"
                    @getSelData="selectorFunction.user.getSelData">
                </snowy-user-picker>
            </uni-forms-item>

            <uni-forms-item label="借用时间" name="borrowTime" required
                :rules="[{ required: true, errorMessage: '请选择借用时间' }]">
                <uni-datetime-picker type="datetime" v-model="formData.borrowTime"> </uni-datetime-picker>
            </uni-forms-item>

            <uni-forms-item label="备注" name="remark" :required="false"
                :rules="[{ required: false, errorMessage: '请输入备注' }]">
                <uni-easyinput v-model="formData.remark" placeholder="请输入备注"></uni-easyinput>
            </uni-forms-item>

        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizSealBorrowForm">
import { onLoad } from "@dcloudio/uni-app"
import bizSealBorrowApi from '@/api/biz/biz-seal-borrow-api'
import bizSealApi from "@/api//biz/biz-seal-api"
import { reactive, ref, getCurrentInstance } from "vue"
import CallbackState from "@/enum/callback-state"
import userCenterApi from '@/api/sys/user-center-api'
import bizOrgApi from '@/api/biz/biz-org-api'
const formRef = ref()
const formData = ref({})
const selectorFunction = {

    getSealList: (param, callback) => bizSealApi.bizSealList(param).then((data) => callback({ state: CallbackState.SUCCESS, data: data })),
    // 用户
    user: {
        getOptData: async ({ pageNo, pageSize, keyword }, callback) => {
            const parameter = { current: pageNo, size: pageSize, searchKey: keyword }
            const data = await bizOrgApi.orgUserSelector(parameter)
            callback({ state: CallbackState.SUCCESS, data: data?.records })
        },
        getSelData: async (curSelDataKey, callback) => {
            if (uni.$snowy.tool.isNotEmpty(curSelDataKey)) {
                const data = await userCenterApi.userCenterGetUserListByIdList({
                    idList: [curSelDataKey]
                })
                callback({ state: CallbackState.SUCCESS, data: data[0] })
            }
        }
    },
}

// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({
})
onLoad((option) => {
    if (!option.id) {
        return
    }
    bizSealBorrowApi.bizSealBorrowDetail({
        id: option.id
    }).then(data => {
        formData.value = data
    })
})
const submit = () => {

    formRef.value.validate().then(res => {
        bizSealBorrowApi.bizSealBorrowSubmitForm(formData.value, !formData.value.id).then(data => {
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
