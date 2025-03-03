# 插件介绍

### 模型设计
```vue
<template>
	<a-card>
		<snowy-work-flow-design :custom-form-load="customFormLoad" />
	</a-card>
</template>

<script setup name="designSimple">
	// 导入主设计器
	import { SnowyWorkFlowDesign } from '../index.js'
	// 导入自定义表单给设计器提供
	import customFormLoad from './customForm/index.js'
</script>
```
#### customFormLoad
```javascript
/**
 * 自定义表单导入
 *
 * @author yubaoshan
 * @date 2023-05-11 00:12:22
 */
const modules = import.meta.glob('/src/views/**/**.vue')
const notFound = () => import(/!* @vite-ignore */`./404.vue`)
// 直接渲染组件
const loadComponent = (component) => {
	if (component) {
		const link = modules[`/src/views/${component}.vue`]
		return markRaw(defineAsyncComponent(link ? link : notFound))
	} else {
		return markRaw(defineAsyncComponent(notFound))
	}
}

// 给出判断，如果使用的地方取到是404，那么他的下一步就不走了
const verdictComponent = (component) => {
	if (component) {
		const link = modules[`/src/views/${component}.vue`]
		return !!link
	} else {
		return false
	}
}
// 导出
export default { loadComponent, verdictComponent }
```

### 流程图
```vue
<template>
	<a-card>
		<snowy-work-flow-chart />
	</a-card>
</template>

<script setup name="chartSimple">
	// 导入图表
	import { SnowyWorkFlowChart } from '../index.js'
</script>
```
