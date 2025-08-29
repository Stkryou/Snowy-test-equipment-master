<template>
	<xn-form-container title="选择经纬度" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<div class="map_container" id="container" ref="mapRef"></div>

		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizAddressBookForm">
	import { cloneDeep } from 'lodash-es'

	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()

	const submitLoading = ref(false)
	// 经纬度
  
	const formData = ref({
		latitude: 31.489752,
		longitude: 104.693936
	})

	// 地图实例
	let map = null
	// marker图层
	let markerLayer = null
	// 初始化地图
	const mapRef = ref(null)
	

	const initMap = () => {
		//定义地图中心点坐标
		const mapCenter = new TMap.LatLng(formData.value.latitude, formData.value.longitude)
		map = new TMap.Map(mapRef.value, {
			center: mapCenter, //设置地图中心点坐标
			zoom: 17, //设置地图缩放级别
			pitch: 0, //设置俯仰角
			rotation: 0, //设置地图旋转角度
			viewMode: '2D'
		})

		// 以下代码按需添加
		// 移除logo以及左下角信息
		// let logoInfo = document.querySelector('canvas+div:last-child')
		// logoInfo.style.display = 'none'
		// 禁止拖拽
		// map.setDraggable(false);
		// 禁止缩放
		// map.setScrollable(false);
		//移除控件缩放
		// map.removeControl(TMap.constants.DEFAULT_CONTROL_ID.ZOOM);
		// 移除比例尺控件
		// map.removeControl(TMap.constants.DEFAULT_CONTROL_ID.SCALE);
		// 移除旋转控件
		// map.removeControl(TMap.constants.DEFAULT_CONTROL_ID.ROTATION);

		//初始化marker图层
		markerLayer = new TMap.MultiMarker({
			map: map
		})
		addMarker()
		map.on('click', clickHandler)
	}

	// 地图点击事件
	const clickHandler = (event) => {
		const { lat, lng } = event.latLng
		formData.value.latitude = String(lat).slice(0, 8)
		formData.value.longitude = String(lng).slice(0, 8)
		addMarker()
	}

	// 添加标注
	const addMarker = () => {
		// 清空标注 使其始终为一个
		markerLayer.setGeometries([])
		markerLayer.add({
			position: new TMap.LatLng(formData.value.latitude, formData.value.longitude)
		})
	}
	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
        if(record.longitude && record.latitude){
            formData.value.longitude = record.longitude
	formData.value.latitude = record.latitude
        }else{
            formData.value.longitude = 104.693936
            formData.value.latitude = 31.489752
        }
        nextTick(() => {
		initMap()
		
		})
       
	}
	// 关闭抽屉
	const onClose = () => {
		formData.value = {}
		open.value = false
	}

	// 验证并提交数据
	const onSubmit = () => {
		emit('successful', formData.value)
        onClose()
	}
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
<style lang="less" scoped>
	#container {
		width: 600px;
		height: 600px;
		position: relative;

		// 阻止复制
		-webkit-user-select: none; /* Safari */
		-moz-user-select: none; /* Firefox */
		-ms-user-select: none; /* IE/Edge */
		user-select: none; /* 标准语法 */
	}
</style>
