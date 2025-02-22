<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="印章" name="sealId">
                <uni-easyinput v-model="formData.sealName" placeholder="印章" disabled></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="借用人" name="borrowId">
                <uni-easyinput v-model="formData.sealName" placeholder="借用人" disabled></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="归还时间" name="returnTime" required
                :rules="[{ required: true, errorMessage: '请选择归还时间' }]">
                <uni-datetime-picker type="datetime" v-model="formData.returnTime"> </uni-datetime-picker>
            </uni-forms-item>
            <uni-forms-item label="备注" name="remark" :required="false"
                :rules="[{ required: false, errorMessage: '请输入备注' }]">
                <uni-easyinput v-model="formData.remark" placeholder="请输入备注"></uni-easyinput>
            </uni-forms-item>
        </uni-forms>

        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizRegistrationCarForm">
import { onLoad } from "@dcloudio/uni-app";
import bizSealBorrowApi from "@/api/biz/biz-seal-borrow-api";
import { reactive, ref, watch } from "vue";

const formRef = ref();
const formData = ref({});
// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({});
onLoad((option) => {
    if (!option.id) {
        return;
    }
    bizSealBorrowApi
        .bizSealBorrowDetail({
            id: option.id,
        })
        .then((data) => {
            formData.value = data;
        });
});
const submit = () => {
    formRef.value.validate().then((res) => {
        bizSealBorrowApi.bizSealBorrowSubmitForm(formData.value, !formData.value.id)
            .then((data) => {
                uni.$emit("formBack", {
                    data: data,
                });
                uni.navigateBack({
                    delta: 1,
                });
            });
    });
};

</script>
<style lang="scss" scoped></style>
