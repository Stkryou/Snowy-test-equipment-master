<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="印章名称" name="sealName" required
                :rules="[{ required: true, errorMessage: '请输入印章名称' }]">
                <uni-easyinput v-model="formData.sealName" placeholder="请输入印章名称"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="印章类型" name="sealTypr" required
                :rules="[{ required: true, errorMessage: '请选择印章类型' }]">
                <uni-data-select v-model="formData.sealTypr" :localdata="typeOptions" placeholder="请选择印章类型"
                    :clear="false"></uni-data-select>
            </uni-forms-item>
            <uni-forms-item label="印章管理人" name="sealManager" required
                :rules="[{ required: true, errorMessage: '请输入印章管理人' }]">
                <uni-easyinput v-model="formData.sealManager" placeholder="请输入印章管理人"></uni-easyinput>

                <!-- <snowy-user-picker v-model="formData.borrowId" placeholder="请选择印章管理人"
                    :map="{ key: 'id', label: 'name' }" @getOptData="selectorFunction.user.getOptData" :isPage="true"
                    @getSelData="selectorFunction.user.getSelData">
                </snowy-user-picker> -->
            </uni-forms-item>
            <uni-forms-item label="印章状态" name="sealUserStatus" required
                :rules="[{ required: true, errorMessage: '请选择印章状态' }]">
                <uni-data-select v-model="formData.sealUserStatus" :localdata="sealUserStatusRange" placeholder="是否启用"
                    :clear="false"></uni-data-select>
            </uni-forms-item>
            <uni-forms-item label="借用状态" name="borrowStatus" :required="false"
                :rules="[{ required: false, errorMessage: '请选择借用状态' }]">
                <uni-data-select v-model="formData.borrowStatus" :localdata="borrowStatusRange" placeholder="是否借用"
                    :clear="false"></uni-data-select>
            </uni-forms-item>
            <uni-forms-item label="附件" name="sealFiles">
                <snowy-file-picker-api idDataType="objArr" v-model="formData.sealFiles"
                    :limit="5"></snowy-file-picker-api>
            </uni-forms-item>
            <uni-forms-item label="备注" name="remark" :required="false"
                :rules="[{ required: false, errorMessage: '请输入备注' }]">
                <uni-easyinput v-model="formData.remark" placeholder="请输入备注"></uni-easyinput>
            </uni-forms-item>

        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizSealForm">
import { onLoad } from "@dcloudio/uni-app"
import bizSealApi from '@/api/biz/biz-seal-api'
import { reactive, ref, getCurrentInstance } from "vue"
import bizOrgApi from '@/api/biz/biz-org-api'
import userCenterApi from '@/api/sys/user-center-api'
import CallbackState from "@/enum/callback-state"
const typeOptions = uni.$snowy.tool.dictList('FLW_SEAL_TYPE')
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
const sealUserStatusRange = ref([
    {
        value: true,
        text: "启用",
    },
    {
        value: false,
        text: "关闭",
    },
]);
const borrowStatusRange = ref([
    {
        value: false,
        text: "未借用",
    },
    {
        value: true,
        text: "已借用",
    },
]);
const { proxy } = getCurrentInstance()
const formRef = ref()
const formData = ref({})
// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({
})
onLoad((option) => {
    if (!option.id) {
        formData.value.sealUserStatus = true;
        console.log("===", formData.value)
        return
    }
    bizSealApi.bizSealDetail({
        id: option.id
    }).then(data => {
        formData.value = data
    })
})
const submit = () => {
    const formResultData = uni.$xeu.clone(formData.value, true)
    if (!uni.$xeu.isEmpty(formData.value.sealFiles)) {
        formResultData.sealFiles = []
        formData.value.sealFiles.forEach((item) => {
            console.log("sealFiles", item)
            formResultData.sealFiles.push({
                name: item.name,
                url: item.url
            })
        })
    }
    console.log("formResultData", formResultData)
    formRef.value.validate().then(res => {
        bizSealApi.bizSealSubmitForm(formResultData, !formData.value.id).then(data => {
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
