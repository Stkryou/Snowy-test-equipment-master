<template>
	<view>
		
		<!-- 待办 -->
		<view class="item snowy-shadow" v-if="['todo',].includes(code) && isShow">
			<home-todo></home-todo>
		</view>
		
	</view>
</template>
<script setup>
	import HomeTodo from './home-todo.vue'
	const props = defineProps({
		code: {
			type: String,
			default: '',
			required: true
		},
		isShow: {
			type: Boolean,
			default: false,
			required: true
		},
	})
</script>
<style lang="scss" scoped>
	.img-item {
		margin-bottom: 10rpx;
	}
	.item {
		background-color: #ffffff;
		margin-bottom: 5rpx;
		padding: 10rpx 0;
	}
</style>