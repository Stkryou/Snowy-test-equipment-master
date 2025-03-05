<template>
    <a-space style="margin-bottom: 16px">
        <a-button type="primary" @click="getData">导出</a-button>
        <a-button type="primary" @click="handleConfirm">保存</a-button>
    </a-space>
    <a-card style="height:800px">
        <Luckysheet ref="luckysheetRef" />
    </a-card>



</template>

<script setup name="mesReport">
import Luckysheet from '@/components/Luckysheet/index.vue'
import mesTestApi from '@/api/mes/mesTestApi'
// excel
const luckysheetRef = ref()

const handleConfirm = () => {
    // 获取文件
    // luckysheetRef.value.downloadExcel().then((res) => {
    //     console.log(res,luckysheetRef.value); //这就是file文件，可以在这里传给后端
    //     // loadExcel(res)
    //     luckysheetRef.value.loadExcel(res)
    // })
    luckysheetRef.value.saveExcel().then(res => {
        console.log(res)
        sessionStorage.setItem('luckysheet_data', JSON.stringify(res))
    })
}

const getData = () => {
    mesTestApi.mesTestDetail({ id: '1896861734624751618' }).then(res => {
        console.log(res)
        
        // const options = {
        //     container: 'luckysheet', // 设定DOM容器的id
        //     title: 'luckysheet', // 设定表格名称
        //     lang: 'zh', // 设定表格语言
        //     data:arr
        // }
        // luckysheetRef.value.updateLuckysheet(options)

    })
}

const loadExcel = (evt) => {
    console.log(evt)

    nextTick(() => {
        try {
            luckysheetRef.value.loadExcel(evt)
        } catch (error) {
            // message.error('导入失败')
        }
    })
}



//回显，我这里是弹窗打开的时候就调接口，把获取到的文件传给luckysheet定义的方法
//blob文件，先转成file文件
//    var file1 = new File([blob], name, {
//          type: 'application/json',
//          lastModified: Date.now()
//      });
//    nextTick(()=>{
//      try {
//        luckysheetRef.value.loadExcel(file1)
//      } catch (error) {
//        state.fillVisible = false
//      }
//    })  
</script>