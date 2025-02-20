<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="外部通讯录" type="line">
				<uni-list>
					<uni-list-item title="姓名" :rightText="dataSource.name" />
				</uni-list>
				<uni-list>
					<uni-list-item title="性别"
						:rightText="dataSource.sex===1?'男':dataSource.sex===0?'女':''" />
				</uni-list>
				<uni-list>
					<uni-list-item title="地址"
						:rightText="dataSource.address" />
				</uni-list>
				<uni-list>
					<uni-list-item title="电话"
						:rightText="dataSource.phone" />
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
	
		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import bizAddressBookApi from '@/api/biz/biz-address-book-api'
import { reactive, ref, getCurrentInstance } from "vue";


import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	console.log('onLoad', option)
	setTimeout(() => {
		bizAddressBookApi.bizAddressBookDetail({ id: option.id })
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