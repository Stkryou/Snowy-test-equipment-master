<template>
  <div class="process-node">
    <svg class="icon process-node-icon" aria-hidden="true" :style="{ color: 'red' }">
      <use xlink:href="#icon-xianshiqi" />
    </svg>

    <span class="title">{{ dataForm.name }}</span>
  </div>
</template>
<script setup name="processNode">
// 流程模块自定义节点
const getInfo = inject("getNode");
// const getData = inject("getData");
let dataForm = reactive({
  name: "",
  progress: 0,
  state: 0,
  id: "",
});
onMounted(() => {
  const node = getInfo();
  // const info = getData();
  let nodeData = node.data;
  if (nodeData) {
    dataForm.name = nodeData.name ? nodeData.name : "";
    dataForm.id = nodeData.id ? nodeData.id : "";
  }
  node.on("change:data", ({ current }) => {
    console.log("change:data", current)
    dataForm.name = current.name ? current.name : "";
    dataForm.id = current.id ? current.id : "";

  });
});
</script>
<style lang="less" scoped>
.process-node {

  border-radius: 8px;
  align-items: center;
  overflow: hidden;
  box-sizing: border-box;
  height: 100px;
  text-align: center;
  width: 100%;
  display: flex;
  justify-content: center;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: space-between;

  .process-node-icon {
    font-size: 80px;
    width: 80px;
    height: 80px;
    // object-fit: cover;
  }

  .title {
    text-align: center;
    width: 100px;
    overflow: hidden;
    white-space: nowrap;
    text-overflow: ellipsis;
    font-size: 16px;
    font-family: Microsoft YaHei;
    font-weight: bold;
    // background: #f40;
  }
}
</style>
