# lime-pdf PDF预览
- UTS 原生PDF预览器，支持本地和网络pdf等功能,兼容uniappx(安卓,ios)

## 安装
插件市场导入，引入插件标签后，自定义基座后使用   

安卓本地运行还要城置 [**gradle**](https://uniapp.dcloud.net.cn/tutorial/run/uts-development-android.html#%E9%85%8D%E7%BD%AE-gradle )

## 文档
[pdf](https://limex.qcoon.cn/native/pdf.html)

## 代码演示
### 基础使用
通过`url`可以设置pdf的路径，支持网络或本地。
```html
<l-pdf 
	ref="pdfRef"
	url="/static/shareSDK.pdf"  
	@load="load"
	@fail="fail"
	@pageChanged="pageChanged"
	style="height:500px;width: 100%;">
</l-pdf>
<button @click="onClick">跳转指指定页面</button>
```
```js
// 组合式
const pdfRef = ref<LPdfComponentPublicInstance|null>(null)

const load = (info: UTSJSONObject)=>{
	// INFO 包含 页数，作者，标题，目录等
	console.log('info', info)
}

const fail = (err: UTSJSONObject)=>{
	// 发生错误时
	console.log('err', err)
}
const pageChanged = (info: UTSJSONObject)=> {
	// 切换页面时 
	console.log('pageChanged', info)
}
const onClick = ()=> {
	// 跳转到指定页面
	pdfRef.value?.jumpTo(3)
}
```

### Render
```html
<l-pdf 
	ref="pdfRef"
	@load="load"
	@fail="fail"
	@pageChanged="pageChanged"
	style="height:500px;width: 100%;">
</l-pdf>
<button @click="render">render</button>
```
```js
// 选项式
export default {
	data() {
		return {
			
		}
	},
	methods: {
		load(info: UTSJSONObject) {
			// INFO 包含 页数，作者，标题，目录等
			console.log('info', info)
		},
		fail(err: UTSJSONObject) {
			// 发生错误时
			console.log('err', err)
		},
		pageChanged(info: UTSJSONObject) {
			// 切换页面时
			console.log('pageChanged', info)
		},
		render() {
			// 调用渲染函数
			(this.$refs['pdfRef'] as LPdfComponentPublicInstance | null)?.render?.(
				"/static/shareSDK.pdf", // pdf 路径
				0, // 默认页面 
				false, //是否允许水平滑动切换页面，false（垂直滑动）
				'password'//如果pdf有密码可选填
			)
		}
	}
}
```

## API

### Props

| 参数 | 说明 | 类型 | 默认值 |
| --- | --- | --- | --- |
| url | PDF地址，支持本地、网络 | _string_ | `-` |
| page | 当前页面 | _string_ | `-` |
| swipeHorizontal | 是否允许水平滑动切换页面，false（垂直滑动）| _boolean_ | `false` |
| password | PDF密码,如果有的话 | _string_ | `` |
| scrollView | 是否内部使用scrollView滚动,只对安卓有较 | _boolean_ | `false` |


### Events

| 事件名           | 说明                       | 回调参数            |
| ---------------- | -------------------------- | ------------------- |
| load    | 加载成功时           | `info: {page,pageCount,category,meta}` |
| fail    | 加载失败时           | `err: {errMsg}` |
| pageChanged    | 页面切换时     | `info: {page, pageCount}` |

