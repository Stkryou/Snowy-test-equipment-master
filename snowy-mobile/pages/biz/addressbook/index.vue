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
                                        姓名
                                    </uv-col>
                                    <uv-col span="9" class="color3">
                                        {{ item.name }}
                                    </uv-col>

                                </uv-row>
                                <uv-row customStyle="margin-bottom: 10px">
                                    <uv-col span="3">
                                        性别
                                    </uv-col>
                                    <uv-col span="9" class="color3">
                                        {{ item.sex === 1 ? '男' : item.sex === 1 ? '女' : '' }}
                                    </uv-col>
                                </uv-row>
                                <uv-row customStyle="margin-bottom: 10px">
                                    <uv-col span="3">
                                        电话号码
                                    </uv-col>
                                    <uv-col span="9" class="color3">
                                        {{ item.phone }}
                                    </uv-col>
                                </uv-row>
                                <uv-row customStyle="margin-bottom: 10px">

                                    <uv-col span="3">
                                        手机号码
                                    </uv-col>
                                    <uv-col span="9" class="color3">
                                        {{ item.mobilePhone }}
                                    </uv-col>
                                </uv-row>
                                <uv-line dashed></uv-line>
                                <view class="row-flex">
                                    <view class="col-flex" @click.stop="getDetail(item)"
                                        v-if="$snowy.hasPerm('mobileBizAddressDetail')">
                                        <uv-icon name="eye" color="#506ce2"></uv-icon>
                                        <text>详情</text>
                                    </view>
                                    <template v-if="$snowy.hasPerm('mobileBizAddressBookEdit')">

                                        <view class="col-flex" @click.stop="edit(item)">
                                            <uv-icon name="edit-pen" color="#506ce2"></uv-icon>
                                            <text>编辑</text>
                                        </view>
                                    </template>

                                    <template v-if="$snowy.hasPerm('mobileBizAddressBookDelete')">
                                        <view class="col-flex" @click.stop="deleteItem(item)">
                                            <uv-icon name="trash-fill" color="#506ce2"></uv-icon>
                                            <text>删除</text>
                                        </view>
                                    </template>
                                    <template v-if="$snowy.hasPerm('call')">

                                        <view class="col-flex" @click.stop="callPhone(item.mobilePhone)"
                                            v-if="item.mobilePhone">
                                            <uv-icon name="phone" color="#506ce2"></uv-icon>
                                            <text>联系</text>

                                        </view>
                                        <view class="col-flex custom-disabled" v-else>
                                            <uv-icon name="phone" color="#ccc"></uv-icon>
                                            <text>联系</text>
                                        </view>
                                    </template>
                                </view>
                            </view>
                        </view>
                    </view>
                </view>
            </template>
            <snowy-empty v-else :fixed="true" />

            <snowy-float-btn v-if="$snowy.hasPerm('mobileBizAddressBookAdd')" @click="add"></snowy-float-btn>
        </view>
    </template>

<script setup name="addressbook">
import bizAddressBookApi from '@/api/biz/biz-address-book-api'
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
    Object.assign(parameter, searchFormState);
    bizAddressBookApi.bizAddressBookPage(parameter).then((res) => {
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
        url: '/pages/biz/addressbook/form'
    })
}
const getDetail = (item) => {

    uni.navigateTo({
        url: '/pages/biz/addressbook/detail?id=' + item.id,
    })
}
// 编辑
const edit = (item) => {
    uni.navigateTo({
        url: '/pages/biz/addressbook/form?id=' + item.id
    })

}
//双击
const tapItem = (item) => {
    if (uni.$snowy.hasPerm('mobileBizAddressDetail')) {
        getDetail(item)
    }
}
//删除
const deleteItem = (item) => {
    uni.$snowy.modal.confirm(`确定要删除吗？`).then(() => {
        bizAddressBookApi.bizAddressBookDelete([{
            id: item.id
        }]).then(data => {
            loadData(true)
        })
    })

}
//拨打电话
const callPhone = (phone) => {
    uni.makePhoneCall({
        phoneNumber: phone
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
