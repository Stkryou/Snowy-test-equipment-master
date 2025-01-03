<template>
	<view class="snowy-form">
		<uni-forms ref="form" :value="formData" label-position="top" labelWidth="auto">
			<uni-forms-item name="oldPassword" label="巡检结果">
				<uni-easyinput v-model="formData.result" placeholder="请输入巡检结果" />
			</uni-forms-item>

			<uni-forms-item name="dynamicForm" v-for="item in dynamicForm" :key="item.id" :label="item.label">
				<uni-easyinput v-model="item.value" placeholder="请输入" + item.label />
			</uni-forms-item>
			<tui-button margin="50rpx 0" :preventClick="true" :shadow="true" @click="submit">提交</tui-button>
		</uni-forms>
	</view>
</template>
<script setup>
import userCenterApi from "@/api/sys/user-center-api"
import { onReady, onLoad } from '@dcloudio/uni-app'
import { reactive, ref } from 'vue'
const form = ref()
const user = reactive({
	oldPassword: undefined,
	newPassword: undefined,
	confirmPassword: undefined
})
const formData = ref({})

const dynamicForm = ref([
	{ name: 'oldPassword', label: 'CPUS使用率', id: '1', value: '' },
	{ name: 'newPassword', label: '内存使用率', id: '2', value: '' },
	{ name: 'confirmPassword', label: '磁盘使用率', id: '3', value: '' },
	{ name: '日志文件', label: '日志文件', id: '4', value: '' }
])
const rules = {
	result: {
		rules: [{
			required: true,
			errorMessage: '巡检结果不能为空'
		},]
	},

}
// 加载
onLoad((option) => {
	console.log(option)
})
onReady(() => {
	form.value.setRules(rules)
})
const submit = () => {
	form.value.validate().then(res => {
		userCenterApi.userUpdatePassword({
			password: user.oldPassword,
			newPassword: user.newPassword
		}).then(data => {
			uni.$snowy.modal.showToast('修改成功')
			uni.navigateBack({
				delta: 1
			})
		})
	})
}
</script>
<style lang="scss" scoped></style>