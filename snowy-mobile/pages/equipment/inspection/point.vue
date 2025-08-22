<template>
	<nav-public />
	<nav-bar :title="'巡检点提交'" :type="'navigate'" :href="'/pages/equipment/inspection/detail'" />
	<view class="snowy-form">
		<uni-forms ref="form" :value="formData" label-position="top" labelWidth="auto">
			<!-- <uni-forms-item name="oldPassword" label="巡检结果">
				<uni-data-select v-model="formData.result" :localdata="range" placeholder="请选择巡检结果"
					:clear="false"></uni-data-select>
			</uni-forms-item> -->


			<uni-forms-item name="dynamicForm" v-for="item in dynamicForm" :key="item.id" :label="item.pointDetailName + '结果'
				">
				<uni-data-select v-model="item.pointDetailResult" :localdata="range"
					:placeholder="'请选择' + `${item.pointDetailName}` + '巡检结果'" :clear="false"></uni-data-select>


			</uni-forms-item>
			<uni-forms-item name="dynamicForm" v-for="item in dynamicForm" :key="item.id + 'detail'" :label="item.pointDetailName + '记录'
				">

				<uni-easyinput v-model="item.pointDetailValue" :placeholder="`请输入` + `${item.pointDetailName}` + '记录'
					" :clear="false" />
			</uni-forms-item>
			<tui-button v-if="$snowy.hasPerm('inspectionCancel')" margin="50rpx 0" :preventClick="true" :shadow="true"
				@click="submit">提交</tui-button>
		</uni-forms>
	</view>
</template>
<script setup>
import { cloneDeep } from "lodash-es";
import equipmentresultdetailAPi from "@/api/equipment/equipmentresultdetailAPi";
import { onReady, onLoad } from "@dcloudio/uni-app";

import { reactive, ref } from "vue";
const form = ref();
const user = reactive({
	oldPassword: undefined,
	newPassword: undefined,
	confirmPassword: undefined,
});
const formData = ref({});
const range = ref([
	{
		value: 0,
		text: "异常",
	},
	{
		value: 1,
		text: "正常",
	},
]);

const dynamicForm = ref([
	// { name: 'oldPassword', label: 'CPUS使用率', id: '1', value: '' },
	// { name: 'newPassword', label: '内存使用率', id: '2', value: '' },
	// { name: 'confirmPassword', label: '磁盘使用率', id: '3', value: '' },
	// { name: '日志文件', label: '日志文件', id: '4', value: '' }
]);
const rules = {

};

// 加载
onLoad((option) => {
	console.log(option);
	let {id:pointId,resultId} = option;
	
	equipmentresultdetailAPi
		.equipmentResultDetailList({ pointId,resultId })
		.then((res) => {
			console.log(res);
			formData.value.result = 1;
			dynamicForm.value = res;
		});
});
onReady(() => {
	form.value.setRules(rules);
});
const submit = () => {
	console.log(dynamicForm.value);
	let formDataTemp = cloneDeep(dynamicForm.value);
	let result = formDataTemp.map((item) => {
		return {
			id: item.id,
			pointDetailId: item.pointDetailId,
			pointDetailName: item.pointDetailName,
			pointDetailValue: item.pointDetailValue,
			pointDetailResult: item.pointDetailResult,
			pointDetailResult: item.pointDetailResult,
			resultId:item.resultId,
		};
	});
	console.log(result);
	form.value.validate().then((res) => {
		equipmentresultdetailAPi.equipmentResultDetailSubmit(
			result
		)
			.then((data) => {
				uni.$snowy.modal.showToast("修改成功");
				uni.navigateBack({
					delta: 1,
				});
			});
	});
};
</script>
<style lang="scss" scoped></style>
