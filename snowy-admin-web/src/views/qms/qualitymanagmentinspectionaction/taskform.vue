<template>
    <xn-form-container
        :title="formData.id ? formData.actionType + '任务清单明细' : ''"
        :width="1000"
        v-model:open="open"
        :destroy-on-close="true"
		@click.stop
		:close-on-click-modal="false"
    	:close-on-press-escape="false"
    >

	<s-table
            ref="tableRef"
            :columns="columns"
            :data="loadData"
            :alert="options.alert.show"
            bordered
            :row-key="(record) => record.id"
            :row-selection="options.rowSelection"
        >
            <template #bodyCell="{ column, record, index }">
                <!-- 可编辑单元格 -->
                <template v-if="editableColumns.includes(column.dataIndex)">
                    <div >
                        <a-input
                            v-model:value="record[column.dataIndex]"
                            @blur="handleSave(record, index)"
                        />
                    </div>
                </template>
            </template>
        </s-table>
		<template #footer>
    		<a-button style="margin-right: 8px" @click="onClose()">关闭</a-button>
    		<a-button type="primary" danger style="margin-left: 12px" @click="onSubmit()" >保存</a-button>
		</template>
    </xn-form-container>
</template>

<script setup name="qualityManagmentInspectionActionForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
	import { defineExpose } from 'vue'
	import { reactive } from 'vue'
	import tool from '@/utils/tool'
	const searchFormState = ref({})
    import qualityManagmentInspectionActionApi from '@/api/qms/qualityManagmentInspectionActionApi'
	import qmsQualityManagmentInspectionTaskApi from '@/api/qms/qmsQualityManagmentInspectionTaskApi'
	// 新增响应式数据源
    const dataSource = reactive([])
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
	const tableRef = ref()
    const submitLoading = ref(false)
	//初始化数据
	const initialData  = ref([])
	// 定义可编辑的列
    const editableColumns = [
        'limitUp',
        'limitDown',
		'judgmentResult',
		'isImageUpload',
		'checkTool',
		'showSpc',
		'isRequiredFirst',
		'sampleQuanityFirst',
		'triggerTypeFirst',
		'intervalTimeFirst'
        // 添加其他需要编辑的字段...
    ]
	// 处理编辑
    const handleEdit = (record, index) => {
        if (record.editable) {
            // 保存逻辑
            const res = qualityManagmentInspectionActionApi.update(record)
            if(res){
                dataSource[index].editable = false
            }
        } else {
            // 进入编辑模式
            dataSource[index].editable = true
        }
    }
	const columns = [
		{
			title: '生产工单ID',
			dataIndex: 'processOrderId',
			align: 'center'
		},
		{
			title: '产品编码',
			dataIndex: 'productNumber',
			align: 'center'
		},
		{
			title: '产品名称',
			dataIndex: 'productName',
			align: 'center'
		},
		{
			title: '产品规格',
			dataIndex: 'productSpecification',
			align: 'center'
		},
		{
			title: '质检定义模板ID',
			dataIndex: 'modelId',
			align: 'center'
		},
		{
			title: '工序名称',
			dataIndex: 'processName',
			align: 'center'
		},
		{
			title: '质检计划名称',
			dataIndex: 'inspectionName',
			align: 'center'
		},
		{
			title: '质检项目名称',
			dataIndex: 'projectName',
			align: 'center'
		},
		{
			title: '上控制限',
			dataIndex: 'limitUp',
			align: 'center'
		},
		{
			title: '下控制限',
			dataIndex: 'limitDown',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'abbreviation',
			align: 'center'
		},
		{
			title: '判定结果',
			dataIndex: 'judgmentResult',
			align: 'center'
		},
		{
			title: '图片是否上传',
			dataIndex: 'isImageUpload',
			align: 'center'
		},
		{
			title: '检测工具',
			dataIndex: 'checkTool',
			align: 'center'
		},
		{
			title: '显示SPC',
			dataIndex: 'showSpc',
			align: 'center'
		},
	]

	const columnsFirst = [
	{
			title: '质检类型',
			dataIndex: 'qualityCheckTypeFirst',
			align: 'center'
		},
		{
			title: '是否必须',
			dataIndex: 'isRequiredFirst',
			align: 'center'
		},
		{
			title: '样本数量',
			dataIndex: 'sampleQuanityFirst',
			align: 'center'
		},
		{
			title: '触发类型',
			dataIndex: 'triggerTypeFirst',
			align: 'center'
		},
		{
			title: '间隔时间',
			dataIndex: 'intervalTimeFirst',
			align: 'center'
		},
	]
	const columnsPatrol = [
	{
			title: '质检类型',
			dataIndex: 'qualityCheckTypePatrol',
			align: 'center'
		},
		{
			title: '是否必须',
			dataIndex: 'isRequiredPatrol',
			align: 'center'
		},
		{
			title: '样本数量',
			dataIndex: 'sampleQuanityPatrol',
			align: 'center'
		},
		{
			title: '触发类型',
			dataIndex: 'triggerTypePatrol',
			align: 'center'
		},
		{
			title: '间隔时间',
			dataIndex: 'intervalTimePatrol',
			align: 'center'
		},
	]
	const columnsSelf = [
	{
			title: '质检类型',
			dataIndex: 'qualityCheckTypeSelf',
			align: 'center'
		},
		{
			title: '是否必须',
			dataIndex: 'isRequiredSelf',
			align: 'center'
		},
		{
			title: '样本数量',
			dataIndex: 'sampleQuanitySelf',
			align: 'center'
		},
		{
			title: '触发类型',
			dataIndex: 'triggerTypeSelf',
			align: 'center'
		},
		{
			title: '间隔时间',
			dataIndex: 'intervalTimeSelf',
			align: 'center'
		},
	]
	const columnsFinal = [
	{
			title: '质检类型',
			dataIndex: 'qualityCheckTypeFinal',
			align: 'center'
		},
		{
			title: '是否必须',
			dataIndex: 'isRequiredFinal',
			align: 'center'
		},
		{
			title: '样本数量',
			dataIndex: 'sampleQuanityFinal',
			align: 'center'
		},
		{
			title: '触发类型',
			dataIndex: 'triggerTypeFinal',
			align: 'center'
		},
		{
			title: '间隔时间',
			dataIndex: 'intervalTimeFinal',
			align: 'center'
		},
	]
	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		// columns数字类型字段加入 needTotal: true 可以勾选自动算账
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		},
		rowSelection: {
			onChange: (selectedRowKey, selectedRows) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		//列表展示
		if(searchFormParam.checkType === '首检'){
			columns.concat(columnsFirst)
		}else if(searchFormParam.checkType === '巡检'){
			columns.concat(columnsPatrol)
		}else if(searchFormParam.checkType === '自检'){
			columns.concat(columnsSelf)
		}else {
			columns.concat(columnsFinal)
		}
		return qmsQualityManagmentInspectionTaskApi
			.bizQualityManagmentInspectionTaskPage(Object.assign(parameter, searchFormParam))
			.then((data) => {
				// 正确更新 dataSource（响应式数组）
				dataSource.splice(
                0,
                dataSource.length,
                ...data.records.map(item => reactive({
                    ...item,
                    editable: false // 初始状态应为不可编辑
                }))
            );
				// 保存初始数据（深拷贝，确保与 dataSource 独立）
				initialData.value = cloneDeep(data.records) // <-- 关键

				return data;
			})
	}
	// 自动保存（可选）
    const handleSave = (record, index) => {
        qualityManagmentInspectionActionApi.update(record).then(() => {
            dataSource[index].editable = false
        })
    }
    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
        if (record) {
            let recordData = cloneDeep(record)
            formData.value = Object.assign({}, recordData)
			searchFormState.value.actionId = formData.value.id
        }
    }
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        open.value = false
    }
    // 默认要校验的
    const formRules = {
    }
    // 验证并提交数据
    const onSubmit = () => {
		// 检查是否有数据修改
		const originalData = cloneDeep(initialData) // 需要预先保存初始数据
        submitLoading.value = true
		//从响应式数据源提取数据
		const submitData = cloneDeep(dataSource).map(item =>{
			return {
				...item
			}
		})
		const hasChanges = !_.isEqual(dataSource, originalData)

    	if (!hasChanges) {
        	message.warning('数据未修改')
        	return
    	}

    	qmsQualityManagmentInspectionTaskApi.bizQualityManagmentInspectionTaskSubmitForm(submitData).then(res => {
			onClose()
			emit('successful')
    }).finally(() => {
        submitLoading.value = false
    })
    }
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
