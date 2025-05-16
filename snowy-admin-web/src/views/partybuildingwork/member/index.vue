<template>
	<a-card :bordered="false">
		<!-- 搜索表单 -->
		<a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="党员姓名" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入党员姓名" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="所属支部" name="branch">
						<a-input v-model:value="searchFormState.branch" placeholder="请输入所属支部" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="入党时间">
						<a-date-picker v-model:value="searchFormState.joinDate" style="width: 100%" placeholder="请选择入党时间" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-button type="primary" @click="handleSearch">查询</a-button>
					<a-button style="margin: 0 8px" @click="resetForm">重置</a-button>
				</a-col>
			</a-row>
			<a-row>
				<a-col>
					<a-button type="primary" @click="modalVisible = true">
						<template #icon><plus-outlined /></template>
						新增党员
					</a-button>
				</a-col>
				<a-col>
					<xn-batch-button buttonName="批量转出" icon="ForwardOutlined" :selectedRowKeys="selectedRowKeys"
						@batchCallBack="transferBatchPartyMembers" />
				</a-col>
			</a-row>
		</a-form>

		<!-- 数据表格 -->
		<a-table ref="tableRef" :columns="columns" :data-source="tableData" :row-key="record => record.id"
			:loading="loading" bordered :pagination="pagination" @change="handleTableChange">
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="editItem(record)">编辑</a>
						<a-divider type="vertical" />
						<a-popconfirm title="确定要转出组织关系吗？" @confirm="handleTransfer(record)">
							<a-button type="link" danger size="small">转出</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</a-table>

		<!-- 新增/编辑表单弹窗 -->
		<a-modal v-model:visible="modalVisible" :title="modalTitle" @ok="handleModalOk" @cancel="handleModalCancel">
			<a-form :model="formState" layout="vertical">
				<a-form-item label="党员姓名" name="name">
					<a-input v-model:value="formState.name" />
				</a-form-item>
				<a-form-item label="所属支部" name="branch">
					<a-input v-model:value="formState.branch" />
				</a-form-item>
				<a-form-item label="入党时间">
					<a-date-picker v-model:value="formState.joinDate" />
				</a-form-item>
				<a-form-item label="性别">
					<a-radio-group v-model:value="formState.gender">
						<a-radio value="男">男</a-radio>
						<a-radio value="女">女</a-radio>
					</a-radio-group>
				</a-form-item>
			</a-form>
		</a-modal>
	</a-card>

	<!-- 轮播图 -->
	<div class="swiper-container">
		<div class="swiper-wrapper">
			<div class="swiper-slide" style="background: #ff4d4f">
				<h3 class="slide-text">深入学习贯彻党的二十大精神</h3>
			</div>
			<div class="swiper-slide" style="background: #1890ff">
				<h3 class="slide-text">全国两会精神传达学习</h3>
			</div>
			<div class="swiper-slide" style="background: #52c41a">
				<h3 class="slide-text">基层党组织建设成果展</h3>
			</div>
		</div>
		<div class="swiper-pagination"></div>
	</div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { PlusOutlined, ForwardOutlined } from '@ant-design/icons-vue'
import Swiper from 'swiper';
import 'swiper/css';
import 'swiper/css/pagination';

// 表格列配置
const columns = [
	{ title: '姓名', dataIndex: 'name', key: 'name' },
	{ title: '性别', dataIndex: 'gender', key: 'gender' },
	{ title: '出生日期', dataIndex: 'birthdate', key: 'birthdate' },
	{ title: '入党时间', dataIndex: 'joinDate', key: 'joinDate' },
	{ title: '所属支部', dataIndex: 'branch', key: 'branch' },
	{ title: '职务', dataIndex: 'position', key: 'position' },
	{ title: '电话', dataIndex: 'phone', key: 'phone' },
	{ title: '操作', dataIndex: 'action', key: 'action', slots: { cell: 'bodyCell' } }
];

// 表格数据 - 添加模拟数据
const tableData = reactive([
	{ id: 1, name: '张三', gender: '男', birthdate: '1990-05-15', joinDate: '2018-07-01', branch: '第一党支部', position: '党小组长', phone: '13800138000' },
	{ id: 2, name: '李四', gender: '女', birthdate: '1988-09-20', joinDate: '2019-03-15', branch: '第二党支部', position: '支部委员', phone: '13900139000' },
	{ id: 3, name: '王五', gender: '男', birthdate: '1992-03-10', joinDate: '2020-05-20', branch: '第三党支部', position: '支部书记', phone: '13600136000' },
	{ id: 4, name: '赵六', gender: '女', birthdate: '1985-11-18', joinDate: '2017-12-05', branch: '第一党支部', position: '普通党员', phone: '13700137000' },
	{ id: 5, name: '陈七', gender: '男', birthdate: '1995-08-25', joinDate: '2021-08-12', branch: '第二党支部', position: '党小组长', phone: '13500135000' },
	{ id: 6, name: '杨八', gender: '女', birthdate: '1993-06-14', joinDate: '2019-09-01', branch: '第三党支部', position: '支部委员', phone: '13400134000' },
]);

// 分页配置
const pagination = reactive({
	current: 1,
	pageSize: 10,
	total: 0,
	showSizeChanger: true,
	pageSizeOptions: ['10', '20', '50']
});

// 加载状态
const loading = ref(false);

// 其他变量保持不变...
const searchFormState = reactive({ /* ... */ });
const formState = reactive({ /* ... */ });
const modalVisible = ref(false);
const selectedRowKeys = ref([]);

// 初始化Swiper
onMounted(() => {
	new Swiper('.swiper-container', {
		nested: true, // 允许嵌套滚动
		loop: true,
		autoplay: {
			delay: 5000, // 自动切换时间
			disableOnInteraction: false, // 用户交互后继续自动轮播
		},
		pagination: {
			el: '.swiper-pagination',
			clickable: true,
		},
		// 添加响应式配置
		breakpoints: {
			320: {
				slidesPerView: 1,
				spaceBetween: 10,
			},
			480: {
				slidesPerView: 1,
				spaceBetween: 20,
			},
			768: {
				slidesPerView: 1,
				spaceBetween: 30,
			},
			1024: {
				slidesPerView: 1,
				spaceBetween: 40,
			}
		},
		// 确保自适应高度
		autoHeight: true
	});
});

// 修改后的表格加载方法
const loadData = (params = {}) => {
	loading.value = true;
	// 模拟异步请求
	setTimeout(() => {
		const { current = 1, pageSize = 10 } = params;
		const start = (current - 1) * pageSize;
		const end = start + pageSize;
		const data = tableData.slice(start, end);

		pagination.total = tableData.length;
		pagination.current = current;

		loading.value = false;
	}, 500);
};

// 表格分页变化处理
const handleTableChange = (pagination) => {
	loadData({
		current: pagination.current,
		pageSize: pagination.pageSize
	});
};

// 其他方法保持不变...
const handleSearch = () => {
	loadData();
};

const resetForm = () => {
	Object.assign(searchFormState, { /* ... */ });
	loadData();
};

// 修改新增方法
const showAddForm = () => {
	Object.assign(formState, { /* ... */ });
	modalVisible.value = true;
};

// 初始化加载数据
onMounted(() => {
	loadData();
	// 初始化Swiper...
});
// 新增状态：控制编辑弹窗
const editModalVisible = ref(false);
// 当前正在编辑的记录
const currentEditRecord = reactive({ /* 初始化空对象 */ });

const editItem = (record) => {
  Object.assign(currentEditRecord, record); // 将选中行数据绑定到表单
  editModalVisible.value = true; // 显示编辑弹窗
};
</script>

<style scoped>
.swiper-container {
	width: 100%;
	border-radius: 8px;
	overflow: hidden;
	margin-top: 20px;
	height: 40vh;
	/* 视窗高度的40%，实现自适应 */
}

.swiper-slide {
	display: flex;
	align-items: center;
	justify-content: center;
	background-size: cover;
	background-position: center;
}

.slide-text {
	color: white;
	font-size: 2.5rem;
	text-align: center;
	margin: 0;
	padding: 0 20px;
	line-height: 1.4;
}

/* 响应式调整字体大小 */
@media (max-width: 768px) {
	.slide-text {
		font-size: 2rem;
	}
}

@media (max-width: 480px) {
	.slide-text {
		font-size: 1.5rem;
	}
}

.ant-table-wrapper {
	margin-top: 20px;
}

.ant-modal-content {
	max-width: 600px;
}
</style>
