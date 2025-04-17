<template>
    <div class="esop">
        <div class="pdf-viewer" ref="container">
            <!-- 控制栏 -->
            <div class="controls">
                <div class="contrils-left">
                    <button @click="zoomIn">放大</button>
                    <button @click="zoomOut">缩小</button>
                    <button @click="resetZoom">重置缩放</button>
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
                <div class="contrils-right">
                    <button @click="formRef.onOpen()">打开表单</button>
                    <!-- 倒计时30秒 -->
                    <!-- <div class="timer">
                        <span>倒计时：</span>
                        <span class="countDown">{{ countdown }}</span>
                    </div> -->
                    <div class="timer">
                        <div class="circular-progress">
                            <svg :style="{ transform: `rotate(-90deg)` }">
                                <circle cx="50%" cy="50%" r="40%" />
                                <circle cx="50%" cy="50%" r="40%" :style="{
                                    strokeDasharray: `${(countdown / 30) * 100.48} 100.48`,  // 更新周长计算
                                    transition: 'stroke-dasharray 0.5s linear'
                                }" />
                            </svg>
                            <span class="countDown">{{ countdown }}</span>
                        </div>
                    </div>
                    <!-- 全屏控制按钮 -->
                    <div class="fullscreen-btn" @click="toggleFullscreen">
                        <span style="color:black" v-if="!isFullscreen">
                            <svg t="1741336789315" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                xmlns="http://www.w3.org/2000/svg" p-id="21008" width="40" height="40">
                                <path
                                    d="M285.866667 810.666667H384v42.666666H213.333333v-170.666666h42.666667v98.133333l128-128 29.866667 29.866667-128 128z m494.933333 0l-128-128 29.866667-29.866667 128 128V682.666667h42.666666v170.666666h-170.666666v-42.666666h98.133333zM285.866667 256l128 128-29.866667 29.866667-128-128V384H213.333333V213.333333h170.666667v42.666667H285.866667z m494.933333 0H682.666667V213.333333h170.666666v170.666667h-42.666666V285.866667l-128 128-29.866667-29.866667 128-128z"
                                    fill="currentColor" p-id="21009"></path>
                            </svg>
                        </span>
                        <span v-else>
                            <svg t="1741336854065" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                xmlns="http://www.w3.org/2000/svg" p-id="22150" width="40" height="40">
                                <path
                                    d="M354.133333 682.666667H256v-42.666667h170.666667v170.666667H384v-98.133334L243.2 853.333333l-29.866667-29.866666L354.133333 682.666667z m358.4 0l140.8 140.8-29.866666 29.866666-140.8-140.8V810.666667h-42.666667v-170.666667h170.666667v42.666667h-98.133334zM354.133333 384L213.333333 243.2l29.866667-29.866667L384 354.133333V256h42.666667v170.666667H256V384h98.133333z m358.4 0H810.666667v42.666667h-170.666667V256h42.666667v98.133333L823.466667 213.333333l29.866666 29.866667L712.533333 384z"
                                    fill="currentColor" p-id="22151"></path>
                            </svg>
                        </span>
                    </div>
                </div>

            </div>

            <!-- 渲染容器：单页模式 -->
            <div class="canvas-wrapper" ref="canvasWrapper" v-if="sopUrl && sopUrl.length">
                <canvas ref="currentCanvas"></canvas>
            </div>
        </div>
        <Form ref="formRef" @successful="getEsop" />
    </div>
</template>
<script setup name="mesEsop">
import { cloneDeep } from "lodash-es";
import Form from './form.vue'
import * as pdfjsLib from 'pdfjs-dist/build/pdf';
import 'pdfjs-dist/web/pdf_viewer.css';

// PDF 配置
pdfjsLib.GlobalWorkerOptions.workerSrc = "/build/pdf.worker.min.js"

// 状态管理
const currentPage = ref(1);
const totalPages = ref(0);
const scale = ref(1.5);
const currentCanvas = ref(null);
const canvasWrapper = ref(null);
let pdfInstance = null;
const formRef = ref(null)
const sopUrl = ref([])
const countdown = ref(30)
const timer = ref(null)
const startTimer = () => {
    stopTimer();
    timer.value = setInterval(() => {
        countdown.value--;
        if (countdown.value <= 0) {
            clearInterval(timer.value);
            countdown.value = 30
        }
    }, 1000);
}
const stopTimer = () => {
    clearInterval(timer.value);
}
// 加载 PDF
const loadPDF = async (url) => {
    try {
        const loadingTask = pdfjsLib.getDocument({
            url,
            cMapUrl: '/cmaps/',
            cMapPacked: true
        });

        pdfInstance = await loadingTask.promise;
        totalPages.value = pdfInstance.numPages;
        await renderPage();
    } catch (error) {
        console.error('PDF 加载失败:', error);
    }
};

const getEsop = (data) => {
    sopUrl.value = data;
    loadPDF(data[0].fileUrl)
    startTimer()
}

// 渲染页面
const renderPage = async () => {
    if (!pdfInstance) return;

    const page = await pdfInstance.getPage(currentPage.value);
    const viewport = page.getViewport({ scale: scale.value });



    // 确保 Canvas 存在
    if (!currentCanvas.value) {
        currentCanvas.value = document.createElement('canvas');
        canvasWrapper.value.appendChild(currentCanvas.value);
    }

    // 设置 Canvas 尺寸
    currentCanvas.value.height = viewport.height;
    currentCanvas.value.width = viewport.width;

    // 渲染内容
    await page.render({
        canvasContext: currentCanvas.value.getContext('2d'),
        viewport: viewport
    }).promise;
};

const zoomIn = () => {
    scale.value = Math.min(2, scale.value + 0.5);
    renderPage();
};

const zoomOut = () => {
    scale.value = Math.max(0.5, scale.value - 0.5);
    renderPage();
};

const resetZoom = () => {
    scale.value = 1.5;
    renderPage();
};

// 分页控制
const prevPage = () => {
    if (currentPage.value > 1) {
        currentPage.value--;
        renderPage();
    }
};

const nextPage = () => {
    if (currentPage.value < totalPages.value) {
        currentPage.value++;
        renderPage();
    }
};

// 监听页码变化
watch(currentPage, renderPage);

// 生命周期
onMounted(() => {
    //   loadPDF();
    formRef.value.onOpen();
    window.addEventListener('resize', renderPage);
    document.addEventListener('fullscreenchange', fullscreenChangeHandler)
    document.addEventListener('webkitfullscreenchange', fullscreenChangeHandler)
});

onBeforeUnmount(() => {
    if (pdfInstance) pdfInstance.destroy();
    window.removeEventListener('resize', renderPage);
});

onUnmounted(() => {
    document.removeEventListener('fullscreenchange', fullscreenChangeHandler)
    document.removeEventListener('webkitfullscreenchange', fullscreenChangeHandler)
})

const container = ref(null)
const isFullscreen = ref(false)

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

</script>

<style lang="less" scoped>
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
    justify-content: space-between;

    .contrils-left {
        display: flex;
        align-items: center;
        gap: 15px;

        // 优化按钮样式
        button {
            padding: 8px 16px;
            font-size: 14px;
            border: none;

            &:hover {
                cursor: pointer;
                background-color: #007bff;
                color: #fff;
            }
        }

        // 优化下拉框样式
        select {
            padding: 8px 16px;
            font-size: 14px;
            border: none;

            &:hover {
                cursor: pointer;
                background-color: #007bff;
                color: #fff;
            }
        }
    }

    .contrils-right {
        display: flex;
        align-items: center;
        gap: 15px;

        // 优化按钮样式
        button {
            padding: 8px 16px;
            font-size: 14px;
            border: none;

            &:hover {
                cursor: pointer;
                background-color: #007bff;
                color: #fff;
            }
        }

        // 优化倒计时
        // .timer {
        //     display: flex;
        //     align-items: center;
        //     gap: 5px;
        //     // 优化倒计时样式
        //     .countDown {
        //         font-weight: bold;
        //         color: #007bff;
        //     }
        // }

        .timer {
            position: relative;
            width: 40px;
            height: 40px;

            .circular-progress {
                position: relative;
                // width:100%;
                height: 100%;

                svg {
                    width: 100%;
                    height: 100%;

                    circle {
                        fill: none;
                        stroke-width: 3;
                        stroke-linecap: round;

                        &:first-child {
                            stroke: #f3f3f3;
                        }

                        &:last-child {
                            stroke: #007bff;
                        }
                    }
                }

                .countDown {
                    position: absolute;
                    top: 50%;
                    left: 50%;
                    transform: translate(-50%, -50%);
                    font-size: 14px;
                    color: #007bff;
                    font-weight: bold;
                }
            }
        }
    }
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