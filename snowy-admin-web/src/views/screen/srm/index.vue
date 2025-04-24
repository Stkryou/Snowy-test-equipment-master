<template>
	<div class="equipementNewScreen">
		<div ref="equipmentContainer" class="dashboard-equipmentContainer">
			<!-- 全屏控制按钮 -->
			<div class="fullscreen-btn" @click="toggleFullscreen">
				<span style="color: white" v-if="!isFullscreen">
					<svg
						t="1741336789315"
						class="icon"
						viewBox="0 0 1024 1024"
						version="1.1"
						xmlns="http://www.w3.org/2000/svg"
						p-id="21008"
						width="40"
						height="40"
					>
						<path
							d="M285.866667 810.666667H384v42.666666H213.333333v-170.666666h42.666667v98.133333l128-128 29.866667 29.866667-128 128z m494.933333 0l-128-128 29.866667-29.866667 128 128V682.666667h42.666666v170.666666h-170.666666v-42.666666h98.133333zM285.866667 256l128 128-29.866667 29.866667-128-128V384H213.333333V213.333333h170.666667v42.666667H285.866667z m494.933333 0H682.666667V213.333333h170.666666v170.666667h-42.666666V285.866667l-128 128-29.866667-29.866667 128-128z"
							fill="currentColor"
							p-id="21009"
						></path>
					</svg>
				</span>
				<span v-else>
					<svg
						t="1741336854065"
						class="icon"
						viewBox="0 0 1024 1024"
						version="1.1"
						xmlns="http://www.w3.org/2000/svg"
						p-id="22150"
						width="40"
						height="40"
					>
						<path
							d="M354.133333 682.666667H256v-42.666667h170.666667v170.666667H384v-98.133334L243.2 853.333333l-29.866667-29.866666L354.133333 682.666667z m358.4 0l140.8 140.8-29.866666 29.866666-140.8-140.8V810.666667h-42.666667v-170.666667h170.666667v42.666667h-98.133334zM354.133333 384L213.333333 243.2l29.866667-29.866667L384 354.133333V256h42.666667v170.666667H256V384h98.133333z m358.4 0H810.666667v42.666667h-170.666667V256h42.666667v98.133333L823.466667 213.333333l29.866666 29.866667L712.533333 384z"
							fill="currentColor"
							p-id="22151"
						></path>
					</svg>
				</span>
			</div>
			<!-- 原有内容保持不变 -->
			<dv-decoration-2 style="height: 5px" />
			<ScreenHeader />
			<!-- 数据展示 -->
			<div class="dashboard-content">
				<DashboardContentLeft :width="'100%'" :data="dataLeft" />
			</div>
			<!-- 图标展示 -->
			<div class="dashboard-content">
				<PublicBorderBox :width="'49%'" :height="data1.height" :title="'采购合同月购总额'" :data="data1.data">
					<template #content>
						<EchartsLinear :type="'odd'" :data="linearData" />
					</template>
				</PublicBorderBox>
				<PublicBorderBox :width="'49%'" :height="data1.height" :title="'采购合同季度总额'" :data="data1.data">
					<template #content>
						<EchartsLine :data="linearData" />
					</template>
				</PublicBorderBox>
			</div>
			<div class="dashboard-content">
				<PublicBorderBox :width="'49.5%'" :height="data1.height" :title="'采购需求申请表'">
					<template #content>
						<div v-if="isLoading" class="loading-container">
							<div class="loading-spinner"></div>
							<div class="loading-text">数据加载中...</div>
						</div>
						<EchartsTable v-else :headers="purchaseRequireColumns" :data="purchaseRequireData" />
					</template>
				</PublicBorderBox>
				<PublicBorderBox :width="'49.5%'" :height="data1.height" :title="'采购入库列表'">
					<template #content>
						<EchartsTable :headers="purchaseStockColumns" :data="purchaseFormatData" />
					</template>
				</PublicBorderBox>
			</div>
		</div>
	</div>
</template>

<script setup>
	import { ref, onMounted } from 'vue'
	import ScreenHeader from './components/screenHeader.vue'
	import DashboardContentLeft from './components/DashboardContent.vue'
	import PublicBorderBox from './components/publicBorderBox.vue'
	import bizReportApi from '@/api/biz/bizReportApi'
	import EchartsLinear from './components/EchartsLinear.vue'
	import EchartsLine from './components/EchartsLine.vue'
	import EchartsTable from './components/EchartsTable.vue'
	import bigScreenUtilApi from '@/api/srm/bigScreenUtilApi'
	const equipmentContainer = ref(null)
	const isFullscreen = ref(false)
	// 月度签约总额对比
	const linearData = ref([])
	// 季度签约总额对比
	const lineData = ref([])
	// 年度签约总额对比
	const yearData = ref([])
	// 设备故障排行
	const pieData = ref([])
	// 合同签订列表
	const tableData = ref([])
	// 采购入库列表
	const purchaseData = ref([])
	// 商机转化率
	const conversionData = ref([])

	// 设备故障维修工时
	const equipmentHours = ref([])
	// 采购需求申请表
	const purchaseRequireData = ref([['--', '--', '--', '--', '--', '--', '--', '--', '--']])
	const purchaseRequireColumns = [
		'序号',
		'申请部门',
		'物资名称',
		'规格型号',
		'采购类型',
		'单位',
		'数量',
		'预算单位',
		'申请日期'
	]

	// const tableColumns = ['合同名称', '合同编号', '合同类型', '总金额（元）', '签订时间']
	// 采购入库申请表
	let purchaseFormatData = ref([
		['1', '001', '电子笔', '电子用品', '15', '个', '2025-4-3'],
		['2', '002', '笔记本', '电子用品', '25', '本', '2025-4-4'],
		['3', '003', '水桶', '日常用品', '35', '个', '2025-4-12'],
		['4', '004', '显卡', '电子用品', '25', '个', '2025-4-17'],
		['5', '005', '手帕', '日常用品', '65', '条', '2025-4-30'],
		['6', '006', '圆珠笔', '学习用品', '150', '支', '2025-4-10'],
		['7', '007', '耳机', '电子用品', '35', '个', '2025-4-8'],
		['8', '008', '键盘', '电子用品', '25', '个', '2025-4-11']
	])
	const purchaseStockColumns = ['序号', '物品编号', '物品名称', '物品类型', '数量', '单位', '入库时间']
	let formatTableData = ref([])

	const isDataLoaded = ref(false)
	const dataLeft = ref([
		{ label: '供应商数', value: '', color: '#FE7E01' },
		{ label: '采购合同总额', value: '', color: '#26E175' },
		{ label: '采购合同数量', value: '', color: '#22C0D5' }
	])

	const data1 = ref({
		width: '300px',
		height: '390px',
		title: '123',
		data: {
			grid: {
				top: '25%',
				left: '10%',
				right: '10%',
				bottom: '15%'
			},
			tooltip: {
				trigger: 'axis',
				backgroundColor: 'rgba(0,0,0,0.7)'
			},
			xAxis: {
				type: 'category',
				axisLabel: { color: '#fff' },
				axisLine: { lineStyle: { color: '#4A90E2' } }
			},
			yAxis: {
				type: 'value',
				axisLabel: { color: '#fff' },
				splitLine: { lineStyle: { color: 'rgba(255,255,255,0.2)' } }
			},
			series: [
				{
					type: 'bar',
					data: [10, 20, 30, 40, 50, 60, 70]
				}
			]
		}
	})

	const isLoading = ref(false)

	// 切换全屏状态
	const toggleFullscreen = () => {
		if (!document.fullscreenElement) {
			const el = equipmentContainer.value
			if (el.requestFullscreen) el.requestFullscreen()
			else if (el.webkitRequestFullscreen) el.webkitRequestFullscreen()
		} else {
			if (document.exitFullscreen) document.exitFullscreen()
			else if (document.webkitExitFullscreen) document.webkitExitFullscreen()
		}
	}

	// 监听全屏状态变化
	const fullscreenChangeHandler = () => {
		isFullscreen.value = !!document.fullscreenElement
	}

	onMounted(() => {
		document.addEventListener('fullscreenchange', fullscreenChangeHandler)
		document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
		getData()
		getScreenData()
	})

	onUnmounted(() => {
		document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
		document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
	})

	//读取大屏数据
	const getScreenData = async () => {
		try {
			isLoading.value = true
			const res = await bigScreenUtilApi.bigScreenGetData()
			purchaseRequireData.value = res.purchaseRequireData.map((item, index) => [
				String(index + 1), // 序号（从1开始）
				item.department || '--', // 申请部门
				item.materialName || '--', // 物资名称
				item.specifications || '--', // 规格型号
				item.purchaseType || '--', // 采购类型
				item.unit || '--', // 单位
				item.quantity || '--', // 数量
				'元', // 预算单位
				item.applyDate || '--' // 申请日期
			])
		} catch (error) {
			purchaseRequireData.value = [['数据加载失败', '请稍后重试', '--', '--', '--', '--', '--', '--', '--']]
		} finally {
			isLoading.value = false
		}
	}

	// 读取大屏数据
	const getData = async () => {
		try {
			const res = await bizReportApi.bizReportBigScreen()

			localStorage.setItem('bigScreenData', JSON.stringify(res))
			dataLeft.value[0].value = res.customerCount
			dataLeft.value[1].value = res.businessCount
			dataLeft.value[2].value = res.contractCount
			isDataLoaded.value = true

			linearData.value = res.monthlySigningAmount
			lineData.value = res.quarterlySigningAmount
			yearData.value = res.annualSigningAmount

			tableData.value = res.contractList

			conversionData.value = res.businessConversionRate

			if (tableData.value.length) {
				tableData.value.forEach((item, index) => {
					formatTableData.value[index] = [
						item.contractName,
						item.contractNumber,
						item.contractType,
						item.totalAmount,
						item.signingTime
					]
				})
			}
		} catch (error) {
			console.error('数据请求失败:', error)
		}
	}

	const onOpen = () => {}
</script>

<style scoped lang="less">
	.dashboard-equipmentContainer {
		position: relative;
	}

	/* 新增全屏按钮样式 */
	.fullscreen-btn {
		position: absolute;
		top: 4px;
		right: 4px;
		z-index: 999;
		cursor: pointer;
		color: rgba(255, 255, 255, 0.8);
		background: rgba(0, 0, 0, 0.3);
		padding: 8px;
		border-radius: 4px;
		transition: all 0.3s;
	}

	.fullscreen-btn:hover {
		background: rgba(0, 0, 0, 0.5);
		color: #fff;
	}

	/* 保持原有其他样式不变 */
	.dashboard-equipmentContainer {
		height: auto;
		background-color: #063d55;
		overflow: hidden;
		position: relative;

		.dashboard-content {
			padding: 20px;
			box-sizing: border-box;
			display: flex;
			justify-content: space-between;
			align-items: center;
		}
	}

	.content-box {
		padding-left: 10px;
	}

	.loading-container {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		height: 100%;
	}

	.loading-spinner {
		width: 40px;
		height: 40px;
		border: 4px solid rgba(255, 255, 255, 0.1);
		border-radius: 50%;
		border-top-color: #fff;
		animation: spin 1s linear infinite;
	}

	.loading-text {
		margin-top: 10px;
		color: #fff;
		font-size: 14px;
	}

	@keyframes spin {
		to {
			transform: rotate(360deg);
		}
	}
</style>
