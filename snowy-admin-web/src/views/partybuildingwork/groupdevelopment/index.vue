<template>
	<a-card title="党支部管理">
		<a-table :columns="branchColumns" :data-source="organizationData.branches">
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'name'">
					<text>
						{{ record.name }}
					</text>
				</template>
				<template v-if="column.dataIndex === 'secretary'">
					<text>
						{{ record.secretary }}
					</text>
				</template>
				<template v-if="column.dataIndex === 'memberCount'">
					<text>
						{{ record.memberCount }}
					</text>
				</template>
				<template v-if="column.dataIndex === 'structure'">
					<a-tree :tree-data="formatTreeData(record.structure)" default-expand-all />
				</template>
				<template v-if="column.dataIndex === 'activityCount'">
					<a-progress :percent="calculateActivityRate(record.activityCount)" size="small" />
				</template>
			</template>
		</a-table>
	</a-card>
</template>

<script setup>

// 转换树形数据的方法
const formatTreeData = (data) => {
	return data.map(item => ({
		title: `${item.name} (${item.members.join('、')})`,
		key: item.id,
		children: item.members.map((member, index) => ({
			title: member,
			key: `${item.id}-${index}`
		}))
	}))
}
// 组织建设模块数据
const organizationData = {
	// 党支部管理
	branches: [
		{
			id: "B001",
			name: "第一党支部",
			secretary: "王五",
			establishedDate: "2023-01-01",
			memberCount: 35,
			activeMembers: 30,
			activityCount: 12,
			// 组织架构树
			structure: [
				{ id: 1, name: "支委会", members: ["王五", "李四"] },
				{ id: 2, name: "党小组1", members: ["张三", "赵六"] },
				{ id: 3, name: "党小组2", members: ["陈七", "刘八"] }
			]
		},
		{
			id: "B002",
			name: "第二党支部",
			secretary: "赵六",
			establishedDate: "2023-02-15",
			memberCount: 28,
			activeMembers: 25,
			activityCount: 9
		}
	],

	// 党员组织关系
	partyRelations: [
		{
			id: "PR001",
			memberId: "001",
			branchId: "B001",
			position: "党小组长",
			joinDate: "2023-01-01",
			status: "正常" // 正常/流动/离职
		},
		{
			id: "PR002",
			memberId: "002",
			branchId: "B001",
			position: "普通党员",
			joinDate: "2023-02-15",
			status: "正常"
		}
	],

	// 组织活动记录
	activities: [
		{
			id: "A001",
			branchId: "B001",
			title: "二十大精神专题学习会",
			type: "理论学习",
			date: "2024-03-20",
			location: "党员活动室",
			duration: "3小时",
			participants: ["PR001", "PR002"],
			organizer: "王五",
			// 活动材料
			materials: [
				{ id: "M001", title: "二十大报告原文", type: "PDF" },
				{ id: "M002", title: "学习手册", type: "电子书" }
			]
		}
	],

	// 组织生活记录
	lifeRecords: [
		{
			id: "LR001",
			branchId: "B001",
			date: "2024-03-25",
			type: "民主生活会",
			title: "2023年度组织生活会",
			content: "开展批评与自我批评",
			attendance: ["PR001", "PR002"],
			minutes: "会议记录文档.pdf"
		}
	]
};
const branchColumns = [
	{ title: '支部名称', dataIndex: 'name' },
	{ title: '支部书记', dataIndex: 'secretary' },
	{ title: '党员人数', dataIndex: 'memberCount' },
	{ title: '组织活动', dataIndex: 'activityCount' },
	{ title: '组织架构', dataIndex: 'structure' }
];

const calculateActivityRate = (count) => {
	return Math.min(count / 20 * 100, 100); // 假设年度目标20次
};
</script>
