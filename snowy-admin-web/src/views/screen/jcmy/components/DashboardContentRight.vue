<template>
    <div class="content-right" :style="{'width':width}">
        <div class="content-right-item" v-for="(item,index) in data">
            
            <div class="value" :style="{'color':item.color}">{{ item.value }}</div>
            <div class="label" >{{ item.label }}</div>
        </div>
    </div>
</template>

<script setup>

const props = defineProps({
    width:{
        type: String,
        default: "40%"
    },
    data:{
        type: Array,
        default: () => []
    }
})
</script>

<style scoped lang="less">
.content-right {
    height:100px;
    display:flex;
    justify-content: space-around;
    align-items:center;
    column-gap:20px;
    .content-right-item {
        flex:1;
        height:100px;
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        align-items: center;
        row-gap:10px;
        font-weight:700;
        color:#ffffff;
        font-size:14px;
        background-image:url("/img/guangzhu.png");
        background-size:80% 80%;
        background-repeat:no-repeat;
        background-position:center 0px;
        .value{
            font-size:20px;
            font-weight:700;
            

        }
    }
}
</style>