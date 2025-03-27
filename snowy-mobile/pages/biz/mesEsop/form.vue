<template>
  <view>
    <web-view :src="pdfUrl"></web-view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      pdfUrl: ''
    }
  },
  onLoad(options) {
    // 下载PDF文件到本地
    uni.downloadFile({
      url: options.param, // 也可以是本地路径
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
  }
}
</script>