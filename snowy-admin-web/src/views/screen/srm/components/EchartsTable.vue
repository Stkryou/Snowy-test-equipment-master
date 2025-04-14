<template class="mg-t-10">
	<dv-scroll-board :config="config" style="width: 100%; height: 330px; margin-top: 0px" />
	<!-- <a-table :columns="config" :data-source="data"></a-table> -->
</template>

<script setup>
	import dayjs from 'dayjs'
	const props = defineProps({
		data: {
			type: Array,
			default: () => []
		},
		headers: {
			type: Array,
			default: () => []
		}
	})
	const config = {
		header: ['序号', '申请部门', '物资名称', '规格型号', '采购类型', '单位', '数量', '预算单位', '预算总额'],
		headerHeight: 40,
		rowHeight: 30,
		colWidth: [80, 200, 300, 300, 150, 80, 80, 150, 250],
		data: props.data,
		headerStyle: 'background: #1E2D45; color: #fff; font-weight: bold;',
		rowStyle: 'color: #333; border-bottom: 1px solid #eee;',
		renderCell: (value) => ({
			content: value,
			attrs: { title: value } // 悬浮提示
		})
	}

	// 监听props变化
	watch(
		() => props.data,
		() => {
			chartData()
		},
		{ deep: true }
	)

	const chartData = () => {
		console.log(props.data)
		config.header = props.headers
		console.log(props.data)
		if (props.data.length) {
			config.data = props.data
			// props.data.forEach((item, index) => {
			//     config.data[index] = [item.contractName, item.contractNumber, item.contractType, item.totalAmount, item.signingTime]
			// })
		}

		// props.data.forEach((item,index)=>{
		//     config.data[index]=[item.contractName,item.contractNumber,item.contractType,item.totalAmount,item.signingTime]
		// })

		// props.data.forEach((item, index) => {

		// })
	}

	chartData()
</script>
<style scoped lang="less">
	.mg-t-10 {
		margin-top: 10px;
	}
	// 覆盖可能影响文字展示的样式
	.dv-scroll-board th,
	.dv-scroll-board td {
		white-space: normal; /* 允许文字换行 */
		overflow: visible; /* 防止内容被隐藏 */
		box-sizing: border-box; /* 确保宽度计算合理 */
	}
</style>
