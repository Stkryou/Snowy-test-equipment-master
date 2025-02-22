<template>
    <view class="inspection">
        <snowy-search placeholder="请输入关键字" v-model="searchFormState.searchKey" @confirm="loadData(true)"
            @clear="loadData(true)">
        </snowy-search>
        <template v-if="dataSource && dataSource.length > 0">
            <view class="inspection-box">
                <view class="public-item">
                    <view class="inspection-item" v-for="(item, index) in dataSource" :key="index" @tap="tapItem(item)">
                        <view class="inspection-item-right ">
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    计划年月
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ dayjs(item.planTime).format('YYYY-MM-DD') }}
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    计划类型
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.planType }}
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    计划内容
                                </uv-col>
                                <uv-col span="9" class="color3 text-ellipsis">
                                    {{ item.planContent }}
                                </uv-col>
                            </uv-row>

                            <uv-line dashed></uv-line>
                            <view class="row-flex">
                                <view class="col-flex" @click.stop="getDetail(item)"
                                    v-if="$snowy.hasPerm('mobileBizPlanTaskDetail')">
                                    <uv-icon name="eye" color="#506ce2"></uv-icon>
                                    <text>详情</text>
                                </view>
                                <template v-if="$snowy.hasPerm('mobileBizPlanTaskEdit')">

                                    <view class="col-flex" @click.stop="edit(item)">
                                        <uv-icon name="edit-pen" color="#506ce2"></uv-icon>
                                        <text>编辑</text>
                                    </view>
                                </template>

                                <template v-if="$snowy.hasPerm('mobileBizPlanTaskDelete')">
                                    <view class="col-flex" @click.stop="deleteItem(item)">
                                        <uv-icon name="trash-fill" color="#506ce2"></uv-icon>
                                        <text>删除</text>
                                    </view>
                                </template>
                            </view>

                        </view>
                    </view>
                </view>
            </view>
        </template>
        <snowy-empty v-else :fixed="true" />

        <snowy-float-btn v-if="$snowy.hasPerm('mobileBizPlanTaskAdd')" @click="add"></snowy-float-btn>

    </view>

</template>

<script setup name="plantask">
import bizPlanTaskApi from '@/api/biz/biz-plan-task-api'
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
import { reactive, ref, getCurrentInstance, nextTick } from "vue"
import dayjs from 'dayjs'
const dataSource = ref([])
const searchFormState = reactive({});
const parameter = reactive({
    current: 1,
    size: 10,
});
const loadData = (isReset) => {

    if (isReset) {
        parameter.current = 1;
        dataSource.value = [];
    }
    Object.assign(parameter, searchFormState)
    bizPlanTaskApi.bizPlanTaskPage(parameter).then((res) => {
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
        url: '/pages/biz/plantask/form'
    })
}
const getDetail = (item) => {

    uni.navigateTo({
        url: '/pages/biz/plantask/detail?id=' + item.id,
    })
}
// 编辑
const edit = (item) => {
    uni.navigateTo({
        url: '/pages/biz/plantask/form?id=' + item.id
    })

}
//双击
const tapItem = (item) => {
    if (uni.$snowy.hasPerm('mobileBizPlanTaskDetail')) {
        getDetail(item)
    }
}
//删除
const deleteItem = (item) => {
    uni.$snowy.modal.confirm(`确定要删除吗？`).then(() => {
        bizPlanTaskApi.bizPlanTaskDelete([{
            id: item.id
        }]).then(data => {
            loadData(true)
        })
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
