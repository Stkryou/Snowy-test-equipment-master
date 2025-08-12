<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="车辆信息" type="line">
				<uni-list>
					<uni-list-item title="车辆名称" :rightText="dataSource.carName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="车辆类型"
						:rightText="dataSource.carType" />
				</uni-list>
				<uni-list>
					<uni-list-item title="车类型"
						:rightText="dataSource.carVehicleType" />
				</uni-list>
				<uni-list>
					<uni-list-item title="车辆型号"
						:rightText="dataSource.carModelNumber" />
				</uni-list>
				<uni-list>
					<uni-list-item title="车牌识别代码"
						:rightText="dataSource.carIdentificationNumber" />
				</uni-list>
				<uni-list>
					<uni-list-item title="购置价格" :rightText="dataSource.carPrice" />
				</uni-list>
				<!-- <uni-list>
					<uni-list-item title="注册日期" :rightText="dataSource.carRegistrationDate" />
				</uni-list> -->
				<!-- <uni-list>
					<uni-list-item title="汽车排量" :rightText="dataSource.carDisplacement" />
				</uni-list> -->
				<uni-list>
					<uni-list-item title="年检时间" :rightText="dataSource.carAnnualInspectionTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="是否启用" :rightText="dataSource.carStatus===1?'启用':dataSource.carStatus===0?'关闭':''" />
				</uni-list>
				<uni-list>
					<uni-list-item title="车辆使用状态" :rightText="dataSource.carUseStatus===0?'闲置':dataSource.carUseStatus===1?'使用中':dataSource.carUseStatus===2?'维修':dataSource.carUseStatus===3?'报废':''" />
				</uni-list>
				<uni-list>
					<uni-list-item title="保险过期时间" :rightText="dataSource.insuranceExpireTime" />
				</uni-list>
				
			</uni-section>
	
		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
    import bizCarApi from '@/api/biz/biz-car-api'
import { reactive, ref, getCurrentInstance } from "vue";


import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	console.log('onLoad', option)
	setTimeout(() => {
		bizCarApi.bizCarDetail({ id: option.id })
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