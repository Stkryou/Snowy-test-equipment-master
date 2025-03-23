<template>
  <!-- 左侧工具栏模块 -->
  <div class="stencil-item">
      <div class="tree-node my-style" v-for="item in commonData.infos" :key="item.id"
        @mousedown="startDragCommonNode(item.node, $event)">
        <a-tooltip :title="item.name" placement="bottom">
          <svg class="icon special-icon" aria-hidden="true">
            <use :xlink:href="item.ico ? '#' + item.ico : ''" />
          </svg>
        </a-tooltip>
    </div>
  </div>
</template>
<script setup name="stencil">
const emit = defineEmits(["toDrag"]);
let commonData = reactive({
  infos: [],
  name: "",
  isShow: true,
});
const startDragCommonNode = (node, e) => {
  emit("toDrag", node, e);
};
const props = defineProps({
  info: {
    type: Object,
    default() {
      return {};
    },
  },
});
onMounted(() => { });
watch(
  () => props.info,
  (newValue) => {

    commonData.infos = newValue;
  },
  { immediate: true }
);
</script>
<style lang="less" scoped>
.stencil-item {
  overflow: hidden;
  display: flex;
    justify-content: space-evenly;
    padding: 16px 0px;
}



.stencil-item-title {
  cursor: pointer;
  font-size: 12px;
  font-family: Microsoft YaHei;
  font-weight: 400;
  color: #0c0f17;
  line-height: 10px;
  height: 28px;
  line-height: 28px;
  width: 100%;
  box-sizing: border-box;
}

.special-icon {
  display: inline-block;
  font-size: 50px;
  width: 50px;
  height: 50px;
}
</style>
