<script setup>
	import store from '@/store'
	import { checkPermission } from '@/utils/auth'
	// #ifdef H5
	import { getH5RouteByUrl } from '@/utils/common'
	checkPermission(getH5RouteByUrl())
	//#endif
	// #ifndef H5
	checkPermission('/')
	// #endif
</script>
<style lang="scss">
	@import '@/static/scss/index.scss';
</style>
