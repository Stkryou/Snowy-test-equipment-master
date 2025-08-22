<template>
	<nav-public />
	<nav-bar :title="'维修保养详情'" :type="'navigate'" :href="'/pages/equipment/maintenance/index'"
		:emitName="'backForMaintenanceDetail'" />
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
								<uv-col span="3"> 设备编号 </uv-col>
								<uv-col span="9" class="color3">
									{{ item.equipmentNumber }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3"> 设备名称 </uv-col>
								<uv-col span="9" class="color3">
									{{ item.equipmentName }}
								</uv-col>
							</uv-row>
							<view class="inspection-item-status">
								<uni-tag :type="item.inspectionTime ? 'success' : ' error'"
									:text="item.inspectionTime ? '已检' : '未检'"></uni-tag>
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
	import {
		cloneDeep,
		union
	} from "lodash-es";
	import equipmentpatrolinspectionpointApi from "@/api/equipment/equipmentpatrolinspectionpointApi.js";
	import equipmentresultdetailAPi from "@/api/equipment/equipmentresultdetailAPi.js";
	import {
		reactive,
		ref,
		getCurrentInstance
	} from "vue";
	import {
		isJSON
	} from "@/utils/common";
	import dayjs from "dayjs";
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
		searchFormState.taskId = option.taskId;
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
			.equipmentMaintenancePage(parameter)
			.then((res) => {
				console.log("parameter", parameter);
				console.log("res", res);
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
				const {
					result
				} = res;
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
		//   loadData(true);
	});
	// 表单提交
	const toSummit = (item) => {
		if (item.inspectionTime) {
			return uni.showToast({
				icon: 'none',
				title: '该设备已经完成维修'
			})
		} else {
			uni.showModal({
				content: '确认该设备已经维修完成?',
				success: (res) => {
					if (res.confirm) {
						const parameter = {
							id: item.id,
							inspectionTime: dayjs().format('YYYY-MM-DD HH:mm:ss'),
							pointResult: 1
						}

						equipmentresultdetailAPi.submitEquipmentResult(parameter).then(data => {
							loadData(true)
						})
					}
				}
			})
		}

		// uni.navigateTo({
		// 	url: "/pages/equipment/inspection/point?id=" + item.id,
		// });
	};
</script>

<style lang="scss" scoped></style>