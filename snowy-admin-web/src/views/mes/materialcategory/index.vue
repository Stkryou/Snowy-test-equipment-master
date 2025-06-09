<template>
	<!-- 物料分类 -->
	<a-row :gutter="24">
		<a-col :xs="24" :sm="24" :md="24" :lg="6" :xl="6">
			<a-card :bordered="false" :loading="cardLoading">
				<a-input-search v-model:value="searchValue" style="margin-bottom: 8px" placeholder="请输入分类名称" />
				<a-tree
					:expanded-keys="expandedKeys"
					:show-line="showLine"
					v-if="treeData.length > 0"
					:tree-data="treeData"
					:auto-expand-parent="autoExpandParent"
					:field-names="treeFieldNames"
					@select="treeSelect"
					@expand="onExpand"
				>
					<template #title="{ id, name, parentName }">
						<span v-if="name.indexOf(searchValue) > -1">
							{{ name.substring(0, name.indexOf(searchValue)) }}
							<span style="color: #f50">{{ searchValue }}</span>
							{{ name.substring(name.indexOf(searchValue) + searchValue.length) }}
							<a-space>
								<PlusOutlined
									@click.stop="AddFormRef.onOpen({ parentId: id, parentName: name })"
									v-if="hasPerm('materialCategoryAdd')"
								/>
								<FormOutlined
									v-if="parentName && hasPerm('materialCategoryEdit')"
									@click.stop="AddFormRef.onOpen({ parentName, categoryName: name, id })"
								/>
								<DeleteOutlined
									@click.stop="deleteMaterialCategory(id)"
									v-if="parentName && hasPerm('materialCategoryDelete')"
								/>
							</a-space>
						</span>

						<div v-else>
							<span>{{ name }}</span>
							<a-space>
								<PlusOutlined
									@click.stop="AddFormRef.onOpen({ parentId: id, parentName: name })"
									v-if="hasPerm('materialCategoryAdd')"
								/>
								<FormOutlined
									v-if="parentName && hasPerm('materialCategoryEdit')"
									@click.stop="AddFormRef.onOpen({ parentName, categoryName: name, id })"
								/>
								<DeleteOutlined
									@click.stop="deleteMaterialCategory(id)"
									v-if="parentName && hasPerm('materialCategoryDelete')"
								/>
							</a-space>
						</div>
					</template>
				</a-tree>
			</a-card>
		</a-col>
		<a-col :xs="24" :sm="24" :md="24" :lg="18" :xl="18">
			<a-card :bordered="false" style="margin-bottom: 10px">
				<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
					<a-row :gutter="24">
						<a-col :span="5">
							<a-form-item label="工序代码" name="processCode">
								<a-input v-model:value="searchFormState.processCode" placeholder="请输入工序代码" />
							</a-form-item>
						</a-col>
						<a-col :span="5">
							<a-form-item label="物料代码" name="materialCode">
								<a-input v-model:value="searchFormState.materialCode" placeholder="请输入物料代码" />
							</a-form-item>
						</a-col>
						<a-col :span="5">
							<a-form-item label="工艺代码" name="flowCode">
								<a-input v-model:value="searchFormState.flowCode" placeholder="请输入工艺代码" />
							</a-form-item>
						</a-col>
						<a-col :span="5">
							<a-form-item label="物料名称" name="materialName">
								<a-input
									v-model:value="searchFormState.materialName"
									placeholder="请输入物料名称"
									@pressEnter="tableRef.refresh(true)"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="5">
							<a-form-item label="启用/禁用" name="enabled">
								<a-select v-model:value="searchFormState.enabled">
									<a-select-option value="">全部</a-select-option>
									<a-select-option :value="1">启用</a-select-option>
									<a-select-option :value="0">禁用</a-select-option>
								</a-select>
							</a-form-item>
						</a-col>
						<a-col :span="5">
							<a-form-item label="规格型号" name="materialSpec">
								<a-input
									v-model:value="searchFormState.materialSpec"
									placeholder="请输入规格型号"
									@pressEnter="tableRef.refresh(true)"
								/>
							</a-form-item>
						</a-col>
						<a-col :span="4">
							<a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
							<a-button style="margin: 0 8px" @click="reset">重置</a-button>
						</a-col>
					</a-row>
				</a-form>
			</a-card>
			<a-card :bordered="false">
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
						<a-space size="middle">
							<a-button
								type="primary"
								@click="formRef.onOpen(materialCategoryData)"
								v-if="hasPerm('materialCategoryAdd')"
								:disabled="!materialCategoryData.parentId"
							>
								<template #icon><plus-outlined /></template>
								新增
							</a-button>
							<xn-batch-button
								v-if="hasPerm('materialCategoryDelete')"
								buttonName="批量删除"
								icon="DeleteOutlined"
								:selectedRowKeys="selectedRowKeys"
								@batchCallBack="deleteBatchMaterial"
							/>
							<a-button v-if="hasPerm('materialImport')"> 导入 </a-button>
							<a-button v-if="hasPerm('c')"> 导出 </a-button>
						</a-space>
					</template>
					<template #bodyCell="{ column, record, index }">
						<template v-if="column.dataIndex === 'enabled'">
							<a-switch
								checked-children="启用"
								un-checked-children="禁用"
								:checked="record.enabled == 1 ? true : false"
								@change="handelStatusChange(record)"
							/>
						</template>
						<template v-if="column.dataIndex === 'materialUnit'">
							{{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
						</template>
						<template v-if="column.dataIndex === 'action'">
							<a-space>
								<a @click="formRef.onOpen(record)" v-if="hasPerm('materialEdit')">编辑</a>
								<a-divider type="vertical" v-if="hasPerm(['materialEdit', 'materialDelete'], 'and')" />
								<a-popconfirm title="确定要删除吗？" @confirm="deleteMaterial(record)">
									<a-button
										type="link"
										danger
										size="small"
										v-if="hasPerm('materialDelete')"
										:disabled="record.children ? true : false"
										>删除</a-button
									>
								</a-popconfirm>
							</a-space>
						</template>
					</template>
				</s-table>
			</a-card>
		</a-col>
	</a-row>
	<Form ref="formRef" @successful="tableRef.refresh(true)" />
	<AddMenuForm ref="AddFormRef" @successful="leftTree" />
</template>

<script setup name="materialcategory">
	import { isEmpty, cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import AddMenuForm from './addMenuForm.vue'
	import tool from '@/utils/tool'
	import { createVNode } from 'vue'
	import { ExclamationCircleOutlined } from '@ant-design/icons-vue'

	import { Modal } from 'ant-design-vue'
	import { h } from 'vue'
	import materialInfoApi from '@/api/mes/materialInfoApi'
	import materialCategoryApi from '@/api/mes/materialCategoryApi'
	const AddFormRef = ref()
	const searchValue = ref('')
	const searchFormState = ref({})
	const searchTreeFormState = ref({})
	const searchTreeFormRef = ref()
	const searchFormRef = ref()
	const expandedKeys = ref([])
	const autoExpandParent = ref(true)
	// 物料类型
	const materialCategoryData = ref({})
	const tableRef = ref()
	const formRef = ref()
	// 定义树元素
	const cardLoading = ref(true)
	const treeFieldNames = { children: 'children', title: 'name', key: 'id' }
	const showLine = ref(true)
	const treeData = ref([])
	// 默认展开的节点(顶级)
	const defaultExpandedKeys = ref([0])
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '序号',
			dataIndex: 'index',
			align: 'center',
			customRender: ({ index }) => {
				return index + 1
			}
		},
		{
			title: '工序代码',
			dataIndex: 'processCode',
			align: 'center'
		},

		{
			title: '物料代码',
			dataIndex: 'materialCode',
			align: 'center'
		},
		{
			title: '工艺流程代码',
			dataIndex: 'flowCode',
			align: 'center'
		},
		{
			title: '物料名称',
			dataIndex: 'materialName',
			align: 'center'
		},
		{
			title: '所属分类',
			dataIndex: 'categoryName',
			align: 'center'
		},
		{
			title: '规格型号',
			dataIndex: 'materialSpec',
			align: 'center'
		},
		{
			title: '单位',
			dataIndex: 'materialUnit',
			align: 'center'
		},
		{
			title: '启用/禁用',
			dataIndex: 'enabled',
			align: 'center'
		},
		{
			title: '创建人',
			dataIndex: 'createUserName',
			align: 'center'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['materialEdit', 'materialDelete'])) {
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
		return materialInfoApi.materialInfoPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
		tableRef.value.clearRefreshSelected()
	}
	// 删除[物料类型]
	const deleteMaterialCategory = (id) => {
		Modal.confirm({
			title: '提示',
			content: '确认删除该分类？',
			icon: createVNode(ExclamationCircleOutlined),
			maskClosable: false,
			okText: '确定',
			cancelText: '取消',
			onOk() {
				let params = [
					{
						id
					}
				]
				materialCategoryApi.materialCategoryDelete(params).then(() => {
					leftTree()
					tableRef.value.refresh(true)
				})
			},
			onCancel() {}
		})
	}
	// 批量删除【物料】
	const deleteMaterial = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		materialInfoApi.materialInfoDelete(params).then(() => {
			tableRef.value.refresh(true)
			tableRef.value.clearRefreshSelected()
		})
	}
	// 批量删除【物料】
	const deleteBatchMaterial = (params) => {
		materialInfoApi.materialInfoDelete(params).then(() => {
			tableRef.value.refresh(true)
			tableRef.value.clearRefreshSelected()
		})
	}

	// 左侧树查询
	const leftTree = () => {
		const searchFormParam = cloneDeep(searchTreeFormState.value)
		if (searchFormParam) {
			tool.trim(searchFormParam)
		}
		// searchFormParam.categoryType = '1'
		materialCategoryApi
			.materialCategoryTree(searchFormParam)
			.then((res) => {
				cardLoading.value = false
				if (res !== null) {
					treeData.value = res
					if (isEmpty(defaultExpandedKeys.value)) {
						// 默认展开2级
						treeData.value.forEach((item) => {
							// 因为0的顶级
							if (item.parentId === '-1') {
								defaultExpandedKeys.value.push(item)
								// 取到下级ID
								if (item.children) {
									item.children.forEach((items) => {
										defaultExpandedKeys.value.push(items)
									})
								}
							}
						})
					}
				}
			})
			.finally(() => {
				cardLoading.value = false
			})
	}
	leftTree()
	// 点击树查询
	const treeSelect = (selectedKeys) => {
		if (selectedKeys.length > 0) {
			materialCategoryApi.materialCategoryDetail({ id: selectedKeys.toString() }).then((res) => {
				console.log(res, '点击树查询')
				materialCategoryData.value.categoryId = res.id
				materialCategoryData.value.categoryName = res.categoryName
				searchFormState.value.categoryId = res.id
				materialCategoryData.value.parentId = res.parentId && res.parentId !== '-1' ? res.parentId : ''
				tableRef.value.refresh(true)
			})
		} else {
			delete searchFormState.value.categoryId
			tableRef.value.refresh(true)
		}
	}
	const handelStatusChange = (record) => {
		record.enabled = record.enabled == 1 ? 0 : 1
		console.log(record, 'record')
		materialInfoApi.materialInfoSubmitForm(record, record.id).then(() => {
			tableRef.value.refresh(true)
		})
	}
	watch(searchValue, (value) => {
		const expanded = dataList
			.map((item) => {
				if (item.title.indexOf(value) > -1) {
					return getParentKey(item.id, gData.value)
				}
				return null
			})
			.filter((item, i, self) => item && self.indexOf(item) === i)
		expandedKeys.value = expanded
		searchValue.value = value
		autoExpandParent.value = true
	})
	const getParentKey = (key, tree) => {
		let parentKey
		for (let i = 0; i < tree.length; i++) {
			const node = tree[i]
			if (node.children) {
				if (node.children.some((item) => item.id === key)) {
					parentKey = node.key
				} else if (getParentKey(key, node.children)) {
					parentKey = getParentKey(key, node.children)
				}
			}
		}
		return parentKey
	}
	const onExpand = (keys) => {
		expandedKeys.value = keys
		autoExpandParent.value = false
	}
</script>
