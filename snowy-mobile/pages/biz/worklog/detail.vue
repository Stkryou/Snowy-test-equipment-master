<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="工作日志" type="line">
				<uni-list>
					<uni-list-item title="日期" :rightText="dataSource.newDay" />
				</uni-list>
				<uni-list>
					<uni-list-item title="星期" :rightText="dayjs(item.workTime).format('YYYY-MM-DD')" />
				</uni-list>
				<uni-list>
					<uni-list-item title="性别"
						:rightText="dataSource.sex === 1 ? '男' : dataSource.sex === 0 ? '女' : ''" />
				</uni-list>
				<uni-list>
					<uni-list-item title="地址" :rightText="dataSource.address" />
				</uni-list>
				<uni-list>
					<uni-list-item title="电话" :rightText="dataSource.phone" />
				</uni-list>
				<uni-list>
					<uni-list-item title="手机号" :rightText="dataSource.mobilePhone" />
				</uni-list>
				<uni-list>
					<uni-list-item title="职位" :rightText="dataSource.position" />
				</uni-list>
				<uni-list>
					<uni-list-item title="工作单位" :rightText="dataSource.org" />
				</uni-list>
				<uni-list>
					<uni-list-item title="身份证号" :rightText="dataSource.idCard" />
				</uni-list>
				<uni-list>
					<uni-list-item title="备注" :rightText="dataSource.remark" />
				</uni-list>
			</uni-section>
			<uni-section title="上午日志" type="line">
				<uni-list>
					<uni-list-item :title="dataSource.am" />
				</uni-list>
			</uni-section>
			<uni-section title="下午日志" type="line">
				<uni-list>
					<uni-list-item :title="dataSource.pm" />
				</uni-list>
			</uni-section>
		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import bizWorkLogApi from '@/api/biz/biz-work-log-api'

import { reactive, ref, getCurrentInstance } from "vue";
import dayjs from "dayjs";

import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	console.log('onLoad', option)
	setTimeout(() => {
		bizWorkLogApi.bizWorkLogDetail({ id: option.id })
			.then((res) => {
				if (uni.$xeu.isEmpty(res
				)) {
					return;
				}

				dataSource.value = res;
				dataSource.value?.forEach((item) => {
					let day = dayjs(item.workTime).format('YYYY-MM-DD');
					let newWeek = item.week == 1 ? '星期一' : item.week == 2 ? '星期二' : item.week == 3 ?
						'星期三' : item.week == 4 ? '星期四' : item.week == 5 ? '星期五' : item.week == 6 ?
							'星期六' : item.week == 7 ? '星期天' : ''
					item.newDay = day + newWeek
				})
				console.log('dataSource', dataSource.value)
			})
			.finally(() => {
			});
	}, 500)

});


</script>

<style lang="scss" scoped>
.slot-image {
	width: 50rpx;
	height: 50rpx;
}
</style>