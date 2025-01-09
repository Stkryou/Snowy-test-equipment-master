<template>
	<view class="inspection">
		<snowy-search placeholder="请输入关键字" v-model="searchFormState.searchKey" @confirm="loadData(true)"
			@clear="loadData(true)">
		</snowy-search>
		<template v-if="dataSource && dataSource.length > 0">
			<view class="inspection-box">
				<view class="public-item">
					<view class="inspection-item" v-for="(item, index) in dataSource" :key="index">
						<view class="inspection-item-right">

							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									维修单号
								</uv-col>
								<uv-col span="9" class="color3">
									{{ item.repairNo }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									维修类型
								</uv-col>
								<uv-col span="9" class="color3">
									{{ $snowy.tool.dictTypeData('REPAIR_TYPE', item.repairType) }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									联系方式
								</uv-col>
								<uv-col span="9" class="color3">
									{{ item.phoneNumber }}
								</uv-col>
							</uv-row>

							<uv-line dashed></uv-line>
							<view class="row-flex">

								<!-- <view class="col-flex" @click="deleteEquipmentInspectionTask(item)">
									<uv-icon name="trash-fill" color="#506ce2"></uv-icon>
									<text>删除</text>

								</view> -->
								<view class="col-flex" @click="getDetail(item)"
									v-if="$snowy.hasPerm('workorderDetail')">
									<uv-icon name="eye" color="#506ce2"></uv-icon>
									<text>详情</text>

								</view>
								<template v-if="$snowy.hasPerm('workorderStart')">
									<view class="col-flex" v-if="item.repairStatus === 0"
										@click="changeStatus(item, 1)">
										<uv-icon name="play-circle" color="#506ce2"></uv-icon>
										<text>启动</text>

									</view>
									<view class="col-flex custom-disabled" v-else>
										<uv-icon name="play-circle" color="#ccc"></uv-icon>
										<text>启动</text>

									</view>
								</template>

								<template v-if="$snowy.hasPerm('workorderFinsh')">

									<view class="col-flex" v-if="item.repairStatus === 1"
										@click="changeStatus(item, 2)">
										<uv-icon name="checkmark-circle" color="#506ce2"></uv-icon>
										<text>完成</text>

									</view>
									<view class="col-flex custom-disabled" v-else>
										<uv-icon name="checkmark-circle" color="#ccc"></uv-icon>
										<text>完成</text>

									</view>
								</template>

								<template v-if="$snowy.hasPerm('workorderPause')">
									<view class="col-flex" v-if="item.repairStatus === 0 || item.repairStatus === 1"
										@click="changeStatus(item, 3)">
										<uv-icon name="close-circle" color="#506ce2"></uv-icon>
										<text>暂停</text>

									</view>
									<view class="col-flex custom-disabled" v-else>
										<uv-icon name="close-circle" color="#ccc"></uv-icon>
										<text>暂停</text>

									</view>
								</template>

							</view>
							<view class="inspection-item-status">

								<uni-tag
									:type="item.repairStatus === 0 ? 'error' : item.repairStatus === 1 ? 'primary' : item.repairStatus === 2 ? 'success' : ''"
									:text="$snowy.tool.dictTypeData('REPAIR_STATUS', item.repairStatus)"> </uni-tag>
							</view>
						</view>
					</view>

				</view>
			</view>
		</template>
		<snowy-empty v-else :fixed="true" />
		<uni-popup ref="inputDialog" type="dialog">
			<uni-popup-dialog ref="inputClose" mode="input" title="完成提交" :value="repairResult" placeholder="请输入维修结果"
				@confirm="dialogInputConfirm"></uni-popup-dialog>
		</uni-popup>
	</view>
</template>

<script setup>
import equipmentRepairApi from "@/api/equipment/equipmentRepairApi.js";
import { reactive, ref, } from "vue";
import {
	onLoad,
	onShow,
	onReady,
	onPullDownRefresh,
	onReachBottom,
} from "@dcloudio/uni-app";
const searchFormState = reactive({});
const parameter = reactive({
	current: 1,
	size: 10,
});
const inputDialog = ref();
const repairResult = ref('');
const dataSource = ref([]);
const submitData = ref({});
// 加载数据
const loadData = (isReset) => {
	if (isReset) {
		parameter.current = 1;
		dataSource.value = [];
	}
	Object.assign(parameter, searchFormState);
	equipmentRepairApi.equipmentRepairPage(parameter)
		.then((res) => {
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
};
loadData(true);

// 下拉刷新
onPullDownRefresh(() => {
	loadData(true);
});
// 上拉加载
onReachBottom(() => {
	loadData();
});



const changeStatus = (item, status) => {
	let params = {
		id: item.id,
		repairStatus: status
	}
	console.log(status == 2)
	let message = status === 1 ? '是否确认启动【' + item.repairNo + '】的工单？' : status === 3 ? '是否确认暂停【' + item.repairNo + '】的工单？' : status === 2 ? '是否确认完成【' + item.repairNo + '】的工单？' : ''
	if (status === 2) {
		submitData.value.id = item.id
		submitData.value.repairStatus = status
		inputDialog.value.open()
	} else {
		uni.$snowy.modal.confirm(message).then(data => {
			equipmentRepairApi.equipmentRepairUpdateStatus(params).then(data => {
				loadData(true);
			})
		})
	}



}
const getDetail = (item) => {

	uni.navigateTo({
		url: '/pages/equipment/workorder/detail?id=' + item.id,
	})
}
const dialogInputConfirm = (val) => {

	submitData.value.repairResult = val
	equipmentRepairApi.equipmentRepairUpdateStatus(submitData.value).then(data => {
		loadData(true);
		inputDialog.value.close()
	})


}
</script>

<style lang="scss" scoped></style>
