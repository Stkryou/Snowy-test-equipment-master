<template>
	<div ref="jcmyContainer" class="park-overview">
		<!-- 顶部标题 -->
		<div ref="jcmyContainer" class="dashboard-jcmyContainer">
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
			<screenHeader />
		</div>
		<!-- 主体内容 -->
		<div class="main-content">
			<!-- 左侧信息区 -->
			<div class="left-panel">
				<!-- ①园区简介 -->
				<div class="section park-intro">
					<h3 style="font-size: 20px; text-align: center">园区简介</h3>
					<div class="section-content">
						<textarea
							@click="toggleEditing('parkIntro')"
							v-model="parkIntroText"
							v-if="isEditing.parkIntro"
							ref="textareaRef"
							class="editable-text"
							placeholder="请输入内容..."
							rows="5"
						></textarea>
						<!-- 非编辑状态显示内容 -->
						<div v-else class="display-content" @click="toggleEditing('parkIntro')">
							{{ parkIntroText || '点击输入园区简介...' }}
						</div>
						<div class="action-buttons" v-if="isEditing.parkIntro">
							<a-button style="margin-right: 8px" @click="onClose('parkIntro')">关闭</a-button>
							<a-button type="primary" @click="saveText('parkIntro')">保存</a-button>
						</div>
					</div>
				</div>
				<!-- ②园区规划 -->
				<div class="section park-plan">
					<h3 style="font-size: 20px; text-align: center">园区规划</h3>
					<div class="plan-content">
						<!-- 第一组饼图+按钮 -->
						<div class="chart-row">
							<div class="chart-wrapper">
								<div class="chart-container">
									<EchartsPie :data="pieData" class="chartEc-hartsPie" />
								</div>
								<div style="color: white; font-weight: bold; font-size: 24px">土地规划(公顷)</div>
								<div class="data-display">
									<div class="data-row">
										<div class="data-value">6000</div>
										<div class="data-value">1813</div>
										<div class="data-value">1650</div>
									</div>
									<div class="data-row">
										<div class="data-label">规划面积</div>
										<div class="data-label">建成面积</div>
										<div class="data-label">工业用地</div>
									</div>
								</div>
							</div>

							<!-- 第二组饼图+按钮 -->
							<div class="chart-wrapper">
								<div class="chart-container">
									<EchartsPie :data="pieData1" class="chartEc-hartsPie" />
								</div>
								<div style="color: white; font-weight: bold; font-size: 24px">厂房规划(公顷)</div>
								<div class="data-display">
									<div class="data-row">
										<div class="data-value">21</div>
										<div class="data-value">5</div>
										<div class="data-value">2.2</div>
									</div>
									<div class="data-row">
										<div class="data-label">规划面积</div>
										<div class="data-label">建成面积</div>
										<div class="data-label">日用面积</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- ④企业库 -->
				<div class="section company-info">
					<h3 style="font-size: 20px; text-align: center">企业库</h3>
					<div class="enterprise-stats">
						<div v-for="(item, index) in enterpriseData" :key="index" class="stat-item">
							<div class="stat-value">{{ item.value }}</div>
							<div class="stat-label">{{ item.name }}</div>
						</div>
					</div>
				</div>
			</div>
			<!-- 中间图片区 -->
			<div class="center-panel">
				<!-- ③园区图片 -->
				<div class="section park-image">
					<img src="./component/订单详情图片.png" alt="园区图片" />
				</div>
			</div>
			<!-- 右侧产业区 -->
			<div class="right-panel">
				<!-- ⑤产业园区介绍 -->
				<div class="section industry-info">
					<h3 style="font-size: 20px; text-align: center">产业园区介绍</h3>
					<div class="section-content1">
						<textarea
							@click="toggleEditing('industryIntro')"
							v-model="industryIntroText"
							v-if="isEditing.industryIntro"
							ref="textareaRef"
							class="editable-text"
							placeholder="请输入内容..."
							rows="5"
						></textarea>
						<!-- 非编辑状态显示内容 -->
						<div v-else class="display-content" @click="toggleEditing('industryIntro')">
							{{ industryIntroText || '点击输入园区介绍...' }}
						</div>
						<div class="action-buttons" v-if="isEditing.industryIntro">
							<a-button style="margin-right: 8px" @click="onClose('industryIntro')">关闭</a-button>
							<a-button type="primary" @click="saveText('industryIntro')">保存</a-button>
						</div>
					</div>
					<div class="industry-content">
						<div class="industry-buttons">
							<button @click="navigate('https://hjtj.cnemc.cn')">税收奖励</button>
							<button>土地优惠</button>
							<button>投资补助</button>
						</div>
						<div class="industry-buttons">
							<button>上市奖励</button>
							<button>产业培育</button>
							<button>创新奖励</button>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- ⑥底部导航 -->
		<div class="footer-nav">
			<template v-for="item in navItems" :key="item.id">
				<a v-if="item.external" :href="item.path" target="_blank" rel="noopener noreferrer" class="nav-item">
					{{ item.name }}
					<span class="nav-actions">
						<button @click.stop="editItem(item)" class="edit-btn">📝</button>
						<button @click.stop="deleteItem(item.id)" class="delete-btn">✖️</button>
					</span>
				</a>

				<div v-else class="nav-item" @click="navigate(item)">
					{{ item.name }}
					<span class="nav-actions">
						<button @click.stop="editItem(item)" class="edit-btn">📝</button>
						<button @click.stop="deleteItem(item.id)" class="delete-btn">✖️</button>
					</span>
				</div>
			</template>
		</div>
		<!-- 底部编辑框内容编辑 -->
		<template v-if="showDialog">
			<div class="dialog-overlay">
				<div class="dialog">
					<h3>{{ IsEditing ? '编辑导航项' : '添加导航项' }}</h3>

					<div class="form-group">
						<label>名称：</label>
						<input v-model="newItem.name" placeholder="输入导航名称" />
					</div>

					<div class="form-group">
						<label>链接地址：</label>
						<input v-model="newItem.path" placeholder="输入链接地址" />
					</div>

					<div class="action-buttons">
						<a-button style="margin-right: 8px" @click="showDialog = false">关闭</a-button>
						<a-button type="primary" @click="saveItem" class="primary">保存</a-button>
					</div>
				</div>
			</div>
		</template>
		<!-- 管理按钮 -->
		<div class="nav-management">
			<button @click="addNewItem" class="add-btn">+ 新增导航</button>
		</div>
	</div>
</template>
<script setup>
	import screenHeader from './component/screenHeader.vue'
	import { ref, watch, nextTick, onMounted, onUnmounted } from 'vue'
	import EchartsPie from './component/EchartsPie.vue'
	// 导航配置数据
	const navItems = ref([
		{ id: 1, name: '园区概况', path: '/park-overview', external: false },
		{ id: 2, name: '生态环保', path: 'https://hjtj.cnemc.cn', external: true }
	])
	// 编辑状态
	const editingItem = ref(null)
	const IsEditing = ref(false)
	const showDialog = ref(false)
	const newItem = ref({
		name: '',
		path: '',
		external: false
	})

	// 添加新导航项
	const addNewItem = () => {
		newItem.value = {
			name: '',
			path: '',
			external: false
		}
		IsEditing.value = false
		showDialog.value = true
	}

	// 编辑现有项
	const editItem = (item) => {
		editingItem.value = item
		newItem.value = { ...item }
		IsEditing.value = true
		showDialog.value = true
	}

	// 保存更改
	const saveItem = () => {
		if (IsEditing.value) {
			// 更新现有项
			const index = navItems.value.findIndex((item) => item.id === editingItem.value.id)
			navItems.value[index] = { ...newItem.value }
		} else {
			// 添加新项
			navItems.value.push({
				id: Date.now(), // 使用时间戳作为临时ID
				...newItem.value
			})
		}
		showDialog.value = false
	}

	// 删除项
	const deleteItem = (id) => {
		navItems.value = navItems.value.filter((item) => item.id !== id)
	}
	// 从本地存储加载
	const loadNavItems = () => {
		const saved = localStorage.getItem('navItems')
		if (saved) navItems.value = JSON.parse(saved)
	}

	// 保存到本地存储
	watch(
		navItems,
		(newVal) => {
			localStorage.setItem('navItems', JSON.stringify(newVal))
		},
		{ deep: true }
	)

	// 导航跳转方法
	const navigate = (item) => {
		if (item.external) {
			window.open(item.path, '_blank')
		} else {
			// 内部路由，使用vue-router跳转
			// router.push(item.path)
			window.location.href = item.path
		}
	}
	//饼图
	const pieData = ref([
		{ value: 40, name: 'A' },
		{ value: 20, name: 'B' },
		{ value: 40, name: 'F' }
	])
	const pieData1 = ref([
		{ value: 50, name: 'C' },
		{ value: 30, name: 'D' },
		{ value: 20, name: 'E' }
	])
	const textareaRef = ref(null)
	const isEditing = ref({
		parkIntro: false,
		industryIntro: false
	})
	// 自动聚焦文本框
	watch(isEditing, async (newVal) => {
		if (newVal.parkIntro || newVal.industryIntro) {
			await nextTick()
			textareaRef.value?.focus()
		}
	})
	// 定义企业库数据
	const enterpriseData = ref([
		{
			name: '入驻企业',
			value: 120
		},
		{
			name: '线上企业',
			value: 40
		},
		{
			name: '投产企业',
			value: 110
		},
		{
			name: '在建企业',
			value: 3
		}
	])
	const jcmyContainer = ref(null)
	const isFullscreen = ref(false)
	// 这里可以引入相关的数据和逻辑
	// 监听全屏状态变化
	const fullscreenChangeHandler = () => {
		isFullscreen.value = !!document.fullscreenElement
	}
	// 切换全屏状态
	const toggleFullscreen = () => {
		if (!document.fullscreenElement) {
			const el = jcmyContainer.value
			if (el.requestFullscreen) el.requestFullscreen()
			else if (el.webkitRequestFullscreen) el.webkitRequestFullscreen()
		} else {
			if (document.exitFullscreen) document.exitFullscreen()
			else if (document.webkitExitFullscreen) document.webkitExitFullscreen()
		}
	}
	onMounted(() => {
		document.addEventListener('fullscreenchange', fullscreenChangeHandler)
		document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
		// getData()
		// getScreenData()
		console.log(pieData.value)
		loadNavItems()
	})

	onUnmounted(() => {
		document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
		document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
	})
	// 从 localStorage 加载已保存的数据
	const parkIntroText = ref(localStorage.getItem('parkIntroText') || '')
	const industryIntroText = ref(localStorage.getItem('industryIntroText') || '')
	// 保存文本
	const saveText = (type) => {
		try {
			if (type === 'parkIntro') {
				localStorage.setItem('parkIntroText', parkIntroText.value)
				alert('园区简介保存成功！')
			} else if (type === 'industryIntro') {
				localStorage.setItem('industryIntroText', industryIntroText.value)
				alert('产业园区介绍保存成功！')
			}
			// 修正：只修改对应类型的编辑状态
			isEditing.value[type] = false
		} catch (error) {
			console.error('保存失败:', error)
			alert('保存失败，请稍后重试')
		}
	}
	// 点击切换编辑状态
	const toggleEditing = (type) => {
		isEditing.value[type] = !isEditing.value[type]
	}
	// 关闭抽屉
	const onClose = (type) => {
		isEditing.value[type] = false
	}
</script>

<style scoped>
	.park-overview {
		position: relative;
		width: 100%;
		height: 100%;
		background: rgb(6 61 85);
		display: flex;
		flex-direction: column;
		/* min-width: 1200px; 最小宽度，避免过窄 */
		min-height: 100vh;
		transform-origin: top left;
		overflow: auto;
	}

	.dashboard-jcmyContainer {
		position: relative;
	}
	.dashboard-jcmyContainer {
		height: auto;
		background-color: rgb(6 61 85);
		overflow: hidden;
		position: relative;
	}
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
	.content-box {
		padding-left: 10px;
	}
	.main-content {
		display: flex;
		flex: 1;
		/* flex-wrap: wrap; 允许换行 */
		padding: 20px;
		gap: 20px;
		overflow: hidden;
		/* overflow-y: auto; */
		/* scrollbar-width: none;
		-ms-overflow-style: none; */
		/* min-width: 1600px; 设置最小宽度，确保内容不会被挤压 */
	}

	.left-panel,
	.right-panel,
	.center-panel {
		height: calc(100vh - 200px); /* 动态高度计算 */
		overflow-x: auto;
		scrollbar-width: thin; /* 现代浏览器细滚动条 */
	}
	.left-panel {
		overflow: visible;
		display: flex;
		flex-direction: column;
		gap: 20px;
		width: 30%;
		flex-shrink: 1; /* 允许收缩 */
	}
	.right-panel {
		flex-shrink: 1; /* flex: 1; */
		display: flex;
		/* flex-direction: center;
		justify-items: center; */
		align-items: center;
		width: 30%;
		flex-shrink: 1;
		min-width: 100px;
		overflow: visible;
	}
	.center-panel {
		width: 40%;
		flex-shrink: 1;
		min-width: 100px;
		overflow: visible;
		/* width: 20%; */
	}
	.section {
		background: rgba(255, 255, 255, 0.08);
		border-radius: clamp(8px, 1vw, 16px);
		padding: clamp(12px, 1.5vw, 24px);
		/* padding: 18px; */
		color: #fff;
		min-height: 0;
		/* overflow: auto; */
		word-break: break-word;
		scrollbar-width: none;
		-ms-overflow-style: none;
		flex-shrink: 1;
	}
	.section.park-intro {
		height: 35%;
		/* position: relative; */
		border-radius: 10px;
		padding: 18px;
		font-size: large;
		/* overflow: hidden; */
	}
	.section.park-intro h3 {
		position: sticky;
		top: 0;
		z-index: 10;
	}
	.section-content {
		height: calc(100% - 20px); /* 扣除标题高度 */
		overflow-y: auto;
		/* position: relative; */
		z-index: 1; /* 低于标题层级 */
		scrollbar-width: none;
		-ms-overflow-style: none;
	}
	/* 非编辑状态内容显示样式 */
	.display-content {
		border-radius: 10px;
		width: 100%;
		height: 100%;
		padding: 10px;
		margin: 8px 2px 0 2px;
		color: white;
		min-height: 80px;
		cursor: pointer;
		background: none;
		font-size: large;
		/* 移除边框效果 */
		border: 1px solid transparent;
		/* 保持文本排版 */
		white-space: pre-wrap;
	}
	.display-content:empty::before {
		content: '点击输入园区简介...';
		color: rgba(255, 255, 255, 0.5);
		font-size: 30px;
	}
	.action-buttons {
		margin-top: 0;
		text-align: center;
		transition: all 0.3s ease;
	}
	.action-buttons .ant-btn {
		/* 针对Ant Design按钮的样式 */
		padding: 0 10px;
		height: 20px;
		font-size: 18px;
		line-height: 18px;
		margin: 5px 30px 10px 30px;
		border: none;
	}
	/* .section.park-plan {
			/* height: 220px;
			width: 500px; */
	/* margin: 10px 10px 10px 10px;} */
	/* .section.park-plan h3 {
				/* margin: 10px 10px 10px 10px; }*/
	.section.company-info {
		height: 25%;
		/* margin: 0 10px 0 10px; */
	}
	.park-image img {
		width: 100%;
		height: 100%;
		border-radius: 10px;
		max-width: 100%;
		object-fit: cover;
		transition: transform 0.5s cubic-bezier(0.4, 0, 0.2, 1);
	}
	.park-image img:hover {
		transform: scale(1.05);
		z-index: 10; /* 确保放大时覆盖其他元素 */
	}
	.park-image {
		/* position: absolute; */

		width: 100%;
		height: 80%;
		border-radius: 10px;
		transform: translateY(10%);
	}
	/* 园区规划部分容器 */
	.section.park-plan {
		/* background-color: #000000; */
		display: flex;
		height: 40%;
		flex: none;
		flex-direction: column;
		gap: clamp(10px, 2vw, 20px); /* 响应式间距 */
	}
	/* 饼图容器 */
	.plan-content {
		display: flex;
		flex-direction: column;
		flex-wrap: nowrap;
		width: 100%;
		height: calc(100% - 40px);
		padding: 1.5vh 0;
		/* margin: 0px 0px 25px 0px; */
		/* justify-content: flex-end; */
		align-items: center;
		justify-content: space-between;
		/* grid-template-columns: 1fr; */
		/* gap: 8px; */
		/* background-color: #000000; */
	}
	/* 饼图行容器 */
	.chart-row {
		display: flex;
		justify-content: space-between;
		gap: 20px;
		height: 100%;
		width: 100%;
		/* background-color: chocolate; */
	}

	/* 单个图表+按钮容器 */
	.chart-wrapper {
		display: flex;
		flex-direction: column;
		align-items: center;
		width: 100%;
		height: 100%;
		/* background: rgba(226, 239, 55, 0.05); */
		border-radius: 12px;
		/* padding: 1.5vh 1.5vw; */
		margin: 10px 0px 0px 0px;
	}
	.chart-container {
		/* background-color: #fff; */
		width: 100%;
		/* height: 1; */
		/* padding: 2px; */
		max-height: 300px;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
		/* background-color: aqua; */
		/* margin: 0px 0px 0% -120px; */
	}
	.chartEc-hartsPie {
		/* background-color: #fff; */
		width: 100%;
		height: 150px;
		/* padding: 10px; */
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
		/* background-color: aliceblue; */
		/* margin: 0px 0px 0% -80px; */
	}
	.data-display {
		display: flex;
		flex-direction: column;
		width: 100%;
		margin: 10px;
		align-items: center;
		justify-content: center;
		/* padding: 10px; */
		/* background-color: #000000; */
	}

	.data-row {
		padding: 10px;
		/* margin: 10px; */
		display: flex;
		justify-content: space-around;
		width: 100%;
	}

	.data-value {
		font-size: 30px;
		font-weight: bold;
		color: #05a6bf;
		text-align: center;
		flex: 1;
		padding: 5px 0;
	}
	.data-label {
		font-size: 20px;
		color: rgba(255, 255, 255, 0.8);
		text-align: center;
		flex: 1;
		padding: 5px 0;
	}
	.plan-buttons {
		/* width: 100%; */
		height: 100%;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
		gap: 0px; /* 缩小按钮间距 */
		justify-content: flex-end;
		width: 60%;
		/* background-color: #fff; */
		grid-template-columns: repeat(3, minmax(90px, 1fr)); /* 最小宽度缩小到90px */
	}
	.plan-button1 {
		flex: 1 1 auto; /* 让按钮根据空间自动调整大小 */
		min-width: 10px;
		max-width: 120px;
		width: 120px;
		background: #05a6bf;
		color: #fff;
		padding: 0 0px;
		/* border: none; */
		border-radius: 6px;
		box-sizing: border-box;
		/* padding: 0.5rem 1rem; */
		cursor: pointer;
		transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1); /* 添加过渡动画 */
		white-space: nowrap; /* 按钮文字可以换行 */
		overflow: hidden;
		transform: translate(0%, 100%); /* 修正自身宽度的一半 */
		place-items: inherit;
		font-size: clamp(12px, 1.2vw, 16px); /* 响应式字体 */
		text-overflow: ellipsis; /* 文字过长时显示省略号 */
	}
	.plan-button {
		flex: 1 1 auto; /* 让按钮根据空间自动调整大小 */
		min-width: 10px;
		max-width: 120px;
		/* width: calc(33.3% - 0.5rem); 三个按钮平分宽度 */
		background: #05a6bf;
		color: #fff;
		padding: 0 0px;
		/* border: none; */
		border-radius: 6px;
		box-sizing: border-box;
		/* padding: 0.5rem 1rem; */
		cursor: pointer;
		transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1); /* 添加过渡动画 */
		white-space: wrap; /* 按钮文字可以换行 */
		overflow: hidden;
		transform: translate(0%, 100%); /* 修正自身宽度的一半 */
		place-items: inherit;
		font-size: clamp(12px, 1.2vw, 16px); /* 响应式字体 */
		text-overflow: ellipsis; /* 文字过长时显示省略号 */
	}
	.plan-button :hover {
		background: #048ba3;
		/* transform: translateY(-2px); */
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.2); /* 添加投影 */
	}
	@media (max-width: 768px) {
		.chart-row {
			width: 20px;
			grid-template-columns: 1fr;
			gap: 4vh;
		}

		.chart-wrapper {
			width: 100%;
			height: auto;
			padding: 2vh 3vw;
			/* margin-bottom: 20px; */
		}
		.data-value {
			font-size: 18px;
		}

		.data-label {
			font-size: 12px;
		}
		.chart-container {
			height: 100px;
			min-width: 10px;
		}
		.chartEc-hartsPie {
			height: 20px;
			width: 20px;
		}
	}

	/* 添加在style部分 */
	.enterprise-stats {
		display: flex;
		justify-content: center;
		/* align-items: center; */
		flex-wrap: wrap;
		gap: 15px;
		padding: 10px;
		flex-shrink: 1; /* 允许收缩 */
		min-width: 10px;
		transform: translateY(25%);
	}

	.stat-item {
		flex: 1 1 auto; /* 让按钮根据空间自动调整大小 */
		min-width: 10px;
		max-width: 120px;
		background: #05a6bf;
		color: #fff;
		border: none;
		border-radius: 6px;
		padding: 0.5rem 1rem;
		cursor: pointer;
		transition: all 0.3s;
		white-space: wrap; /* 按钮文字可以换行 */
		overflow: hidden;
		transform: translate(0%, -20%); /* 修正自身宽度的一半 */
		place-items: center;
		text-overflow: ellipsis; /* 文字过长时显示省略号 */
	}

	.stat-value {
		font-size: clamp(24px, 3.5vw, 36px); /* 响应式字体 */
		font-size: 24px;
		/* font-weight: bold; */
		/* color: #f6f9f9; */
		margin-bottom: 5px;
		flex-shrink: 1;
	}

	.stat-label {
		font-size: 14px;
		color: rgba(255, 255, 255, 0.8);
		white-space: wrap;
	}
	.stat-item:hover {
		background: rgba(5, 166, 191, 0.3);
	}
	/* 响应式调整 */
	@media (max-width: 768px) {
		.enterprise-stats {
			grid-template-columns: repeat(2, 1fr);
			/* height: 20%; */
		}
		.stat-item {
			min-width: 20px;
			padding: 0.3rem 0.6rem;
			font-size: 12px;
			flex-basis: 48%; /* 保留少量间隙 */
		}
		.stat-value {
			font-size: 12px;
		}
	}

	.plan-buttons button {
		background: #05a6bf;
		color: #fff;
		border: none;
		border-radius: 6px;
		padding: 6px 6px;
		cursor: pointer;
		width: 80px;
		height: 40px;
		/* transition: all 0.3s; */
	}
	.plan-buttons button:hover {
		background: #048ba3;

		z-index: 10; /* 确保放大时覆盖其他元素 */
		/* transform: translateY(-2px); 轻微上移 */
	}
	.section.industry-info {
		flex: 2;
		height: 100%;
	}
	.section-content1 {
		height: calc(100% - 40px); /* 扣除标题高度 */
		overflow-y: auto;
		/* position: relative; */
		min-height: 200px; /* 设置最小高度 */
		z-index: 1; /* 低于标题层级 */
		scrollbar-width: none;
		-ms-overflow-style: none;
		height: 75%;
		font-size: large;
	}
	.editable-text {
		width: 100%;
		height: 100%;
		min-height: 100px;
		padding: 10px;
		border: 1px solid transparent;
		border-radius: 6px;
		background: rgba(255, 255, 255, 0.1);
		color: white;
		scrollbar-width: none;
		-ms-overflow-style: none;
		font-size: clamp(14px, 1.5vw, 16px); /* 响应式字体 */
	}
	.industry-content {
		display: flex;
		flex-direction: column;
		align-items: center; /* 垂直居中 */
		gap: 1.5rem;
		width: 100%;
		padding: 1rem 0;
	}
	.industry-buttons {
		flex-shrink: 1; /* 允许收缩 */
		margin-bottom: 20px;
		display: flex;
		flex-wrap: wrap;
		width: 100%;
		/* gap: 8px; */
		flex-direction: row;
		padding: auto;
		gap: 20px;
		/* position: absolute; 确保定位基准 */
		/* bottom: auto; */
		justify-content: center; /* 实现水平居中 */
	}
	.industry-buttons button {
		flex: 1 1 auto; /* 让按钮根据空间自动调整大小 */
		min-width: 20px; /* 设置最小宽度，防止过度挤压 */
		background: #05a6bf;
		color: #fff;
		border: none;
		border-radius: 6px;
		padding: 0.5rem 1rem;
		cursor: pointer;
		transition: all 0.3s;
		font-size: large;
		white-space: nowrap; /* 防止按钮文字换行 */
		/* overflow: hidden; */
		transform: translate(0%, 100%); /* 修正自身宽度的一半 */
		place-items: center; /* 同时实现水平和垂直居中 */
	}
	.industry-buttons button:hover {
		background-color: #048ba3;
	}
	@media (max-width: 768px) {
		.industry-buttons {
			min-width: 20px;
			padding: 0.3rem 0.6rem;
			font-size: 8px;
			gap: 0.8rem;
		}
		.industry-buttons button {
			min-width: 20px;
			flex-basis: 30%;
			font-size: auto;
			height: 36px;
		}
		.section-content1 {
			max-height: 35vh;
		}
		.editable-text,
		.display-content {
			min-height: 120px;
			font-size: 14px;
			line-height: 1.5;
			padding: 0.8rem;
		}

		/* .chart-container {
			height: 120px;
		} */
	}

	.footer-nav {
		display: flex;
		justify-content: space-around;
		align-items: center;
		background: rgba(0, 0, 0, 0.5);
		height: 60px;
		color: #fff;
		font-size: 1.1rem;
		letter-spacing: 2px;
	}
	.nav-item {
		cursor: pointer;
		padding: 8px 16px;
		border-radius: 6px;
		transition: background 0.2s;
		color: white;
	}
	.nav-item:hover {
		background: #1e90ff;
	}
	/* 对话框样式 */
	.dialog-overlay {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: rgba(84, 83, 83, 0.5);
		display: flex;
		justify-content: center;
		align-items: center;
		z-index: 1000;
	}

	.dialog {
		background: #fbfcfc;
		padding: 20px;
		border-radius: 8px;
		width: 400px;
		max-width: 90%;
		color: #333;
		font-size: 18px;
	}

	.form-group {
		margin-bottom: 15px;
		background-color: #fdffff;
		border-radius: 10px;
	}

	.form-group label {
		display: block;
		margin-bottom: 5px;
		font-size: large;
		/* justify-content: center; */
		/* align-items: center; */
		/* background-color: #faf9f9; */
		border-radius: 10px;
		color: #000000;
	}

	.form-group input {
		width: 100%;
		padding: 8px;
		box-sizing: border-box;
		border-radius: 5px;
		border-color: rgb(129, 128, 128);
	}
	/* 导航项操作按钮 */
	.nav-actions {
		margin-left: 10px;
		opacity: 0;
		transition: opacity 0.2s;
	}

	.nav-item:hover .nav-actions {
		opacity: 1;
	}

	.edit-btn,
	.delete-btn {
		background: none;
		border: none;
		cursor: pointer;
		padding: 2px 5px;
		font-size: 14px;
	}

	.delete-btn {
		color: #ff4d4f;
	}

	/* 管理按钮 */
	.nav-management {
		position: fixed;
		bottom: 80px;
		right: 20px;
		z-index: 100;
	}

	.add-btn {
		background: #05a6bf;
		color: white;
		border: none;
		padding: 8px 16px;
		border-radius: 4px;
		cursor: pointer;
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
	}
</style>
