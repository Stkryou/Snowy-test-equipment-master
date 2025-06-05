<template>
	<div ref="container" style="width:100%;height:100%;"></div>
  </template>
  <script setup>
  import { ref, watch, onMounted } from "vue"
  import { Pie } from "@antv/g2plot"
  const props = defineProps({ data: { type: Array, default: () => [] } })
  const container = ref()
  let plot = null
  onMounted(() => {
	plot = new Pie(container.value, {
	  data: props.data,
	  angleField: "value",
	  colorField: "type",
	  radius: 0.8,
	  label: { type: "inner", offset: "-30%", content: "{name}: {value}" },
	  legend: false
	})
	plot.render()
  })
  watch(() => props.data, (val) => {
	if (plot) plot.changeData(val)
  })
  </script>
