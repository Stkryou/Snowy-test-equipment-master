<template>
    <view class="inspection">
        <snowy-search placeholder="请输入关键字" v-model="searchFormState.searchKey" @confirm="loadData(true)"
            @clear="loadData(true)">
        </snowy-search>
        <template v-if="dataSource && dataSource.length > 0">
            <view class="inspection-box">
                <view class="public-item">
                    <view class="inspection-item" v-for="(item, index) in dataSource" :key="index" @tap="tapItem(item)">
                        <view class="inspection-item-right">
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3"> 印章名称 </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.sealName }}
                                </uv-col>
                            </uv-row>

                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3"> 印章类型 </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ $snowy.tool.dictTypeData("FLW_SEAL_TYPE", item.sealTypr) }}
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3"> 印章管理人 </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ item.sealManager }}
                                </uv-col>
                            </uv-row>
                            <uv-line dashed></uv-line>
                            <view class="row-flex">
                                <view class="col-flex" @click.stop="getDetail(item)"
                                    v-if="$snowy.hasPerm('mobileBizSealDetail')">
                                    <uv-icon name="eye" color="#506ce2"></uv-icon>
                                    <text>详情</text>
                                </view>
                                <template v-if="$snowy.hasPerm('mobileBizSealEdit')">
                                    <view class="col-flex" @click.stop="edit(item)">
                                        <uv-icon name="edit-pen" color="#506ce2"></uv-icon>
                                        <text>编辑</text>
                                    </view>
                                </template>

                                <template v-if="$snowy.hasPerm('mobileBizSealDetail')">
                                    <view class="col-flex" @click.stop="deleteItem(item)">
                                        <uv-icon name="trash-fill" color="#506ce2"></uv-icon>
                                        <text>删除</text>
                                    </view>
                                </template>
                                <template v-if="$snowy.hasPerm('mobileBizSealSwitch')">
                                    <view class="col-flex" @click.stop="changeStatus(item)">
                                        <template v-if="item.sealUserStatus === false">
                                            <uv-icon name="checkmark-circle" color="#506ce2"></uv-icon>
                                            <text>开启</text>
                                        </template>
                                        <template v-else>
                                            <uv-icon name="close-circle" color="#506ce2"></uv-icon>
                                            <text>关闭</text>
                                        </template>
                                    </view>
                                </template>
                            </view>
                            <view class="inspection-item-status">
                                <uni-tag :type="item.borrowStatus == false ? 'success' : 'error'"
                                    :text="item.borrowStatus == false ? '未借用' : '已借用'">
                                </uni-tag>
                            </view>
                        </view>
                    </view>
                </view>
            </view>
        </template>
        <snowy-empty v-else :fixed="true" />
        <snowy-float-btn v-if="$snowy.hasPerm('mobileBizCarAdd')" @click="add"></snowy-float-btn>
    </view>
</template>

<script setup name="seal">
import bizSealApi from "@/api/biz/biz-seal-api";
import {
    onLoad,
    onShow,
    onReady,
    onPullDownRefresh,
    onReachBottom,
} from "@dcloudio/uni-app";
import { reactive, ref, getCurrentInstance, nextTick } from "vue";
const searchFormState = reactive({});
const parameter = reactive({
    current: 1,
    size: 10,
});
const dataSource = ref([]);
const loadData = (isReset) => {
    if (isReset) {
        parameter.current = 1;
        dataSource.value = [];
    }
    Object.assign(parameter, searchFormState);

    bizSealApi
        .bizSealPage(parameter)
        .then((res) => {
            if (uni.$xeu.isEmpty(res?.records)) {
                return;
            }
            dataSource.value = dataSource.value.concat(res.records);
            parameter.current++;
        })
        .finally(() => {
            uni.stopPullDownRefresh();
        });
};
// 下拉刷新
onPullDownRefresh(() => {
    loadData(true);
});
// 上拉加载
onReachBottom(() => {
    loadData();
});
onShow(() => {
    loadData(true);
});
// 新增
const add = () => {
    uni.navigateTo({
        url: "/pages/biz/seal/form",
    });
};

const getDetail = (item) => {
    uni.navigateTo({
        url: "/pages/biz/seal/detail?id=" + item.id,
    });
};
// 编辑
const edit = (item) => {
    uni.navigateTo({
        url: "/pages/biz/seal/form?id=" + item.id,
    });
};
//双击
const tapItem = (item) => {
    if (uni.$snowy.hasPerm("mobileBizSealDetail")) {
        getDetail(item);
    }
};
//删除
const deleteItem = (item) => {
    uni.$snowy.modal.confirm(`确定要删除吗？`).then(() => {
        bizSealApi
            .bizSealDelete([
                {
                    id: item.id,
                },
            ])
            .then((data) => {
                loadData(true);
            });
    });
};
const changeStatus = (item) => {
    uni.showModal({
        content: item.sealUserStatus === true ? "确定要关闭吗" : "确定要开启吗",
        success: (res) => {
            if (res.confirm) {
                item.sealUserStatus = item.sealUserStatus === true ? false : true;

                bizSealApi.bizSealSubmitForm(item, !item.id).then((data) => {
                    loadData(true);
                });
            }
        },
    });
};
</script>

<style lang="scss" scoped>
@import "@/static/scss/index.scss";

::v-deep .uni-row {
    @extend .snowy-flex-v-center;
    padding: 5rpx;
}
</style>
