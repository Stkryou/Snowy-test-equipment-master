<template>
	<uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
		<view class="snowy-shadow snowy-padding">
			<view class="snowy-flex-end">
				<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
			</view>
			<uni-forms ref="formRef" :model="searchFormData" label-position="top" label-width="auto">
				<uni-forms-item label="展示字段" name="showField">
					<uni-data-checkbox
						:multiple="true"
						mode="tag"
						v-model="localSearchFormData.showField"
						:localdata="DONE_TASK_LIST_SHOW_FIELD_OPTS"
						:map="{
							text:'label',
							value:'code'
						}">
					</uni-data-checkbox>
				</uni-forms-item>
				<uni-forms-item label="发起人关键词" name="searchKey">
					<uni-easyinput v-model="searchFormData.searchKey" placeholder="请输入发起人姓名关键词"></uni-easyinput>
				</uni-forms-item>
				<uni-forms-item label="流程名称" name="name">
					<uni-easyinput v-model="searchFormData.name" placeholder="请输入流程名称"></uni-easyinput>
				</uni-forms-item>
			</uni-forms>
			<uni-row :gutter="10">
				<uni-col :span="12">
					<tui-button height="90rpx" type="gray" @click="reset">重置</tui-button>
				</uni-col>
				<uni-col :span="12">
					<tui-button height="90rpx" type="primary" @click="confirm">确认</tui-button>
				</uni-col>
			</uni-row>
		</view>
	</uni-popup>
</template>
<script setup>
	import { DONE_TASK_LIST_SHOW_FIELD_OPTS } from '@/enum/flw'
	import { ref, reactive, watch } from "vue"
	const emits = defineEmits(['update:searchFormData', 'reset', 'confirm'])
	const props = defineProps({
		searchFormData: {
			type: Object,
			required: true
		},
	})
	// 父子组件-双向数据绑定
	const localSearchFormData = ref({})
	watch(() => props.searchFormData, (newValue, oldValue) => {
		if(newValue !== oldValue){
			localSearchFormData.value = props.searchFormData
		}
	}, {
		deep: true,
		immediate: true
	})
	watch(() => localSearchFormData.value, (newValue, oldValue) => {
		if (newValue !== oldValue) {
			emits('update:searchFormData', localSearchFormData.value)
		}
	}, {
		deep: true,
		immediate: false
	})
	const popRef = ref()
	const open = () => {
		popRef.value.open()
	}
	const reset = () => {
		emits('reset', localSearchFormData.value)
	}
	const confirm = () => {
		popRef.value.close()
		emits('confirm', localSearchFormData.value)
	}
	const close = () => {
		popRef.value.close()
	}
	defineExpose({
		open
	})
</script>
<style lang="scss" scoped>
</style>