<template>
	<uv-navbar leftText="返回" :fixed="false" :title="name" :safeAreaInsetTop="false">
		<template v-slot:left>
			<view class="uv-nav-slot">
				<uv-icon name="arrow-left" size="24" @click="toBack"></uv-icon>
			</view>
		</template>
	</uv-navbar>
</template>

<script>
	export default{
		props:['title','href','type'],
		data(){
			return{
				name:this.title
			}
		},
		methods:{
			toBack(){
				console.log(this.title)
				if(this.type == 'switch'){
					uni.switchTab({
						url:this.href
					})
				}else{
					uni.navigateTo({
						url:this.href
					})
				}
			}
		}
	}
</script>

<style>
</style>