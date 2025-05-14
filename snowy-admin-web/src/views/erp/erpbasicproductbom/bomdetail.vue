<template>
	<a-card :style="{ minHeight: minHeight }">
	  <a-descriptions bordered column={1} :title="title">
		<template v-for="(value, key) in data" v-if="key !== 'id' && key !== 'productId'">
		  <a-descriptions-item :label="key.replace(/([A-Z])/g, ' $1')">
			{{ formatValue(value) }}
		  </a-descriptions-item>
		</template>
	  </a-descriptions>
	</a-card>
  </template>

  <script setup>
  import { computed } from 'vue';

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
	}
  });

  const formatValue = (value) => {
	// 格式化值的逻辑
	return value;
  };
  </script>
