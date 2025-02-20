<template>
    <view class="snowy-form">
        <uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur"
            labelWidth="auto">
            <uni-forms-item label="车辆名称" name="carName" required :rules="[{ required: true, errorMessage: '请输入车辆名称' }]">
                <uni-easyinput v-model="formData.carName" placeholder="请输入车辆名称"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="车辆类型" name="carType" required :rules="[{ required: true, errorMessage: '请输入车辆类型' }]">
                <uni-easyinput v-model="formData.carType" placeholder="请输入车辆类型"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="车辆型号" name="carModelNumber" required
                :rules="[{ required: true, errorMessage: '请输入车辆型号' }]">
                <uni-easyinput v-model="formData.carModelNumber" placeholder="请输入车辆型号"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="车牌" name="carLicensePlate" required
                :rules="[{ required: true, errorMessage: '请输入车牌' }]">
                <uni-easyinput v-model="formData.carLicensePlate" placeholder="请输入车牌"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="车牌识别代码" name="carIdentificationNumber" required
                :rules="[{ required: true, errorMessage: '请输入车牌识别代码' }]">
                <uni-easyinput v-model="formData.carIdentificationNumber" placeholder="请输入车牌识别代码"></uni-easyinput>
            </uni-forms-item>
            <uni-forms-item label="购置价格(元)" name="carPrice" required
                :rules="[{ required: true, errorMessage: '请输入购置价格' }]">
                <uni-easyinput v-model="formData.carPrice" placeholder="请输入购置价格" type="number" min="0"
                    max="2100000000"></uni-easyinput>
            </uni-forms-item>
            <!-- <uni-forms-item label="注册日期" name="carRegistrationDate" required :rules="[{ required: true, errorMessage: '请选择注册日期' }]">
                <uni-datetime-picker type=date v-model="formData.carRegistrationDate" > </uni-datetime-picker>
            </uni-forms-item> -->
            <!-- <uni-forms-item label="汽车排量" name="carDisplacement" required :rules="[{ required: true, errorMessage: '请输入汽车排量' }]">
            	<uni-easyinput v-model="formData.carDisplacement" placeholder="请输入汽车排量"></uni-easyinput>
            </uni-forms-item> -->
            <uni-forms-item label="年检时间" name="carAnnualInspectionTime" required
                :rules="[{ required: true, errorMessage: '请选择年检时间' }]">
                <uni-datetime-picker type="date" v-model="formData.carAnnualInspectionTime">
                </uni-datetime-picker>
            </uni-forms-item>
            <uni-forms-item label="是否启用" name="carStatus" required
                :rules="[{ required: true, errorMessage: '请选择是否启用' }]">
                <uni-data-select v-model="formData.carStatus" :localdata="carStatusRange" placeholder="是否启用"
                    :clear="false"></uni-data-select>
            </uni-forms-item>
            <uni-forms-item label="车辆使用状态" name="carUseStatus" required
                :rules="[{ required: true, errorMessage: '请选择车辆使用状态' }]">
                <uni-data-select v-model="formData.carUseStatus" :localdata="carUseStatusRange" placeholder="车辆使用状态"
                    :clear="false"></uni-data-select>
            </uni-forms-item>
            <uni-forms-item label="保险过期时间" name="insuranceExpireTime" required
                :rules="[{ required: true, errorMessage: '请选择保险过期时间时间' }]">
                <uni-datetime-picker type="date" v-model="formData.insuranceExpireTime">
                </uni-datetime-picker>
            </uni-forms-item>
            <uni-forms-item label="附件" name="carAnnex">
                <snowy-file-picker-api idDataType="objArr" v-model="formData.carAnnex"
                    :limit="5"></snowy-file-picker-api>
            </uni-forms-item>
            <!-- <uni-forms-item label="扩展信息" name="extJson" required :rules="[{ required: true, errorMessage: '请输入扩展信息' }]">
            	<uni-easyinput v-model="formData.extJson" placeholder="请输入扩展信息"></uni-easyinput>
            </uni-forms-item> -->
        </uni-forms>
        <tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
    </view>
</template>

<script setup name="bizCarForm">
import { onLoad } from "@dcloudio/uni-app";
import bizCarApi from "@/api/biz/biz-car-api";
import { reactive, ref, getCurrentInstance } from "vue";
const carStatusRange = ref([
    {
        value: 1,
        text: "启用",
    },
    {
        value: 0,
        text: "关闭",
    },
]);
const carUseStatusRange = ref([
    {
        value: 0,
        text: "闲置",
    },
    {
        value: 1,
        text: "使用中",
    },
    {
        value: 2,
        text: "维修",
    },
    {
        value: 3,
        text: "报废",
    },
]);
const formRef = ref();
const formData = ref({});
// 常用正则规则大全：https://any86.github.io/any-rule/
// 去pages/biz/user/form.vue中寻找示例
const rules = reactive({});
onLoad((option) => {
    if (!option.id) {
        formData.value.carStatus = 1
        return;
    }

    bizCarApi
        .bizCarDetail({
            id: option.id,
        })
        .then((data) => {
            formData.value = data;
        });
});
const submit = () => {
    const formResultData = uni.$xeu.clone(formData.value, true)
    if (!uni.$xeu.isEmpty(formData.value.carAnnex)) {
        formResultData.carAnnex = []
        console.log(" formData.value.carAnnex", formData.value.carAnnex)
        formData.value.carAnnex.forEach((item) => {
            formResultData.carAnnex.push({
                name: item.name,
                url: item.url
            })
        })
    }
    formRef.value.validate().then((res) => {
        bizCarApi
            .bizCarSubmitForm(formResultData, !formData.value.id)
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
