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
					<video ref="videoPlayer" controls class="park-video" v-if="videoUrl">
						<source :src="videoUrl" type="video/mp4" />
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
					<div class="video-info" v-if="videoUrl">
						<p>{{ videoName }}</p>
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
						<div v-for="(img, index) in industryImages" :key="index" class="single-image-wrapper">
							<img :src="img.url" class="full-width-image" />
							<div class="image-actions">
								<delete-outlined @click.stop="deleteImage(index)" />
							</div>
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
					<!-- 删除按钮（有图片时显示） -->
					<div class="image-actions" v-if="industryImageUrl">
						<a-button type="link" @click="deleteImage" danger> <delete-outlined /> 删除图片 </a-button>
					</div>
					<!-- 文本编辑区域 -->
					<!-- <div class="section-content1">
						<textarea
							@click="toggleEditing('industryIntro')"
							v-model="industryIntroText"
							v-if="isEditing.industryIntro"
							ref="textareaRef"
							class="editable-text"
							placeholder="请输入内容..."
							rows="5"
						></textarea>
						<div v-else class="display-content" @click="toggleEditing('industryIntro')">
							{{ industryIntroText || '点击输入园区介绍...' }}
						</div>
						<div class="action-buttons" v-if="isEditing.industryIntro">
							<a-button style="margin-right: 8px" @click="onClose('industryIntro')">关闭</a-button>
							<a-button type="primary" @click="saveText('industryIntro')">保存</a-button>
						</div>
					</div> -->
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
	import { PlusOutlined } from '@ant-design/icons-vue'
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
	// 在 setup() 中添加
	const industryImages = ref(JSON.parse(localStorage.getItem('industryImages') || '[]'))
	const imageInput = ref(null) // 确保在setup中有这个引用
	const showUploadButton = ref(false)
	const imageContainer = ref(null)
	const triggerImageUpload = () => {
		imageInput.value.click()
	}
	const handleScroll = () => {
		if (imageContainer.value) {
			// 计算是否滚动到底部
			const { scrollTop, scrollHeight, clientHeight } = imageContainer.value
			const isNearBottom = scrollHeight - (scrollTop + clientHeight) < 50

			// 只在接近底部时显示上传按钮
			showUploadButton.value = isNearBottom
		}
	}

	const handleImageUpload = (e) => {
		const files = Array.from(e.target.files)
		if (!files.length) return

		files.forEach((file) => {
			// 验证图片
			const validTypes = ['image/jpeg', 'image/png']
			if (!validTypes.includes(file.type)) {
				message.error(`${file.name}：仅支持 JPG/PNG 格式`)
				return
			}

			if (file.size > 2 * 1024 * 1024) {
				message.error(`${file.name}：大小不能超过 2MB`)
				return
			}

			// 创建预览
			const reader = new FileReader()
			reader.onload = (event) => {
				industryImages.value.push({
					url: event.target.result,
					name: file.name
				})
				try {
					localStorage.setItem('industryImages', JSON.stringify(industryImages.value))
				} catch (error) {
					console.error('保存图片到本地存储失败:', error)
					message.error('保存图片失败，可能超出存储限制')
				}
			}
			reader.readAsDataURL(file)
		})
		// 清空input，允许重复选择相同文件
		e.target.value = ''
	}

	const deleteImage = (index) => {
		industryImages.value.splice(index, 1)
		localStorage.setItem('industryImages', JSON.stringify(industryImages.value))
	}

	const showImagePreview = (url) => {
		window.open(url, '_blank')
	}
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
	// 在setup()中添加以下代码
	const videoPlayer = ref(null)
	const videoInput = ref(null)
	const videoUrl = ref(localStorage.getItem('parkVideoUrl') || '')
	const videoName = ref(localStorage.getItem('parkVideoName') || '')
	const videoHandle = ref(null) // 用于存储文件句柄
	// 触发文件选择
	const triggerFileInput = () => {
		videoInput.value.click()
	}
	// 检查浏览器是否支持File System Access API
	const isFileSystemAccessSupported = () => {
		return 'showOpenFilePicker' in window && 'showSaveFilePicker' in window
	}
	// 保存文件句柄到localStorage
	const saveFileHandle = async (handle) => {
		if (!handle) return

		// 将文件句柄序列化存储
		const serialized = {
			name: handle.name,
			kind: handle.kind,
			isFile: handle.isFile,
			isDirectory: handle.isDirectory
		}

		localStorage.setItem('videoFileHandle', JSON.stringify(serialized))

		// 实际存储文件句柄引用
		if (window.FileSystemHandle) {
			const handles = await window.FileSystemHandle.fromLocalStorage()
			handles.set('parkVideo', handle)
		}
	}

	// 从localStorage恢复文件句柄
	const restoreFileHandle = async () => {
		const serialized = localStorage.getItem('videoFileHandle')
		if (!serialized) return null

		try {
			const { name, kind } = JSON.parse(serialized)
			if (window.FileSystemHandle) {
				const handles = await window.FileSystemHandle.fromLocalStorage()
				return handles.get('parkVideo')
			}
		} catch (e) {
			console.error('恢复文件句柄失败:', e)
			return null
		}
	}

	// 加载视频
	const loadVideo = async () => {
		if (!isFileSystemAccessSupported()) {
			console.warn('浏览器不支持File System Access API，将回退到常规方法')
			return
		}

		const handle = await restoreFileHandle()
		if (!handle) return

		videoHandle.value = handle
		const file = await handle.getFile()
		videoUrl.value = URL.createObjectURL(file)
		videoName.value = file.name

		// 设置循环播放
		nextTick(() => {
			if (videoPlayer.value) {
				videoPlayer.value.loop = true
			}
		})
	}

	// 处理视频上传
	const handleVideoUpload = async (e) => {
		const file = e.target.files[0]
		if (!file) return

		// 检查文件类型和大小
		const validTypes = ['video/mp4', 'video/webm', 'video/ogg']
		if (!validTypes.includes(file.type)) {
			alert('请上传有效的视频文件 (MP4, WebM 或 Ogg)')
			return
		}

		if (file.size > 100 * 1024 * 1024) {
			alert('视频文件大小不能超过100MB')
			return
		}

		// 先创建对象URL用于预览
		videoUrl.value = URL.createObjectURL(file)
		videoName.value = file.name

		// 设置循环播放
		nextTick(() => {
			if (videoPlayer.value) {
				videoPlayer.value.loop = true
			}
		})

		// 单独处理文件保存，由用户确认后触发
		try {
			await saveVideoToFileSystem(file)
		} catch (err) {
			console.error('保存视频失败:', err)
			alert('保存视频失败: ' + err.message)
		}
	}

	// 单独的文件保存函数
	const saveVideoToFileSystem = async (file) => {
		if (!isFileSystemAccessSupported()) {
			throw new Error('您的浏览器不支持文件系统访问API')
		}

		try {
			// 显示保存对话框
			const handle = await window.showSaveFilePicker({
				suggestedName: 'park_video.mp4',
				types: [
					{
						description: '视频文件',
						accept: {
							'video/*': ['.mp4', '.webm', '.ogg']
						}
					}
				]
			})

			const writable = await handle.createWritable()
			await writable.write(file)
			await writable.close()

			videoHandle.value = handle
			await saveFileHandle(handle)
			alert('视频保存成功!')
		} catch (err) {
			if (err.name === 'AbortError') {
				console.log('用户取消了保存操作')
			} else {
				throw err
			}
		}
	}
	// 加载存储的视频
	// const loadVideo = async () => {
	// 	const savedVideo = await videoDB.getVideo('parkVideo')
	// 	if (savedVideo) {
	// 		videoUrl.value = URL.createObjectURL(savedVideo)
	// 		videoName.value = savedVideo.name
	// 	}
	// }
	// 删除视频
	const deleteVideo = async () => {
		try {
			if (videoHandle.value && isFileSystemAccessSupported()) {
				try {
					await videoHandle.value.remove()
				} catch (err) {
					console.warn('删除文件失败:', err)
				}
			}

			localStorage.removeItem('videoFileHandle')

			if (videoUrl.value) {
				URL.revokeObjectURL(videoUrl.value)
			}

			videoUrl.value = ''
			videoName.value = ''
			videoHandle.value = null
		} catch (err) {
			console.error('删除视频出错:', err)
		}
	}
	// 实际项目中需要实现上传到服务器的函数
	/*
const uploadVideoToServer = async (file) => {
  const formData = new FormData()
  formData.append('video', file)

  try {
    const response = await fetch('/api/upload-video', {
      method: 'POST',
      body: formData
    })

    const data = await response.json()
    if (data.success) {
      videoUrl.value = data.url
      localStorage.setItem('parkVideoUrl', data.url)
    }
  } catch (error) {
    console.error('上传失败:', error)
    alert('视频上传失败')
  }
}
*/
	onMounted(() => {
		document.addEventListener('fullscreenchange', fullscreenChangeHandler)
		document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
		// getData()
		// getScreenData()
		console.log(pieData.value)
		loadVideo()
		loadNavItems()
		// 如果图片很少不需要滚动，直接显示上传按钮
		if (imageContainer.value && imageContainer.value.scrollHeight <= imageContainer.value.clientHeight) {
			showUploadButton.value = true
		}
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
		align-items: center;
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
		/* top: 50%;
		bottom: 50%; */
		/* margin: auto auto; */
		flex-shrink: 1;
		min-width: 100px;
		overflow: visible;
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
		height: 30%;
		/* margin: 0 10px 0 10px; */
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
		/* width: 100%;
		height: 200px; */
	}
	.upload-area {
		width: 100%;
		height: 80px;
		transition: all 0.3s ease;
		/* position: sticky; */
		/* bottom: -100px; 初始位置在可视区域下方 */
		/* opacity: 0;
		visibility: hidden;
		z-index: 10; */
		margin-top: auto; /* 确保在最后 */
		flex-shrink: 0; /* 防止被压缩 */
	}
	/* 显示上传按钮的状态 */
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
	/* 园区规划部分容器 */
	.section.park-plan {
		/* background-color: #000000; */
		display: flex;
		height: 35%;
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
		transform: translateY(70%);
		flex-direction: row-reverse;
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
	.section.industry-info {
		flex: 2;
		height: 100%;
		display: flex;
		flex-direction: column;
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
		user-select: text; /* 允许文本选择 */
		pointer-events: auto; /* 允许鼠标事件 */
		font-size: clamp(14px, 1.5vw, 16px); /* 响应式字体 */
	}

	/* 垂直排列的图片容器 */
	.vertical-image-container {
		width: 100%;
		flex: 1; /* 占据剩余空间 */
		overflow-y: auto; /* 启用垂直滚动 */
		display: flex;
		flex-direction: column;
		gap: 20px;
		padding-right: 5px; /* 防止滚动条遮挡内容 */
		scrollbar-width: thin; /* 现代浏览器细滚动条 */
		scrollbar-color: #05a6bf rgba(255, 255, 255, 0.1); /* 滚动条颜色 */
	}
	/* 自定义滚动条样式 */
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
	/* 单张图片容器 */
	.single-image-wrapper {
		width: 100%;
		height: 40vh; /* 50%视口高度 */
		min-height: 300px; /* 最小高度保证 */
		position: relative;
		overflow: hidden;
		border-radius: 8px;
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
	}

	/* 图片样式 */
	.full-width-image {
		width: 100%;
		height: 100%;
		object-fit: cover; /* 保持图片比例并填满容器 */
		display: block;
	}

	/* 上传区域样式 */
	/* .upload-area {
		width: 100%;
		height: 100px;
		border: 2px dashed #05a6bf;
		border-radius: 8px;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		cursor: pointer;
		transition: all 0.3s;
	} */

	.upload-area:hover {
		background: rgba(5, 166, 191, 0.1);
	}

	.upload-text {
		margin-top: 8px;
		color: white;
	}

	/* 图片操作按钮 */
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
