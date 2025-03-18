<template>
	<view class="signature-container">
		
		<canvas canvas-id="signatureCanvas" class="canvas" @touchstart="handleTouchStart" @touchmove="handleTouchMove"
			@touchend="handleTouchEnd"></canvas>
		<view class="toolbar">
			<button @click="clearCanvas">清空</button>
			<button @click="saveSignature">保存</button>
		</view>
		<image :src="userInfo?.signature"></image>
	</view>
</template>

<script setup>
	import {
		ref,
		onMounted
	} from 'vue';
	import userCenterApi from '@/api/sys/user-center-api'

	import store from '@/store/index'
	import {
		computed
	} from "vue"
	const userInfo = computed(() => {
		return store.getters.userInfo
	})
	const ctx = ref(null);
	const points = ref([]);

	onMounted(() => {
		initCanvas();
	});

	// 初始化画布
	const initCanvas = () => {
		ctx.value = uni.createCanvasContext('signatureCanvas');
		ctx.value.lineWidth = 4;
		ctx.value.lineCap = 'round';
		ctx.value.lineJoin = 'round';
		ctx.value.strokeStyle = '#000';
	};

	// 触摸开始
	const handleTouchStart = (e) => {
		const startX = e.touches[0].x;
		const startY = e.touches[0].y;
		points.value = [
			[startX, startY]
		];
		ctx.value.beginPath();
	};

	// 触摸移动
	const handleTouchMove = (e) => {
		const x = e.touches[0].x;
		const y = e.touches[0].y;
		points.value.push([x, y]);

		if (points.value.length >= 2) {
			ctx.value.moveTo(points.value[0][0], points.value[0][1]);
			ctx.value.lineTo(x, y);
			ctx.value.stroke();
			ctx.value.draw(true);
			points.value = [
				[x, y]
			];
		}
	};

	// 触摸结束
	const handleTouchEnd = () => {
		points.value = [];
	};

	// 清空画布
	const clearCanvas = () => {
		ctx.value.clearRect(0, 0, 300, 200);
		ctx.value.draw();
	};

	// 保存签名
	const saveSignature = async () => {
		try {
			const res = await uni.canvasToTempFilePath({
				canvasId: 'signatureCanvas',
				fileType: 'png'
			});
			const result = await userCenterApi.userCenterUpdateSignature({
				signature: res.tempFilePath
			}).then((data) => {
				store.getters.userInfo.signature = res.tempFilePath;
			})


			// await uni.saveImageToPhotosAlbum({
			//   filePath: res.tempFilePath
			// });

			// uni.showToast({ title: '保存成功' });
		} catch (err) {
			console.error('保存失败:', err);
		}
	};
</script>

<style scoped>
	.signature-container {
		padding: 20rpx;
		width: 100%;
		height: 100vh;
		box-sizing: border-box;
	}

	.canvas {
		width: 100%;
		height: 600rpx;
		background: #fff;
		border: 2rpx solid #ccc;
	}

	.toolbar {
		margin-top: 20rpx;
		display: flex;
		justify-content: space-around;
	}

	button {
		width: 200rpx;
		font-size: 28rpx;
	}
</style>