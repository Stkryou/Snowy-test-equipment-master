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
				<!-- <DashboardContentRight :width="'100%'" :data="dataRight" /> -->
			</div>
			<!-- 图标展示 -->
			<div class="dashboard-content">
				<!-- <PublicBorderBox :width="'22.86%'" :height="data1.height" :title="'月度签约总额对比'" :data="data1.data">
                  <template #content>
                      <EchartsLinear :data="linearData" />
                  </template>
              </PublicBorderBox>
              <PublicBorderBox :width="'18.75%'" :height="data1.height" :title="'季度签约总额对比'" :data="data1.data">
                  <template #content>
                      <EchartsLine :data="lineData" />
                  </template>
              </PublicBorderBox> -->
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
				<!-- <PublicBorderBox :width="'22.86%'" :height="data1.height" :title="'商机转化率'">
                  <template #content>
                      <EchartsFunnel :data="conversionData" />
                  </template>
              </PublicBorderBox>
              <PublicBorderBox :width="'39%'" :height="data1.height" :title="'最新合同签订列表'">
                  <template #content>
                      <EchartsTable :headers="tableColumns" :data="formatTableData" />
                  </template>
              </PublicBorderBox> -->
				<PublicBorderBox :width="'49.5%'" :height="data1.height" :title="'采购需求申请表'">
					<template #content>
						<EchartsTable :headers="purchaseRequireColumns" :data="purchaseRequireData" />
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
	import DashboardContentLeft from './components/DashboardContentLeft.vue'
	import DashboardContentRight from './components/DashboardContentRight.vue'
	import PublicBorderBox from './components/publicBorderBox.vue'
	import bizReportApi from '@/api/biz/bizReportApi'
	import bizEquipmentReportApi from '@/api/biz/bizEquipmentReportApi'
	import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
	import purchaseContractApi from '@/api/srm/purchaseContractApi'
	import EchartsLinear from './components/EchartsLinear.vue'
	import EchartsLine from './components/EchartsLine.vue'
	import EchartsPie from './components/EchartsPie.vue'
	import EchartsTable from './components/EchartsTable.vue'
	import EchartsFunnel from './components/EchartsFunnel.vue'
	import dayjs from 'dayjs'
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
	const purchaseRequireData = ref([
		['1', '技术部', '电子笔', 'GX-18754', '电子用品', '支', '15', '万', '2025-4-1'],
		['2', '信息部', '笔记本', 'GX-18764', '电子用品', '本', '25', '元', '2025-4-3'],
		['3', '后勤部', '水桶', 'GX-13426', '日常用品', '个', '35', '元', '2025-4-2'],
		['4', '技术部', '显卡', 'GX-32154', '电子用品', '个', '25', '万', '2025-4-7'],
		['5', '后勤部', '手帕', 'GX-45754', '日常用品', '条', '65', '元', '2025-4-3'],
		['6', '总经办', '圆珠笔', 'GX-45224', '学习用品', '支', '150', '元', '2025-4-1'],
		['7', '信息部', '耳机', 'GX-16432', '电子用品', '个', '35', '元', '2025-4-7'],
		['8', '后勤部', '键盘', 'GX-28954', '电子用品', '个', '25', '元', '2025-4-9']
	])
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

	const dataLeft = ref([
		{ label: '供应商数', value: 568, color: '#FE7E01' },
		{ label: '采购合同总额', value: 345, color: '#26E175' },
		{ label: '采购合同数量', value: 234, color: '#22C0D5' }
		// { label: '项目数量', value: 123, color: '#9776FF' },
		// { label: '合同金额（万元）', value: 45, color: '#10CCC9' },
		// { label: '线索数量', value: 34, color: '#CFE106' }
	])

	// const dataRight = ref([
	// 	{ label: '设备总数', value: 20, color: '#FE7E01' },
	// 	{ label: '待点检数', value: 0, color: '#26E175' },
	// 	{ label: '待维修数', value: 2, color: '#22C0D5' },
	// 	{ label: '待处理工单数', value: 5, color: '#9776FF' },
	// 	{ label: '维修中设备数', value: 3, color: '#10CCC9' },
	// 	{ label: '待处理报修数', value: 8, color: '#CFE106' }
	// ])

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
		//getReportData()
		// getpurchaseRequireData()
	})

	onUnmounted(() => {
		document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
		document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
	})

	//读取大屏数据
	const getScreenData = async () =>{
		try{
			const res = await bigScreenUtilApi.bigScreenGetData()
			console.log(res)
			purchaseRequireData.value = res.purchaseRequireData.map((item, index) => [
				String(index),                 // 原始索引
				item.department,               // 申请部门
				item.materialName,     // 物资名称
				item.specifications,     // 规格型号
				item.purchaseType,         // 采购类型
				item.unit,             // 单位
				item.quantity,         //数量
				'元',		//预算单位
				item.applyDate        // 申请日期
			]);
			// dataLeft.value[0] = res.purchaseRequireData.suplierCount
			// dataLeft.value[1] = res.purchaseRequireData.totalAmount
			// dataLeft.value[2] = res.purchaseRequireData.contractCount

		}catch(error){
			console.error('数据请求失败:', error)
		}
	}

	// 读取大屏数据
	const getData = async () => {
		try {
			const res = await bizReportApi.bizReportBigScreen()
			console.log(res)
			localStorage.setItem('bigScreenData', JSON.stringify(res))
			dataLeft.value[0].value = res.customerCount
			dataLeft.value[1].value = res.businessCount
			dataLeft.value[2].value = res.contractCount
			// dataLeft.value[3].value = res.projectCount
			// dataLeft.value[4].value = res.totalContractAmount
			// dataLeft.value[5].value = res.clueCount
			// dataRight.value[0].value = res.equipmentCount
			// dataRight.value[1].value = res.inspectionCount
			// dataRight.value[2].value = res.repairCount
			// dataRight.value[3].value = res.workOrderCount
			// dataRight.value[4].value = res.repairingCount
			// dataRight.value[5].value = res.repairingRepairCount
			linearData.value = res.monthlySigningAmount
			lineData.value = res.quarterlySigningAmount
			yearData.value = res.annualSigningAmount
			// pieData.value = res.faultRank
			tableData.value = res.contractList
			// purchaseData.value = res.purchaseMes
			conversionData.value = res.businessConversionRate
			console.log(tableData.value)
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

		// if (purchaseData.value.length) {
		// 	purchaseData.value.forEach((item, index) => {
		// 		purchaseFormatData.value[index] = [
		// 			item.code,
		// 			item.createTime,
		// 			item.breakDownDescription,
		// 			item.repairUserName,
		// 			item.duration
		// 		]
		// 	})
		// }
	}
	// 获取采购申请数据
	// const getpurchaseRequireData = async () => {
	// 	try {
	// 		// 直接打印原始响应，避免JSON.parse
	// 		const res = await purchaseContractApi.purchaseContractList({})
	// 		console.log('[接口原始数据]', res)

	// 		// 暴力数据校验
	// 		if (!res?.data) throw new Error('接口返回数据为空！')

	// 		// 数据转换（适配你的接口字段）
	// 		purchaseRequireData.value = res.data.map((item, index) => [
	// 			index + 1, // 序号
	// 			item.createUserName || '未知部门', // 申请部门
	// 			formatContractType(item.contractType), // 采购类型
	// 			'台', // 单位（按需修改）
	// 			item.contractName || '未命名物资', // 物资名称
	// 			item.contractNo || '无规格', // 规格型号
	// 			item.amount ?? 0, // 数量
	// 			'万元', // 预算单位
	// 			dayjs(item.createTime).format('YYYY-MM-DD') // 申请日期
	// 		])
	// 	} catch (error) {
	// 		console.error('[致命错误]', error)
	// 		purchaseRequireData.value = [['加载失败', '请检查控制台', error.message]]
	// 	}
	// }
	// // 辅助函数：转换合同类型
	// const formatContractType = (type) => {
	// 	const map = { 1: '设备采购', 2: '服务采购' }
	// 	return map[type] || type || '其他类型'
	// }

	const onOpen = ()=>{

	}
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
</style>
