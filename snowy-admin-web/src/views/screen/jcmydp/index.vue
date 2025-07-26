<template>
	<div ref="jcmyContainer" class="park-overview">
		<!-- 顶部标题 -->
		<div class="dashboard-jcmyContainer">
			<div class="fullscreen-btn" @click="toggleFullscreen">
				<span style="color: white" v-if="!isFullscreen">
					<svg class="icon" viewBox="0 0 1024 1024" width="40" height="40">
						<path
							d="M285.866667 810.666667H384v42.666666H213.333333v-170.666666h42.666667v98.133333l128-128 29.866667 29.866667-128 128z m494.933333 0l-128-128 29.866667-29.866667 128 128V682.666667h42.666666v170.666666h-170.666666v-42.666666h98.133333zM285.866667 256l128 128-29.866667 29.866667-128-128V384H213.333333V213.333333h170.666667v42.666667H285.866667z m494.933333 0H682.666667V213.333333h170.666666v170.666667h-42.666666V285.866667l-128 128-29.866667-29.866667 128-128z"
							fill="currentColor"
						></path>
					</svg>
				</span>
				<span v-else>
					<svg class="icon" viewBox="0 0 1024 1024" width="40" height="40">
						<path
							d="M354.133333 682.666667H256v-42.666667h170.666667v170.666667H384v-98.133334L243.2 853.333333l-29.866667-29.866666L354.133333 682.666667z m358.4 0l140.8 140.8-29.866666 29.866666-140.8-140.8V810.666667h-42.666667v-170.666667h170.666667v42.666667h-98.133334zM354.133333 384L213.333333 243.2l29.866667-29.866667L384 354.133333V256h42.666667v170.666667H256V384h98.133333z m358.4 0H810.666667v42.666667h-170.666667V256h42.666667v98.133333L823.466667 213.333333l29.866666 29.866667L712.533333 384z"
							fill="currentColor"
						></path>
					</svg>
				</span>
			</div>
			<dv-decoration-2 style="height: 5px" />
			<screenHeader />
		</div>
		<div class="main-content">
			<!-- 左侧信息区 -->
			<div class="left-panel">
				<!-- ①园区简介 -->
				<div class="section park-intro">
					<h3 style="font-size: 20px; text-align: center">金川镁业园区简介</h3>
					<div class="section-content">
						<textarea
							v-if="isEditing.parkIntro && formData.parkIntroText"
							v-model="formData.parkIntroText.configValue"
							ref="textareaRef"
							class="editable-text"
							placeholder="请输入内容..."
							rows="5"
						/>
						<div v-else class="display-content" @click="toggleEditing('parkIntro')">
							{{ formData.parkIntroText?.configValue || '点击输入园区简介...' }}
						</div>
						<div class="action-buttons" v-if="isEditing.parkIntro">
							<a-button style="margin-right: 8px" @click="onClose('parkIntro')">关闭</a-button>
							<a-button type="primary" @click="saveText('parkIntro')">保存</a-button>
						</div>
					</div>
				</div>
				<!-- ②园区规划 -->
				<div class="section park-plan">
					<div class="notice-style">
						<Notice />
					</div>
					<!-- <h3 style="font-size: 20px; text-align: center">园区规划</h3> -->
					<!-- <PublicBorderBox :width="'100%'" :height="data1.height" :title="'生产设施运行情况'">
						<template #content>
							<EchartsTable :headers="equipmentPollingColumns" :data="equipmentPollingData" />
						</template>
					</PublicBorderBox> -->
					<!-- <div class="plan-content">
						<div class="chart-row">
							<div class="chart-wrapper">
								<div class="chart-container">
									<EchartsPie :data="pieData" class="chartEc-hartsPie" />
								</div>
								<div style="color: white; font-weight: bold; font-size: 24px">土地规划(公顷)</div>
								<div class="data-display">
									<div class="data-row">
										<div class="data-value">30</div>
										<div class="data-value">20</div>
										<div class="data-value">15</div>
									</div>
									<div class="data-row">
										<div class="data-label">规划面积</div>
										<div class="data-label">建成面积</div>
										<div class="data-label">工业用地</div>
									</div>
								</div>
							</div>
							<div class="chart-wrapper">
								<div class="chart-container">
									<EchartsPie :data="pieData1" class="chartEc-hartsPie" />
								</div>
								<div style="color: white; font-weight: bold; font-size: 24px">厂房规划(公顷)</div>
								<div class="data-display">
									<div class="data-row">
										<div class="data-value">30</div>
										<div class="data-value">10</div>
										<div class="data-value">1.6</div>
									</div>
									<div class="data-row">
										<div class="data-label">规划面积</div>
										<div class="data-label">建成面积</div>
										<div class="data-label">日用面积</div>
									</div>
								</div>
							</div>
						</div>
					</div> -->
				</div>
				<!-- ④企业库 -->
				<div class="section company-info">
					<!-- <a-card
						style="width: 100%"
						title="Card title"
						:tab-list="tabList"
						:active-tab-key="key"
						@tabChange="(key) => onTabChange(key, 'key')"
					>
						<template #customTab="item">
							<span v-if="item.key === 'tab1'">
								<home-outlined />
								{{ item.key }}
							</span>
						</template>
						<template #extra>
							<a href="#">More</a>
						</template>
						{{ contentList[key] }}
					</a-card>
					<br />
					<br /> -->
					<a-card
						style="width: 100%; height: 100%"
						:class="['custom-card', activeTabKey]"
						:tab-list="tabListNoTitle"
						:active-tab-key="noTitleKey"
						@tabChange="(key) => onTabChange(key, 'noTitleKey')"
					>
						<template v-if="noTitleKey === 'article'">
							<iframe
								:src="externalUrl"
								style="width: 100%; height: 100%; border: none"
								frameborder="0"
								allowfullscreen
							></iframe>
						</template>
						<template v-else-if="noTitleKey === 'app'">
							<p>公司新闻内容</p>
						</template>
						<template v-else>
							<p>通知公式内容</p>
						</template>
						<!-- <template #tabBarExtraContent>
							<a href="#">More</a>
						</template> -->
					</a-card>
					<!-- <h3 style="font-size: 20px; text-align: center">企业库</h3>
					<div class="enterprise-stats">
						<div v-for="(item, index) in enterpriseData" :key="index" class="stat-item">
							<div class="stat-value">{{ item.value }}</div>
							<div class="stat-label">{{ item.name }}</div>
						</div>
					</div> -->
				</div>
			</div>
			<!-- 中间视屏区 -->
			<div class="center-panel">
				<div class="section park-video-container">
					<h3 style="font-size: 24px; text-align: center">金属镁生产工艺</h3>
					<video
						ref="videoPlayer"
						controls
						loop
						class="park-video"
						v-if="finalVideoUrl"
						:key="finalVideoUrl"
						preload="auto"
						style="width: 100%; max-width: 600px"
					>
						<source :src="finalVideoUrl" type="video/mp4" />
						您的浏览器不支持HTML5视频
					</video>
					<div class="upload-area1" v-else>
						<input
							type="file"
							ref="videoInput"
							accept="video/mp4,video/webm,video/ogg"
							@change="handleVideoUpload"
							style="display: none"
						/>
						<button @click="triggerFileInput" class="upload-btn">
							<plus-outlined />
							<p>点击上传视频</p>
						</button>
					</div>
					<div class="video-info" v-if="formData.videoFile.configValue.videoUrl">
						<p>{{ formData.videoFile.configValue.videoName }}</p>
						<button @click="deleteVideo" class="delete-butn">删除视频</button>
					</div>
				</div>
			</div>
			<!-- 右侧产业区 -->
			<div class="right-panel">
				<div class="section industry-info">
					<h3 style="font-size: 20px; text-align: center">荣誉介绍</h3>
					<div class="vertical-image-container" ref="imageContainer" @scroll="handleScroll">
						<div v-for="(img, index) in imageList" :key="img.id || index" class="single-image-wrapper">
							<img :src="img.src" class="full-width-image" />
							<div class="image-actions">
								<delete-outlined @click.stop="deleteImage(index)" />
							</div>
						</div>
						<div class="upload-area" :class="{ 'show-upload': showUploadButton }" @click="triggerImageUpload">
							<plus-outlined />
							<div class="upload-text">上传图片</div>
							<input
								type="file"
								ref="imageInput"
								accept="image/jpeg,image/png"
								@change="handleImageUpload"
								multiple
								style="display: none"
							/>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- ⑥底部导航 -->
		<div class="footer-nav">
			<template v-for="item in formData.navItems.configValue" :key="item.id">
				<a
					v-if="item.external"
					:href="normalizeUrl(item.path)"
					target="_blank"
					rel="noopener noreferrer"
					class="nav-item"
				>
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
		<div class="nav-management">
			<button @click="addNewItem" class="add-btn">+ 新增导航</button>
		</div>
	</div>
</template>

<script setup>
	import Notice from './notice/index.vue'
	import PublicBorderBox from './component/publicBorderBox.vue'
	import EchartsTable from './component/EchartsTable.vue'
	import screenHeader from './component/screenHeader.vue'
	import { ref, nextTick, onMounted, onUnmounted } from 'vue'
	import { PlusOutlined, DeleteOutlined } from '@ant-design/icons-vue'
	import EchartsPie from './component/EchartsPie.vue'
	import configApi from '@/api/dev/configApi'
	import fileApi from '@/api/dev/fileApi'
	import sysConfig from '@/config/index'
	import { convertUrl } from '@/utils/apiAdaptive'
	import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
	import { HomeOutlined } from '@ant-design/icons-vue'
	// const tabList = [
	// 	{
	// 		key: 'tab1',
	// 		tab: 'tab1'
	// 	},
	// 	{
	// 		key: 'tab2',
	// 		tab: 'tab2'
	// 	}
	// ]
	// const contentList = {
	// 	tab1: 'content1',
	// 	tab2: 'content2'
	// }
	const tabListNoTitle = [
		{
			key: 'article',
			tab: '公司新闻'
		},
		{
			key: 'app',
			tab: '通知公式'
		},
		{
			key: 'project',
			tab: '行业信息'
		}
	]
	// const key = ref('tab1')
	const externalUrl = ref('http://www.bpmqms.cn:365/')
	const noTitleKey = ref('app')

	const onTabChange = (key) => {
		noTitleKey.value = key
	}
	// 表格内容
	const data1 = ref({
		width: '100%',
		height: '100%',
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
	// 设备相关状态
	let equipmentPollingData = ref([])
	const equipmentPollingColumns = ['设施编号', '任务状态', '开始时间', '结束时间']
	// 设备巡检任务
	const getEquipmentPollingData = () => {
		let params = {
			taskType: '0,1'
		}
		bizEquipmentInspectionTaskApi.bizEquipmentInspectionTaskPage(params).then((data) => {
			console.log(data)
			if (data && data.records.length) {
				data.records.forEach((item, index) => {
					if (item.taskType == '0') {
						item.taskType = '巡检'
					} else {
						item.taskType = '点检'
					}
					if (item.taskStatus == '0') {
						item.taskStatus = '待开始'
					} else if (item.taskStatus == '1') {
						item.taskStatus = '进行中'
					} else if (item.taskStatus == '2') {
						item.taskStatus = '完成'
					} else if (item.taskStatus == '3') {
						item.taskStatus = '作废'
					} else {
						item.taskStatus = '超期'
					}
					equipmentPollingData.value[index] = [
						item.taskNumber,
						item.scheduleName,
						item.taskType,
						item.taskStatus,
						item.startTime,
						item.endTime
					]
				})
			} else {
				equipmentPollingData.value = []
			}
			// console.log(equipmentPollingData.value);
		})
	}
	//新增与编辑状态
	const textState = ref(false)
	const videoState = ref(false)
	const imgState = ref(false)
	const navState = ref(false)

	const finalVideoUrl = ref(null)

	const formData = ref({
		parkIntroText: {
			configValue: '请输入简介'
		},
		videoFile: {
			configValue: {}
		},
		industryImages: null,
		navItems: {
			configValue: []
		}
	})
	// const pieData = ref([
	// 	{ value: 40, name: 'A' },
	// 	{ value: 20, name: 'B' },
	// 	{ value: 40, name: 'F' }
	// ])
	// const pieData1 = ref([
	// 	{ value: 50, name: 'C' },
	// 	{ value: 30, name: 'D' },
	// 	{ value: 20, name: 'E' }
	// ])
	const enterpriseData = ref([
		{ name: '入驻企业', value: 120 },
		{ name: '线上企业', value: 40 },
		{ name: '投产企业', value: 110 },
		{ name: '在建企业', value: 3 }
	])
	const textareaRef = ref(null)
	const isEditing = ref({ parkIntro: false, industryIntro: false })
	const jcmyContainer = ref(null)
	const isFullscreen = ref(false)
	const videoPlayer = ref(null)
	const videoInput = ref(null)
	const imageInput = ref(null)
	const showUploadButton = ref(false)
	const imageContainer = ref(null)
	const showDialog = ref(false)
	const IsEditing = ref(false)
	const newItem = ref({ name: '', path: '', external: false })
	const editingItem = ref(null)
	const submitFiles = ref([]) // 响应式数组

	// 展示用的图片src数组
	const imageList = ref([])
	const loadingImages = ref(false) // 加载状态\

	// 获取所有图片的base64并处理src
	const fetchAllImages = async () => {
		if (!formData.value.industryImages?.configValue?.length || loadingImages.value) return

		loadingImages.value = true
		try {
			const newImageList = []

			// 并行请求所有图片
			const requests = formData.value.industryImages.configValue.map(async (imgObj) => {
				const [id] = Object.entries(imgObj)[0]
				try {
					const res = await fileApi.filePreview({ id: id })
					return { id: id, src: `data:image/jpeg;base64,${res.base64}` }
				} catch (e) {
					console.error(`加载图片 ${id} 失败:`, e)
					return { id: id, src: '', error: true }
				}
			})

			const results = await Promise.all(requests)
			newImageList.push(...results.filter(Boolean))

			// 一次性更新 imageList
			imageList.value = newImageList
			await nextTick()
			console.log('fetchAllImages after set:', imageList.value)
		} catch (error) {
			console.error('加载图片列表失败:', error)
		} finally {
			loadingImages.value = false
		}
	}

	const loadData = async () => {
		try {
			const response = await configApi.configList({ category: 'BIZ_DEFINE' })
			if (response?.length) {
				response.forEach((item) => {
					if (item.configKey === 'PARKINTROTEXT') {
						textState.value = true
						formData.value.parkIntroText = item
					} else if (item.configKey === 'VIDEO') {
						videoState.value = true
						formData.value.videoFile = {
							...item,
							configValue: item.configValue ? JSON.parse(item.configValue) : {}
						}
						const videoUrl = formData.value.videoFile.configValue.videoUrl
						if (isValidUrl(videoUrl)) {
							const urlObj = new URL(videoUrl)
							const id = urlObj?.searchParams.get('id') || ''
							// 修改为：使用基础域名 + 8087端口
							// 获取协议、域名、端口
							const protocol = window.location.protocol // "http:" 或 "https:"
							const hostname = window.location.hostname // "www.bpmqms.cn
							const port = window.location.port // "365"（如果有端口，否则是空字符串）

							// 组装成完整的地址（如果有端口才加上端口）
							const domain = `${protocol}//${hostname}:${port}`
							if (hostname === 'localhost' && port === '81') {
								const domainLocal = 'http://www.bpmqms.cn:365'
								finalVideoUrl.value = `${domain}${convertUrl('/api/dev/file/previewVideo')}?id=${id}&Domain=${domainLocal}`
							} else {
								finalVideoUrl.value = `${domain}${convertUrl('/api/dev/file/previewVideo')}?id=${id}&Domain=${domain}`
							}
						}
					} else if (item.configKey === 'IMG') {
						imgState.value = true
						formData.value.industryImages = {
							...item,
							configValue: item.configValue ? JSON.parse(item.configValue) : []
						}
						fetchAllImages()
					} else if (item.configKey === 'NAVITEMS') {
						navState.value = true
						formData.value.navItems = {
							...item,
							configValue: item.configValue ? JSON.parse(item.configValue) : [] // 解析 JSON 字符串
						}
					}
				})
			}
		} catch (error) {
			console.error('加载配置数据失败:', error)
		}
	}
	function isValidUrl(url) {
		try {
			return url.startsWith('http:') || url.startsWith('https:') || url.startsWith('/')
		} catch (e) {
			return false
		}
	}
	const submitDataText = async (edit) => {
		await configApi.submitForm(
			{
				id: formData.value.parkIntroText?.id || null,
				configKey: formData.value.parkIntroText?.configKey || 'PARKINTROTEXT',
				configValue: formData.value.parkIntroText?.configValue,
				category: 'SYS_SCREEN',
				sortCode: 99
			},
			edit
		)
	}
	const submitDataVideo = async (file) => {
		const params = new FormData()
		params.append('id', formData.value.videoFile.id || '')
		params.append('configKey', formData.value.videoFile.configKey || 'VIDEO')
		params.append('configValue', JSON.stringify(formData.value.videoFile.configValue))
		params.append('category', 'SYS_SCREEN')
		params.append('sortCode', 99)
		params.append('videoState', videoState.value)
		params.append('file', file)

		await configApi.submitVideo(params)
	}
	const deleteVideoData = async () => {
		const params = {
			id: formData.value.videoFile.id || '',
			configKey: formData.value.videoFile.configKey || 'VIDEO',
			configValue: JSON.stringify(formData.value.videoFile.configValue),
			category: 'SYS_SCREEN',
			sortCode: 99
		}
		await configApi.deleteVideo(params)
	}
	const submitDataImg = async () => {
		const params = new FormData()
		params.append('id', formData.value.industryImages?.id || '')
		params.append('configKey', formData.value.industryImages?.configKey || 'IMG')
		params.append('configValue', JSON.stringify(formData.value.industryImages?.configValue) || '无图片')
		params.append('category', 'SYS_SCREEN')
		params.append('sortCode', 99)
		params.append('imgState', imgState.value)
		// 逐个添加文件
		if (Array.isArray(submitFiles.value)) {
			for (const file of submitFiles.value) {
				params.append('files', file) // 'files' 是后端接收的字段名
			}
		} else if (submitFiles.value) {
			params.append('files', submitFiles.value) // 单个文件
		}

		await configApi.submitDataImg(params)
		//清空内容
		submitFiles.value = []
	}
	const deleteImgData = async (index) => {
		const params = {
			id: formData.value.industryImages.id || '',
			configKey: formData.value.industryImages.configKey || 'IMG',
			configValue: '不重要',
			category: 'SYS_SCREEN',
			sortCode: 99,
			devFileId: imageList.value[index].id
		}
		await configApi.deleteImg(params)
		imageList.value.splice(index, 1)
	}
	const submitDataNav = async (edit) => {
		await configApi.submitForm(
			{
				id: formData.value.navItems.id || null,
				configKey: formData.value.navItems.configKey || 'NAVITEMS',
				configValue: JSON.stringify(formData.value.navItems.configValue),
				category: 'SYS_SCREEN',
				sortCode: 98
			},
			edit
		)
	}

	const saveText = async (type) => {
		if (type === 'parkIntro') {
			await submitDataText(textState.value)
			isEditing.value[type] = false
		}
	}
	const toggleEditing = (type) => {
		isEditing.value[type] = !isEditing.value[type]
	}
	const onClose = (type) => {
		isEditing.value[type] = false
	}

	const toggleFullscreen = () => {
		const el = jcmyContainer.value
		if (!document.fullscreenElement) {
			el?.requestFullscreen?.() || el?.webkitRequestFullscreen?.()
		} else {
			document.exitFullscreen?.() || document.webkitExitFullscreen?.()
		}
	}

	const triggerFileInput = () => videoInput.value.click()
	const handleVideoUpload = async (e) => {
		const file = e.target.files[0]
		if (!file) return
		const validTypes = ['video/mp4', 'video/webm', 'video/ogg']
		if (!validTypes.includes(file.type) || file.size > 100 * 1024 * 1024) {
			alert('请上传有效的视频文件 (MP4, WebM 或 Ogg, 100MB以内)')
			return
		}
		// formData.value.videoUrl =
		formData.value.videoFile.configValue.videoName = file.name
		// formData.value.videoFile.configValue.videoUrl = "www"
		nextTick(() => {
			if (videoPlayer.value) videoPlayer.value.loop = true
		})
		await submitDataVideo(file)
	}
	const deleteVideo = async () => {
		await deleteVideoData()
	}

	const triggerImageUpload = () => imageInput.value.click()
	const handleImageUpload = async (e) => {
		const files = Array.from(e.target.files)
		if (!files.length) return
		for (const file of files) {
			const validTypes = ['image/jpeg', 'image/png']
			if (!validTypes.includes(file.type) || file.size > 2 * 1024 * 1024) continue
			// const reader = new FileReader()
			// reader.onload = event => {
			// 	submitFiles.value.push(
			// 		// {url: event.target.result,
			// 		// name: file.name,
			// 		// file}
			// 		{file}
			// 	)
			// }
			// reader.readAsDataURL(file)
			submitFiles.value.push(file)
		}
		e.target.value = ''
		await submitDataImg()
	}
	const deleteImage = async (index) => {
		await deleteImgData(index)
	}
	const handleScroll = () => {
		if (imageContainer.value) {
			const { scrollTop, scrollHeight, clientHeight } = imageContainer.value
			showUploadButton.value = scrollHeight - (scrollTop + clientHeight) < 50
		}
	}

	const addNewItem = () => {
		newItem.value = { name: '', path: '', external: false }
		IsEditing.value = false
		showDialog.value = true
	}
	const editItem = (item) => {
		editingItem.value = item
		newItem.value = { ...item }
		IsEditing.value = true
		showDialog.value = true
	}
	const saveItem = async () => {
		if (IsEditing.value) {
			const index = formData.value.navItems.configValue.findIndex((item) => item.id === editingItem.value.id)
			formData.value.navItems.configValue[index] = { ...newItem.value }
		} else {
			formData.value.navItems.configValue.push({ id: Date.now(), ...newItem.value })
		}
		showDialog.value = false
		await submitDataNav(navState.value)
	}
	const deleteItem = async (id) => {
		formData.value.navItems.configValue = formData.value.navItems.configValue.filter((item) => item.id !== id)
		await submitDataNav(navState.value)
	}
	const navigate = (item) => {
		if (item.external) window.open(item.path, '_blank')
		else window.location.href = item.path
	}

	const fullscreenChangeHandler = () => {
		isFullscreen.value = !!document.fullscreenElement
	}
	function normalizeUrl(path) {
		if (!path) return ''
		// 有 http/https 协议直接返回
		if (/^https?:\/\//.test(path)) return path
		// 其他情况加 http:// 前缀
		return 'http://' + path
	}
	onMounted(() => {
		document.addEventListener('fullscreenchange', fullscreenChangeHandler)
		document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
		loadData()
		if (imageContainer.value && imageContainer.value.scrollHeight <= imageContainer.value.clientHeight) {
			showUploadButton.value = true
		}
		getEquipmentPollingData()
	})
	onUnmounted(() => {
		document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
		document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
	})
	// onMounted(() =>{
	// 	if(imageList.value.length > 0){
	// 		fetchAllImages()
	// 	}

	// })
</script>

<style scoped>
	.park-overview {
		position: relative;
		width: 100%;
		height: 100%;
		background: rgb(6 61 85);
		display: flex;
		flex-direction: column;
		min-height: 100vh;
		transform-origin: top left;
		overflow: auto;
	}

	.dashboard-jcmyContainer {
		position: relative;
		height: auto;
		background-color: rgb(6 61 85);
		overflow: hidden;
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

	.header-title {
		text-align: center;
		padding: 8px 0;
		font-size: 20px;
		font-weight: bold;
		color: #fff;
	}

	.main-content {
		display: flex;
		flex: 1;
		padding: 20px;
		gap: 20px;
		overflow: hidden;
		align-items: center;
	}

	.left-panel,
	.right-panel,
	.center-panel {
		height: calc(100vh - 200px);
		overflow-x: auto;
		scrollbar-width: thin;
	}

	.left-panel {
		overflow: visible;
		display: flex;
		flex-direction: column;
		gap: 20px;
		width: 30%;
		flex-shrink: 1;
	}

	.right-panel {
		flex-shrink: 1;
		display: flex;
		align-items: center;
		width: 30%;
		min-width: 100px;
		overflow: visible;
	}

	.center-panel {
		width: 40%;
		min-width: 100px;
		overflow: visible;
	}

	.section {
		background: rgba(255, 255, 255, 0.08);
		border-radius: clamp(8px, 1vw, 16px);
		padding: clamp(12px, 1.5vw, 24px);
		color: #fff;
		min-height: 0;
		word-break: break-word;
		scrollbar-width: none;
		-ms-overflow-style: none;
		flex-shrink: 1;
	}

	.section.park-intro {
		height: 30%;
		border-radius: 10px;
		padding: 18px;
		font-size: large;
	}

	.section.park-intro h3 {
		position: sticky;
		top: 0;
		z-index: 10;
	}

	.section-content {
		height: calc(100% - 20px);
		overflow-y: auto;
		z-index: 1;
		scrollbar-width: none;
		-ms-overflow-style: none;
	}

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
		border: 1px solid transparent;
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
		padding: 0 10px;
		height: 20px;
		font-size: 18px;
		line-height: 18px;
		margin: 5px 30px 10px 30px;
		border: none;
	}

	.section.company-info {
		height: 40%;
	}

	.park-video-container {
		height: 70%;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
	}

	.park-video {
		width: 100%;
		max-height: 60vh;
		border-radius: 8px;
		background: #000;
	}

	.upload-area1,
	.upload-area {
		border: 2px dashed #05a6bf;
		border-radius: 8px;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		cursor: pointer;
		transition: all 0.3s;
		color: #05a6bf;
	}

	.upload-area {
		width: 100%;
		height: 80px;
		transition: all 0.3s ease;
		margin-top: auto;
		flex-shrink: 0;
	}

	.upload-area.show-upload {
		bottom: 20px;
		opacity: 1;
		visibility: visible;
	}

	.upload-area1 {
		width: 100%;
		height: 200px;
	}

	.upload-area:hover {
		background: rgba(5, 166, 191, 0.1);
	}

	.upload-text {
		margin-top: 8px;
		color: #05a6bf;
	}

	.upload-btn {
		background: none;
		border: none;
		color: #05a6bf;
		display: flex;
		flex-direction: column;
		align-items: center;
		cursor: pointer;
		font-size: 16px;
	}

	.video-info {
		font-size: 20px;
		margin-top: 10px;
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 15px;
	}

	.delete-butn {
		background: #05a6bf;
		color: #fafcfc;
		border: none;
		padding: 5px 10px;
		border-radius: 4px;
		cursor: pointer;
		font-size: 20px;
	}

	.delete-butn:hover {
		background: #49bfe3;
	}

	.section.park-plan {
		display: flex;
		height: 30%;
		flex: none;
		flex-direction: column;
		/* gap: clamp(10px, 2vw, 20px); */
	}
	.notice-style {
		height: 100%;
		width: 100%;
	}
	@media (max-width: 768px) {
		.section.park-plan {
			height: 250px;
		}
	}

	@media (min-width: 1200px) {
		.section.park-plan {
			height: 350px;
		}
	}
	/* .plan-content {
		display: flex;
		flex-direction: column;
		flex-wrap: nowrap;
		width: 100%;
		height: calc(100% - 40px);
		padding: 1.5vh 0;
		align-items: center;
		justify-content: space-between;
	}

	.chart-row {
		display: flex;
		justify-content: space-between;
		gap: 20px;
		height: 100%;
		width: 100%;
	} */

	/* .chart-wrapper {
		display: flex;
		flex-direction: column;
		align-items: center;
		width: 100%;
		height: 100%;
		border-radius: 12px;
		margin: 10px 0px 0px 0px;
	} */

	/* .chart-container {
		width: 100%;
		max-height: 300px;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
	} */

	/* .chartEc-hartsPie {
		width: 100%;
		height: 150px;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
	} */

	/* .data-display {
		display: flex;
		flex-direction: column;
		width: 100%;
		margin: 10px;
		align-items: center;
		justify-content: center;
	}

	.data-row {
		padding: 10px;
		display: flex;
		justify-content: space-around;
		width: 100%;
	} */

	/* .data-value {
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
	} */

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
		}

		.data-value {
			font-size: 18px;
		}

		.data-label {
			font-size: 12px;
		}

		/* .chart-container {
			height: 100px;
			min-width: 10px;
		} */

		/* .chartEc-hartsPie {
			height: 20px;
			width: 20px;
		} */
	}
	/* 使用深度选择器覆盖卡片样式 */
	:deep(.ant-card) {
		background: transparent;
		border: none;
		color: white; /* 默认字体颜色为白色 */
	}

	/* 卡片头部样式 */
	:deep(.ant-card-head) {
		background: transparent;
		border-bottom: none;
	}

	/* 标签页样式 */
	:deep(.ant-tabs-tab) {
		color: white !important; /* 非激活标签字体颜色 */
	}
	:deep(.ant-card .ant-card-body) {
		height: 90%;
	}
	/* 激活标签样式 */
	.custom-card :deep(.ant-tabs-tab-active) .ant-tabs-tab-btn {
		color: #1890ff !important; /* 激活标签字体颜色 */
	}

	/* 内容区域样式 */
	.custom-card :deep(.ant-card-body) {
		color: white; /* 内容区域字体颜色 */
	}
	/* .enterprise-stats {
		display: flex;
		justify-content: center;
		flex-wrap: wrap;
		gap: 15px;
		padding: 10px;
		flex-shrink: 1;
		min-width: 10px;
		transform: translateY(70%);
		flex-direction: row-reverse;
	} */

	/* .stat-item {
		flex: 1 1 auto;
		min-width: 10px;
		max-width: 120px;
		background: #05a6bf;
		color: #fff;
		border: none;
		border-radius: 6px;
		padding: 0.5rem 1rem;
		cursor: pointer;
		transition: all 0.3s;
		white-space: wrap;
		overflow: hidden;
		transform: translate(0%, -20%);
		place-items: center;
		text-overflow: ellipsis;
	}

	.stat-value {
		font-size: 24px;
		margin-bottom: 5px;
		flex-shrink: 1;
	} */

	/* .stat-label {
		font-size: 14px;
		color: rgba(255, 255, 255, 0.8);
		white-space: wrap;
	} */

	/* .stat-item:hover {
		background: rgba(5, 166, 191, 0.3);
	} */

	@media (max-width: 768px) {
		.enterprise-stats {
			grid-template-columns: repeat(2, 1fr);
		}

		.stat-item {
			min-width: 20px;
			padding: 0.3rem 0.6rem;
			font-size: 12px;
			flex-basis: 48%;
		}

		.stat-value {
			font-size: 12px;
		}
	}

	.section.industry-info {
		flex: 2;
		height: 100%;
		display: flex;
		flex-direction: column;
	}

	.section-content1 {
		height: calc(100% - 40px);
		overflow-y: auto;
		min-height: 200px;
		z-index: 1;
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
		user-select: text;
		pointer-events: auto;
		font-size: clamp(14px, 1.5vw, 16px);
	}

	.vertical-image-container {
		width: 100%;
		flex: 1;
		overflow-y: auto;
		display: flex;
		flex-direction: column;
		gap: 20px;
		padding-right: 5px;
		scrollbar-width: thin;
		scrollbar-color: #05a6bf rgba(255, 255, 255, 0.1);
	}

	.vertical-image-container::-webkit-scrollbar {
		width: 6px;
	}

	.vertical-image-container::-webkit-scrollbar-track {
		background: rgba(255, 255, 255, 0.1);
		border-radius: 3px;
	}

	.vertical-image-container::-webkit-scrollbar-thumb {
		background-color: #05a6bf;
		border-radius: 3px;
	}

	.single-image-wrapper {
		width: 100%;
		height: 40vh;
		min-height: 300px;
		position: relative;
		overflow: hidden;
		border-radius: 8px;
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
	}

	.full-width-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
		display: block;
	}

	.upload-area:hover {
		background: rgba(5, 166, 191, 0.1);
	}

	.upload-text {
		margin-top: 8px;
		color: white;
	}

	.image-actions {
		position: absolute;
		top: 10px;
		right: 10px;
		background: rgba(0, 0, 0, 0.5);
		border-radius: 50%;
		width: 30px;
		height: 30px;
		display: flex;
		align-items: center;
		justify-content: center;
		cursor: pointer;
		z-index: 10;
	}

	.image-actions .anticon {
		color: white;
		font-size: 16px;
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
		background: #05a6bf;
	}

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
		color: #000000;
	}

	.form-group input {
		width: 100%;
		padding: 8px;
		box-sizing: border-box;
		border-radius: 5px;
		border-color: rgb(129, 128, 128);
	}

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
