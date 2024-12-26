<template>
	<view>
		<view v-if="'level/startTaskForm' === $attrs.code">
			<LevelStartTaskForm ref="taskFormRef" v-bind="$attrs" />
		</view>
		<view v-if="'level/userTaskForm' === $attrs.code">
			<LevelUserTaskForm ref="taskFormRef" v-bind="$attrs" />
		</view>
	</view>
</template>
<script setup>
	import LevelStartTaskForm from './level/startTaskForm.vue'
	import LevelUserTaskForm from './level/userTaskForm.vue'
</script>
<style lang="scss" scoped>
</style>