<template>
    <view class="inspection">
        <view class="week-search">
            <!-- <uni-tag text="上一周" @click="prevWeek" type="primary" /> -->
            <button type="primary" size="mini" @click="prevWeek">上一周</button>
            <uni-datetime-picker type="daterange" v-model="searchFormState.weekRange" disabled>
            </uni-datetime-picker>
            <button type="primary" @click="nextWeek" size="mini">下一周</button>
        </view>

        <uv-row customStyle="padding: 10px;background:#fff">
            <button type="primary" size="mini" @click="loadData">刷新</button>
            <button type="primary" size="mini" @click="reset">重置</button>
            <button type="primary" size="mini" @click="save"> 保存</button>
        </uv-row>
        <template v-if="dataSource && dataSource.length > 0">
            <view class="inspection-box">
                <view class="public-item">
                    <view class="inspection-item" v-for="(item, index) in dataSource" :key="index" @tap="tapItem(item)">
                        <view class="inspection-item-right ">
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    日期
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    {{ dayjs(item.workTime).format('YYYY-MM-DD') }}

                                    {{ item.week == 1 ? '星期一' : item.week == 2 ? '星期二' : item.week == 3 ?
                                        '星期三' : item.week == 4 ? '星期四' : item.week == 5 ? '星期五' : item.week == 6 ?
                                            '星期六' : item.week == 7 ? '星期天' : ''
                                    }}
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    上午日志
                                </uv-col>
                                <uv-col span="9" class="color3">
                                    <uni-easyinput v-model="item.am" placeholder="上午日志"></uni-easyinput>
                                </uv-col>
                            </uv-row>
                            <uv-row customStyle="margin-bottom: 10px">
                                <uv-col span="3">
                                    下午日志
                                </uv-col>
                                <uv-col span="9" class="color3 text-ellipsis">
                                    <uni-easyinput v-model="item.pm" placeholder="下午日志"></uni-easyinput>
                                </uv-col>
                            </uv-row>



                        </view>
                    </view>
                </view>
            </view>
        </template>


    </view>

</template>

<script setup name="worklog">
import bizWorkLogApi from '@/api/biz/biz-work-log-api'
import dayjs from 'dayjs'
import 'dayjs/locale/zh-cn'
dayjs.locale('zh-cn');
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
import { reactive, ref, getCurrentInstance, nextTick } from "vue"
const searchFormState = ref({});
const dataSource = ref([])


// 切换上下一周
const prevWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').subtract(1, 'week');
    const end = date.endOf('week').subtract(1, 'week');
    searchFormState.value.weekRange = [start, end];
    formatData();
    loadData();
}
const nextWeek = () => {
    const date = dayjs(searchFormState.value.weekRange[0])
    const start = date.startOf('week').add(1, 'week');
    const end = date.endOf('week').add(1, 'week');
    searchFormState.value.weekRange = [start, end];
    formatData();
    loadData();
}
const formatData = () => {
    // / 通过dyajs 计算2个日期相差的天数
    const days = dayjs(searchFormState.value.weekRange[1]).diff(dayjs(searchFormState.value.weekRange[0]), 'day');
    dataSource.value = [];
    for (let i = 0; i <= days; i++) {
        const date = dayjs(searchFormState.value.weekRange[0]).add(i, 'days');
        const time = date.format('YYYY-MM-DD');
        // 获取星期几
        const week = date.day();
        switch (week) {
            case 0:
                dataSource.value.push({
                    time: time,
                    week: '星期日',
                    AM: '',
                    PM: ''
                })
                break;
            case 1:
                dataSource.value.push({
                    time: time,
                    week: '星期一',
                    AM: '',
                    PM: ''
                })
                break;
            case 2:
                dataSource.value.push({
                    time: time,
                    week: '星期二',
                    AM: '',
                    PM: ''
                })
                break;
            case 3:
                dataSource.value.push({
                    time: time,
                    week: '星期三',
                    AM: '',
                    PM: ''
                })
                break;
            case 4:
                dataSource.value.push({
                    time: time,
                    week: '星期四',
                    AM: '',
                    PM: ''
                })
                break;
            case 5:
                dataSource.value.push({
                    time: time,
                    week: '星期五',
                    AM: '',
                    PM: ''
                })
                break;
            case 6:
                dataSource.value.push({
                    time: time,
                    week: '星期六',
                    AM: '',
                    PM: ''
                })
                break;
            default:
                break;
        }

    }
}
const loadData = () => {
    console.log("searchFormState", searchFormState)
    const parameter = {
        current: 1,
        size: 10,
        startDate: dayjs(searchFormState.value.weekRange[0]).format('YYYY-MM-DD HH:mm:ss'),
        endDate: dayjs(searchFormState.value.weekRange[1]).format('YYYY-MM-DD HH:mm:ss')
    }

    Object.assign(parameter)
    bizWorkLogApi.bizWorkLogPage(parameter).then((res) => {
        if (uni.$xeu.isEmpty(res?.records
        )) {
            return;
        }
        dataSource.value = res.records;
    })


}
onShow(async () => {
    const start = dayjs().startOf('week');
    console.log("start", start)
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
    formatData()
    loadData()
})
//双击
const tapItem = (item) => {
    if (uni.$snowy.hasPerm('mobileBizPlanTaskDetail')) {
        getDetail(item)
    }
}
const getDetail = (item) => {

    uni.navigateTo({
        url: '/pages/biz/worklog/detail?id=' + item.id,
    })
}
const reset = () => {
    const start = dayjs().startOf('week');
    const end = dayjs().endOf('week');
    searchFormState.value.weekRange = [start, end]; // 默认情况下，周一为每周的第一天
    formatData();
    loadData();
}
const save = () => {
    bizWorkLogApi.bizWorkLogSubmitForm(dataSource.value, false).then(data => {

    })

}
</script>

<style lang="scss" scoped>
@import '@/static/scss/index.scss';

::v-deep .uni-row {
    @extend .snowy-flex-v-center;
    padding: 5rpx;
}

.week-search {
    display: flex;
    padding: 10px;
    background-color: #fff;
    margin-bottom: 15rpx;
    align-items: center;

    button {
        padding-left: 5px !important;
        padding-right: 5px !important;
        padding-top: 0px !important;
        padding-bottom: 0px !important;
    }
}
</style>
