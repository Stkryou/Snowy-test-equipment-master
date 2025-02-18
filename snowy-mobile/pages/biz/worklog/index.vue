<template>
    <view>
        <z-paging ref="dataPagingRef" :fixed="true" use-virtual-list :force-close-inner-list="true" cell-height-mode="dynamic" @virtualListChange="virtualListChange" @query="loadData" :auto="true">
            <template #top>
            </template>
            <view class="snowy-shadow snowy-z-paging-item snowy-padding snowy-hover" v-for="(item, index) in bizWorkLogData" :key="index" @tap="moreTapItem(item, index)">
                <uni-row class="item-uni-row">
                    <uni-col :span="2">
                        <uni-icons size="18" type="paperclip" color="#5677fc"></uni-icons>
                    </uni-col>
                    <uni-col :span="10">
                        <view class="snowy-sub-title">工作时间</view>
                    </uni-col>
                    <uni-col :span="12">
                        <view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.workTime }} </view>
                    </uni-col>
                </uni-row>
                <uni-row class="item-uni-row">
                    <uni-col :span="2">
                        <uni-icons size="18" type="paperclip" color="#5677fc"></uni-icons>
                    </uni-col>
                    <uni-col :span="10">
                        <view class="snowy-sub-title">工作内容</view>
                    </uni-col>
                    <uni-col :span="12">
                        <view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.workContent }} </view>
                    </uni-col>
                </uni-row>
                <uni-row class="item-uni-row">
                    <uni-col :span="2">
                        <uni-icons size="18" type="paperclip" color="#5677fc"></uni-icons>
                    </uni-col>
                    <uni-col :span="10">
                        <view class="snowy-sub-title">当天时间段(AM:上午 PM:下午)</view>
                    </uni-col>
                    <uni-col :span="12">
                        <view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.dayType }} </view>
                    </uni-col>
                </uni-row>
                <uni-row class="item-uni-row">
                    <uni-col :span="2">
                        <uni-icons size="18" type="paperclip" color="#5677fc"></uni-icons>
                    </uni-col>
                    <uni-col :span="10">
                        <view class="snowy-sub-title">星期</view>
                    </uni-col>
                    <uni-col :span="12">
                        <view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.week }} </view>
                    </uni-col>
                </uni-row>
                <uni-row class="item-uni-row">
                    <uni-col :span="2">
                        <uni-icons size="18" type="paperclip" color="#5677fc"></uni-icons>
                    </uni-col>
                    <uni-col :span="10">
                        <view class="snowy-sub-title">扩展信息</view>
                    </uni-col>
                    <uni-col :span="12">
                        <view class="snowy-text-right snowy-text-bold snowy-text-ellipsis"> {{ item.extJson }} </view>
                    </uni-col>
                </uni-row>
            </view>
        </z-paging>
        <snowy-float-btn v-if="$snowy.hasPerm('mobileBizWorkLogAdd')" @click="add"></snowy-float-btn>
        <more ref="moreRef" @handleOk="loadData(true)"></more>
    </view>
</template>

<script setup name="worklog">
    import bizWorkLogApi from '@/api/biz/biz-work-log-api'
    import more from './more.vue'
    import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
    import { reactive, ref, getCurrentInstance, nextTick } from "vue"

    const { proxy } = getCurrentInstance()
    const dataPagingRef = ref()
    const searchFormData = ref({})
    const bizWorkLogData = ref([])
    const virtualListChange = (vList) => {
        bizWorkLogData.value = vList
    }
    const loadData = async (pageNo, pageSize) => {
        const parameter = {
            current: pageNo,
            size: pageSize
        }
        Object.assign(parameter, searchFormData.value)
        const data = await bizWorkLogApi.bizWorkLogPage(parameter)
        dataPagingRef.value.complete(data?.records)
    }
    onShow(() => {
        uni.$once('formBack', (data) => {
            nextTick(() => {
            	dataPagingRef.value.reload()
            })
        })
    })
    // 新增
    const add = () => {
        uni.navigateTo({
            url: '/pages/biz/worklog/form'
        })
    }
    // 更多操作
    const moreRef = ref()
    const moreTapItem = (item, index) => {
        moreRef.value.open(item)
    }
</script>

<style lang="scss" scoped>
    @import '@/static/scss/index.scss';
    ::v-deep .uni-row {
        @extend .snowy-flex-v-center;
        padding: 5rpx;
    }
</style>
