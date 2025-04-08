<template>
	<view class="mes-esop">
		<!-- 新增卡片列表 -->
		<uni-card v-for="item in list" :key="item.id" class="card-item" @click="materialProcess(item)">
			<view class="content">

				<view class="info-group">
					<text class="title">{{ item.materialName }}</text>
					<text class="time">物料代码：{{ item.materialCode }}</text>
					<!-- <text class="time">数量：{{ item.materialUnit }}</text> -->
				</view>
				<view class="info-group">
					<text class="time">规格型号：{{ item.materialSpec }}</text>

					<text class="time">类型：{{ item.categoryName }}</text>
				</view>
			</view>
		</uni-card>

		<!-- 新增工艺流程弹窗 -->
		<!-- <uni-popup ref="processRef" :is-mask-click="true" type="center" @mask-click="processVisible = false">
			<view class="process-dialog">
				<view class="dialog-content">
					<view class="dialog-header">
						<text class="dialog-title">{{ selectedMaterial?.materialName }} - 工艺流程</text>
						<uni-icons type="close" size="24" color="#999" @click="processRef.close()" />
					</view>
					<scroll-view scroll-y class="process-list">
						<view class="container">
							<view class="dropdown-content" :style="{ height: isOpen ? '200px' : '0' }"
								@click="toggleDropdown">
								<view class="dropdown-item">选项1</view>
								<view class="dropdown-item">选项2</view>
								<view class="dropdown-item">选项3</view>
							</view>
							<view class="dropdown-toggle" @click="toggleDropdown">
								点击展开/收起
							</view>
						</view>
					</scroll-view>
				</view>
			</view>
		</uni-popup> -->

		<uni-popup ref="processRef" :is-mask-click="true" type="center" @mask-click="processVisible = false">
    <view class="process-dialog">
        <view class="dialog-content">
            <view class="dialog-header">
                <text class="dialog-title">{{ selectedMaterial?.materialName }} - 工艺流程</text>
                <uni-icons type="close" size="24" color="#999" @click="processRef.close()" />
            </view>
            <scroll-view scroll-y class="process-list">
                <!-- 下拉选择器 -->
                <view class="dropdown-container">
                    <view class="dropdown-header" @click="isOpen = !isOpen">
                        <text>{{ selectedProcess?.flowName || '请选择工艺流程' }}</text>
                        <uni-icons :type="isOpen ? 'arrowup' : 'arrowdown'" size="20" color="#666" />
                    </view>
                    <view v-show="isOpen" class="dropdown-list">
                        <view v-for="process in processList" :key="process.id" 
                             class="dropdown-item"
                             @click="handleProcessSelect(process)">
                            {{ process.flowName }}
                        </view>
                    </view>
                </view>

                <!-- 工艺流程明细列表 -->
                <view v-if="detailList.length" class="detail-section">
                    <view class="detail-title">流程明细：</view>
					<view  class="dropdown-list">
					    <view v-for="(detail,index) in detailList" :key="detail.id" 
					         class="dropdown-item"
					         @click="handleDetailClick(detail)">
					        {{index+1}} ）{{ detail.processCode }}
					    </view>
					</view>
                    <!-- <view v-for="detail in detailList" :key="detail.id" 
                          class="detail-item"
                          @click="handleDetailClick(detail)">
                        <view class="detail-info">
                            <text class="detail-name">{{ detail.flowCode }}</text>
                            <text class="detail-code">流程: {{ detail.processCode }}</text>
                        </view>
                        <view class="download-btn">下载</view>
                    </view> -->
                </view>
            </scroll-view>
        </view>
    </view>
</uni-popup>

		<!-- 工艺流程明细弹框 -->
		<uni-popup ref="detailRef" type="center" :is-mask-click="true">
			<view class="detail-dialog">
				<view class="dialog-header">
					<text class="dialog-title">{{ selectedProcess?.flowName }} - 工艺流程明细</text>
					<uni-icons type="close" size="24" color="#999" @click="detailRef.close()" />
				</view>
				<scroll-view scroll-y class="detail-list">
					<view v-for="detail in detailList" :key="detail.id" class="detail-item"
						@click="handleDetailClick(detail)">
						<view class="">
							<text class="detail-name">{{ detail.flowCode }}</text>
							<text class="detail-code">流程: {{ detail.processCode }}</text>
						</view>
						<view class="">
							下载
						</view>
					</view>
				</scroll-view>
			</view>
		</uni-popup>

		<!-- 新增PDF全屏弹窗 -->
		<uni-popup ref="pdfPopup" type="center" :is-mask-click="false">
			<view class="pdf-dialog">
				<view class="dialog-header">
					<text class="countdown-text">剩余时间：{{
						Math.floor(countdown / 60).toString().padStart(2, '0') }}:{{
							(countdown % 60).toString().padStart(2, '0') }}</text>
					<button class="close-btn" :disabled="disableClose" @click="showPdfDialog = false">{{ disableClose ?
						'等待中...' : '关闭' }}</button>
				</view>
				<web-view v-if="showPdfDialog" :src="pdfFilePath" class="pdf-view" />
			</view>
		</uni-popup>


		<!-- 加载状态提示 -->
		<view v-if="loading" class="loading-text">加载中...</view>
		<view v-if="isFinished" class="loading-text">没有更多了</view>


	</view>
</template>

<script setup>
	import bizMaterialinfoApi from '@/api/biz/biz-materialinfo-api';
	import {
		ref,
		onMounted
	} from 'vue'
	import {
		onReachBottom,
		onLoad
	} from '@dcloudio/uni-app'
	const pdfSrc = ref("")
	const pdfContent = ""
	const tableHeight = uni.getSystemInfoSync().windowHeight
	const list = ref([])
	const page = ref(1) // 新增分页参数
	const isFinished = ref(false) // 新增加载完成标志
	const loading = ref(false) // 新增加载状态
	const showPreview = ref(false)
	const fileUrl = ref("")
	const esopRef = ref(false)
	// 新增状态
	const processVisible = ref(false) // 弹窗显示状态
	const processList = ref([]) // 工艺流程列表
	const selectedMaterial = ref(null)
	const processRef = ref()
	const detailRef = ref()

	// esop预览
	const showPdfDialog = ref(false)
	const pdfFilePath = ref("")
	const countdown = ref(300)
	const disableClose = ref(true)

	const isOpen = ref(false)

	const toggleDropdown = () => {
		isOpen.value = !isOpen.value;
	}



	// 点击获取物料工艺流程
	const materialProcess = async (item) => {
		selectedMaterial.value = item
		try {
			const res = await bizMaterialinfoApi.processflowList({
				materialId: item.id
			})
			console.log(res, 'res')
			processList.value = res
			// processVisible.value = true
			processRef.value.open()
		} catch (e) {
			uni.showToast({
				title: '获取工艺流程失败',
				icon: 'none'
			})
		}
	}

	// 新增详情状态
	const detailList = ref([]) // 工艺流程明细
	const selectedProcess = ref(null)
	// 新增流程点击处理
	const handleProcessClick = async (process) => {
		selectedProcess.value = process
		try {
			const res = await bizMaterialinfoApi.processflowdetailList({
				flowCode: process.flowCode
			})
			detailList.value = res
			uni.showToast({
				title: '获取详情成功',
				icon: 'none'
			})
			// 这里可以打开新弹窗或跳转页面展示detailList
			detailRef.value.open()
		} catch (e) {
			uni.showToast({
				title: '获取详情失败',
				icon: 'none'
			})
		}
	}

	// 获取流程esop点击处理
	const handleDetailClick = async (detail) => {
		try {
			uni.showLoading({
				title: '加载文件中...'
			})
			const esopRes = await bizMaterialinfoApi.EsopByProcessDetailId({
				flowChatId: detail.flowChartId
			})
			// 此处处理ESOP文件展示

			// 下载文件
			// const { tempFilePath } = await uni.downloadFile({
			// 	url: esopRes[0].fileUrl
			// })

			// 下载PDF文件到本地
			uni.downloadFile({
				url: esopRes[0].fileUrl, // 也可以是本地路径
				success: (res) => {
					if (res.statusCode === 200) {
						// 使用系统能力打开文档
						uni.openDocument({
							filePath: res.tempFilePath,
							fileType: 'pdf',
							success: function(res) {
								console.log('打开文档成功');
							},
							fail: function(res) {
								console.log('打开文档失败', res);
							}
						});
					}
				}
			});

			// 打开自定义弹窗
			// pdfPopup.value.open()
			// uni.navigateTo({
			// 	url:"/pages/biz/mesEsop/form?param="+ esopRes[0].fileUrl
			// })

			// pdfFilePath.value = tempFilePath
			// showPdfDialog.value = true
			// startCountdown()

		} catch (e) {
			uni.hideLoading()
			uni.showToast({
				title: '获取ESOP失败',
				icon: 'none'
			})
		}
	}


	// 新增倒计时方法
	const startCountdown = () => {
		const timer = setInterval(() => {
			countdown.value--
			if (countdown.value <= 0) {
				clearInterval(timer)
				disableClose.value = false
			}
		}, 1000)
	}

	// 新增拦截返回按钮
	// uni.onBackPress(() => {
	// 	if (showPdfDialog.value && disableClose.value) {
	// 		uni.showToast({
	// 			title: `请阅读满10分钟（剩余${Math.ceil(countdown.value / 60)}分钟）`,
	// 			icon: 'none'
	// 		})
	// 		return true
	// 	}
	// })


	// 新增数据加载方法
	const loadData = async () => {
		if (isFinished.value || loading.value) return

		loading.value = true
		try {
			const res = await bizMaterialinfoApi.materialInfoList({
				current: page.value,
				size: 10
			})
			console.log(res, 'data')

			if (res.length === 0) {
				isFinished.value = true
				return
			}

			list.value = [...list.value, ...res.records]
			page.value++
		} finally {
			loading.value = false
		}
	}

	// 更新弹框
	
// 	const processList = ref([])
// const selectedMaterial = ref(null)
// const processRef = ref()
// const isOpen = ref(false)
// const detailList = ref([]) // 保留明细数据
// const selectedProcess = ref(null) // 当前选中的工艺流程

// 新增下拉选择处理
const handleProcessSelect = async (process) => {
    selectedProcess.value = process
    isOpen.value = false
    try {
        const res = await bizMaterialinfoApi.processflowdetailList({
            flowCode: process.flowCode
        })
        detailList.value = res
    } catch (e) {
        uni.showToast({
            title: '获取明细失败',
            icon: 'none'
        })
    }
}

	





	// 初始化加载
	onLoad(() => {
		loadData()
	})

	// 触底加载
	onReachBottom(() => {
		loadData()
	})
</script>

<style>
	.mes-esop {
		padding: 20rpx;
		/* background-color: #f5f5f5;  */
	}

	.card-item {
		margin-bottom: 20rpx;
		border-radius: 16rpx;
		box-shadow: 0 4rpx 12rpx rgba(0, 0, 0, 0.08);
		/* 新增阴影 */
		overflow: hidden;
	}

	.content {
		padding: 24rpx 32rpx;
	}

	.title {
		display: block;
		font-size: 32rpx;
		color: #333;
		font-weight: 500;
		margin-bottom: 16rpx;
	}

	.info-group {
		/* 新增信息组样式 */
		display: flex;
		justify-content: space-between;
		margin: 12rpx 0;
		padding: 8rpx 0;
		border-bottom: 1rpx solid #eee;
	}

	.time {
		font-size: 26rpx;
		color: #666;
		display: block;
		margin: 8rpx 0;
	}

	.loading-text {
		text-align: center;
		color: #999;
		padding: 32rpx;
		font-size: 28rpx;
		margin-top: 20rpx;
	}

	/* 新增响应式布局 */
	@media (min-width: 768px) {
		.mes-esop {
			padding: 20rpx 15%;
		}
	}

	/* 修改弹窗样式 */
	.process-dialog {
		background: rgba(255, 255, 255, 0.98);
		/* 添加半透明白色背景 */
		border-radius: 24rpx;
		width: 85vw;
		max-height: 80vh;
		box-shadow: 0 8rpx 32rpx rgba(0, 0, 0, 0.12);
	}

	.dialog-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.dialog-content {
		padding: 32rpx;
		/* width:100%; */
	}

	.process-item {
		/* 添加交互效果 */
		transition: all 0.2s;
		padding: 24rpx;
		margin: 12rpx 0;
		background: #f8f8f8;
		border-radius: 12rpx;
	}

	.process-item:active {
		background: #eee;
		transform: scale(0.98);
	}

	.detail-list {
		padding: 20rpx 0;
		max-height: 70vh;
	}

	.detail-dialog {
		background-color: #ffffff;
		width: 85vw;
		max-height: 80vh;
		overflow-y: auto;
		border-radius: 24rpx;
		box-shadow: 0 8rpx 32rpx rgba(0, 0, 0, 0.12);
	}

	.detail-item {
		padding: 28rpx;
		margin: 16rpx 0;
		background: #f9f9f9;
		border-radius: 12rpx;
		border-left: 6rpx solid #007AFF;
	}

	.detail-name {
		display: block;
		font-size: 30rpx;
		color: #333;
		margin-bottom: 12rpx;
	}

	.detail-code {
		font-size: 26rpx;
		color: #666;
	}

	.container {
		position: relative;
	}

	.dropdown-toggle {
		padding: 10px;
		background-color: #f0f0f0;
		text-align: center;
	}

	.dropdown-content {
		position: absolute;
		top: 100%;
		left: 0;
		right: 0;
		background-color: white;
		overflow: hidden;
		transition: height 0.3s ease;
		box-shadow: 0 2px 5px rgba(0, 0, 0, 0.2);
	}

	.dropdown-item {
		padding: 10px;
		border-bottom: 1px solid #eee;
	}

	.dropdown-container {
    margin: 20rpx 0;
    border: 1rpx solid #eee;
    border-radius: 8rpx;
}

.dropdown-header {
    padding: 24rpx;
    display: flex;
    justify-content: space-between;
    align-items: center;
    background-color: #f8f8f8;
}

.dropdown-list {
    max-height: 400rpx;
    overflow-y: auto;
}

.dropdown-item {
    padding: 24rpx;
    border-top: 1rpx solid #eee;
    /* transition: background 0.2s; */
}

.dropdown-item:active {
    background-color: #f5f5f5;
}

/* 调整明细区域样式 */
.detail-section {
    margin-top: 40rpx;
}

.detail-title {
    font-size: 28rpx;
    color: #666;
    padding: 16rpx 0;
    border-bottom: 1rpx solid #eee;
    margin-bottom: 20rpx;
}
</style>