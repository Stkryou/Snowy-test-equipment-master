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
					<h3 style="font-size: 20px; text-align: center">金川镁业园区简介</h3>
					<div class="section-content">
						<textarea
							@click="toggleEditing('parkIntro')"
							v-model="formData.parkIntroText"
							v-if="isEditing.parkIntro"
							ref="textareaRef"
							class="editable-text"
							placeholder="请输入内容..."
							rows="5"
						></textarea>
						<!-- 非编辑状态显示内容 -->
						<div v-else class="display-content" @click="toggleEditing('parkIntro')">
							{{ formData.parkIntroText || '点击输入园区简介...' }}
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

							<!-- 第二组饼图+按钮 -->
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
			<!-- 中间视屏区 -->
			<div class="center-panel">
				<!-- ③园区视频 -->
				<div class="section park-video-container">
					<h3 style="font-size: 24px; text-align: center">园区视频</h3>

					<!-- 视频播放器 -->
					<video ref="videoPlayer" controls class="park-video" v-if="formData.videoUrl">
						<source :src="formData.videoUrl" type="video/mp4" />
						您的浏览器不支持HTML5视频
					</video>

					<!-- 上传区域 -->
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

					<!-- 视频信息 -->
					<div class="video-info" v-if="formData.videoUrl">
						<p>{{ formData.videoName }}</p>
						<button @click="deleteVideo" class="delete-butn">删除视频</button>
					</div>
				</div>
			</div>
			<!-- 右侧产业区 -->
			<div class="right-panel">
				<!-- ⑤产业园区介绍 -->
				<div class="section industry-info">
					<h3 style="font-size: 20px; text-align: center">产业园区介绍</h3>

					<!-- 图片容器添加滚动监听 -->
					<div class="vertical-image-container" ref="imageContainer" @scroll="handleScroll">
						<div v-for="(img, index) in formData.industryImages" :key="index" class="single-image-wrapper">
							<img :src="img.url" class="full-width-image" />
							<div class="image-actions">
								<delete-outlined @click.stop="deleteImage(index)" />
							</div>
						</div>

						<!-- 上传按钮（始终显示） -->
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
			<template v-for="item in formData.navItems" :key="item.id">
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
	import { PlusOutlined, DeleteOutlined } from '@ant-design/icons-vue'
	import EchartsPie from './component/EchartsPie.vue'
	import configApi from '@/api/dev/configApi'

	// 统一数据管理
	const formData = ref({
		parkIntroText: '',
		videoUrl: '',
		videoName: '',
		videoFile: null,
		industryImages: [],
		navItems: []
	})

	// 加载数据
	const loadData = async () => {
		try {
			const response = await configApi.getConfig()
			if (response.data) {
				// 将API返回的数据映射到formData
				response.data.forEach((item) => {
					if (item.configKey === 'texty') {
						formData.value.parkIntroText = item.configValue
					} else if (item.configKey === 'vedio') {
						const videoData = item.configValueVideo?.[0]
						if (videoData) {
							formData.value.videoUrl = videoData.videoUrl
							formData.value.videoName = videoData.videoName
						}
					} else if (item.configKey === 'img') {
						formData.value.industryImages = item.configValueImg || []
					} else if (item.configKey === 'navItems') {
						formData.value.navItems = item.configValue || []
					}
				})
			}
		} catch (error) {
			console.error('加载配置数据失败:', error)
		}
	}

	// 提交数据
	const submitData = async (edit = false) => {
		try {
			// 准备提交的数据
			const submitData = [
				{ configKey: 'texty', configValue: formData.value.parkIntroText },
				{
					configKey: 'vedio',
					configValueVideo: [
						{
							videoUrl: formData.value.videoUrl,
							videoName: formData.value.videoName
						}
					],
					file: formData.value.videoFile // 视频文件
				},
				{
					configKey: 'img',
					configValueImg: formData.value.industryImages,
					files: formData.value.industryImages.map((img) => img.file) // 图片文件数组
				},
				{ configKey: 'navItems', configValue: formData.value.navItems }
			]

			// 使用FormData处理文件上传
			const formDataToSend = new FormData()
			submitData.forEach((item, index) => {
				formDataToSend.append(`data[${index}][configKey]`, item.configKey)

				if (item.configKey === 'vedio') {
					formDataToSend.append(`data[${index}][configValueVideo]`, JSON.stringify(item.configValueVideo))
					if (item.file) {
						formDataToSend.append(`files[${index}][video]`, item.file)
					}
				} else if (item.configKey === 'img') {
					formDataToSend.append(`data[${index}][configValueImg]`, JSON.stringify(item.configValueImg))
					item.files.forEach((file, fileIndex) => {
						if (file) {
							formDataToSend.append(`files[${index}][images][${fileIndex}]`, file)
						}
					})
				} else {
					formDataToSend.append(`data[${index}][configValue]`, JSON.stringify(item.configValue))
				}
			})

			await configApi.submitForm(formDataToSend, edit)
			// 提交成功后重新加载数据
			await loadData()
		} catch (error) {
			console.error('提交数据失败:', error)
		}
	}

	// 饼图数据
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

	// 企业库数据
	const enterpriseData = ref([
		{ name: '入驻企业', value: 120 },
		{ name: '线上企业', value: 40 },
		{ name: '投产企业', value: 110 },
		{ name: '在建企业', value: 3 }
	])

	// 文本编辑相关
	const textareaRef = ref(null)
	const isEditing = ref({
		parkIntro: false,
		industryIntro: false
	})

	// 保存文本
	const saveText = async (type) => {
		try {
			if (type === 'parkIntro') {
				await submitData(true) // 编辑模式
				isEditing.value[type] = false
			}
		} catch (error) {
			console.error('保存失败:', error)
		}
	}

	// 切换编辑状态
	const toggleEditing = (type) => {
		isEditing.value[type] = !isEditing.value[type]
	}

	// 关闭编辑
	const onClose = (type) => {
		isEditing.value[type] = false
	}

	// 全屏控制
	const jcmyContainer = ref(null)
	const isFullscreen = ref(false)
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

	// 视频处理
	const videoPlayer = ref(null)
	const videoInput = ref(null)
	const triggerFileInput = () => {
		videoInput.value.click()
	}

	const handleVideoUpload = async (e) => {
		const file = e.target.files[0]
		if (!file) return

		// 验证文件类型
		const validTypes = ['video/mp4', 'video/webm', 'video/ogg']
		if (!validTypes.includes(file.type)) {
			alert('请上传有效的视频文件 (MP4, WebM 或 Ogg)')
			return
		}

		if (file.size > 100 * 1024 * 1024) {
			alert('视频文件大小不能超过100MB')
			return
		}

		// 更新formData
		formData.value.videoUrl = URL.createObjectURL(file)
		formData.value.videoName = file.name
		formData.value.videoFile = file

		// 设置循环播放
		nextTick(() => {
			if (videoPlayer.value) {
				videoPlayer.value.loop = true
			}
		})

		// 自动保存
		await submitData(true)
	}

	const deleteVideo = async () => {
		if (formData.value.videoUrl) {
			URL.revokeObjectURL(formData.value.videoUrl)
		}

		formData.value.videoUrl = ''
		formData.value.videoName = ''
		formData.value.videoFile = null

		await submitData(true)
	}

	// 图片处理
	const imageInput = ref(null)
	const showUploadButton = ref(false)
	const imageContainer = ref(null)

	const triggerImageUpload = () => {
		imageInput.value.click()
	}

	const handleImageUpload = async (e) => {
		const files = Array.from(e.target.files)
		if (!files.length) return

		for (const file of files) {
			// 验证图片
			const validTypes = ['image/jpeg', 'image/png']
			if (!validTypes.includes(file.type)) {
				console.error(`${file.name}：仅支持 JPG/PNG 格式`)
				continue
			}

			if (file.size > 2 * 1024 * 1024) {
				console.error(`${file.name}：大小不能超过 2MB`)
				continue
			}

			// 创建预览
			const reader = new FileReader()
			reader.onload = (event) => {
				formData.value.industryImages.push({
					url: event.target.result,
					name: file.name,
					file: file
				})
			}
			reader.readAsDataURL(file)
		}

		// 清空input，允许重复选择相同文件
		e.target.value = ''

		// 自动保存
		await submitData(true)
	}

	const deleteImage = async (index) => {
		formData.value.industryImages.splice(index, 1)
		await submitData(true)
	}

	const handleScroll = () => {
		if (imageContainer.value) {
			const { scrollTop, scrollHeight, clientHeight } = imageContainer.value
			const isNearBottom = scrollHeight - (scrollTop + clientHeight) < 50
			showUploadButton.value = isNearBottom
		}
	}

	// 导航管理
	const showDialog = ref(false)
	const IsEditing = ref(false)
	const newItem = ref({
		name: '',
		path: '',
		external: false
	})
	const editingItem = ref(null)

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
			// 更新现有项
			const index = formData.value.navItems.findIndex((item) => item.id === editingItem.value.id)
			formData.value.navItems[index] = { ...newItem.value }
		} else {
			// 添加新项
			formData.value.navItems.push({
				id: Date.now(),
				...newItem.value
			})
		}

		showDialog.value = false
		await submitData(true)
	}

	const deleteItem = async (id) => {
		formData.value.navItems = formData.value.navItems.filter((item) => item.id !== id)
		await submitData(true)
	}

	const navigate = (item) => {
		if (item.external) {
			window.open(item.path, '_blank')
		} else {
			window.location.href = item.path
		}
	}

	// 生命周期钩子
	onMounted(() => {
		document.addEventListener('fullscreenchange', fullscreenChangeHandler)
		document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
		loadData()

		// 如果图片很少不需要滚动，直接显示上传按钮
		if (imageContainer.value && imageContainer.value.scrollHeight <= imageContainer.value.clientHeight) {
			showUploadButton.value = true
		}
	})

	onUnmounted(() => {
		document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
		document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
	})

	const fullscreenChangeHandler = () => {
		isFullscreen.value = !!document.fullscreenElement
	}
</script>

<style scoped>
	/* 样式部分保持不变，与之前相同 */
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
		flex-shrink: 1;
		min-width: 100px;
		overflow: visible;
	}
	.center-panel {
		width: 40%;
		flex-shrink: 1;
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
		height: 35%;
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
		height: 30%;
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
		height: 35%;
		flex: none;
		flex-direction: column;
		gap: clamp(10px, 2vw, 20px);
	}
	.plan-content {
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
	}

	.chart-wrapper {
		display: flex;
		flex-direction: column;
		align-items: center;
		width: 100%;
		height: 100%;
		border-radius: 12px;
		margin: 10px 0px 0px 0px;
	}
	.chart-container {
		width: 100%;
		max-height: 300px;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
	}
	.chartEc-hartsPie {
		width: 100%;
		height: 150px;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
	}
	.data-display {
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
		.chart-container {
			height: 100px;
			min-width: 10px;
		}
		.chartEc-hartsPie {
			height: 20px;
			width: 20px;
		}
	}

	.enterprise-stats {
		display: flex;
		justify-content: center;
		flex-wrap: wrap;
		gap: 15px;
		padding: 10px;
		flex-shrink: 1;
		min-width: 10px;
		transform: translateY(70%);
		flex-direction: row-reverse;
	}

	.stat-item {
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
	}

	.stat-label {
		font-size: 14px;
		color: rgba(255, 255, 255, 0.8);
		white-space: wrap;
	}
	.stat-item:hover {
		background: rgba(5, 166, 191, 0.3);
	}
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
