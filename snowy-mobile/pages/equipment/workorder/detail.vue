<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="维修工单" type="line">
				<uni-list>
					<uni-list-item title="维修单号" :rightText="dataSource.repairNo" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修类型"
						:rightText="$snowy.tool.dictTypeData('REPAIR_TYPE', dataSource.repairType)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修状态"
						:rightText="$snowy.tool.dictTypeData('REPAIR_STATUS', dataSource.repairStatus)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="优先级"
						:rightText="$snowy.tool.dictTypeData('WORK_ORDER_PRIORITY', dataSource.WORK_ORDER_PRIORITY)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="报修人" :rightText="dataSource.repairPersonName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="联系方式" :rightText="dataSource.phoneNumber" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修班组" :rightText="dataSource.repairClassName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="约定时间" :rightText="dataSource.appointeTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="开始时间" :rightText="dataSource.startTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="结束时间" :rightText="dataSource.endTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="问题描述" :rightText="dataSource.breakDownDescription" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修结果" :rightText="dataSource.repairResult" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修人" :rightText="dataSource.repairUserName" />
				</uni-list>
			</uni-section>

		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import equipmentRepairApi from "@/api/equipment/equipmentRepairApi.js";
import { reactive, ref, getCurrentInstance } from "vue";
const searchFormState = reactive({});
const parameter = reactive({
	current: 1,
	size: 10,
});
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	setTimeout(() => {
		equipmentRepairApi.equipmentRepairDetail({ id: option.id })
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

<style lang="scss" scoped></style>