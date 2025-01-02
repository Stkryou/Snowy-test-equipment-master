import { createStore } from "vuex"
import global from '@/store/modules/global'
import flw from '@/store/modules/flw'
import getters from './getters'
const store = createStore({
	modules: {
		global,
		flw
	},
	getters
})
export default store