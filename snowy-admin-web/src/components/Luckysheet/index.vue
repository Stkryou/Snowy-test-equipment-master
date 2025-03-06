<template>
    <div class="box">
        <div id="luckysheet"></div>
    </div>
</template>

<script setup>
import { exportExcel } from "./export";
import LuckyExcel from 'luckyexcel'
import { message } from 'ant-design-vue'
import mesTestApi from "@/api/mes/mesTestApi";

// 配置项
const options = {
    container: 'luckysheet', // 设定DOM容器的id
    title: 'luckysheet', // 设定表格名称
    lang: 'zh', // 设定表格语言
    data: [{
        name: 'Sheet1'
    }],
    showsheetbarConfig: {
        add: false, // 是否显示sheet页下方的工具栏
        menu: false, // 是否显示sheet页下方的菜单栏
    },
}

const getData = () => {
    return mesTestApi.mesTestDetail({ id: '1897632781296906242' })

}

const initLuckysheet = async () => {
    let res = await getData()
    options.data = res.file
    console.log('initLuckysheet', options);
    window.luckysheet.destroy();

    window.luckysheet.create(options);
}
nextTick(() => {
    // 初始化表格
    initLuckysheet()
})
// 获取file
const downloadExcel = async () => {
    const data = window.luckysheet.getluckysheetfile()
    const luckysheetName = window.luckysheet.getWorkbookName()
    const exportData = await exportExcel(data)
    const blob = new Blob([exportData])
    const file = new File([blob], luckysheetName + '.xlsx', {
        type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
    })
    return file
}

const jsonData = ref({})
// 加载excel
const loadExcel = (evt) => {
    // const files = evt.target.files
    const files = evt
    if (files == null || files.length == 0) {
        message.error('No files wait for import')
        return
    }

    let name = files.name
    let suffixArr = name.split('.'),
        suffix = suffixArr[suffixArr.length - 1]
    if (suffix != 'xlsx') {
        message.error('当前仅支持xlsx文件')
        throw new Error("当前仅支持xlsx文件");
        return
    }
    LuckyExcel.transformExcelToLucky(files, function (exportJson, luckysheetfile) {
        if (exportJson.sheets == null || exportJson.sheets.length == 0) {
            message.error('无法读取excel文件的内容，目前不支持xls文件！')
            return
        }
        jsonData.value = exportJson
        window.luckysheet.destroy()

        window.luckysheet.create({
            container: 'luckysheet', //luckysheet is the container id
            // showinfobar: false,
            data: exportJson.sheets,
            lang: 'zh', // 设定表格语言
            title: exportJson.info.name,
            userInfo: exportJson.info.name.creator
        })
    })
}
const updateLuckysheet = (data) => {
    window.luckysheet.destroy();
    window.luckysheet.create(data)
}
//   保存excel
const saveExcel = async () => {
    const data = luckysheet.getAllSheets();
    // const blob = new Blob([JSON.stringify(data)], { type: 'application/json' });
    // const link = document.createElement('a');
    // link.href = URL.createObjectURL(blob);
    // link.download = 'luckysheet_data.json'; // 下载文件名
    // link.click();
    // mesTestApi.mesTestAdd({ file: JSON.stringify(data) }).then(res => {


    // })
    mesTestApi.mesTestAdd({ file: JSON.stringify(data) })
    // return data;
}

defineExpose({
    downloadExcel,
    loadExcel,
    saveExcel,
    updateLuckysheet
})

</script>

<style scoped lang="less">
.download {
    position: absolute;
    z-index: 99;
    left: 10px;
}

#luckysheet {
    margin: 0px;
    padding: 0px;
    position: absolute;
    width: 100%;
    left: 0px;
    top: 0;
    bottom: 0px;

    ::v-deep(.luckysheet_info_detail_back) {
        display: none !important;
    }

    ::v-deep(.luckysheet-share-logo) {
        display: none !important;
    }
}
</style>