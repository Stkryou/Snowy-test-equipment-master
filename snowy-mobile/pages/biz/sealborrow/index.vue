<template>
  <view class="inspection">
    <snowy-search placeholder="请输入关键字" v-model="searchFormState.searchKey" @confirm="loadData(true)"
      @clear="loadData(true)">
    </snowy-search>
    <template v-if="dataSource && dataSource.length > 0">
      <view class="inspection-box">
        <view class="public-item">
          <view class="inspection-item" v-for="(item, index) in dataSource" :key="index">
            <view class="inspection-item-right">
              <uv-row customStyle="margin-bottom: 10px">
                <uv-col span="3"> 印章 </uv-col>
                <uv-col span="9" class="color3">
                  {{ item.sealName }}
                </uv-col>
              </uv-row>
              <uv-row customStyle="margin-bottom: 10px">
                <uv-col span="3"> 借用人 </uv-col>
                <uv-col span="9" class="color3">
                  {{ item.borrowName }}
                </uv-col>
              </uv-row>
              <uv-row customStyle="margin-bottom: 10px">
                <uv-col span="3"> 借用时间 </uv-col>
                <uv-col span="9" class="color3">
                  {{ item.borrowTime }}
                </uv-col>
              </uv-row>
              <!-- <uv-row customStyle="margin-bottom: 10px">
                <uv-col span="3"> 归还时间 </uv-col>
                <uv-col span="9" class="color3">
                  {{ item.returnTime }}
                </uv-col>
              </uv-row> -->
              <uv-row customStyle="margin-bottom: 10px">
                <uv-col span="3"> 备注 </uv-col>
                <uv-col span="9" class="color3">
                  {{ item.remark }}
                </uv-col>
              </uv-row>
              <uv-line dashed></uv-line>
              <view class="row-flex">

                <!-- <template v-if="$snowy.hasPerm('mobileBizRegistrationCarEdit')">
                  <view class="col-flex" @click.stop="edit(item)">
                    <uv-icon name="edit-pen" color="#506ce2"></uv-icon>
                    <text>编辑</text>
                  </view>
                </template> -->

                <template v-if="$snowy.hasPerm('mobileBizSealBorrowDelete')">
                  <view class="col-flex" @click.stop="deleteItem(item)">
                    <uv-icon name="trash-fill" color="#506ce2"></uv-icon>
                    <text>删除</text>
                  </view>
                </template>
              </view>
              <view class="inspection-item-status"
                v-if="$snowy.hasPerm('mobileBizSealBorrowReturn') && item.returnTime == null">
                <button size="mini" type="primary" @click.stop="returnSeal(item)">
                  归还
                </button>
              </view>
            </view>
          </view>
        </view>
      </view>
    </template>
    <snowy-empty v-else :fixed="true" />
    <snowy-float-btn v-if="$snowy.hasPerm('mobileBizSealBorrowAdd')" @click="add"></snowy-float-btn>
    <more ref="moreRef" @handleOk="loadData(true)"></more>
  </view>

</template>

<script setup name="sealborrow">
import bizSealBorrowApi from "@/api/biz/biz-seal-borrow-api";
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
const dataPagingRef = ref();

const dataSource = ref([])
const loadData = (isReset) => {

  if (isReset) {
    parameter.current = 1;
    dataSource.value = [];
  }
  Object.assign(parameter, searchFormState)
  bizSealBorrowApi.bizSealBorrowPage(parameter).then((res) => {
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
  loadData(true)
})
// 新增
const add = () => {
  uni.navigateTo({
    url: "/pages/biz/sealborrow/form",
  });
};
//删除
const deleteItem = (item) => {
  uni.$snowy.modal.confirm(`确定要删除吗？`).then(() => {
    bizSealBorrowApi.bizSealBorrowDelete([{
      id: item.id
    }]).then(data => {
      loadData(true)
    })
  })

}
const returnSeal = (item) => {
  uni.navigateTo({
    url: '/pages/biz/sealborrow/returnseal?id=' + item.id
  })
}
</script>

<style lang="scss" scoped>
@import "@/static/scss/index.scss";

::v-deep .uni-row {
  @extend .snowy-flex-v-center;
  padding: 5rpx;
}
</style>
