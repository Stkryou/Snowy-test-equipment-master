<template>
	<xn-form-container title="审批详情" :width="1000" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<a-descriptions bordered :column="2" class="mt-2">
			<a-descriptions-item label="标题">{{ formData.title }}</a-descriptions-item>
			<a-descriptions-item label="封面图">
				<div v-if="formData.image">
					<a-image :src="formData.image" style="width: 100px; height: 50px; margin-bottom: -10px; margin-top: -10px" />
				</div>
				<span v-else>未上传</span>
			</a-descriptions-item>
			<a-descriptions-item label="内容"><div v-html="formData.content"></div></a-descriptions-item>
		</a-descriptions>
		<a-descriptions bordered :column="2" class="mt-2">
			<a-descriptions-item label="创建人"
				><span>{{ formData.userName }}</span></a-descriptions-item
			>
			<a-descriptions-item label="创建时间"
				><span>{{ formData.createTime }}</span></a-descriptions-item
			>
      <a-descriptions-item label="备注"
				><span>{{ formData.remark }}</span></a-descriptions-item
			>
		</a-descriptions>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="changeStatus" :loading="submitLoading">审批</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizNoticeDetail">
	import bizSystemManagementApi from '@/api/biz/bizSystemManagementApi'
	import { message } from 'ant-design-vue'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)
	// 打开抽屉
	const onOpen = (id) => {
		open.value = true
		if (id) {
			const param = {
				id: id
			}
			bizSystemManagementApi.bizSystemManagementDetail(param).then((data) => {
				formData.value = Object.assign({}, data)
			})
		} else {
			message.warning('未查到该信息')
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formData.value = {}
		open.value = false
}
const changeStatus = () => {
    submitLoading.value = true
      const param = {
        id: formData.value.id,
        currentState:formData.value.currentState
        
			}
			bizSystemManagementApi.bizOfficialchangeStatus(param)
        .then(() => {
            onClose()
            emit('successful')	
				})
				.finally(() => {
					submitLoading.value = false
				})
  }
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
