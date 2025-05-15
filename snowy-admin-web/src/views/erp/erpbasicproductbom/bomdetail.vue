<template>
	
	<div>
		<a-card :style="{ minHeight: minHeight }" v-if="shouldRender">
			<a-descriptions bordered column={1} :title="title">
				<template v-for="(value, key) in data" v-if="key !== 'id' && key !== 'productId'">
					<a-descriptions-item :label="key.replace(/([A-Z])/g, ' $1')">
						{{ formatValue(value) }}
					</a-descriptions-item>
				</template>
			</a-descriptions>
		</a-card>
	</div>
</template>

<script setup>

const props = defineProps({
	data: {
		type: Object,
		default: () => ({})
	},
	title: {
		type: String,
		default: '详情'
	},
	minHeight: {
		type: String,
		default: '400px'
	},
	shouldRender: {
		type: Boolean,
		default: true
	}
});

const formatValue = (value) => {
	// 格式化值的逻辑
	return value;
};
</script>
