<template>
	<div class="product-container">
		<!-- 左侧树形菜单 -->
		<div class="tree-menu">
			<a-card title="产品属性分类" :bordered="false" size="small">
				<a-spin :spinning="treeLoading">
					<a-tree
						v-model:selectedKeys="selectedTreeKeys"
						:tree-data="productTreeData"
						:fieldNames="{ title: 'name', key: 'code' }"
						@select="onTreeSelect"
						:multiple="true"
					/>
				</a-spin>
			</a-card>
		</div>

		<!-- 右侧内容区域 -->
		<div class="content-area">
			<a-card :bordered="false">
				<a-form ref="searchFormRef" :model="searchFormState" class="ant-advanced-search-form">
					<a-row :gutter="24">
						<a-col :span="6">
							<a-form-item label="产品编码" name="number">
								<a-input v-model:value="searchFormState.number" placeholder="请输入产品编码" />
							</a-form-item>
						</a-col>
						<!-- <a-col :span="6">
							<a-form-item label="产品类型" name="type">
								<a-input v-model:value="searchFormState.type" placeholder="请输入产品类型" />
							</a-form-item>
						</a-col> -->
						<a-col :span="6">
							<a-form-item label="产品名称" name="name">
								<a-input v-model:value="searchFormState.name" placeholder="请输入产品名称" />
							</a-form-item>
						</a-col>
						<a-col :span="6">
							<a-button type="primary" @click="handleSearch">查询</a-button>
							<a-button style="margin: 0 8px" @click="handleReset">重置</a-button>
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
							<a-button type="primary" @click="formRef.onOpen(searchFormState)" v-if="hasPerm('erpBasicProductAdd')">
								<template #icon><plus-outlined /></template>
								新增
							</a-button>
							<xn-batch-button
								v-if="hasPerm('erpBasicProductBatchDelete')"
								buttonName="批量删除"
								icon="DeleteOutlined"
								:selectedRowKeys="selectedRowKeys"
								@batchCallBack="deleteBatchErpBasicProduct"
							/>
						</a-space>
					</template>
					<template #bodyCell="{ column, record }">
						<template v-if="column.dataIndex === 'action'">
							<a-space>
								<a @click="formRef.onOpen(record)" v-if="hasPerm('erpBasicProductEdit')">编辑</a>
								<a-divider type="vertical" v-if="hasPerm(['erpBasicProductEdit', 'erpBasicProductDelete'], 'and')" />
								<a-popconfirm title="确定要删除吗？" @confirm="deleteErpBasicProduct(record)">
									<a-button type="link" danger size="small" v-if="hasPerm('erpBasicProductDelete')">删除</a-button>
								</a-popconfirm>
							</a-space>
						</template>
					</template>
				</s-table>
			</a-card>
			<Form ref="formRef" @successful="tableRef.refresh(true)" />
		</div>
	</div>
</template>

<script setup name="erpbasicproduct">
	import { ref, onMounted } from 'vue'
	import tool from '@/utils/tool'
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import erpBasicProductApi from '@/api/erp/erpBasicProductApi'

	// 树形数据相关
	const productTreeData = ref([])
	const treeLoading = ref(false)
	const selectedTreeKeys = ref([])
	const selectedCategory = ref(null)
	const selectedSubcategory = ref(null)

	// 模拟API返回的数据结构模板
	const mockCategoryData = {
		data: [
			{
				attributeCode: 'A001',
				attributeName: '电子产品',
				categories: [
					{ categoryCode: 'C001', categoryName: '手机' },
					{ categoryCode: 'C002', categoryName: '电脑' }
				]
			},
			{
				attributeCode: 'A002',
				attributeName: '家居用品',
				categories: [
					{ categoryCode: 'C003', categoryName: '家具' },
					{ categoryCode: 'C004', categoryName: '厨具' }
				]
			},
			{
				attributeCode: 'A003',
				attributeName: '服装',
				categories: [
					{ categoryCode: 'C005', categoryName: '男装' },
					{ categoryCode: 'C006', categoryName: '女装' }
				]
			}
		]
	}

	// 动态获取分类数据
	const fetchCategoryData = async () => {
		try {
			treeLoading.value = true
			// 实际API调用
			const res = await erpBasicProductApi.getProductCategories()
			// 开发阶段可以使用模拟数据
			// const res = mockCategoryData

			// 构建树形数据结构
			productTreeData.value = res.data.map((attr) => ({
				code: attr.attributeCode,
				name: attr.attributeName,
				children: attr.categories.map((cat) => ({
					code: cat.categoryCode,
					name: cat.categoryName,
					parentCode: attr.attributeCode
				}))
			}))
		} catch (error) {
			console.error('获取分类数据失败:', error)
		} finally {
			treeLoading.value = false
		}
	}

	// 树节点选择事件
	const onTreeSelect = (selectedKeys, { selectedNodes }) => {
		// 分类当前选中状态
		const currentCategories = []
		const currentSubcategories = []

		// 遍历所有选中的节点
		selectedNodes.forEach((node) => {
			if (node.children) {
				// 这是大类节点
				currentCategories.push({
					code: node.code,
					name: node.name
				})
			} else {
				// 这是小类节点
				currentSubcategories.push({
					code: node.code,
					name: node.name,
					parentCode: node.parentCode
				})
			}
		})

		// 确保最多只选中一个大类和一个小类
		selectedCategory.value = currentCategories.length > 0 ? currentCategories[0] : null
		selectedSubcategory.value = currentSubcategories.length > 0 ? currentSubcategories[0] : null

		// 更新选中的keys
		selectedTreeKeys.value = []
		if (selectedCategory.value) {
			selectedTreeKeys.value.push(selectedCategory.value.code)
		}
		if (selectedSubcategory.value) {
			selectedTreeKeys.value.push(selectedSubcategory.value.code)
		}

		// 更新搜索条件
		searchFormState.value.attribute = selectedCategory.value?.name || null
		searchFormState.value.type = selectedSubcategory.value?.name || null

		tableRef.value.refresh(true)
	}

	// 搜索表单
	const searchFormState = ref({
		number: '',
		type: null,
		name: '',
		attribute: null
	})

	const searchFormRef = ref()
	const tableRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }

	// 表格列配置
	const columns = [
		{
			title: '产品编码',
			dataIndex: 'number',
			align: 'center'
		},
		{
			title: '产品属性',
			dataIndex: 'attribute',
			align: 'center'
		},
		{
			title: '产品类型',
			dataIndex: 'type',
			align: 'center'
		},
		{
			title: '产品名称',
			dataIndex: 'name',
			align: 'center'
		},
		{
			title: '品牌',
			dataIndex: 'brand',
			align: 'center'
		},
		{
			title: '规格型号',
			dataIndex: 'specification',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'unit',
			align: 'center'
		},
		{
			title: '方案设计',
			dataIndex: 'projectDesignName',
			align: 'center'
		},
		{
			title: '获取方式',
			dataIndex: 'gainWay',
			align: 'center'
		},
		{
			title: '成本（单价/元）',
			dataIndex: 'cost',
			align: 'center'
		},
		{
			title: '标准售价（含税）',
			dataIndex: 'price',
			align: 'center'
		},
		{
			title: '产品权限',
			dataIndex: 'productPermission',
			align: 'center'
		},
		{
			title: '当前库存数',
			dataIndex: 'quantity',
			align: 'center'
		},
		{
			title: '可用库存数',
			dataIndex: 'enableQuantity',
			align: 'center'
		},
		{
			title: '产品备注',
			dataIndex: 'remark',
			align: 'center'
		},
		{
			title: '产品图片',
			dataIndex: 'productImg',
			align: 'center'
		}
	]

	// 添加操作列（如果有权限）
	if (hasPerm(['erpBasicProductEdit', 'erpBasicProductDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			width: '150px'
		})
	}

	// 表格选项
	const selectedRowKeys = ref([])
	const options = {
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = []
			}
		},
		rowSelection: {
			onChange: (selectedRowKey) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}

	// 加载表格数据
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}

		// 处理null值
		if (searchFormParam.attribute === null) {
			searchFormParam.attribute = undefined
		}
		if (searchFormParam.type === null) {
			searchFormParam.type = undefined
		}

		return erpBasicProductApi.erpBasicProductPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}

	// 删除产品
	const deleteErpBasicProduct = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		erpBasicProductApi.erpBasicProductDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}

	// 批量删除
	const deleteBatchErpBasicProduct = (params) => {
		erpBasicProductApi.erpBasicProductDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}

	// 处理搜索
	const handleSearch = () => {
		tableRef.value.refresh(true)
	}

	// 处理重置
	const handleReset = () => {
		searchFormRef.value.resetFields()
		selectedTreeKeys.value = []
		selectedCategory.value = null
		selectedSubcategory.value = null
		searchFormState.value = {
			number: '',
			type: null,
			name: '',
			attribute: null
		}
		tableRef.value.refresh(true)
	}

	// 组件挂载时获取数据
	onMounted(() => {
		fetchCategoryData()
	})
</script>

<style scoped>
	.product-container {
		display: flex;
		height: 100%;
	}

	.tree-menu {
		width: 280px;
		margin-right: 16px;
	}

	.content-area {
		flex: 1;
		min-width: 0;
	}

	:deep(.ant-tree .ant-tree-node-content-wrapper) {
		white-space: nowrap;
	}
</style>
