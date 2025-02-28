<template>
	<a-modal
		title="预览"
		:width="700"
		v-model:open="visible"
		:destroy-on-close="true"
		:footer-style="{ textAlign: 'right' }"
		:mask="false"
		:confirmLoading="confirmLoading"
		@ok="onSubmit"
		@cancel="onClose"
	>
		<component ref="customFormRef" :is="customFormsLayouts" />
	</a-modal>
</template>

<script setup name="previewCustomForm">
	import { message } from 'ant-design-vue'
	const visible = ref(false)
	const confirmLoading = ref(false)
	const customFormRef = ref()
	const customFormsLayouts = ref()
	const props = defineProps({
		customFormLoad: { type: Object, default: () => ({}) }
	})
	const onOpen = (url) => {
		if (url) {
			if (
				props.customFormLoad.loadComponent === undefined ||
				typeof props.customFormLoad.loadComponent !== 'function'
			) {
				message.warning('流程业务入口未配置自定义表单动态加载配置')
				return
			}
			visible.value = true
			customFormsLayouts.value = props.customFormLoad.loadComponent(url)
		}
	}
	const onSubmit = () => {
		customFormRef.value.getData().then((value) => {
			message.info(JSON.stringify(value))
		})
	}
	const onClose = () => {
		visible.value = false
	}
	defineExpose({
		onOpen
	})
</script>
