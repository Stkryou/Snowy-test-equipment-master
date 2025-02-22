<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="车辆" name="carId" required :rules="[{ required: true, errorMessage: '请选择车辆' }]">
                <snowy-sel-picker v-model="formData.carId" placeholder="请选择车辆"
                    @getOptData="selectorFunction.getCarUserList" :map="{ key: 'key', label: 'text' }">
                </snowy-sel-picker>
            </uni-forms-item>
            <uni-forms-item label="用车部门" name="orgId" required :rules="[{ required: true, errorMessage: '请选择用车部门' }]">
                <snowy-tree-picker v-model="formData.orgId" placeholder="请选择用车部门"
                    @getTreeOptData="selectorFunction.getOrgTreeOpt" :map="{
                        key: 'id',
                        parentKey: 'parentId',
                        children: 'children',
                        label: 'name',
                    }">
                </snowy-tree-picker>
            </uni-forms-item>
            <uni-forms-item label="用车人" name="carUseId" required :rules="[{ required: true, errorMessage: '请选择用车人' }]">
                <uni-data-select v-model="formData.carUseId" :localdata="carUserList" placeholder="请选择用车人"
                    :clear="false"></uni-data-select>
                <!-- <snowy-sel-pickerv-model="formData.carUseId" placeholder="请选择用车人" @getOptData="getCarUser"
                    :map="{ key: 'id', parentKey: 'parentId', children: 'children', label: 'name' }">
                </snowy-sel-picker> -->
            </uni-forms-item>
            <uni-forms-item label="出发位置" name="carDepartureAddress" required
                :rules="[{ required: true, errorMessage: '请输入出发位置' }]">
                <uni-easyinput v-model="formData.carDepartureAddress" placeholder="请输入出发位置"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="用车事由" name="carReason" required
                :rules="[{ required: true, errorMessage: '请输入用车事由' }]">
                <uni-easyinput v-model="formData.carReason" placeholder="请输入用车事由"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="用车开始日期" name="carBeginDate">
                <uni-datetime-picker type="datetime" v-model="formData.carBeginDate">
                </uni-datetime-picker>
            </uni-forms-item>
            <!-- <uni-forms-item label="用车结束时间" name="carEndTime">
                <uni-datetime-picker type="datetime" v-model="formData.carEndTime">
                </uni-datetime-picker>
            </uni-forms-item> -->
        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizRegistrationCarForm">
import { onLoad } from "@dcloudio/uni-app";
import bizCarApi from "../../../api/biz/biz-car-api";
import bizPositionApi from "@/api/biz/biz-position-api";
import bizRegistrationCarApi from "@/api/biz/biz-registration-car-api";
import bizUserApi from "@/api/biz/biz-user-api";
import { reactive, ref, watch } from "vue";
import CallbackState from "@/enum/callback-state";
const carUserList = ref([])
const selectorFunction = {
    getOrgTreeOpt: (param, callback) =>
        bizPositionApi
            .positionOrgTreeSelector(param)
            .then((data) => callback({ state: CallbackState.SUCCESS, treeData: data })),

    getCarUserList: (param, callback) =>
        bizCarApi
            .bizCarValidList(param)
            .then((data) => callback({

                state: CallbackState.SUCCESS, data: data?.map((m) => {
                    console.log("m", m)
                    return {
                        text: m.carName,
                        key: m.id
                    }
                })
            }))
}
// (param, callback) => callback({ state: CallbackState.SUCCESS, data: uni.$snowy.tool.dictList('ORG_CATEGORY') })



const formRef = ref();
const formData = ref({});
// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({});
watch(
    () => formData.value.orgId,
    (newValue, oldValue) => {
        if (newValue !== oldValue) {
            getCarUser();
        }
    },
    {
        deep: true,
        immediate: true,
    }
);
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
const getCarUser = async () => {
    if (formData.value.orgId) {
        const orgId = formData.value.orgId;

        const data = await bizUserApi.userSelector({ orgId });
        if (data && data.records) {
            carUserList.value = data.records?.map((m) => {
                return {
                    text: m.name,
                    value: m.id,
                };
            });
        } else {
            carUseId.value = [];
        }
    } else {
        carUseId.value = [];
        uni.showToast({
            title: "请先选择组织",
            icon: "none",
        });
    }
};
</script>
<style lang="scss" scoped></style>
