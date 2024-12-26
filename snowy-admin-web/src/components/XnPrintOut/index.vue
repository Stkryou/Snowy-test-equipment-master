<template>
	<div id="print"></div>
</template>

<script setup name="print">
	import { hiprint, defaultElementTypeProvider } from 'vue-plugin-hiprint'
	import downloadUtil from '@/utils/downloadUtil'
	import templatePrintApi from '@/api/flw/templatePrintApi'
	import { message } from 'ant-design-vue'
	import { globalStore } from '@/store'
	const hiPrintTemplate = ref()
	const store = globalStore()
	// 初始化并打印
	const onPrint = (printTemplateId, printData = {}) => {
		const param = {
			id: printTemplateId
		}
		// 使用这个组件，要对这个接口进行授权
		templatePrintApi.templatePrintPrintDetail(param).then((data) => {
			const printType = data.type
			if (printType === 'DESIGN') {
				designPrint(JSON.parse(data.content), printData)
			} else if (printType === 'DEFINE') {
				// 调用打印渲染word接口，其次将其下载
				param.printData = JSON.stringify(printData)
				templatePrintApi.templateDefinePrint(param).then((datas) => {
					// 将流文件下载
					downloadUtil.resultDownload(datas)
				})
			} else {
				message.warning('不支持的打印模板类型')
			}
		})
	}
	// 设计打印
	const designPrint = (templateData = {}, printData = {}) => {
		// 默认在打印json内加入全局参数
		printData = Object.assign({}, store.userInfo, store.sysBaseConfig, printData)
		hiprint.init({
			providers: [new defaultElementTypeProvider()]
		})
		hiPrintTemplate.value = new hiprint.PrintTemplate({
			template: templateData,
			settingContainer: '#print',
			paginationContainer: '.hiprint-printPagination'
		})
		// 打印
		nextTick(() => {
			// 参数: 打印时设置 左偏移量，上偏移量
			let options = { leftOffset: -1, topOffset: -1 }
			// 调用浏览器打印
			hiPrintTemplate.value.print(printData, options, undefined)
		})
	}
	defineExpose({
		onPrint
	})
</script>
<style scoped>
	#print {
		width: 0;
		height: 0;
		visibility: hidden;
	}
</style>
