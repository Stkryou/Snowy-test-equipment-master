<template>
	<nav-public />
	<nav-bar :title="'维修保养'" :type="'switch'" :href="'/pages/work/index'" />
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
									任务编号
								</uv-col>
								<uv-col span="9" class="color3">
									{{ item.taskNumber }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									计划名称
								</uv-col>
								<uv-col span="9" class="color3">
									{{ item.scheduleName }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									任务类型
								</uv-col>
								<uv-col span="9" class="color3">
									{{ item.taskType === 2 ? '保养' : item.taskType === 1 ? '点检' : item.taskType === 0 ?
										'巡检' : '' }}
								</uv-col>
							</uv-row>

							<uv-line dashed></uv-line>
							<view class="row-flex">

								<!-- <view class="col-flex" @click="deleteEquipmentInspectionTask(item)">
									<uv-icon name="trash-fill" color="#506ce2"></uv-icon>
									<text>删除</text>

								</view> -->
								<view class="col-flex" @click="getDetail(item)"
									v-if="$snowy.hasPerm('maintenanceDetail')">
									<uv-icon name="eye" color="#506ce2"></uv-icon>
									<text>详情</text>

								</view>
								<template v-if="$snowy.hasPerm('maintenanceStart')">
									<view class="col-flex" v-if="item.taskStatus === 0" @click="changeStatus(item, 1)">
										<uv-icon name="play-circle" color="#506ce2"></uv-icon>
										<text>启动</text>

									</view>
									<view class="col-flex custom-disabled" v-else>
										<uv-icon name="play-circle" color="#ccc"></uv-icon>
										<text>启动</text>

									</view>
								</template>
								<template v-if="$snowy.hasPerm('inspectionFinish')">
									<view class="col-flex" v-if="item.taskStatus === 1" @click="changeStatus(item, 2)">
										<uv-icon name="checkmark-circle" color="#506ce2"></uv-icon>
										<text>完成</text>

									</view>
									<view class="col-flex custom-disabled" v-else>
										<uv-icon name="checkmark-circle" color="#ccc"></uv-icon>
										<text>完成</text>

									</view>
								</template>
								<template v-if="$snowy.hasPerm('maintenanceCancel')">
									<view class="col-flex" v-if="item.taskStatus === 0 || item.taskStatus === 1"
										@click="changeStatus(item, 3)">
										<uv-icon name="close-circle" color="#506ce2"></uv-icon>
										<text>作废</text>

									</view>
									<view class="col-flex custom-disabled" v-else>
										<uv-icon name="close-circle" color="#ccc"></uv-icon>
										<text>作废</text>

									</view>
								</template>








							</view>
							<view class="inspection-item-status">

								<uni-tag
									:type="item.taskStatus === 0 ? 'error' : item.taskStatus === 1 ? 'primary' : item.taskStatus === 2 ? 'success' : item.taskStatus === 3 ? 'warning' : 'default'"
									:text="item.taskStatus === 0 ? '待开始' : item.taskStatus === 1
										? '进行中' :
										item.taskStatus === 2 ? '完成' : item.taskStatus === 3 ? '作废' : item.taskStatus === 4 ? '超期' : '其他'
										"></uni-tag>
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
import equipmentInspectionTaskApi from "@/api/equipment/equipmentInspectionTaskApi.js";
import { reactive, ref, getCurrentInstance } from "vue";
import {
	onLoad,
	onShow,
	onReady,
	onPullDownRefresh,
	onReachBottom,
} from "@dcloudio/uni-app";
const searchFormState = reactive({ taskType: '2' });
const parameter = reactive({
	current: 1,
	size: 10,
});
const submitLoading = ref(false);
const total = ref(0);
const dataSource = ref([]);
const selectedIndexs = ref([]);
const selectedRows = ref([]);
const popRef = ref();
const formData = ref({});
const personnelList = ref([]);
const currentTarget = ref({})
// 加载数据
const loadData = (isReset) => {
	if (isReset) {
		parameter.current = 1;
		dataSource.value = [];
	}
	Object.assign(parameter, searchFormState);
	equipmentInspectionTaskApi.equipmentInspectionTaskPage(parameter)
		.then((res) => {
			if (uni.$xeu.isEmpty(res?.records
			)) {
				console.log('没有数据', res)
				return;
			}


			dataSource.value = dataSource.value.concat(res.records);
			parameter.current++;
			console.log('dataSource', dataSource.value)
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

// 展示
onShow(() => {
	uni.$once('backForMaintenanceDetail', (data) => {
		loadData(true)
	})
});


const changeStatus = (item, status) => {
	let params = {
		ids: [item.id],
		taskStatus: status
	}
	console.log("status",status)
	let message = status === 1 ? '是否确认启动【' + item.scheduleName + '】的任务？' : status === 3 ? '是否确认作废【' + item.scheduleName + '】的任务？' : status === 2 ? '是否确认完成【' + item.scheduleName + '】的任务？':''
	uni.$snowy.modal.confirm(message).then(data => {
		equipmentInspectionTaskApi.equipmentInspectionTaskUpdateStatus(params).then(data => {
			loadData(true);
		})
	})

}
const getDetail = (item) => {

	uni.navigateTo({
		url: '/pages/equipment/maintenance/detail?taskId='+item.id,
	})
}
</script>

<style lang="scss" scoped></style>