/**
 * @type {import('snowy-im').default}
 */
import { createApp } from 'vue'
import Antd from 'ant-design-vue'
import { createPinia } from 'pinia'

// 导入VXETable相关模块
import VxeUIAll from 'vxe-pc-ui'
import 'vxe-pc-ui/lib/style.css'
import VxeUITable from 'vxe-table'
import 'vxe-table/lib/style.css'
import '@/assets/font/iconfont.css'
import '@/assets/font/iconfont.js'
import './assets/icons/mobile/custom/iconfont.js'
import VxeUI from 'vxe-pc-ui'
import 'vxe-pc-ui/lib/style.css'
import VxeUIPluginExportXLSX from '@vxe-ui/plugin-export-xlsx'
import ExcelJS from 'exceljs'

import './style/index.less'
import snowy from './snowy'
import i18n from './locales'
import router from './router'
import App from './App.vue'
import './tailwind.css'
import DataVVue3 from '@kjgl77/datav-vue3'
import './assets/iconfont/iconfont.css'
// import { SnowyIm } from 'snowy-im'
// import 'snowy-im/dist/style.css'

VxeUI.use(VxeUIPluginExportXLSX, {
	ExcelJS
})

const app = createApp(App)
app.use(createPinia())
app.use(router)
app.use(Antd)
app.use(i18n)
app.use(snowy)
app.use(DataVVue3)
app.use(VxeUITable)
app.use(VxeUIAll)

// app.use(SnowyIm) // 全局注册组件s
// 挂载app
app.mount('#app')
