<template>
        <div class="biz-datacard">
            <div class="biz-datacard-item bg1">
                <div class="biz-datacard-item-left">
                    <span class="iconfont icon-zuzhi font24"></span>
                    <!-- <UserOutlined :style="{fontSize: '24px'}" /> -->
                </div>
                <div class="biz-datacard-item-right">
                    <div class="biz-datacard-item-right-title">用户数量</div>
                    <div class="biz-datacard-item-right-content">{{ dataSource.userCount }}</div>
                </div>
            </div>
            <div class="biz-datacard-item bg2">
                <div class="biz-datacard-item-left">
                    <span class="iconfont icon-yonghu font24"></span>
                </div>
                <div class="biz-datacard-item-right">
                    <div class="biz-datacard-item-right-title">组织数量</div>
                    <div class="biz-datacard-item-right-content">{{ dataSource.orgCount }}</div>
                </div>
            </div>
            <div class="biz-datacard-item bg3">
                <div class="biz-datacard-item-left">
                    <span class="iconfont icon-pipeizhiwei font24"></span>
                </div>
                <div class="biz-datacard-item-right">
                    <div class="biz-datacard-item-right-title">职位数量</div>
                    <div class="biz-datacard-item-right-content">{{ dataSource.positionCount }}</div>
                </div>
            </div>
            <div class="biz-datacard-item bg4">
                <div class="biz-datacard-item-left">
                    <span class="iconfont icon-jiaosequanxian font24"></span>
                </div>
                <div class="biz-datacard-item-right">
                    <div class="biz-datacard-item-right-title">角色数量</div>
                    <div class="biz-datacard-item-right-content">{{ dataSource.roleCount }}</div>
                </div>
            </div>
            <div class="biz-datacard-item bg5">
                <div class="biz-datacard-item-left">
                    <span class="iconfont icon-zhanneixin font24"></span>
                </div>
                <div class="biz-datacard-item-right">
                    <div class="biz-datacard-item-right-title">站内信</div>
                    <div class="biz-datacard-item-right-content">{{ dataSource.userCount }}</div>
                </div>
            </div>
        </div>

</template>

<script setup name="sysBizDataCard">
import indexApi from '@/api/sys/indexApi'
const title = ref('业务数据')
const apiLoading = ref(false)
const dataSource = ref({
    userCount: 0,
    roleCount: 0,
    orgCount: 0,
    positionCount: 0
})
onMounted(() => {
    apiLoading.value = true
    indexApi
        .indexBizDataCount()
        .then((data) => {
            dataSource.value = data
        })
        .catch(() => { })
        .finally(() => {
            apiLoading.value = false
        })
})
</script>

<style scoped lang="less">
.biz-datacard{
    display: flex;
    // <!-- justify-content: space-between; -->
    align-items: center;
    flex-wrap: wrap;
    column-gap: 20px;
    row-gap:20px;
    height:200px;
    border:1px solid red;
    .biz-datacard-item{
        width:150px;
        height:83px;
        border-radius: 10px;
        display: flex;
        justify-content: center;
        align-items: center;
        color: #fff;
        column-gap:10px;
        .biz-datacard-item-right-content{
            font-size:20px;
        }
    }
    .bg1{
        background-color: #3E84F7;
    }
    .bg2{
        background-color: #5ED2A3;
    }
    .bg3{
        background-color: #9F6AF6;
    }
    .bg4{
        background-color: #F5A640;
    }
    .bg5{
        background-color: #F07038;
    }
    .font24{
        font-size:24px;
    }
}
</style>