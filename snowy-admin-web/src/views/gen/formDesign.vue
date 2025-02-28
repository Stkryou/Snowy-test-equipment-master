<template>
	<a-card :bordered="false">
		<SnowyFormDesign ref="formDesign" :show-head="false"
			:toolbars="['preview', 'reset', 'importJson', 'exportJson']" show-toolbars-text :table-json="formTableValue"
			:fields="formDesignFields" :dict-json="dictData" :app-data="sysConfig.LISENSE_CODE" />
	</a-card>
</template>

<script setup name="formDesign">
import tool from '@/utils/tool'
import modelApi from '@/api/flw/modelApi'
import SnowyFormDesignCom from 'snowy-form-design'
import sysConfig from '@/config/index'
import { convertUrl } from '@/utils/apiAdaptive'
const dictData = tool.data.get('DICT_TYPE_TREE_DATA')
const token = tool.data.get('TOKEN')
const apiUrl = sysConfig.API_URL + convertUrl('/dev/file/uploadDynamicReturnUrl')

const formDesign = ref()
const formTableValue = ref([])
// 表单设计器可以拖的组件
const formDesignFields = [
	'input',
	'textarea',
	'number',
	'select',
	'checkbox',
	'radio',
	'date',
	'time',
	'rate',
	'slider',
	'uploadFile',
	'uploadImg',
	'cascader',
	'treeSelect',
	'batch',
	'selectInputList',
	'editor',
	'switch',
	'button',
	'alert',
	'text',
	'html',
	'divider',
	'card',
	'grid',
	'table',
	'xnUserSelector',
	'xnOrgSelector',
	'xnPosSelector',
	'xnRoleSelector',
	'xnInput',
	'xnLoginUserName',
	'xnLoginUserOrgName',
	'xnLoginUserPositionName',
]
SnowyFormDesignCom.setConfig({
	uploadFile: apiUrl, // 上传文件地址
	uploadImage: apiUrl, //apiUrl, // 上传图片地址
	uploadFileHeaders: { token: token }, // 上传文件请求头部
	uploadImageHeaders: { token: token }, // 上传图片请求头部
	getOrgTree: (param) => {
		return modelApi.modelOrgTreeSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getUserPage: (param) => {
		return modelApi.modelUserSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getOrgPage: (param) => {
		return modelApi.modelOrgListSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getPosPage: (param) => {
		return modelApi.modelPositionSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getRolePage: (param) => {
		return modelApi.modelRoleSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	}
})
const setValue = (value, tableValue) => {
	formTableValue.value = tableValue
	formDesign.value.handleSetData(value)
}
const getValue = () => {
	return formDesign.value.getValue()
}
defineExpose({
	getValue,
	setValue
})
</script>
