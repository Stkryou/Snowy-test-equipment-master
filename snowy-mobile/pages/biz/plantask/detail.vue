<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="个人计划" type="line">
				<uni-list>
					<uni-list-item title="计划年月" :rightText="dayjs(dataSource.planTime).format('YYYY-MM-DD')" />
				</uni-list>
				<uni-list>
					<uni-list-item title="计划类型" :rightText="dataSource.planType" />
				</uni-list>

			</uni-section>
			<uni-section title="计划内容" type="line">
				<uni-list>
					<uni-list-item :title="dataSource.planContent" />
				</uni-list>
			</uni-section>
			<uni-section title="总结" type="line">
				<uni-list>
					<uni-list-item :title="dataSource.sumUp" />
				</uni-list>
			</uni-section>
		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import bizPlanTaskApi from '@/api/biz/biz-plan-task-api'
import dayjs from "dayjs"
import { reactive, ref, getCurrentInstance } from "vue";
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	console.log('onLoad', option)
	setTimeout(() => {
		bizPlanTaskApi.bizPlanTaskDetail({ id: option.id })
			.then((res) => {
				if (uni.$xeu.isEmpty(res
				)) {
					return;
				}

				dataSource.value = res;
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