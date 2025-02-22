<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="车辆登记" type="line">
				<uni-list>
					<uni-list-item title="车辆" :rightText="dataSource.carName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="用车部门" :rightText="dataSource.orgName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="用车人" :rightText="dataSource.carUseName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="出发位置" :rightText="dataSource.carDepartureAddress" />
				</uni-list>
				<uni-list>
					<uni-list-item title="用车事由" :rightText="dataSource.carReason" />
				</uni-list>
				<uni-list>
					<uni-list-item title="用车开始日期" :rightText="dataSource.carBeginDate" />
				</uni-list>
				<uni-list>
					<uni-list-item title="用车结束时间" :rightText="dataSource.carEndTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="还车地点" :rightText="dataSource.carPickingLocation" />
				</uni-list>

			</uni-section>

		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import bizRegistrationCarApi from '@/api/biz/biz-registration-car-api'

import { reactive, ref, getCurrentInstance } from "vue";


import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	console.log('onLoad', option)
	setTimeout(() => {
		bizRegistrationCarApi.bizRegistrationCarDetail({ id: option.id })
			.then((res) => {
				if (uni.$xeu.isEmpty(res
				)) {
					return;
				}

				dataSource.value = res;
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