<template>
	<xn-form-container title="预览" :width="900" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<div class="pdf-viewer">
			<!-- 控制栏 -->
			<div class="controls">
				<button @click="prevPage" :disabled="currentPage <= 1">上一页</button>
				<span>第 {{ currentPage }} 页 / 共 {{ totalPages }} 页</span>
				<button @click="nextPage" :disabled="currentPage >= totalPages">下一页</button>
				<select v-model="scale" @change="renderPage">
					<option value="0.5">50%</option>
					<option value="1">100%</option>
					<option value="1.5">150%</option>
					<option value="2">200%</option>
				</select>
			</div>

			<!-- 渲染容器：单页模式 -->
			<div class="canvas-wrapper" ref="canvasWrapper">
				<canvas ref="currentCanvas"></canvas>
			</div>
		</div>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<!-- <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button> -->
		</template>
	</xn-form-container>
</template>

<script setup>
	import { cloneDeep } from 'lodash-es'
	import * as pdfjsLib from 'pdfjs-dist/build/pdf'
	import 'pdfjs-dist/web/pdf_viewer.css'

	// PDF 配置
	pdfjsLib.GlobalWorkerOptions.workerSrc = '/build/pdf.worker.js'
	// 'https://cdn.jsdelivr.net/npm/pdfjs-dist@3.4.120/build/pdf.worker.min.js';

	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formData = ref({})
	const pdfSource = ref('')
	const pdfContainer = ref(null)

	// 状态管理
	const currentPage = ref(1)
	const totalPages = ref(0)
	const scale = ref(1.5)
	const currentCanvas = ref(null)
	const canvasWrapper = ref(null)
	let pdfInstance = null

	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			console.log(record)
			let recordData = {
				...cloneDeep(record),
				fileUrl: record
			}
			formData.value = Object.assign({}, recordData)
			formData.value.fileUrl = formData.value.response || formData.value.fileUrl
			// 初始化 PDF 文档
			loadPDF()
		}
	}

	// 加载 PDF
	const loadPDF = async (url) => {
		try {
			console.log(formData.value.fileUrl, 'url')
			const loadingTask = pdfjsLib.getDocument({
				url: formData.value.fileUrl,
				// cMapUrl: 'https://cdn.jsdelivr.net/npm/pdfjs-dist@3.4.120/cmaps/',
				cMapUrl: '/cmaps/',
				cMapPacked: true
			})

			pdfInstance = await loadingTask.promise
			totalPages.value = pdfInstance.numPages
			await renderPage()
		} catch (error) {
			console.error('PDF 加载失败:', error)
		}
	}

	// 渲染页面
	const renderPage = async () => {
		if (!pdfInstance) return

		const page = await pdfInstance.getPage(currentPage.value)
		const viewport = page.getViewport({ scale: scale.value })

		// 确保 Canvas 存在
		if (!currentCanvas.value) {
			currentCanvas.value = document.createElement('canvas')
			canvasWrapper.value.appendChild(currentCanvas.value)
		}

		// 设置 Canvas 尺寸
		currentCanvas.value.height = viewport.height
		currentCanvas.value.width = viewport.width

		// 渲染内容
		await page.render({
			canvasContext: currentCanvas.value.getContext('2d'),
			viewport: viewport
		}).promise
	}

	// 分页控制
	const prevPage = () => {
		if (currentPage.value > 1) {
			currentPage.value--
			renderPage()
		}
	}

	const nextPage = () => {
		if (currentPage.value < totalPages.value) {
			currentPage.value++
			renderPage()
		}
	}

	// 关闭抽屉
	const onClose = () => {
		// formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}

	// 抛出函数
	defineExpose({
		onOpen
	})

	// 监听页码变化
	watch(currentPage, renderPage)

	// 生命周期
	onMounted(() => {
		//   loadPDF();
		window.addEventListener('resize', renderPage)
	})

	onBeforeUnmount(() => {
		if (pdfInstance) pdfInstance.destroy()
		window.removeEventListener('resize', renderPage)
	})
</script>

<style>
	.pdf-viewer {
		max-width: 100%;
		overflow: auto;
		border: 1px solid #eee;
		background: #f9f9f9;
	}

	.controls {
		padding: 10px;
		background: #fff;
		border-bottom: 1px solid #eee;
		display: flex;
		gap: 15px;
		align-items: center;
	}

	.canvas-wrapper {
		margin: 20px auto;
		text-align: center;
	}

	canvas {
		margin: 10px auto;
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
	}
</style>
