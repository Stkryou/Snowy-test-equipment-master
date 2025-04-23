<template>
	<div class="public-border-box" :style="{ width }">
		<dv-border-box-7
			:style="{ width: '100%', height, color: '#ffffff', border: '1px solid #57C6F8' }"
			backgroundColor="transparent"
			:color="['transparent', '#7AEAF9']"
		>
			<div class="title">
				<SettingOutlined />
				<span>{{ title }}</span>
			</div>
			<slot name="content"></slot>
		</dv-border-box-7>
	</div>
</template>

<script setup>
	const props = defineProps({
		width: {
			type: String,
			default: '330px'
		},
		height: {
			type: String,
			default: '300px'
		},
		title: {
			type: String,
			default: ''
		}
	})
</script>

<style scoped>
	.title {
		height: 45px;
		border-bottom: 1px solid #57c6f8;
		padding-left: 10px;
		display: flex;
		align-items: center;
		gap: 5px;
	}
</style>
