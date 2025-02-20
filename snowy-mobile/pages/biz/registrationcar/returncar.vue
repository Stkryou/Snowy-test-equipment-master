<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">

            <uni-forms-item label="还车地点" name="carPickingLocation" required
                :rules="[{ required: true, errorMessage: '还车地点' }]">
                <uni-easyinput v-model="formData.carPickingLocation" placeholder="请输入还车地点"></uni-easyinput>
            </uni-forms-item>

            <uni-forms-item label="用车结束时间" name="carEndTime" required
                :rules="[{ required: true, errorMessage: '请选择用车结束时间' }]">
                <uni-datetime-picker type="datetime" v-model="formData.carEndTime">
                </uni-datetime-picker>
            </uni-forms-item>
        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizRegistrationCarForm">
import { onLoad } from "@dcloudio/uni-app";
import bizRegistrationCarApi from "@/api/biz/biz-registration-car-api";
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
    bizRegistrationCarApi
        .bizRegistrationCarDetail({
            id: option.id,
        })
        .then((data) => {
            formData.value = data;
        });
});
const submit = () => {
    formRef.value.validate().then((res) => {
        bizRegistrationCarApi
            .bizRegistrationCarSubmitForm(formData.value, !formData.value.id)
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
