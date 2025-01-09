<template>
    <xn-form-container title="保养明细导入" :width="550" :visible="visible" :destroy-on-close="true"
        :bodyStyle="{ 'padding-top': '0px' }" @close="onClose">
        <a-spin :spinning="uploadLoading">
            <a-upload-dragger :show-upload-list="false" :custom-request="customRequestLocal" accept=".xls,.xlsx" :before-upload="beforeUpload">
                <img src="/src/assets/images/fileImg/file.png" class="record-img" v-if="hasUploaded" />
                <template v-else>
                    <p class="ant-upload-drag-icon">
                        <inbox-outlined></inbox-outlined>
                    </p>
                    <p class="ant-upload-text">单击或拖动文件到此区域进行上传</p>
                </template>
            </a-upload-dragger>
        </a-spin>
        <p class="upload-tip">仅允许导入XLS、XLSX格式文件。<span @click="downloadImportUserTemplate"
                style="cursor: pointer;">下载</span></p>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <!-- <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button> -->
        </template>

    </xn-form-container>

</template>
<script setup name="templateUpload">
import { message } from 'ant-design-vue';
import downloadUtil from '@/utils/downloadUtil';
// import pchPlanApi from '@/api/biz/pchPlanApi'


const emit = defineEmits({ successful: null })
const visible = ref(false)
const submitLoading = ref(false)

const uploadLoading = ref(false)
const hasUploaded = ref(false)



const onClose = () => {
    visible.value = false
    hasUploaded.value = false
}
const onOpen = () => {
    visible.value = true
}
// 下载用户导入模板
const downloadImportUserTemplate = () => {
    // pchPlanApi.pchPlanExportPchPlanExcel().then((res) => {
    //     downloadUtil.resultDownload(res)
    // })
    message.warning("功能开发中，请稍后")
}

const beforeUpload = file => {
    //console.log("file",file)
      const isExcel = file.type === 'application/vnd.ms-excel' || file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet';
      if (!isExcel) {
        message.error('仅允许导入XLS、XLSX格式文件!');
      }
     
      return  isExcel;
    };
// 上传本地文件
const customRequestLocal = (data) => {
   
    uploadLoading.value = true
    const fileData = new FormData()
    fileData.append('file', data.file)
    // pchPlanApi
    //     .pchPlanImportPchPlanExcel(fileData)
    //     .then(() => {
    //         hasUploaded.value = true
    //         emit('successful')
    //         message.success('导入成功！')
    //         onClose()
           
    //     })
    //     .finally(() => {
    //         uploadLoading.value = false
    //     })
}
const onSubmit = () => {
    onClose()
    emit('successful')
}
defineExpose({
    customRequestLocal,
    onOpen
})
</script>
<style lang="less" scoped>
.upload-tip {
    text-align: center;
    margin-top: 24px;
    line-height: 1.5;

    span {
        color: rgb(64, 169, 255);
    }

}

:deep(.ant-spin-container) {
    margin-top: 24px;

    .record-img {
        width: 200px;
        ;
    }
}
</style>