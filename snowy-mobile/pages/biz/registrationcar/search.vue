<template>
    <uni-popup ref="popRef" type="bottom" background-color="transparent" maskBackgroundColor="rgba(0, 0, 0, 0.6)">
        <view class="snowy-shadow snowy-padding">
            <view class="snowy-flex-end">
            	<icon type="clear" :size="20" color="#5677fc" @click="close"></icon>
            </view>
            <uni-forms ref="formRef" :model="searchFormData" label-position="top" labelWidth="auto">
                <uni-forms-item label="用车人" name="carUseName">
                    <uni-easyinput v-model="searchFormData.carUseName" placeholder="请输入用车人"></uni-easyinput>
                </uni-forms-item>
            </uni-forms>
            <uni-row :gutter="10">
                <uni-col :span="12">
                    <tui-button height="90rpx" type="gray" @click="reset">重置</tui-button>
            	</uni-col>
            	<uni-col :span="12">
                    <tui-button height="90rpx" type="primary" @click="confirm">确认</tui-button>
            	</uni-col>
            </uni-row>
        </view>
    </uni-popup>
</template>
<script setup name="bizRegistrationCarSearch">
    import { ref } from "vue"
    const emits = defineEmits(['reset', 'confirm'])
    const props = defineProps({
    	searchFormData: {
            type: Object,
            required: true
    	},
    })

    // 弹出ref
    const popRef = ref()
    // 打开
    const open = () => {
    	popRef.value.open()
    }
    const reset = () =>{
        // 重置数据
        props.searchFormData.carUseName = ''
    	emits('reset', props.searchFormData)
    }
    const confirm = () => {
    	popRef.value.close()
    	emits('confirm', props.searchFormData)
    }
    const close = () => {
    	popRef.value.close()
    }
    defineExpose({
    	open
    })
</script>
<style lang="scss" scoped>
</style>
