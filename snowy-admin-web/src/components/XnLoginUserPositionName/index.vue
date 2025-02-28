<template>
	<div>
		<span>{{ values }}</span>
	</div>
</template>

<script setup name="XnLoginUserPositionName">
	import { ref, watch } from 'vue'
	import { isEmpty } from 'lodash-es'
	// eslint-disable-next-line vue/require-prop-types
	const props = defineProps(['record', 'value', 'loginUserInfo'])
	const emit = defineEmits({ change: null, input: null })
	const values = ref(props.value)
	const loginUserInfo = ref(props.loginUserInfo)
	const name = ref('')
	/*const name = ref(props.loginUserInfo.name)*/
	// 监听数据
	watch(
		() => props.record,
		(newVal) => {
			if (!isEmpty(props.record)) {
				const name = props.record.options.defaultValue
				if (!isEmpty(name)) {
					values.value = name
					emit('change', name)
					emit('input', name)
				}
			}
		},
		{ deep: true, immediate: true }
	)
	// 监听数据
	watch(
		() => props.loginUserInfo,
		(newVal) => {
			if (newVal) {
				if (isEmpty(props.value)) {
					const name = loginUserInfo.value ? loginUserInfo.value.positionName : ''
					values.value = name
					emit('change', name)
					emit('input', name)
				} else {
					const name = props.value
					emit('change', name)
					emit('input', name)
				}
			}
		},
		{ deep: true, immediate: true }
	)
</script>
