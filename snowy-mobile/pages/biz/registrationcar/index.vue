<template>
    <view class="inspection">
        <snowy-search placeholder="请输入关键字" v-model="searchFormState.searchKey" @confirm="loadData(true)"
            @clear="loadData(true)">
        </snowy-search>
        <template v-if="dataSource && dataSource.length > 0">
            <view class="inspection-box">
                <view class="public-item">
                    <view class="inspection-item" v-for="(item, index) in dataSource" :key="index"
                        @tap="tapItem(item, index)">
                        <view class="inspection-item-right ">

                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    用车人
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.carUseName }}
                                </uv-col>

                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    车辆名称
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.carName }}
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    出发位置
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.carDepartureAddress }}
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">

                                <uv-col span="3">
                                    用车事由
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.carReason }}
                                </uv-col>
                            </uv-row>
                            <uv-line dashed></uv-line>
                            <view class="row-flex">
                                <view class="col-flex" @click.stop="getDetail(item)"
                                    v-if="$snowy.hasPerm('mobileBizRegistrationCarDetail')">
                                    <uv-icon name="eye" color="#506ce2"></uv-icon>
                                    <text>详情</text>
                                </view>
                                <!-- <template v-if="$snowy.hasPerm('mobileBizRegistrationCarEdit')">

                                    <view class="col-flex" @click.stop="edit(item)">
                                        <uv-icon name="edit-pen" color="#506ce2"></uv-icon>
                                        <text>编辑</text>
                                    </view>
                                </template> -->

                                <template v-if="$snowy.hasPerm('mobileBizRegistrationCarDelete')">
                                    <view class="col-flex" @click.stop="deleteItem(item)">
                                        <uv-icon name="trash-fill" color="#506ce2"></uv-icon>
                                        <text>删除</text>
                                    </view>
                                </template>

                            </view>
                            <view class="inspection-item-status"
                                v-if="$snowy.hasPerm('mobileBizRegistrationCarSwitch') && !item.carEndTime">
                                <button size="mini" type="primary" @click.stop="returnCar(item)">还车
                                </button>

                            </view>
                        </view>
                    </view>
                </view>
            </view>
        </template>
        <snowy-empty v-else :fixed="true" />
        <snowy-float-btn v-if="$snowy.hasPerm('mobileBizRegistrationCarAdd')" @click="add"></snowy-float-btn>
    </view>
</template>

<script setup name="registrationcar">
import bizRegistrationCarApi from '@/api/biz/biz-registration-car-api'
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
import { reactive, ref, getCurrentInstance, nextTick } from "vue"
const searchFormState = reactive({});
const parameter = reactive({
    current: 1,
    size: 10,
});
const dataSource = ref([])
const loadData = (isReset) => {

    if (isReset) {
        parameter.current = 1;
        dataSource.value = [];
    }
    Object.assign(parameter, searchFormState)
    bizRegistrationCarApi.bizRegistrationCarPage(parameter).then((res) => {
        if (uni.$xeu.isEmpty(res?.records
        )) {
            return;
        }
        dataSource.value = dataSource.value.concat(res.records);
        parameter.current++;
    })
        .finally(() => {
            uni.stopPullDownRefresh();
        });
}
// 下拉刷新
onPullDownRefresh(() => {
    loadData(true);
});
// 上拉加载
onReachBottom(() => {
    loadData();
});
onShow(() => {
    loadData(true)
})
// 新增
const add = () => {
    uni.navigateTo({
        url: '/pages/biz/registrationcar/form'
    })
}

const getDetail = (item) => {

    uni.navigateTo({
        url: '/pages/biz/registrationcar/detail?id=' + item.id,
    })
}
// 编辑
const edit = (item) => {
    uni.navigateTo({
        url: '/pages/biz/registrationcar/form?id=' + item.id
    })

}
//双击
const tapItem = (item) => {
    if (uni.$snowy.hasPerm('mobileBizRegistrationCarDetail')) {
        getDetail(item)
    }
}
//删除
const deleteItem = (item) => {
    uni.$snowy.modal.confirm(`确定要删除吗？`).then(() => {
        bizRegistrationCarApi.bizRegistrationCarDelete([{
            id: item.id
        }]).then(data => {
            loadData(true)
        })
    })

}
const returnCar = (item) => {
    uni.navigateTo({
        url: '/pages/biz/registrationcar/returncar?id=' + item.id
    })
}
</script>

<style lang="scss" scoped>
@import '@/static/scss/index.scss';

::v-deep .uni-row {
    @extend .snowy-flex-v-center;
    padding: 5rpx;
}
</style>
