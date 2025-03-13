<template>
    <div class="box">
        <div id="luckysheetRecord"></div>
    </div>
</template>

<script setup>
import { exportExcel } from "./export";
import dayjs from 'dayjs'
import { keyBy, merge, cloneDeep } from 'lodash-es'
import LuckyExcel from 'luckyexcel'
import { message } from 'ant-design-vue'
import mesReportApi from "@/api/mes/mesReportApi";
import mesReportRecordApi from "@/api/mes/mesReportRecordApi";
const props = defineProps({
    setRecordData: {
        type: Object,
        default: {}
    }
})
const cellData = ref([])
// 配置项
const options = {
    container: 'luckysheetRecord', // 设定DOM容器的id
    title: { "show": false }, // 设定表格名称
    lang: 'zh', // 设定表格语言
    data: [{
        name: 'Sheet1'
    }],
    showtoolbar: false, // 隐藏工具栏
    showsheetbar: false, // 隐藏工作表栏
    sheetCount: 1, // 限制工作表数量为1
    // showsheetbarConfig: {
    //     add: false, // 是否显示sheet页下方的工具栏
    //     menu: false, // 是否显示sheet页下方的菜单栏
    //     allowCopy: false, // 是否允许复制
    //     allowDelete: false, // 是否允许删除
    //     allowMove: false, // 是否允许移动
    // },
}
const originData = ref([])
watch(() => props.setRecordData, (newVal, oldVal) => {

    initLuckysheet()
}, { deep: true })
const getRecordData = () => {
    const reportId = props.setRecordData.id
    console.log("reportId", props.setRecordData)
    let originSheetData = []
    const reportDate = dayjs(props.setRecordData.reportDate).format('YYYY-MM-DD')
    let sheetData = cellData.value?.filter(item => item !== null)
    const regex = /^#idx\(".*"\)$/;
    sheetData.map((item, index) => {

        if (regex.test(item.v.v)) {
            if (item.r && item.c) {
                let obj = {
                    v: item.v.v,
                    r: item.r,
                    c: item.c,
                    position: String(item.r) + String(item.c)
                }
                originSheetData.push(obj)
            }

        }
    })
    originData.value = cloneDeep(originSheetData)
    mesReportRecordApi.bizReportGetRecordByDate({ reportId, reportDate }).then(res => {
        let data = res;
        console.log("data", res)
        let dataMap = data?.reduce((acc, cur) => {
            // if (cur.parmCode && cur.parmValue) {
            //     console.log("cur.parmValue", cur.parmValue)
            // }
            acc[cur.parmCode] = cur.parmValue;
            // acc[cur.parmCode] = cur.parmValue.replace(/\\/g, '');
            return acc;
        })
        console.log("originData", data, dataMap)
        const newData = originData.value.map(item => ({
            ...item,
            ...(dataMap[item.v] !== undefined && { value: dataMap[item.v] })
        }));
        console.log("newData", newData)
        newData?.map(item => {
            window.luckysheet.setCellValue(item.r, item.c, item.value)
        })

    })
}
const getData = () => {
    let record = props.setRecordData
    return mesReportApi.bizReportDetail({ id: record.id })

}

const initLuckysheet = async () => {
    let res = await getData()
    options.data = res.report_content
    if (res.report_content && res.report_content.length) {
        cellData.value = res.report_content[0].celldata
    }

    console.log("res", res)
    window.luckysheet.destroy();
    window.luckysheet.create(options);
    getRecordData()
    // getTemplate()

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
const getTemplate = () => {
    let idx = []
    let sheetData = window.luckysheet.getAllSheets()[0].celldata?.filter(item => item !== null)
    sheetData.map((item, index) => {
        if (item.v.v || String(item.v.v) === '0') {
            if (item.r && item.c) {
                let obj = {

                    position: String(item.r) + String(item.c),
                    value: item.v.v,
                }
                idx.push(obj)
            }
        }
        // }
    })
    console.log("idx", idx)
    return idx
    //   let reg = /#idx\(".*?"\)/g
}

//   保存excel
const saveExcel = async () => {
    const data = getTemplate()
    console.log("data", data)
    let dataMap = data.reduce((acc, cur) => {
        acc[cur.position] = cur.value;
        return acc;
    })
    console.log("dataMap", dataMap)
    const newData = [];
    originData.value.map(item => {
        let dataObj = {
        }
        if (dataMap[item.position] !== undefined) {
            dataObj.parmCode = item.v
            dataObj.parmValue = dataMap[item.position]
        }
        newData.push(dataObj)
    }
    );
    console.log("originData", originData.value)
    console.log("newData", newData)

    // const blob = new Blob([JSON.stringify(data)], { type: 'application/json' });
    // const link = document.createElement('a');
    // link.href = URL.createObjectURL(blob);
    // link.download = 'luckysheet_data.json'; // 下载文件名
    // link.click();
    // mesTestApi.mesTestAdd({ file: JSON.stringify(data) }).then(res => {


    // })
    let params = {
        reportId: props.setRecordData.id,
        recodrDate: dayjs(props.setRecordData.reportDate).format('YYYY-MM-DD'),
        details: newData
    }
    mesReportRecordApi.bizReportGetRecordAddOrUpdate(params)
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

#luckysheetRecord {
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