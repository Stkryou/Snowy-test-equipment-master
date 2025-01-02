<template>
	<view>
		<uni-section title="自定义表单" type="line"></uni-section>
		<uni-forms ref="formRef" :model="formData" label-position="top" :rules="rules" validate-trigger="blur" labelWidth="auto">
			<uni-forms-item label="名称" name="name" required :rules="[{ required: true, errorMessage: '请输入名称' }]">
				<uni-easyinput v-model="formData.name" :disabled="props.disabled" placeholder="请输入名称"></uni-easyinput>
			</uni-forms-item>
			<uni-forms-item label="分类" name="category" required :rules="[{ required: true, errorMessage: '请输入分类' }]">
				<uni-easyinput v-model="formData.category" :disabled="props.disabled" placeholder="请输入分类"></uni-easyinput>
			</uni-forms-item>
			<uni-forms-item label="排序" name="sortCode" required :rules="[{ required: true, errorMessage: '请输入排序' }]">
				<uni-number-box v-model="formData.sortCode" :disabled="props.disabled" placeholder="请输入排序"></uni-number-box>
			</uni-forms-item>
		</uni-forms>
		<uni-forms ref="dynamicFormRef" :model="dynamicFormData" label-position="top" labelWidth="auto">
			<snowy-dyna-field
				v-for="(item, index) in dynamicFieldConfigList"
				:key="index"
				:index="index"
				:fieldConfig="item"
				:formData="dynamicFormData"
			/>
		</uni-forms>
	</view>
</template>
<script setup>
	import { nextTick, reactive, ref, getCurrentInstance, watch } from "vue"
	import bizOrgApi from '@/api/biz/biz-org-api'
	// 接受参数
	const props = defineProps({
		value: {
			type: Object,
			default: () => {}
		},
		disabled: {
			type: Boolean,
			default: () => false
		}
	})
	const formRef = ref()
	const formData = ref({
		sortCode: 1
	})
	// 常用正则规则大全：https://any86.github.io/any-rule/
	const rules = reactive({
		// phone: {
		// 	rules: [{
		// 		pattern: /^(13[0-9]|14[579]|15[0-3,5-9]|16[6]|17[0135678]|18[0-9]|19[89])\d{8}$/,
		// 		errorMessage: '请填写符合要求的11位手机号',
		// 	}, ]
		// },
		// email: {
		// 	rules: [{
		// 		pattern: /^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\.[a-zA-Z0-9_-]+)+$/,
		// 		errorMessage: '请填写正确的邮箱号',
		// 	}, ]
		// },
	})
	// 动态表单
	const dynamicFormRef = ref()
	const dynamicFieldConfigList = ref([])
	const dynamicFormData = ref({})
	// 换成获取动态字段的接口，以下是组织机构的动态字段的接口
	// bizOrgApi.orgDynamicFieldConfigList().then(data => {
	// 	dynamicFieldConfigList.value = data || []
	// })
	// 监听
	watch(() => props.value, (newVal, oldVal) => {
		if (newVal) {
			formData.value = newVal
			dynamicFormData.value = JSON.parse(formData.value?.extJson || null) || {}
		}
	}, {
		deep: true,
		immediate: true
	})
	// 数据提交，此方法提供给工作流界面使用
	const getData = () => {
		const promiseList = []
		promiseList.push(
			new Promise((resolve, reject) => {
				formRef.value.validate().then((result) => {
					resolve(result)
				}).catch((err) => {
					reject(err)
				})
			})
		)
		promiseList.push(
			new Promise((resolve, reject) => {
				dynamicFormRef.value.validate().then((result) => {
					resolve(result)
				}).catch((err) => {
					reject(err)
				})
			})
		)
		return new Promise((resolve, reject) => {
			try {
				Promise.all(promiseList).then(() => {
					formData.value.extJson = JSON.stringify(dynamicFormData.value)
					submitApi(formData.value).then((data) => {
						resolve(formData.value)
					})
				})
			} catch (error) {
				reject(error)
			}
		})
	}
	// 自定义数据去除
	const submitApi = (value) => {
		return new Promise((resolve, reject) => {
			// 这里调用自己的api接口，完了成功后记得resolve()
			const result = {
				code: 200,
				msg: '操作成功',
				data: ''
			}
			// 实际情况下这里会被统一网络请求给过滤，能到这肯定是能行的
			resolve(result.data)
		})
		// 如果想吧这个数据存进自己的业务表，那么这里提交就行了
	}
	// 给数据
	const setData = (formData) => {
	}
	// 抛出函数
	defineExpose({
		getData,
		setData
	})
</script>
<style lang="scss" scoped>
</style>