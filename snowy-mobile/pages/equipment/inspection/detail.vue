<template>
	<view class="inspection">

		<template v-if="dataSource && dataSource.length > 0">
			<view class="inspection-box">
				<view class="public-item">
					<view class="inspection-item" v-for="(item, index) in dataSource" :key="index"
						@click="toSummit(item)">
						<view class="inspection-item-right">

							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									巡检点编号
								</uv-col>
								<uv-col span="9" class="color3">
									{{ item.patrolInspectionPointNumber }}
								</uv-col>
							</uv-row>
							<uv-row customStyle="margin-bottom: 10px">
								<uv-col span="3">
									巡检点名称
								</uv-col>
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
import equipmentpatrolinspectionpointApi from "@/api/equipment/equipmentpatrolinspectionpointApi.js";
console.log('equipmentpatrolinspectionpointApi', equipmentpatrolinspectionpointApi)
import { reactive, ref, getCurrentInstance } from "vue";
const searchFormState = reactive({});
const parameter = reactive({
	current: 1,
	size: 10,
});
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const submitLoading = ref(false);
const total = ref(0);
const dataSource = ref([]);
const selectedIndexs = ref([]);
const selectedRows = ref([]);
const popRef = ref();
const formData = ref({});
const personnelList = ref([]);
const currentTarget = ref({})
onLoad((option) => {
	console.log('onLoad', option)
	searchFormState.scheduleId = option.scheduleId
	setTimeout(() => {
		loadData(true);
	}, 500)
	console.log('onLoad', option)

});
// 加载数据
const loadData = (isReset) => {
	if (isReset) {
		parameter.current = 1;
		dataSource.value = [];
	}
	Object.assign(parameter, searchFormState);
	equipmentpatrolinspectionpointApi.equipmentPatrolInspectionPointPage(parameter)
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
	uni.$once('formBackInspection', (data) => {
		dataSource.value = []
		loadData(true)
	})
});
// 表单提交
const toSummit = (item) => {
	uni.navigateTo({
		url: '/pages/equipment/inspection/point?id=' + item.id
	})

}

</script>

<style lang="scss" scoped></style>