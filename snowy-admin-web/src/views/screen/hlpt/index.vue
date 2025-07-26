<template>
	<div class="flwScreen">
		<div ref="container" class="dashboard-container">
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
			<dv-decoration-2 style="height: 5px" />
			<ScreenHeader />

			<div class="main">
				<!-- 添加左侧文本框 -->
				<div class="introduction">
					<div class="left-area" v-if="hasPerm('SHOWDETAIL')">
						<h3 class="h3-style">简介</h3>
						<div class="left-input-area">
							<textarea
								v-model="inputText.configValue"
								class="custom-textarea"
								placeholder="请输入内容..."
								@input="handleInput"
								@focus="handleFocus"
							></textarea>
							<div class="action-buttons" v-if="showButton">
								<a-button style="margin-right: 25px" @click="onClose('Intro')">关闭</a-button>
								<a-button type="primary" @click="saveText('Intro')">保存</a-button>
							</div>
						</div>
					</div>
				</div>
				<div class="aimBox">
					<div class="sphere">
						<div class="sphere-bg"></div>
						<div class="sum">
							<span></span>
						</div>
					</div>
					<div class="cicle3"></div>
					<div class="cicle4"></div>
					<div class="cicle5"></div>
					<div class="cicle6"></div>
					<div class="cicle7"></div>
					<div class="cicle8">
						<span>质量第一</span>
						<!-- <p>第一</p> -->
					</div>
					<div class="cicle9">
						<span>服务快速</span>
						<!-- <p>快速</p> -->
					</div>
					<div class="cicle10">
						<span>数字科技</span>
						<!-- <p>科技</p> -->
					</div>
					<div class="cicle11">
						<span>引领未来</span>
						<!-- <p>未来</p> -->
					</div>
					<div v-for="(value, index) in cultureValues" :key="index" :class="`cicle${index + 8}`">
						<span>{{ value }}</span>
					</div>
				</div>
				<!-- 添加右侧图案 -->
				<div class="imgtext">
					<h3 class="h3-style" style="padding-top: 10px">图片展示</h3>
					<div class="img-area" ref="imageContainer" @scroll="handleScroll">
						<a-carousel arrows autoplay dots class="slick-slide">
							<template #prevArrow>
								<div class="custom-slick-arrow" style="left: 10px; z-index: 1">
									<left-circle-outlined />
								</div>
							</template>
							<template #nextArrow>
								<div class="custom-slick-arrow" style="right: 10px">
									<right-circle-outlined />
								</div>
							</template>
							<div v-for="(image, index) in screenImages" :key="index" class="carousel-item">
								<img :src="image" class="carousel-image" />
							</div>
						</a-carousel>
						<!-- 图片处理展示 -->
						<!-- <div class="img-list">
							<div v-for="(img, index) in imageList" :key="img.id || index" class="single-image-wrapper">
								<img :src="img.src" class="full-width-image" />
								<div class="image-actions">
									<delete-outlined @click.stop="deleteImage(index)" />
								</div>
							</div>
						</div> -->
						<!-- 图片上传 -->
						<!-- <div class="img-input-area" :class="{ 'show-upload': showUploadButton }" @click="triggerImageUpload">
							<input
								type="file"
								ref="imageInput"
								accept="image/jpeg,image/png"
								@change="handleImageUpload"
								multiple
								style="display: none"
							/> -->
						<!-- <div class="action-buttons" v-if="showimgButton">
								<a-button type="primary" @click="saveImg('Intro')">上传图片</a-button>
							</div> -->
						<!-- </div> -->
					</div>
				</div>
			</div>

			<div class="menuContent">
				<biz-shortcut-card class="kjfsBox" />
			</div>
		</div>
	</div>
</template>

<script setup>
	import { ref, onMounted } from 'vue'
	import { LeftCircleOutlined, RightCircleOutlined } from '@ant-design/icons-vue'
	import { PlusOutlined, DeleteOutlined } from '@ant-design/icons-vue'
	import ScreenHeader from './components/screenHeader.vue'
	import configApi from '@/api/dev/configApi'

	// import { debounce } from 'lodash' // 或者自己实现debounce
	const saveStatus = ref('')
	const container = ref(null)
	const isFullscreen = ref(false)
	const cultureValues = ref([])
	const screenImages = ref([])
	// formdata的定义
	const formData = ref({
		IntroText: {
			configValue: '请输入简介'
		},
		Images: null
	})
	// 文本框输入
	const inputText = ref({ configValue: '请输入简介' })
	const showButton = ref(false)
	const handleFocus = () => {
		showButton.value = true
	}
	//新增与编辑状态
	const textState = ref(false)
	// 修改onClose方法
	const onClose = (type) => {
		showButton.value = false
		// 其他关闭逻辑...
	}

	// 修改saveText方法
	const saveText = async (type) => {
		const params = {
			id: inputText.value?.id || null,
			configKey: inputText.value?.configKey || 'INPUTTEXT',
			configValue: inputText.value?.configValue,
			category: 'SYS_SCREEN',
			sortCode: 99
		}

		await configApi.submitForm(params, textState.value)

		console.log('操作成功')
	}

	// 上传图片
	const imageContainer = ref(null)
	const showUploadButton = ref(true)
	const submitFiles = ref([])
	const imgState = ref(false)

	const imageList = ref([])
	const imageInput = ref(null)
	const triggerImageUpload = () => imageInput.value.click()
	const handleScroll = () => {
		if (imageContainer.value) {
			const { scrollTop, scrollHeight, clientHeight } = imageContainer.value
			showUploadButton.value = scrollHeight - (scrollTop + clientHeight) < 50
		}
	}
	// 上传图片
	const handleImageUpload = (e) => {
		const files = Array.from(e.target.files)
		if (!files.length) return

		files.forEach((file) => {
			const validTypes = ['image/jpeg', 'image/png']
			if (!validTypes.includes(file.type) || file.size > 2 * 1024 * 1024) return
			// 读取图片
			const reader = new FileReader()
			reader.onload = (event) => {
				imageList.value.push({
					id: Date.now() + Math.random().toString(36).substr(2, 9),
					src: event.target.result,
					file: file
				})
			}
			reader.readAsDataURL(file)
		})

		e.target.value = '' // 清空input以便重复上传
		//   await submitDataImg()
	}
	const submitDataImg = async () => {
		const params = new FormData()
		params.append('id', formData.value.Images?.id || '')
		params.append('configKey', formData.value.Images?.configKey || 'IMG')
		params.append('configValue', JSON.stringify(formData.value.Images?.configValue) || '无图片')
		params.append('category', 'SYS_SCREEN')
		params.append('sortCode', 99)
		params.append('imgState', imgState.value)
		// 逐个添加文件
		// if (Array.isArray(submitFiles.value)) {
		// 	for (const file of submitFiles.value) {
		// 		params.append('files', file) // 'files' 是后端接收的字段名
		// 	}
		// } else if (submitFiles.value) {
		// 	params.append('files', submitFiles.value) // 单个文件
		// }

		// await configApi.submitDataImg(params)
		//清空内容
		submitFiles.value = []
	}
	// 删除图片
	// const deleteImage = async (index) => {
	// 	imageList.value.splice(index, 1)
	// }
	// const deleteImgData = async (index) => {
	// 	const params = {
	// 		id: formData.value.Images.id || '',
	// 		configKey: formData.value.Images.configKey || 'IMG',
	// 		configValue: '不重要',
	// 		category: 'SYS_SCREEN',
	// 		sortCode: 99,
	// 		devFileId: imageList.value[index].id
	// 	}
	// 	await configApi.deleteImg(params)
	// 	imageList.value.splice(index, 1)
	// }
	// 获取大屏配置
	const getScreenConfig = async () => {
		try {
			// 并行获取不同分类的配置
			const [screenResponse, introResponse] = await Promise.all([
				configApi.configList({ category: 'SYS_SCREEN' }),
				configApi.configList({ category: 'BIZ_DEFINE' })
			])
			// 合并结果
			const response = [...(screenResponse || []), ...(introResponse || [])]

			if (response?.length) {
				response.forEach((item) => {
					if (item.configKey === 'INPUTTEXT') {
						textState.value = true
						inputText.value = item
					} else if (item.configKey === 'SNOWY_SCREEN_IMAGE') {
						try {
							const images = JSON.parse(item.configValue)
							if (Array.isArray(images)) {
								screenImages.value = images
							}
						} catch (e) {
							console.error('Error parsing SNOWY_SCREEN_IMAGE:', e)
						}
					} else if (item.configKey === 'SNOWY_SCREEN_CULTURE') {
						try {
							const culture = JSON.parse(item.configValue)
							if (Array.isArray(culture)) {
								cultureValues.value = culture
							}
						} catch (e) {
							console.error('Error parsing SNOWY_SCREEN_CULTURE:', e)
						}
					}
				})
			}
		} catch (error) {
			console.error('获取大屏配置失败:', error)
		}
	}

	// 切换全屏状态
	const toggleFullscreen = () => {
		if (!document.fullscreenElement) {
			const el = container.value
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
		getScreenConfig()
		// getReportData()
		// const savedText = localStorage.getItem('IntroText')
		// if (savedText) {
		// 	inputText.value = savedText
		// }
	})

	onUnmounted(() => {
		document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
		document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
	})
</script>

<style scoped lang="less">
	// @import 'naive-ui/lib/index.css';
	.dashboard-container {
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
	.dashboard-container {
		//height: auto;
		height: 100vh;
		// background-color: #0a394d;
		background: url('../../../assets/images/flw/flwScreenBg.png') no-repeat;
		background-size: 100% 100%;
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
	.menuContent {
		/* 移除顶部内边距 */
		/* padding-top: 200px; */
		width: 100%;
		height: auto;
		position: absolute;
		bottom: 0; /* 添加底部定位 */
		padding-bottom: 40px; /* 添加底部内边距 */
		z-index: 1000; /* 添加高z-index确保在顶层 */
		pointer-events: auto; /* 确保能接收点击事件 */
		.kjfsBox {
			background-color: transparent !important;
			color: #fff;
		}
		.kjfsBox ::v-deep .ant-card-head-title {
			color: #fff !important;
			display: none;
		}
	}

	.main {
		height: 50%;
		width: 100%; /* 修改: 从 100vw 改为 100% 避免水平滚动条 */
		padding: 0; /* 修改: 移除原有的左右 2.5% 内边距 */
		margin-top: 30px;
		box-sizing: border-box;
		position: relative;
		display: flex;
		justify-content: center;
		align-items: center;
		.imgtext,
		.introduction {
			width: 25%;
			height: 100%;
			display: flex;
			align-items: center;
			padding: 10px;
			margin: 0 0 0 10px;
			flex-direction: column;
			min-width: 25%;

			.h3-style {
				font-size: 24px;
				font-family: Georgia, 'Times New Roman', Times, serif;
				color: #fff;
				justify-content: center;
				align-items: center;
			}
			.img-area,
			.left-area {
				// flex: 0 0 300px; /* 固定宽度 */
				width: 100%;
				height: 80%;
				display: flex;
				flex-direction: column;
				justify-content: center;
				align-items: center;
				padding: 10px;
				// margin: 0 0 0 5%;
				.slick-slide {
					width: 100%;
					text-align: center;
					height: 100%;
					line-height: 160px;
					// background: #a7c963;
					overflow: hidden;

					.carousel-item {
						width: 100%;
						height: 100%;
						// display: flex;
						// justify-content: center;
						// align-items: center;
						// position: relative;
						// background-color: #323030;
					}

					.carousel-image {
						max-width: 100%; /* 限制最大宽度为容器的80% */
						max-height: 100%; /* 限制最大高度为容器的80% */
						width: auto; /* 保持原始宽高比 */
						height: auto; /* 保持原始宽高比 */
						object-fit: contain; /* 保持图片比例完整显示 */
						border-radius: 4px;
						display: block;
						margin: 10px auto;
					}
				}
				.slick-arrow.custom-slick-arrow {
					width: 25px;
					height: 25px;
					font-size: 25px;
					color: #f9f7f7;
					background-color: rgba(193, 102, 54, 0.11);
					transition: ease all 0.3s;
					opacity: 0.3;
					z-index: 1;
				}
				.slick-arrow.custom-slick-arrow:before {
					display: none;
				}
				.slick-arrow.custom-slick-arrow:hover {
					color: #fbf9f9;
					opacity: 0.5;
				}

				.slick-slide h3 {
					color: #fff;
				}
				// .img-list {
				// 	width: 100%;
				// 	height: 100%;
				// 	display: flex;
				// 	flex-direction: column;
				// 	gap: 10px;
				// }
				// .single-image-wrapper {
				// 	position: relative;
				// 	width: 100%;
				// 	height: 100%;
				// 	border: noen;
				// 	border-radius: 8px;
				// 	overflow: hidden;
				// 	// background-color: #8b8a8a;
				// 	.full-width-image {
				// 		width: 100%;
				// 		height: 100%;
				// 		display: block;
				// 	}
				// 	.image-actions {
				// 		position: absolute;
				// 		top: 5px;
				// 		right: 5px;
				// 		background: rgba(0, 0, 0, 0.5);
				// 		border-radius: 50%;
				// 		width: 24px;
				// 		height: 24px;
				// 		display: flex;
				// 		align-items: center;
				// 		justify-content: center;
				// 		cursor: pointer;

				// 		&:hover {
				// 			background: rgba(0, 0, 0, 0.7);
				// 		}
				// 	}
				// }
				.img-input-area,
				.left-input-area {
					// flex: 0 0 300px; /* 固定宽度 */
					width: 100%;
					height: 100%;
					// min-width: 10%;
					display: flex;
					justify-content: center;
					align-items: center;
					padding: 10px;
					flex-direction: column;
					// margin: 0 0 0 5%;
					// 左侧简介样式

					.action-buttons {
						margin-top: 0;
						text-align: center;
						transition: all 0.3s ease;
						padding: 0 10px;
						height: 20px;
						font-size: 18px;
						line-height: 18px;
						margin: 5px 30px 10px 30px;
						border: none;
					}
					.custom-textarea {
						width: 100%;
						height: 100%;
						padding: 15px;
						border-radius: 8px;
						border: none;
						// border: 1px solid rgba(255, 255, 255, 0.3);
						background-color: rgba(0, 0, 0, 0.2);
						color: rgb(213, 235, 244);
						font-size: 20px;
						line-height: normal;
						resize: none; //禁止用户放大缩小文本框
						outline: none;
						transition: all 0.3s;
						scrollbar-width: none;
						user-select: text; //用于文本选择，复制粘贴选中操作
						pointer-events: auto; //激活操作

						&:focus {
							border-color: #1890ff;
							box-shadow: 0 0 10px rgba(24, 144, 255, 0.5);
						}

						&::placeholder {
							color: rgba(255, 255, 255, 0.5);
						}
					}
					// 右侧图片样式
					// .upload-text {
					// 	margin-top: 8px;
					// 	color: #05a6bf;
					// }
					// .show-upload {
					// 	bottom: 20px;
					// 	opacity: 1;
					// 	visibility: visible;
					// }
				}
			}
		}
		.img-area {
			background-color: rgba(0, 0, 0, 0.2);
		}
		.img-input-area {
			cursor: pointer;
			transition: all 0.3s;
		}
		// .imgtext {
		// 	width: 25%;
		// 	height: 100%;
		// 	display: flex;
		// 	justify-content: center;
		// 	align-items: center;
		// 	padding: 10px;
		// 	margin: 4% 0 0 4%;
		// 	flex-direction: column;
		// 	min-width: 25%;
		// }
		.aimBox {
			width: 100%;
			max-width: 600px; /* 添加: 限制最大宽度 */
			position: relative;
			display: flex;
			justify-content: center;
			align-items: center;
			margin: 0 10% 0 10%; /* 添加: 水平居中 */
			.sphere {
				width: 380px;
				height: 380px;
				position: relative;
				margin: 14% auto 0;
				margin-top: 0;
				.sphere-bg {
					position: absolute;
					z-index: 100;
					left: 0;
					top: 0;
					width: 100%;
					height: 100%;
					background: url('../../../assets/images/flw/53earth.png') no-repeat center;
					background-size: contain;
				}
				.sum {
					position: absolute;
					z-index: 100;
					left: 0;
					top: 0;
					width: 100%;
					height: 100%;
					background-size: 55%;
					span {
						display: block;
						margin-top: 40%;
						padding-left: 0%;
						text-align: center;
						color: #005a79;
						font-size: 18px;
					}
				}
			}
			.cicle3 {
				width: 740px;
				height: 740px;
				background: url('../../../assets/images/flw/circle.png') no-repeat center;
				background-size: 100%;
				position: absolute;
				top: 20%;
				left: 50%;
				transform-style: preserve-3d;
				transform: translateX(-50%) rotateX(75deg);
				animation: rotate3 20s linear infinite;
			}
			.cicle4 {
				width: 260px;
				height: 260px;
				position: absolute;
				top: 120%;
				left: 50%;
				transform-style: preserve-3d;
				background: url('../../../assets/images/flw/53gqright.png') no-repeat center;
				background-size: 100%;
				transform: translateX(-50%) rotateX(75deg);
				animation: rotate3 2s linear infinite;
			}
			.cicle5 {
				width: 260px;
				height: 260px;
				position: absolute;
				top: 122%;
				left: 50%;
				transform-style: preserve-3d;
				background: url('../../../assets/images/flw/53gqleft.png') no-repeat center;
				background-size: 100%;
				transform: translateX(-50%) rotateX(75deg);
				animation: rotate4 2s linear infinite;
			}
			.cicle6 {
				width: 260px;
				height: 260px;
				position: absolute;
				top: 130%;
				left: 50%;
				transform-style: preserve-3d;
				background: url('../../../assets/images/flw/535gqbottomright.png') no-repeat center;
				background-size: 100%;
				transform: translateX(-50%) rotateX(75deg);
				animation: rotate3 2s linear infinite;
			}
			.cicle7 {
				width: 180px;
				height: 180px;
				position: absolute;
				top: 132%;
				left: 50%;
				transform-style: preserve-3d;
				background: url('../../../assets/images/flw/53gqbottomleft.png') no-repeat center;
				background-size: 100%;
				transform: translateX(-50%) rotateX(75deg);
				animation: rotate4 2s linear infinite;
			}
			.cicle8,
			.cicle9,
			.cicle10,
			.cicle11 {
				width: 80px;
				height: 80px;
				position: absolute;
				top: 95%;
				left: 50%;
				z-index: 100;
				margin-left: -60px;
				border-radius: 50%;
				span {
					font-family: 'LCdd';
					display: block;
					margin-left: 5%;
					font-size: 18px;
					margin-top: 35%;
					text-align: center;
				}
			}
			.cicle8 {
				background: url('../../../assets/images/flw/circle1.png') no-repeat;
				background-size: 100%;
				animation: rotate5 20s linear infinite;
				color: #f29701;
			}
			.cicle9 {
				background: url('../../../assets/images/flw/circle2.png') no-repeat;
				background-size: 100%;
				animation: rotate6 20s linear infinite;
				color: #0ac1c7;
			}
			.cicle10 {
				background: url('../../../assets/images/flw/circle1.png') no-repeat;
				background-size: 100%;
				animation: rotate7 20s linear infinite;
				color: #f29701;
			}
			.cicle11 {
				background: url('../../../assets/images/flw/circle2.png') no-repeat;
				background-size: 100%;
				color: #0ac1c7;
				animation: rotate8 20s linear infinite;
			}
		}
	}

	@keyframes rotate {
		0% {
			transform: rotate(0);
		}
		100% {
			transform: rotate(360deg);
		}
	}
	@keyframes rotate2 {
		0% {
			transform: rotateX(75deg) rotateZ(0);
		}
		100% {
			transform: rotateX(75deg) rotateZ(360deg);
		}
	}
	@keyframes rotate3 {
		0% {
			transform: translateX(-50%) rotateX(75deg) rotateZ(0);
		}
		100% {
			transform: translateX(-50%) rotateX(75deg) rotateZ(360deg);
		}
	}
	@keyframes rotate4 {
		0% {
			transform: translateX(-50%) rotateX(75deg) rotateZ(0);
		}
		100% {
			transform: translateX(-50%) rotateX(75deg) rotateZ(-360deg);
		}
	}
	@keyframes rotate5 {
		0% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, 270, 0, 0, 1);
			z-index: 100;
		}
		1% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, 269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		2% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, 267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		3% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, 265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		4% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, 261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		5% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, 256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		6% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, 251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		7% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, 244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		8% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, 236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		9% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, 227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		10% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, 218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		11% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, 208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		12% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, 196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		13% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, 184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		14% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, 172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		15% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, 158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		16% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, 144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		17% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, 130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		18% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, 114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		19% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, 99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		20% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, 83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		21% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, 67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		22% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, 50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		23% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, 33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		24% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, 16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		25% {
			transform: matrix3d(1.23333, 0, 0, 0, 0, 1.23333, 0, 0, 0, 0, 1, 0, 0, 100, 0, 1);
			z-index: 101;
		}
		26% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, -16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		27% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, -33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		28% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, -50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		29% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, -67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		30% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, -83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		31% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, -99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		32% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, -114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		33% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, -130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		34% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, -144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		35% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, -158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		36% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, -172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		37% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, -184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		38% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, -196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		39% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, -208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		40% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, -218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		41% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, -227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		42% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, -236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		43% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, -244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		44% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, -251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		45% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, -256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		46% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, -261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		47% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, -265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		48% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, -267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		49% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, -269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		50% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, -270, 0, 0, 1);
			z-index: 100;
		}
		51% {
			transform: matrix3d(0.87907, 0, 0, 0, 0, 0.87907, 0, 0, 0, 0, 1, 0, -269.46722, -6.27905, 0, 1);
			z-index: 99.93721;
		}
		52% {
			transform: matrix3d(0.85822, 0, 0, 0, 0, 0.85822, 0, 0, 0, 0, 1, 0, -267.87097, -12.53332, 0, 1);
			z-index: 99.87467;
		}
		53% {
			transform: matrix3d(0.83754, 0, 0, 0, 0, 0.83754, 0, 0, 0, 0, 1, 0, -265.21756, -18.73813, 0, 1);
			z-index: 99.81262;
		}
		54% {
			transform: matrix3d(0.8171, 0, 0, 0, 0, 0.8171, 0, 0, 0, 0, 1, 0, -261.51745, -24.86899, 0, 1);
			z-index: 99.75131;
		}
		55% {
			transform: matrix3d(0.79699, 0, 0, 0, 0, 0.79699, 0, 0, 0, 0, 1, 0, -256.78526, -30.9017, 0, 1);
			z-index: 99.69098;
		}
		56% {
			transform: matrix3d(0.77729, 0, 0, 0, 0, 0.77729, 0, 0, 0, 0, 1, 0, -251.03965, -36.81246, 0, 1);
			z-index: 99.63188;
		}
		57% {
			transform: matrix3d(0.75807, 0, 0, 0, 0, 0.75807, 0, 0, 0, 0, 1, 0, -244.3033, -42.57793, 0, 1);
			z-index: 99.57422;
		}
		58% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, -236.6028, -48.17537, 0, 1);
			z-index: 99.51825;
		}
		59% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, -227.96854, -53.58268, 0, 1);
			z-index: 99.46417;
		}
		60% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, -218.43459, -58.77853, 0, 1);
			z-index: 99.41221;
		}
		61% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, -208.03857, -63.7424, 0, 1);
			z-index: 99.36258;
		}
		62% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, -196.82153, -68.45471, 0, 1);
			z-index: 99.31545;
		}
		63% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, -184.82772, -72.89686, 0, 1);
			z-index: 99.27103;
		}
		64% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, -172.10447, -77.05132, 0, 1);
			z-index: 99.22949;
		}
		65% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, -158.70201, -80.9017, 0, 1);
			z-index: 99.19098;
		}
		66% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, -144.67323, -84.43279, 0, 1);
			z-index: 99.15567;
		}
		67% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, -130.07348, -87.63067, 0, 1);
			z-index: 99.12369;
		}
		68% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, -114.96039, -90.4827, 0, 1);
			z-index: 99.09517;
		}
		69% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, -99.39361, -92.97765, 0, 1);
			z-index: 99.07022;
		}
		70% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, -83.43456, -95.10565, 0, 1);
			z-index: 99.04894;
		}
		71% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, -67.14622, -96.85831, 0, 1);
			z-index: 99.03142;
		}
		72% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, -50.59289, -98.22872, 0, 1);
			z-index: 99.01771;
		}
		73% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, -33.83989, -99.21146, 0, 1);
			z-index: 99.00789;
		}
		74% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, -16.95333, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		75% {
			transform: matrix3d(0.56667, 0, 0, 0, 0, 0.56667, 0, 0, 0, 0, 1, 0, 0.00015, -99.99999, 0, 1);
			z-index: 99;
		}
		76% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, 16.95364, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		77% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, 33.84024, -99.21145, 0, 1);
			z-index: 99.00789;
		}
		78% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, 50.59331, -98.2287, 0, 1);
			z-index: 99.01771;
		}
		79% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, 67.14674, -96.85828, 0, 1);
			z-index: 99.03142;
		}
		80% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, 83.4352, -95.1056, 0, 1);
			z-index: 99.04894;
		}
		81% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, 99.39444, -92.97758, 0, 1);
			z-index: 99.07022;
		}
		82% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, 114.96147, -90.48262, 0, 1);
			z-index: 99.09517;
		}
		83% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, 130.07487, -87.63055, 0, 1);
			z-index: 99.12369;
		}
		84% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, 144.67503, -84.43264, 0, 1);
			z-index: 99.15567;
		}
		85% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, 158.70434, -80.9015, 0, 1);
			z-index: 99.19099;
		}
		86% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, 172.10748, -77.05106, 0, 1);
			z-index: 99.22949;
		}
		87% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, 184.83158, -72.89652, 0, 1);
			z-index: 99.27103;
		}
		88% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, 196.82649, -68.45427, 0, 1);
			z-index: 99.31546;
		}
		89% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, 208.04493, -63.74182, 0, 1);
			z-index: 99.36258;
		}
		90% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, 218.4427, -58.77778, 0, 1);
			z-index: 99.41222;
		}
		91% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, 227.97887, -53.58172, 0, 1);
			z-index: 99.46418;
		}
		92% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, 236.61593, -48.17414, 0, 1);
			z-index: 99.51826;
		}
		93% {
			transform: matrix3d(0.75808, 0, 0, 0, 0, 0.75808, 0, 0, 0, 0, 1, 0, 244.31993, -42.57636, 0, 1);
			z-index: 99.57424;
		}
		94% {
			transform: matrix3d(0.7773, 0, 0, 0, 0, 0.7773, 0, 0, 0, 0, 1, 0, 251.06067, -36.81045, 0, 1);
			z-index: 99.6319;
		}
		95% {
			transform: matrix3d(0.797, 0, 0, 0, 0, 0.797, 0, 0, 0, 0, 1, 0, 256.81175, -30.89914, 0, 1);
			z-index: 99.69101;
		}
		96% {
			transform: matrix3d(0.81711, 0, 0, 0, 0, 0.81711, 0, 0, 0, 0, 1, 0, 261.55076, -24.86574, 0, 1);
			z-index: 99.75134;
		}
		97% {
			transform: matrix3d(0.83755, 0, 0, 0, 0, 0.83755, 0, 0, 0, 0, 1, 0, 265.25934, -18.73401, 0, 1);
			z-index: 99.81266;
		}
		98% {
			transform: matrix3d(0.85824, 0, 0, 0, 0, 0.85824, 0, 0, 0, 0, 1, 0, 267.92326, -12.52811, 0, 1);
			z-index: 99.87472;
		}
		99% {
			transform: matrix3d(0.87909, 0, 0, 0, 0, 0.87909, 0, 0, 0, 0, 1, 0, 269.5325, -6.27248, 0, 1);
			z-index: 99.93728;
		}
		100% {
			transform: matrix3d(0.90003, 0, 0, 0, 0, 0.90003, 0, 0, 0, 0, 1, 0, 270.08133, 0.00827, 0, 1);
			z-index: 100.00008;
		}
	}
	@keyframes rotate6 {
		0% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, -16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		1% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, -33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		2% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, -50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		3% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, -67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		4% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, -83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		5% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, -99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		6% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, -114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		7% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, -130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		8% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, -144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		9% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, -158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		10% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, -172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		11% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, -184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		12% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, -196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		13% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, -208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		14% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, -218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		15% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, -227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		16% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, -236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		17% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, -244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		18% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, -251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		19% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, -256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		20% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, -261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		21% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, -265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		22% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, -267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		23% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, -269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		24% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, -270, 0, 0, 1);
			z-index: 100;
		}
		25% {
			transform: matrix3d(0.87907, 0, 0, 0, 0, 0.87907, 0, 0, 0, 0, 1, 0, -269.46722, -6.27905, 0, 1);
			z-index: 99.93721;
		}
		26% {
			transform: matrix3d(0.85822, 0, 0, 0, 0, 0.85822, 0, 0, 0, 0, 1, 0, -267.87097, -12.53332, 0, 1);
			z-index: 99.87467;
		}
		27% {
			transform: matrix3d(0.83754, 0, 0, 0, 0, 0.83754, 0, 0, 0, 0, 1, 0, -265.21756, -18.73813, 0, 1);
			z-index: 99.81262;
		}
		28% {
			transform: matrix3d(0.8171, 0, 0, 0, 0, 0.8171, 0, 0, 0, 0, 1, 0, -261.51745, -24.86899, 0, 1);
			z-index: 99.75131;
		}
		29% {
			transform: matrix3d(0.79699, 0, 0, 0, 0, 0.79699, 0, 0, 0, 0, 1, 0, -256.78526, -30.9017, 0, 1);
			z-index: 99.69098;
		}
		30% {
			transform: matrix3d(0.77729, 0, 0, 0, 0, 0.77729, 0, 0, 0, 0, 1, 0, -251.03965, -36.81246, 0, 1);
			z-index: 99.63188;
		}
		31% {
			transform: matrix3d(0.75807, 0, 0, 0, 0, 0.75807, 0, 0, 0, 0, 1, 0, -244.3033, -42.57793, 0, 1);
			z-index: 99.57422;
		}
		32% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, -236.6028, -48.17537, 0, 1);
			z-index: 99.51825;
		}
		33% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, -227.96854, -53.58268, 0, 1);
			z-index: 99.46417;
		}
		34% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, -218.43459, -58.77853, 0, 1);
			z-index: 99.41221;
		}
		35% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, -208.03857, -63.7424, 0, 1);
			z-index: 99.36258;
		}
		36% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, -196.82153, -68.45471, 0, 1);
			z-index: 99.31545;
		}
		37% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, -184.82772, -72.89686, 0, 1);
			z-index: 99.27103;
		}
		38% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, -172.10447, -77.05132, 0, 1);
			z-index: 99.22949;
		}
		39% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, -158.70201, -80.9017, 0, 1);
			z-index: 99.19098;
		}
		40% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, -144.67323, -84.43279, 0, 1);
			z-index: 99.15567;
		}
		41% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, -130.07348, -87.63067, 0, 1);
			z-index: 99.12369;
		}
		42% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, -114.96039, -90.4827, 0, 1);
			z-index: 99.09517;
		}
		43% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, -99.39361, -92.97765, 0, 1);
			z-index: 99.07022;
		}
		44% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, -83.43456, -95.10565, 0, 1);
			z-index: 99.04894;
		}
		45% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, -67.14622, -96.85831, 0, 1);
			z-index: 99.03142;
		}
		46% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, -50.59289, -98.22872, 0, 1);
			z-index: 99.01771;
		}
		47% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, -33.83989, -99.21146, 0, 1);
			z-index: 99.00789;
		}
		48% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, -16.95333, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		49% {
			transform: matrix3d(0.56667, 0, 0, 0, 0, 0.56667, 0, 0, 0, 0, 1, 0, 0.00015, -99.99999, 0, 1);
			z-index: 99;
		}
		50% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, 16.95364, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		51% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, 33.84024, -99.21145, 0, 1);
			z-index: 99.00789;
		}
		52% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, 50.59331, -98.2287, 0, 1);
			z-index: 99.01771;
		}
		53% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, 67.14674, -96.85828, 0, 1);
			z-index: 99.03142;
		}
		54% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, 83.4352, -95.1056, 0, 1);
			z-index: 99.04894;
		}
		55% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, 99.39444, -92.97758, 0, 1);
			z-index: 99.07022;
		}
		56% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, 114.96147, -90.48262, 0, 1);
			z-index: 99.09517;
		}
		57% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, 130.07487, -87.63055, 0, 1);
			z-index: 99.12369;
		}
		58% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, 144.67503, -84.43264, 0, 1);
			z-index: 99.15567;
		}
		59% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, 158.70434, -80.9015, 0, 1);
			z-index: 99.19099;
		}
		60% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, 172.10748, -77.05106, 0, 1);
			z-index: 99.22949;
		}
		61% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, 184.83158, -72.89652, 0, 1);
			z-index: 99.27103;
		}
		62% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, 196.82649, -68.45427, 0, 1);
			z-index: 99.31546;
		}
		63% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, 208.04493, -63.74182, 0, 1);
			z-index: 99.36258;
		}
		64% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, 218.4427, -58.77778, 0, 1);
			z-index: 99.41222;
		}
		65% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, 227.97887, -53.58172, 0, 1);
			z-index: 99.46418;
		}
		66% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, 236.61593, -48.17414, 0, 1);
			z-index: 99.51826;
		}
		67% {
			transform: matrix3d(0.75808, 0, 0, 0, 0, 0.75808, 0, 0, 0, 0, 1, 0, 244.31993, -42.57636, 0, 1);
			z-index: 99.57424;
		}
		68% {
			transform: matrix3d(0.7773, 0, 0, 0, 0, 0.7773, 0, 0, 0, 0, 1, 0, 251.06067, -36.81045, 0, 1);
			z-index: 99.6319;
		}
		69% {
			transform: matrix3d(0.797, 0, 0, 0, 0, 0.797, 0, 0, 0, 0, 1, 0, 256.81175, -30.89914, 0, 1);
			z-index: 99.69101;
		}
		70% {
			transform: matrix3d(0.81711, 0, 0, 0, 0, 0.81711, 0, 0, 0, 0, 1, 0, 261.55076, -24.86574, 0, 1);
			z-index: 99.75134;
		}
		71% {
			transform: matrix3d(0.83755, 0, 0, 0, 0, 0.83755, 0, 0, 0, 0, 1, 0, 265.25934, -18.73401, 0, 1);
			z-index: 99.81266;
		}
		72% {
			transform: matrix3d(0.85824, 0, 0, 0, 0, 0.85824, 0, 0, 0, 0, 1, 0, 267.92326, -12.52811, 0, 1);
			z-index: 99.87472;
		}
		73% {
			transform: matrix3d(0.87909, 0, 0, 0, 0, 0.87909, 0, 0, 0, 0, 1, 0, 269.5325, -6.27248, 0, 1);
			z-index: 99.93728;
		}
		74% {
			transform: matrix3d(0.90003, 0, 0, 0, 0, 0.90003, 0, 0, 0, 0, 1, 0, 270.08133, 0.00827, 0, 1);
			z-index: 100.00008;
		}
		75% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, 270, 0, 0, 1);
			z-index: 100;
		}
		76% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, 269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		77% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, 267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		78% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, 265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		79% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, 261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		80% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, 256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		81% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, 251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		82% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, 244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		83% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, 236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		84% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, 227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		85% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, 218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		86% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, 208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		87% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, 196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		88% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, 184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		89% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, 172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		90% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, 158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		91% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, 144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		92% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, 130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		93% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, 114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		94% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, 99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		95% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, 83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		96% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, 67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		97% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, 50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		98% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, 33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		99% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, 16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		100% {
			transform: matrix3d(1.23333, 0, 0, 0, 0, 1.23333, 0, 0, 0, 0, 1, 0, 0, 100, 0, 1);
			z-index: 101;
		}
	}
	@keyframes rotate7 {
		0% {
			transform: matrix3d(0.85822, 0, 0, 0, 0, 0.85822, 0, 0, 0, 0, 1, 0, -267.87097, -12.53332, 0, 1);
			z-index: 99.87467;
		}
		1% {
			transform: matrix3d(0.83754, 0, 0, 0, 0, 0.83754, 0, 0, 0, 0, 1, 0, -265.21756, -18.73813, 0, 1);
			z-index: 99.81262;
		}
		2% {
			transform: matrix3d(0.8171, 0, 0, 0, 0, 0.8171, 0, 0, 0, 0, 1, 0, -261.51745, -24.86899, 0, 1);
			z-index: 99.75131;
		}
		3% {
			transform: matrix3d(0.79699, 0, 0, 0, 0, 0.79699, 0, 0, 0, 0, 1, 0, -256.78526, -30.9017, 0, 1);
			z-index: 99.69098;
		}
		4% {
			transform: matrix3d(0.77729, 0, 0, 0, 0, 0.77729, 0, 0, 0, 0, 1, 0, -251.03965, -36.81246, 0, 1);
			z-index: 99.63188;
		}
		5% {
			transform: matrix3d(0.75807, 0, 0, 0, 0, 0.75807, 0, 0, 0, 0, 1, 0, -244.3033, -42.57793, 0, 1);
			z-index: 99.57422;
		}
		6% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, -236.6028, -48.17537, 0, 1);
			z-index: 99.51825;
		}
		7% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, -227.96854, -53.58268, 0, 1);
			z-index: 99.46417;
		}
		8% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, -218.43459, -58.77853, 0, 1);
			z-index: 99.41221;
		}
		9% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, -208.03857, -63.7424, 0, 1);
			z-index: 99.36258;
		}
		10% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, -196.82153, -68.45471, 0, 1);
			z-index: 99.31545;
		}
		11% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, -184.82772, -72.89686, 0, 1);
			z-index: 99.27103;
		}
		12% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, -172.10447, -77.05132, 0, 1);
			z-index: 99.22949;
		}
		13% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, -158.70201, -80.9017, 0, 1);
			z-index: 99.19098;
		}
		14% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, -144.67323, -84.43279, 0, 1);
			z-index: 99.15567;
		}
		15% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, -130.07348, -87.63067, 0, 1);
			z-index: 99.12369;
		}
		16% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, -114.96039, -90.4827, 0, 1);
			z-index: 99.09517;
		}
		17% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, -99.39361, -92.97765, 0, 1);
			z-index: 99.07022;
		}
		18% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, -83.43456, -95.10565, 0, 1);
			z-index: 99.04894;
		}
		19% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, -67.14622, -96.85831, 0, 1);
			z-index: 99.03142;
		}
		20% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, -50.59289, -98.22872, 0, 1);
			z-index: 99.01771;
		}
		21% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, -33.83989, -99.21146, 0, 1);
			z-index: 99.00789;
		}
		22% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, -16.95333, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		23% {
			transform: matrix3d(0.56667, 0, 0, 0, 0, 0.56667, 0, 0, 0, 0, 1, 0, 0.00015, -99.99999, 0, 1);
			z-index: 99;
		}
		24% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, 16.95364, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		25% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, 33.84024, -99.21145, 0, 1);
			z-index: 99.00789;
		}
		26% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, 50.59331, -98.2287, 0, 1);
			z-index: 99.01771;
		}
		27% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, 67.14674, -96.85828, 0, 1);
			z-index: 99.03142;
		}
		28% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, 83.4352, -95.1056, 0, 1);
			z-index: 99.04894;
		}
		29% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, 99.39444, -92.97758, 0, 1);
			z-index: 99.07022;
		}
		30% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, 114.96147, -90.48262, 0, 1);
			z-index: 99.09517;
		}
		31% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, 130.07487, -87.63055, 0, 1);
			z-index: 99.12369;
		}
		32% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, 144.67503, -84.43264, 0, 1);
			z-index: 99.15567;
		}
		33% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, 158.70434, -80.9015, 0, 1);
			z-index: 99.19099;
		}
		34% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, 172.10748, -77.05106, 0, 1);
			z-index: 99.22949;
		}
		35% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, 184.83158, -72.89652, 0, 1);
			z-index: 99.27103;
		}
		36% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, 196.82649, -68.45427, 0, 1);
			z-index: 99.31546;
		}
		37% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, 208.04493, -63.74182, 0, 1);
			z-index: 99.36258;
		}
		38% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, 218.4427, -58.77778, 0, 1);
			z-index: 99.41222;
		}
		39% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, 227.97887, -53.58172, 0, 1);
			z-index: 99.46418;
		}
		40% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, 236.61593, -48.17414, 0, 1);
			z-index: 99.51826;
		}
		41% {
			transform: matrix3d(0.75808, 0, 0, 0, 0, 0.75808, 0, 0, 0, 0, 1, 0, 244.31993, -42.57636, 0, 1);
			z-index: 99.57424;
		}
		42% {
			transform: matrix3d(0.7773, 0, 0, 0, 0, 0.7773, 0, 0, 0, 0, 1, 0, 251.06067, -36.81045, 0, 1);
			z-index: 99.6319;
		}
		43% {
			transform: matrix3d(0.797, 0, 0, 0, 0, 0.797, 0, 0, 0, 0, 1, 0, 256.81175, -30.89914, 0, 1);
			z-index: 99.69101;
		}
		44% {
			transform: matrix3d(0.81711, 0, 0, 0, 0, 0.81711, 0, 0, 0, 0, 1, 0, 261.55076, -24.86574, 0, 1);
			z-index: 99.75134;
		}
		45% {
			transform: matrix3d(0.83755, 0, 0, 0, 0, 0.83755, 0, 0, 0, 0, 1, 0, 265.25934, -18.73401, 0, 1);
			z-index: 99.81266;
		}
		46% {
			transform: matrix3d(0.85824, 0, 0, 0, 0, 0.85824, 0, 0, 0, 0, 1, 0, 267.92326, -12.52811, 0, 1);
			z-index: 99.87472;
		}
		47% {
			transform: matrix3d(0.87909, 0, 0, 0, 0, 0.87909, 0, 0, 0, 0, 1, 0, 269.5325, -6.27248, 0, 1);
			z-index: 99.93728;
		}
		48% {
			transform: matrix3d(0.90003, 0, 0, 0, 0, 0.90003, 0, 0, 0, 0, 1, 0, 270.08133, 0.00827, 0, 1);
			z-index: 100.00008;
		}
		49% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, 270, 0, 0, 1);
			z-index: 100;
		}
		50% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, 269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		51% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, 267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		52% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, 265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		53% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, 261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		54% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, 256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		55% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, 251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		56% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, 244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		57% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, 236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		58% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, 227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		59% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, 218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		60% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, 208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		61% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, 196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		62% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, 184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		63% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, 172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		64% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, 158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		65% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, 144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		66% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, 130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		67% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, 114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		68% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, 99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		69% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, 83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		70% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, 67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		71% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, 50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		72% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, 33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		73% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, 16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		74% {
			transform: matrix3d(1.23333, 0, 0, 0, 0, 1.23333, 0, 0, 0, 0, 1, 0, 0, 100, 0, 1);
			z-index: 101;
		}
		75% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, -16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		76% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, -33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		77% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, -50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		78% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, -67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		79% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, -83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		80% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, -99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		81% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, -114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		82% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, -130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		83% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, -144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		84% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, -158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		85% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, -172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		86% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, -184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		87% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, -196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		88% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, -208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		89% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, -218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		90% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, -227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		91% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, -236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		92% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, -244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		93% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, -251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		94% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, -256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		95% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, -261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		96% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, -265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		97% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, -267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		98% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, -269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		99% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, -270, 0, 0, 1);
			z-index: 100;
		}
		100% {
			transform: matrix3d(0.87907, 0, 0, 0, 0, 0.87907, 0, 0, 0, 0, 1, 0, -269.46722, -6.27905, 0, 1);
			z-index: 99.93721;
		}
	}
	@keyframes rotate8 {
		0% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, 50.59331, -98.2287, 0, 1);
			z-index: 99.01771;
		}
		1% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, 67.14674, -96.85828, 0, 1);
			z-index: 99.03142;
		}
		2% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, 83.4352, -95.1056, 0, 1);
			z-index: 99.04894;
		}
		3% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, 99.39444, -92.97758, 0, 1);
			z-index: 99.07022;
		}
		4% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, 114.96147, -90.48262, 0, 1);
			z-index: 99.09517;
		}
		5% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, 130.07487, -87.63055, 0, 1);
			z-index: 99.12369;
		}
		6% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, 144.67503, -84.43264, 0, 1);
			z-index: 99.15567;
		}
		7% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, 158.70434, -80.9015, 0, 1);
			z-index: 99.19099;
		}
		8% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, 172.10748, -77.05106, 0, 1);
			z-index: 99.22949;
		}
		9% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, 184.83158, -72.89652, 0, 1);
			z-index: 99.27103;
		}
		10% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, 196.82649, -68.45427, 0, 1);
			z-index: 99.31546;
		}
		11% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, 208.04493, -63.74182, 0, 1);
			z-index: 99.36258;
		}
		12% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, 218.4427, -58.77778, 0, 1);
			z-index: 99.41222;
		}
		13% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, 227.97887, -53.58172, 0, 1);
			z-index: 99.46418;
		}
		14% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, 236.61593, -48.17414, 0, 1);
			z-index: 99.51826;
		}
		15% {
			transform: matrix3d(0.75808, 0, 0, 0, 0, 0.75808, 0, 0, 0, 0, 1, 0, 244.31993, -42.57636, 0, 1);
			z-index: 99.57424;
		}
		16% {
			transform: matrix3d(0.7773, 0, 0, 0, 0, 0.7773, 0, 0, 0, 0, 1, 0, 251.06067, -36.81045, 0, 1);
			z-index: 99.6319;
		}
		17% {
			transform: matrix3d(0.797, 0, 0, 0, 0, 0.797, 0, 0, 0, 0, 1, 0, 256.81175, -30.89914, 0, 1);
			z-index: 99.69101;
		}
		18% {
			transform: matrix3d(0.81711, 0, 0, 0, 0, 0.81711, 0, 0, 0, 0, 1, 0, 261.55076, -24.86574, 0, 1);
			z-index: 99.75134;
		}
		19% {
			transform: matrix3d(0.83755, 0, 0, 0, 0, 0.83755, 0, 0, 0, 0, 1, 0, 265.25934, -18.73401, 0, 1);
			z-index: 99.81266;
		}
		20% {
			transform: matrix3d(0.85824, 0, 0, 0, 0, 0.85824, 0, 0, 0, 0, 1, 0, 267.92326, -12.52811, 0, 1);
			z-index: 99.87472;
		}
		21% {
			transform: matrix3d(0.87909, 0, 0, 0, 0, 0.87909, 0, 0, 0, 0, 1, 0, 269.5325, -6.27248, 0, 1);
			z-index: 99.93728;
		}
		22% {
			transform: matrix3d(0.90003, 0, 0, 0, 0, 0.90003, 0, 0, 0, 0, 1, 0, 270.08133, 0.00827, 0, 1);
			z-index: 100.00008;
		}
		23% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, 270, 0, 0, 1);
			z-index: 100;
		}
		24% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, 269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		25% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, 267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		26% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, 265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		27% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, 261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		28% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, 256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		29% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, 251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		30% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, 244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		31% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, 236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		32% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, 227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		33% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, 218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		34% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, 208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		35% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, 196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		36% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, 184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		37% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, 172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		38% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, 158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		39% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, 144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		40% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, 130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		41% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, 114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		42% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, 99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		43% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, 83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		44% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, 67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		45% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, 50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		46% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, 33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		47% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, 16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		48% {
			transform: matrix3d(1.23333, 0, 0, 0, 0, 1.23333, 0, 0, 0, 0, 1, 0, 0, 100, 0, 1);
			z-index: 101;
		}
		49% {
			transform: matrix3d(1.23268, 0, 0, 0, 0, 1.23268, 0, 0, 0, 0, 1, 0, -16.95344, 99.80267, 0, 1);
			z-index: 100.99803;
		}
		50% {
			transform: matrix3d(1.2307, 0, 0, 0, 0, 1.2307, 0, 0, 0, 0, 1, 0, -33.83997, 99.21147, 0, 1);
			z-index: 100.99211;
		}
		51% {
			transform: matrix3d(1.22743, 0, 0, 0, 0, 1.22743, 0, 0, 0, 0, 1, 0, -50.59295, 98.22873, 0, 1);
			z-index: 100.98229;
		}
		52% {
			transform: matrix3d(1.22286, 0, 0, 0, 0, 1.22286, 0, 0, 0, 0, 1, 0, -67.14627, 96.85832, 0, 1);
			z-index: 100.96858;
		}
		53% {
			transform: matrix3d(1.21702, 0, 0, 0, 0, 1.21702, 0, 0, 0, 0, 1, 0, -83.43459, 95.10565, 0, 1);
			z-index: 100.95106;
		}
		54% {
			transform: matrix3d(1.20993, 0, 0, 0, 0, 1.20993, 0, 0, 0, 0, 1, 0, -99.39363, 92.97765, 0, 1);
			z-index: 100.92978;
		}
		55% {
			transform: matrix3d(1.20161, 0, 0, 0, 0, 1.20161, 0, 0, 0, 0, 1, 0, -114.96041, 90.48271, 0, 1);
			z-index: 100.90483;
		}
		56% {
			transform: matrix3d(1.1921, 0, 0, 0, 0, 1.1921, 0, 0, 0, 0, 1, 0, -130.07349, 87.63067, 0, 1);
			z-index: 100.87631;
		}
		57% {
			transform: matrix3d(1.18144, 0, 0, 0, 0, 1.18144, 0, 0, 0, 0, 1, 0, -144.67323, 84.43279, 0, 1);
			z-index: 100.84433;
		}
		58% {
			transform: matrix3d(1.16967, 0, 0, 0, 0, 1.16967, 0, 0, 0, 0, 1, 0, -158.70202, 80.9017, 0, 1);
			z-index: 100.80902;
		}
		59% {
			transform: matrix3d(1.15684, 0, 0, 0, 0, 1.15684, 0, 0, 0, 0, 1, 0, -172.10448, 77.05132, 0, 1);
			z-index: 100.77051;
		}
		60% {
			transform: matrix3d(1.14299, 0, 0, 0, 0, 1.14299, 0, 0, 0, 0, 1, 0, -184.82772, 72.89686, 0, 1);
			z-index: 100.72897;
		}
		61% {
			transform: matrix3d(1.12818, 0, 0, 0, 0, 1.12818, 0, 0, 0, 0, 1, 0, -196.82153, 68.45471, 0, 1);
			z-index: 100.68455;
		}
		62% {
			transform: matrix3d(1.11247, 0, 0, 0, 0, 1.11247, 0, 0, 0, 0, 1, 0, -208.03858, 63.7424, 0, 1);
			z-index: 100.63742;
		}
		63% {
			transform: matrix3d(1.09593, 0, 0, 0, 0, 1.09593, 0, 0, 0, 0, 1, 0, -218.43459, 58.77853, 0, 1);
			z-index: 100.58779;
		}
		64% {
			transform: matrix3d(1.07861, 0, 0, 0, 0, 1.07861, 0, 0, 0, 0, 1, 0, -227.96854, 53.58268, 0, 1);
			z-index: 100.53583;
		}
		65% {
			transform: matrix3d(1.06058, 0, 0, 0, 0, 1.06058, 0, 0, 0, 0, 1, 0, -236.6028, 48.17537, 0, 1);
			z-index: 100.48175;
		}
		66% {
			transform: matrix3d(1.04193, 0, 0, 0, 0, 1.04193, 0, 0, 0, 0, 1, 0, -244.3033, 42.57793, 0, 1);
			z-index: 100.42578;
		}
		67% {
			transform: matrix3d(1.02271, 0, 0, 0, 0, 1.02271, 0, 0, 0, 0, 1, 0, -251.03965, 36.81246, 0, 1);
			z-index: 100.36812;
		}
		68% {
			transform: matrix3d(1.00301, 0, 0, 0, 0, 1.00301, 0, 0, 0, 0, 1, 0, -256.78526, 30.9017, 0, 1);
			z-index: 100.30902;
		}
		69% {
			transform: matrix3d(0.9829, 0, 0, 0, 0, 0.9829, 0, 0, 0, 0, 1, 0, -261.51745, 24.86899, 0, 1);
			z-index: 100.24869;
		}
		70% {
			transform: matrix3d(0.96246, 0, 0, 0, 0, 0.96246, 0, 0, 0, 0, 1, 0, -265.21756, 18.73813, 0, 1);
			z-index: 100.18738;
		}
		71% {
			transform: matrix3d(0.94178, 0, 0, 0, 0, 0.94178, 0, 0, 0, 0, 1, 0, -267.87097, 12.53332, 0, 1);
			z-index: 100.12533;
		}
		72% {
			transform: matrix3d(0.92093, 0, 0, 0, 0, 0.92093, 0, 0, 0, 0, 1, 0, -269.46722, 6.27905, 0, 1);
			z-index: 100.06279;
		}
		73% {
			transform: matrix3d(0.9, 0, 0, 0, 0, 0.9, 0, 0, 0, 0, 1, 0, -270, 0, 0, 1);
			z-index: 100;
		}
		74% {
			transform: matrix3d(0.87907, 0, 0, 0, 0, 0.87907, 0, 0, 0, 0, 1, 0, -269.46722, -6.27905, 0, 1);
			z-index: 99.93721;
		}
		75% {
			transform: matrix3d(0.85822, 0, 0, 0, 0, 0.85822, 0, 0, 0, 0, 1, 0, -267.87097, -12.53332, 0, 1);
			z-index: 99.87467;
		}
		76% {
			transform: matrix3d(0.83754, 0, 0, 0, 0, 0.83754, 0, 0, 0, 0, 1, 0, -265.21756, -18.73813, 0, 1);
			z-index: 99.81262;
		}
		77% {
			transform: matrix3d(0.8171, 0, 0, 0, 0, 0.8171, 0, 0, 0, 0, 1, 0, -261.51745, -24.86899, 0, 1);
			z-index: 99.75131;
		}
		78% {
			transform: matrix3d(0.79699, 0, 0, 0, 0, 0.79699, 0, 0, 0, 0, 1, 0, -256.78526, -30.9017, 0, 1);
			z-index: 99.69098;
		}
		79% {
			transform: matrix3d(0.77729, 0, 0, 0, 0, 0.77729, 0, 0, 0, 0, 1, 0, -251.03965, -36.81246, 0, 1);
			z-index: 99.63188;
		}
		80% {
			transform: matrix3d(0.75807, 0, 0, 0, 0, 0.75807, 0, 0, 0, 0, 1, 0, -244.3033, -42.57793, 0, 1);
			z-index: 99.57422;
		}
		81% {
			transform: matrix3d(0.73942, 0, 0, 0, 0, 0.73942, 0, 0, 0, 0, 1, 0, -236.6028, -48.17537, 0, 1);
			z-index: 99.51825;
		}
		82% {
			transform: matrix3d(0.72139, 0, 0, 0, 0, 0.72139, 0, 0, 0, 0, 1, 0, -227.96854, -53.58268, 0, 1);
			z-index: 99.46417;
		}
		83% {
			transform: matrix3d(0.70407, 0, 0, 0, 0, 0.70407, 0, 0, 0, 0, 1, 0, -218.43459, -58.77853, 0, 1);
			z-index: 99.41221;
		}
		84% {
			transform: matrix3d(0.68753, 0, 0, 0, 0, 0.68753, 0, 0, 0, 0, 1, 0, -208.03857, -63.7424, 0, 1);
			z-index: 99.36258;
		}
		85% {
			transform: matrix3d(0.67182, 0, 0, 0, 0, 0.67182, 0, 0, 0, 0, 1, 0, -196.82153, -68.45471, 0, 1);
			z-index: 99.31545;
		}
		86% {
			transform: matrix3d(0.65701, 0, 0, 0, 0, 0.65701, 0, 0, 0, 0, 1, 0, -184.82772, -72.89686, 0, 1);
			z-index: 99.27103;
		}
		87% {
			transform: matrix3d(0.64316, 0, 0, 0, 0, 0.64316, 0, 0, 0, 0, 1, 0, -172.10447, -77.05132, 0, 1);
			z-index: 99.22949;
		}
		88% {
			transform: matrix3d(0.63033, 0, 0, 0, 0, 0.63033, 0, 0, 0, 0, 1, 0, -158.70201, -80.9017, 0, 1);
			z-index: 99.19098;
		}
		89% {
			transform: matrix3d(0.61856, 0, 0, 0, 0, 0.61856, 0, 0, 0, 0, 1, 0, -144.67323, -84.43279, 0, 1);
			z-index: 99.15567;
		}
		90% {
			transform: matrix3d(0.6079, 0, 0, 0, 0, 0.6079, 0, 0, 0, 0, 1, 0, -130.07348, -87.63067, 0, 1);
			z-index: 99.12369;
		}
		91% {
			transform: matrix3d(0.59839, 0, 0, 0, 0, 0.59839, 0, 0, 0, 0, 1, 0, -114.96039, -90.4827, 0, 1);
			z-index: 99.09517;
		}
		92% {
			transform: matrix3d(0.59007, 0, 0, 0, 0, 0.59007, 0, 0, 0, 0, 1, 0, -99.39361, -92.97765, 0, 1);
			z-index: 99.07022;
		}
		93% {
			transform: matrix3d(0.58298, 0, 0, 0, 0, 0.58298, 0, 0, 0, 0, 1, 0, -83.43456, -95.10565, 0, 1);
			z-index: 99.04894;
		}
		94% {
			transform: matrix3d(0.57714, 0, 0, 0, 0, 0.57714, 0, 0, 0, 0, 1, 0, -67.14622, -96.85831, 0, 1);
			z-index: 99.03142;
		}
		95% {
			transform: matrix3d(0.57257, 0, 0, 0, 0, 0.57257, 0, 0, 0, 0, 1, 0, -50.59289, -98.22872, 0, 1);
			z-index: 99.01771;
		}
		96% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, -33.83989, -99.21146, 0, 1);
			z-index: 99.00789;
		}
		97% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, -16.95333, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		98% {
			transform: matrix3d(0.56667, 0, 0, 0, 0, 0.56667, 0, 0, 0, 0, 1, 0, 0.00015, -99.99999, 0, 1);
			z-index: 99;
		}
		99% {
			transform: matrix3d(0.56732, 0, 0, 0, 0, 0.56732, 0, 0, 0, 0, 1, 0, 16.95364, -99.80266, 0, 1);
			z-index: 99.00197;
		}
		100% {
			transform: matrix3d(0.5693, 0, 0, 0, 0, 0.5693, 0, 0, 0, 0, 1, 0, 33.84024, -99.21145, 0, 1);
			z-index: 99.00789;
		}
	}
</style>
