<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="样品编码" name="sampleNumber">
                        <a-input v-model:value="searchFormState.sampleNumber" placeholder="请输入样品编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="检测结论" name="jcJl">
                        <a-input v-model:value="searchFormState.jcJl" placeholder="请输入检测结论" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="样品名称" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入样品名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>
        <s-table
            ref="tableRef"
            :columns="columns"
            :data="loadData"
            :alert="options.alert.show"
            bordered
            :row-key="(record) => record.id"
            :tool-config="toolConfig"
            :row-selection="options.rowSelection"
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('qualityManagementInspectionDefModelDgsdfAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('qualityManagementInspectionDefModelDgsdfBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchQualityManagementInspectionDefModelDgsdf"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('qualityManagementInspectionDefModelDgsdfEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['qualityManagementInspectionDefModelDgsdfEdit', 'qualityManagementInspectionDefModelDgsdfDelete'], 'and')" />
						<a @click="printReport(record)" v-if="hasPerm('qualityManagementInspectionDefModelDgsdfPrint')">打印</a>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteQualityManagementInspectionDefModelDgsdf(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('qualityManagementInspectionDefModelDgsdfDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
		<!-- 添加PDF预览模态框 -->
		<a-modal v-model:open="previewVisible" title="检验报告预览" width="80%" :footer="null" @cancel="handlePreviewCancel">
			<iframe v-if="pdfUrl" :src="pdfUrl" style="width: 100%; height: 70vh; border: none;"></iframe>
			<div style="text-align: center; margin-top: 16px;">
				<!--<a-button type="primary" @click="printPdf">打印</a-button>-->
				<a-button style="margin-left: 8px;" @click="handlePreviewCancel">关闭</a-button>
			</div>
		</a-modal>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="qualitymanagementinspectiondefmodeldgsdf">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
	import { message } from 'ant-design-vue';
    import qualityManagementInspectionDefModelDgsdfApi from '@/api/qms/qualityManagementInspectionDefModelDgsdfApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '样品编码',
            dataIndex: 'sampleNumber',
            align:'center'
        },
        {
            title: '检测结论',
            dataIndex: 'jcJl',
            align:'center'
        },
        {
            title: 'PH值检测结果',
            dataIndex: 'phJg',
            align:'center'
        },
        {
            title: '白度蓝光反射率检测结果',
            dataIndex: 'bdlgfslJg',
            align:'center'
        },
        {
            title: '细度检测结果',
            dataIndex: 'xdJg',
            align:'center'
        },
        {
            title: '斑点检测结果',
            dataIndex: 'bdJg',
            align:'center'
        },
        {
            title: '灰分检测结果',
            dataIndex: 'hfJg',
            align:'center'
        },
        {
            title: '水分检测结果',
            dataIndex: 'sfJg',
            align:'center'
        },
        {
            title: '杂质检测结果',
            dataIndex: 'zzJg',
            align:'center'
        },
        {
            title: '气味检测结果',
            dataIndex: 'qwJg',
            align:'center'
        },
        {
            title: '滋味检测结果',
            dataIndex: 'zwJg',
            align:'center'
        },
        {
            title: '色泽和形态检测结果',
            dataIndex: 'szxtJcjg',
            align:'center'
        },
        {
            title: '检测结论',
            dataIndex: 'testSummary',
            align:'center'
        },
        {
            title: '检测结果',
            dataIndex: 'testingResult',
            align:'center'
        },
        {
            title: '检验方式',
            dataIndex: 'inspectionMethod',
            align:'center'
        },
        {
            title: '检验员级别',
            dataIndex: 'inspectorLevel',
            align:'center'
        },
        {
            title: '产品类别',
            dataIndex: 'productType',
            align:'center'
        },
        {
            title: '生产许可证号',
            dataIndex: 'productionLicenseNumber',
            align:'center'
        },
        {
            title: '抽样检验日期',
            dataIndex: 'dateOfSurvey',
            align:'center'
        },
        {
            title: '检验项目',
            dataIndex: 'inspectionItem',
            align:'center'
        },
        {
            title: '检验员',
            dataIndex: 'inspector',
            align:'center'
        },
        {
            title: '生产商',
            dataIndex: 'producer',
            align:'center'
        },
        {
            title: '检验标准',
            dataIndex: 'inspectionStandard',
            align:'center'
        },
        {
            title: '质量等级',
            dataIndex: 'qualityGrade',
            align:'center'
        },
        {
            title: '样品名称',
            dataIndex: 'name',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['qualityManagementInspectionDefModelDgsdfEdit', 'qualityManagementInspectionDefModelDgsdfDelete', 'qualityManagementInspectionDefModelDgsdfPrint'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '150px'
        })
    }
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
        return qualityManagementInspectionDefModelDgsdfApi.qualityManagementInspectionDefModelDgsdfPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteQualityManagementInspectionDefModelDgsdf = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        qualityManagementInspectionDefModelDgsdfApi.qualityManagementInspectionDefModelDgsdfDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchQualityManagementInspectionDefModelDgsdf = (params) => {
        qualityManagementInspectionDefModelDgsdfApi.qualityManagementInspectionDefModelDgsdfDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
	//pdf预览
const previewVisible = ref(false);
const pdfUrl = ref('');
// 添加打印方法
const printReport = async (record) => {
	try {
		// 显示加载中
		const hide = message.loading('正在生成报告...', 0);

		// 测试PDF生成接口
		const testResponse = await qualityManagementInspectionDefModelDgsdfApi.qualityManagementInspectionDefModelDgsdfPrint(record)
		if (!testResponse.status === '200') {
			throw new Error('生成PDF失败');
		}

		// 将响应数据转换为Blob对象
		const pdfBlob = new Blob([testResponse.data], { type: 'application/pdf' });

		// 设置PDF URL并显示预览
		const blobUrl = URL.createObjectURL(pdfBlob);
		pdfUrl.value = blobUrl
		previewVisible.value = true;

		hide(); // 关闭加载中
		message.success('报告生成成功');
	} catch (error) {
		console.error('打印出错:', error);
		message.error('生成打印预览失败: ' + error.message);
	}
};
const handlePreviewCancel = () => {
	previewVisible.value = false;
	pdfUrl.value = '';
};
</script>
