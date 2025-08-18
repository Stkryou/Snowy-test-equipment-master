<template>
    <xn-form-container title="物料选择" :width="'85%'" :visible="visible" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" layout="layout">
            <a-row :gutter="24">
                <!-- <a-col :span="6">
                    <a-form-item label="物料编码" name="materialCode">
                        <a-input v-model:value="formData.materialCode" placeholder="请输入物料编码" />
                    </a-form-item>
                </a-col> -->
                <a-col :span="6">
                    <a-form-item label="物料名称" name="materialName">
                        <a-input v-model:value="formData.materialName" placeholder="请输入物料名称" />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="6">
                    <a-form-item label="物料类别" name="materialType">
                        <a-input v-model:value="formData.materialType" placeholder="请输入物料名称" />

                    </a-form-item>
                </a-col> -->
                <a-col :span="4">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
                <!-- <a-col :span="2">
                    <a-button><router-link to="/biz/baserawmaterial">新建物料</router-link></a-button>
                </a-col> -->
            </a-row>
        </a-form>

        <s-table ref="tableRef" :columns="columns" :data="loadData" bordered :row-key="(record) => record.id"
            :row-selection="rowSelection">

            <template #bodyCell="{ column, record, index }">

                <template v-if="column.dataIndex === 'materialUnit'">
                    {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
                </template>

            </template>
        </s-table>
        <template #footer>
            <a-space>
                <a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
                <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            </a-space>

        </template>
    </xn-form-container>
</template>

<script setup name="pchPlanForm">
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue';
import stockRemainApi from '@/api/wms/stockRemainApi'
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const tableRef = ref()
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '物料编码',
        dataIndex: 'materialCode',
        align: 'center'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName',
        align: 'center'
    },
    {
        title: '规格',
        dataIndex: 'materialSpecification',
        align: 'center'
    },
    {
        title: '供应商编码',
        dataIndex: 'supplierCode',
        align: 'center'
    },
    {
        title: '供应商名称',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '数量',
        dataIndex: 'qty',
        align: 'center'
    },
    {
        title: '单价',
        dataIndex: 'price',
        align: 'center'
    },
    {
        title: '入库日期',
        dataIndex: 'strInDate',
        align: 'center'
    },
    // {
    //     title: '物料条码',
    //     dataIndex: 'materialBarCode',
    //     align: 'center'
    // },
    // {
    //     title: '入库日期',
    //     dataIndex: 'strInDate',
    //     align: 'center'
    // },
    // {
    //     title: '物料单位',
    //     dataIndex: 'materialUnit',
    //     align: 'center'
    // },
    // {
    //     title: '供应商级别',
    //     dataIndex: 'supplierLevel',
    //     align: 'center'
    // },
    // {
    //     title: '企业性质',
    //     dataIndex: 'enterpriseProperty',
    //     align: 'center'
    // },

    // {
    //     title: '最近进价',
    //     dataIndex: 'latestPurchasePrice',
    //     align: 'center'
    // },
    // {
    //     title: '最近出价',
    //     dataIndex: 'latestBid',
    //     align: 'center'
    // },

]
// 打开抽屉
const onOpen = (record) => {
    visible.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}

    setTimeout(() => {
        tableRef.value.clearRefreshSelected()
        visible.value = false

    }, 0)
}


// 重置
const reset = () => {
    formRef.value.resetFields()
    formData.value = {}
    tableRef.value.clearRefreshSelected()
}

// 获取工单列表
// const workList = ()=>{
//     workorderApi.workorderList().then(res=>{
//         //console.log(res,'res')
//         dataSource.value = res;
//     })
// }
// workList()
const materialData = ref()
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(formData.value)

    return stockRemainApi.stockRemainPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}

const rowSelection = {
    onChange: (selectedRowKeys, selectedRows) => {
        materialData.value = selectedRows;
    },
    getCheckboxProps: (record) => ({
        disabled: record.name === 'Disabled User', // Column configuration not to be checked
        name: record.id,
    }),
    // type: 'radio',
    // allowCancelRadio: true,
};
// 验证并提交数据
const onSubmit = () => {
    console.log(materialData.value, 'materialData.value')
    if (materialData.value == undefined || materialData.value.length == 0) {
        return message.error("请选择物料");
    }
	// 相同编码的商品按平均价格计算
	calculateAverages(materialData.value)
    materialData.value.forEach((item) => {
		item.materialId = item.materialId;
		item.stockRemainId = item.id;

	})

    emit("successful", materialData.value);
    onClose();
    materialData.value = []
}

const calculateAverages = (data) =>{
	const avgMap = data.reduce((acc, item) => {
		if (!acc[item.materialName]) {
			acc[item.materialName] = { sum: 0, count: 0 };
		}
		acc[item.materialName].sum += item.price;
		acc[item.materialName].count++;
		return acc;
	}, {});
	materialData.value = data.map(item => {
		const avg = avgMap[item.materialName].sum / avgMap[item.materialName].count;
		return { ...item, price: avg };
	});
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
