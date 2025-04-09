<template>
    <div class="content-left" :style="{'width':width}">
        <div class="content-left-item" v-for="(item,index) in data" :style="{'border-right-color':item.color}">
            <div class="label" :style="{'color':item.color}">{{ item.label }}</div>
            <div class="value">{{ item.value }}</div>
        </div>
    </div>
</template>

<script setup>

const props = defineProps({
    width:{
        type: String,
        default: "60%"
    },
    data:{
        type: Array,
        default: () => []
    }
})
</script>

<style scoped lang="less">
.content-left {
    height:100px;
    display:flex;
    justify-content: space-around;
    align-items:center;
    column-gap:20px;
    .content-left-item {
        flex:1;
        width:450px;
        height:100px;
        background-color:rgba(10,175,246,0.27);
        display: flex;
        flex-direction: column;
        justify-content: center;
        align-items: center;
        border-right: 4px solid ;
        row-gap:10px;
        font-weight:700;
        border-radius:6px 0 0 6px;
        .value{
            font-size:20px;
            font-weight:700;
            color:#ffffff;

        }
    }
}
</style>