<template>
	<xn-form-container title="数据库字段" :width="700" :open="visible" :destroy-on-close="true" @close="onClose">
		<a-alert type="info" class="mb-3">
			<template #message>
				<span>{{ formData.tableRemark }} </span>- {{ formData.tableName }}
			</template>
		</a-alert>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-row :gutter="16">
				<a-col :span="12" v-if="!isEdit">
					<a-form-item label="字段名称：" name="columnName">
						<a-input v-model:value="formData.columnName" placeholder="请输入字段名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12" v-if="!!isEdit">
					<a-form-item label="字段名称：" name="newColumnName">
						<a-input v-model:value="formData.newColumnName" placeholder="请输入字段名称" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="字段注释：" name="columnRemark">
						<a-input v-model:value="formData.columnRemark" placeholder="请输入字段注释" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="字段类型：" name="columnType">
						<a-select v-model:value="formData.columnType" placeholder="请选择字段类型" :options="columnTypeOptions"
							allow-clear @change="changeColumnType" />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item v-if="!isFloat" :label="'字段长度'" name="columnLength">
						<a-input-number :min="0" style="width: 100%" v-model:value="formData.columnLength"
							placeholder="请输入字段长度" allow-clear />
					</a-form-item>
					<a-form-item v-else :label="'字段长度/精度'" name="columnLength"
						:rules="[{ required: false, message: '请输入格式为如：255,2的内容，中间用英文逗号隔开', trigger: 'change', pattern: /^\d+,\d+$/ }]">
						<a-input v-model:value="formData.columnLength" placeholder="字段长度/精度" allow-clear />
					</a-form-item>
				</a-col>
				<a-col :span="12">
					<a-form-item label="插入位置：" name="afterColumnName">
						<a-select v-model:value="formData.afterColumnName" :options="columnList" style="width: 100%"
							placeholder="请输入插入位置（在某个字段名之后）" />
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
		</template>
	</xn-form-container>
</template>

<script setup>
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import dmApi from '@/api/dbs/dmApi'
import tool from '@/utils/tool'
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const columnList = ref([])
const isFloat = ref(false);//是否是浮点型
const columnTypeOptions = tool.dictList('MYSQL_COLUMN_TYPE')
const submitLoading = ref(false)
const isEdit = ref(false)
// 打开抽屉
const onOpen = (record) => {
	visible.value = true
	initData(record)
}
// 初始化基础
const initData = (record) => {
	isFloat.value = false
	if (record) {
		let recordData = cloneDeep(record)
		isEdit.value = recordData.isEdit
		if (isEdit.value) {
			recordData.isEdit = undefined
			recordData.newColumnName = recordData.columnName
		} else {
			recordData.columnLength = 0
		}
		formData.value = Object.assign({}, recordData)
		getDbColumns(record.dbsId, record.tableName)
		changeColumnType(recordData.columnType)
	}
}
// 获取字段
const getDbColumns = (dbsId, tableName) => {
	const param = {
		dbsId: dbsId,
		tableName: tableName
	}
	dmApi.columns(param).then((data) => {
		columnList.value = []
		data.forEach((item, index) => {
			if (isEdit.value && item['columnName'] === formData.value.columnName) {
				if (index > 0) {
					formData.value.afterColumnName = data[index - 1]['columnName']
				}
			} else {
				columnList.value.push({
					value: item['columnName'],
					label: `${item['columnRemark']}-${item['columnName']}`
				})
			}
		})
	})
}
// 关闭抽屉
const onClose = () => {
	formRef.value.resetFields()
	formData.value = {}
	visible.value = false
}
// 默认要校验的
const formRules = {
	tableName: [required('请选择表')],
	tableColumn: [required('请选择字段')],
	columnName: [required('请输入字段名称')],
	newColumnName: [required('请输入字段名称')],
	columnType: [required('请输入字段类型')],
	columnRemark: [required('请输入字段注释')]
}
// 验证并提交数据
const onSubmit = () => {
	formRef.value
		.validate()
		.then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			if (!isEdit.value) {
				dmApi
					.addColumn(formDataParam)
					.then(() => {
						onClose()
						emit('successful')
					})
					.finally(() => {
						submitLoading.value = false
					})
			} else {
				dmApi
					.editColumn(formDataParam)
					.then(() => {
						onClose()
						emit('successful')
					})
					.finally(() => {
						submitLoading.value = false
					})
			}
		})
		.catch(() => { })
}
const changeColumnType = (e) => {

	if (["FLOAT", "DOUBLE", "DECIMAL"].includes(e)) {
		isFloat.value = true
		formData.value.columnLength = ""
	} else {
		isFloat.value = false
		formData.value.columnLength = 0
	}
}
// 抛出函数
defineExpose({
	onOpen
})
</script>
