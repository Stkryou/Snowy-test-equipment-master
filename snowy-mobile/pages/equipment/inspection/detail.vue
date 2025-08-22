<template>
	<nav-public />
	<nav-bar :title="'巡检点检详情'" :type="'navigate'" :href="'/pages/equipment/inspection/index'"
		:emitName="'backForInspectionDetail'" />
	<view class="inspection">
		<view class="scan-reset">
			<uni-icons class="scan-ico" type="scan" size="35" style="margin-left: 10rpx; margin-right: 10rpx"
				@click="scanQRCode"></uni-icons>
			<button class="scan-ico" type="default" size="mini" @click="retset">
				重置
			</button>
		</view>
		<template v-if="dataSource && dataSource.length > 0">

			<view class="inspection-box">
				<view class="public-item">
					<view class="inspection-item" v-for="(item, index) in dataSource" :key="index"
						@click="toSummit(item)">
						<view class="inspection-item-right">
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3"> 巡检点编号 </uv-col>
								<uv-col span="7" class="color3" style="word-wrap: break-word">
									{{ item.patrolInspectionPointNumber }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3"> 巡检点名称 </uv-col>
								<uv-col span="9" class="color3">
									{{ item.patrolInspectionPointName }}
								</uv-col>
							</uv-row>

							<view class="inspection-item-status"
								v-if="item.pointStatus === 0 || item.pointStatus === 1">
								<uni-tag :type="item.pointStatus === 0 ? 'error' : 'success'"
									:text="item.pointStatus === 0 ? '关闭' : '启用'"></uni-tag>
							</view>
						</view>
					</view>
				</view>
			</view>
		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import { isJSON } from "@/utils/common";
import equipmentpatrolinspectionpointApi from "@/api/equipment/equipmentpatrolinspectionpointApi.js";
import { reactive, ref, getCurrentInstance } from "vue";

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
const dataSource = ref([]);
onLoad((option) => {
	searchFormState.scheduleId = option.scheduleId;
	searchFormState.taskId=option.taskId
	
	setTimeout(() => {
		loadData(true);
	}, 500);
});
// 加载数据
const loadData = (isReset) => {
	if (isReset) {
		parameter.current = 1;
		dataSource.value = [];
	}
	Object.assign(parameter, searchFormState);
	equipmentpatrolinspectionpointApi
		.equipmentPatrolInspectionPointPage(parameter)
		.then((res) => {
			if (uni.$xeu.isEmpty(res?.records)) {
				return;
			}
			console.log("parameter", parameter);
			console.log("res", res);

			dataSource.value = dataSource.value.concat(res.records);
			parameter.current++;
		})
		.finally(() => {
			uni.stopPullDownRefresh();
		});
};

// 下拉刷新
onPullDownRefresh(() => {
	loadData(true);
});
// 上拉加载
onReachBottom(() => {
	loadData();
});
const scanQRCode = () => {
	uni.scanCode({
		// 扫码成功的回调函数
		success: (res) => {
			// 这里res.result就是二维码的内容
			const { result } = res;
			if (result && isJSON(result)) {
				console.log('扫描结果：', result);
				let scanData = "";

				let resultData = JSON.parse(res.result);
				scanData = resultData?.id;
				console.log("res.result", resultData);
				console.log("res.scanData", scanData);
				if (scanData) {
					searchFormState.equipmentId = scanData;
					loadData(true);
				}
			}


			// 可以在这里根据扫描结果进行进一步的操作，比如跳转到对应页面等
		},
		// 扫码失败的回调函数
		fail: (err) => {
			console.log("扫描失败：", err);
			uni.showToast({
				title: "扫描失败,请重新扫描",
				icon: "none",
			});
			// 可以在这里提示用户扫描失败的信息
		},
	});
};
const retset = () => {
	searchFormState.equipmentId = "";
	loadData(true);
};
// 展示
onShow(() => {
	// console.log('onShow')
	//   loadData(true);
});
// 表单提交
const toSummit = (item) => {
	uni.navigateTo({
		url: "/pages/equipment/inspection/point?id=" + item.id+"&resultId="+item.resultId,
	});
};
</script>

<style lang="scss" scoped></style>
