<template>
	<div class="dashboard-content" :style="{ width }">
		<div
			v-for="(item, index) in data"
			:key="index"
			class="dashboard-item"
			:style="{ 'border-right-color': item.color }"
		>
			<div class="item-label" :style="{ color: item.color }">{{ item.label }}</div>
			<div class="item-value">{{ item.value || '--' }}</div>
		</div>
	</div>
</template>

<script setup>
	const props = defineProps({
		width: {
			type: String,
			default: '60%'
		},
		data: {
			type: Array,
			default: () => []
		}
	})
</script>

<style scoped lang="less">
	.dashboard-content {
		height: 100px;
		display: flex;
		justify-content: space-around;
		align-items: center;
		column-gap: 20px;
		padding: 0 10px;
	}

	.dashboard-item {
		flex: 1;
		min-width: 200px;
		max-width: 450px;
		height: 100px;
		background-color: rgba(10, 175, 246, 0.27);
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		border-right: 4px solid;
		row-gap: 10px;
		font-weight: 700;
		border-radius: 6px 0 0 6px;
		transition: all 0.3s ease;

		&:hover {
			transform: translateY(-2px);
			box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
		}

		.item-label {
			font-size: 14px;
		}

		.item-value {
			font-size: 20px;
			font-weight: 700;
			color: #ffffff;
		}
	}

	@media screen and (max-width: 768px) {
		.dashboard-content {
			flex-wrap: wrap;
			height: auto;
			padding: 10px;
		}

		.dashboard-item {
			min-width: 150px;
			height: 80px;
			margin-bottom: 10px;
		}
	}
</style>
