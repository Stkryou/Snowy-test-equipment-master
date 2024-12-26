<template>
	<xn-form-container
		:title="formData.id ? '编辑打印模板' : '增加打印模板'"
		:width="600"
		v-model:open="visible"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-form-item label="模板名称：" name="name">
				<a-input v-model:value="formData.name" placeholder="请输入打印模板名称" allow-clear />
			</a-form-item>
			<a-form-item label="分类：" name="category">
				<a-select v-model:value="formData.category" placeholder="请选择分类" :options="categoryOptions" />
			</a-form-item>
			<a-form-item label="模板类型：" name="type">
				<a-radio-group
					v-model:value="formData.type"
					placeholder="请选择模板类型"
					:disabled="!!formData.id"
					:options="typeOptions"
				/>
			</a-form-item>
			<a-form-item label="word模板：" name="content" v-if="formData.type === 'DEFINE'">
				<xn-upload v-model:value="formData.content" placeholder="请上传word模板" accept=".doc,.docx" />
			</a-form-item>
			<a-form-item label="排序码:" name="sortCode">
				<a-input-number v-model:value="formData.sortCode" style="width: 100%" placeholder="请输入排序码" :max="1000" />
			</a-form-item>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="templatePrintForm">
	import tool from '@/utils/tool'
	import { required } from '@/utils/formRules'
	import templatePrintApi from '@/api/flw/templatePrintApi'
	// 默认是关闭状态
	const visible = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})

	// 打开抽屉
	const onOpen = (record) => {
		visible.value = true
		if (record) {
			formData.value = Object.assign({}, record)
		} else {
			formData.value = {
				sortCode: 99,
				type: 'DESIGN'
			}
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		visible.value = false
	}
	// 默认要校验的
	const formRules = {
		name: [required('请输入模板名称')],
		category: [required('请选择分类')],
		type: [required('请选择打印模板类型')],
		content: [required('请上传word模板')]
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value.validate().then(() => {
			templatePrintApi.templatePrintSubmitForm(formData.value, formData.value.id).then(() => {
				onClose()
				emit('successful')
			})
		})
	}
	// 分类
	const categoryOptions = tool.dictList('TEMPLATE_PRINT_CATEGORY')
	// 打印模板类型
	const typeOptions = tool.dictList('TEMPLATE_PRINT_TYPE')
	// 暴露出去
	defineExpose({
		onOpen
	})
</script>
