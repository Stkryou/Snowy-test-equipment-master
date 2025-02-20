<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="印章信息" type="line">
				<uni-list>
					<uni-list-item title="印章名称" :rightText="dataSource.sealName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="印章类型"
						:rightText="$snowy.tool.dictTypeData('FLW_SEAL_TYPE', dataSource.sealTypr)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="印章管理人" :rightText="dataSource.sealManager" />
				</uni-list>
				<uni-list>
					<uni-list-item title="印章状态" :rightText="dataSource.sealUserStatus == 0 ? '关闭' : '开启'" />
				</uni-list>
				<uni-list>
					<uni-list-item title="借用状态" :rightText="dataSource.borrowStatus == 0 ? '未借用' : '已借用'" />
				</uni-list>

				<uni-list>
					<uni-list-item title=" 备注" :rightText="dataSource.remark" />
				</uni-list>
			</uni-section>

		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import bizSealApi from '@/api/biz/biz-seal-api'

import { reactive, ref, getCurrentInstance } from "vue";


import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	console.log('onLoad', option)
	setTimeout(() => {
		bizSealApi.bizSealDetail({ id: option.id })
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