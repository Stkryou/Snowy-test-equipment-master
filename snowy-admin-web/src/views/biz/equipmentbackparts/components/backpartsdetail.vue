<template>
	<div>
		<a-card :style="{ minHeight: minHeight }" v-if="shouldRender">
			<a-descriptions bordered :column="1" :title="title">
				<!-- 基本信息部分 -->
				<a-descriptions-item label="备件编号">
					<a-input v-if="editable" v-model:value="editData.number" />
					<span v-else>{{ data.number || 'BP001' }}</span>
				</a-descriptions-item>

				<a-descriptions-item label="备件名称">
					<a-input v-if="editable" v-model:value="editData.name" />
					<span v-else>{{ data.name || '压铸模具' }}</span>
				</a-descriptions-item>

				<a-descriptions-item label="规格型号">
					<a-input v-if="editable" v-model:value="editData.specification" />
					<span v-else>{{ data.specification || '适用于纯合金气缸盖面压铸，尺寸精度：80.06mm' }}</span>
				</a-descriptions-item>

				<a-descriptions-item label="备件数量">
					<a-input-number v-if="editable" v-model:value="editData.count" :min="1" />
					<span v-else>{{ data.count || '15' }}</span>
				</a-descriptions-item>

				<a-descriptions-item label="单位">
					<a-input v-if="editable" v-model:value="editData.unit" />
					<span v-else>{{ data.unit || '套' }}</span>
				</a-descriptions-item>

				<a-descriptions-item label="生产厂家">
					<a-input v-if="editable" v-model:value="editData.manufacturer" />
					<span v-else>{{ data.manufacturer || '东莞精制科技有限公司' }}</span>
				</a-descriptions-item>

				<a-descriptions-item label="是否为易损件">
					<a-radio-group v-model:value="currentIsWear" :disabled="!editable">
						<a-radio :value="true">是</a-radio>
						<a-radio :value="false">否</a-radio>
					</a-radio-group>
				</a-descriptions-item>
			</a-descriptions>

			<div style="margin-top: 16px; text-align: right">
				<template v-if="editable">
					<a-button style="margin-right: 8px" @click="cancelEdit">取消</a-button>
					<a-button type="primary" @click="handleSubmit">保存</a-button>
				</template>
				<a-button v-else type="primary" @click="startEdit">编辑</a-button>
			</div>
		</a-card>
	</div>
</template>

<script setup>
import { ref, watch, computed } from 'vue';
import { message } from 'ant-design-vue';
import bizEquipmentBackPartsApi from '@/api/biz/bizEquipmentBackPartsApi'

const props = defineProps({
	data: {
		type: Object,
		default: () => ({
			number: 'BP001',
			name: '压铸模具',
			specification: '适用于纯合金气缸盖面压铸，尺寸精度：80.06mm',
			count: '15',
			unit: '套',
			manufacturer: '东莞精制科技有限公司',
			isWear: false
		})
	},
	title: {
		type: String,
		default: '基本信息'
	},
	minHeight: {
		type: String,
		default: '400px'
	},
	shouldRender: {
		type: Boolean,
		default: true
	},
	updateApi: {
		type: Function,
		default: bizEquipmentBackPartsApi
	}
});

const emit = defineEmits(['update-success']);

const editable = ref(false);
const editData = ref({});
const currentIsWear = computed({
	get: () => editable.value ? editData.value.isWear : props.data.isWear,
	set: (val) => {
		if (editable.value) {
			editData.value.isWear = val;
		}
	}
});
// 开始编辑
const startEdit = () => {
	editData.value = JSON.parse(JSON.stringify(props.data));
	editable.value = true;
};

// 取消编辑
const cancelEdit = () => {
	editable.value = false;
};

// 提交编辑
const handleSubmit = async () => {
	try {
		if (props.updateApi) {
			await bizEquipmentBackPartsApi.equipmentBackPartsSubmitForm(editData.value, true);
			message.success('更新成功');
			emit('update-success', editData.value);
			editable.value = false;
		} else {
			console.warn('没有提供更新接口');
			message.warning('没有提供更新接口');
		}
	} catch (error) {
		message.error('更新失败: ' + (error.message || '未知错误'));
		console.error('更新失败:', error);
	}
};

// 监听props.data变化
watch(() => props.data, (newVal) => {
	editData.value = JSON.parse(JSON.stringify(newVal));
}, { immediate: true, deep: true });
</script>

<style scoped>
/* 添加一些样式优化 */
:deep(.ant-descriptions-item-label) {
	width: 120px;
	font-weight: 500;
	color: rgba(0, 0, 0, 0.85);
}

:deep(.ant-descriptions-item-content) {
	color: rgba(0, 0, 0, 0.65);
}

:deep(.ant-radio-wrapper) {
	margin-right: 16px;
}

:deep(.ant-input),
:deep(.ant-input-number) {
	width: 100%;
}
</style>
