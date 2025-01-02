// 已发申请列表展示字段枚举
export const MY_APPLY_LIST_SHOW_FIELD = {
	title: {
		label: "流程标题",
		code: "title",
	},
	sn: {
		label: "流水号",
		code: "sn",
	},
	processDefinitionName: {
		label: "定义名称",
		code: "processDefinitionName",
	},
	processDefinitionVersion: {
		label: "定义版本",
		code: "processDefinitionVersion",
	},
	initiatorOrgName: {
		label: "发起组织",
		code: "initiatorOrgName",
	},
	initiatorPositionName: {
		label: "发起职位",
		code: "initiatorPositionName",
	},
	startTime: {
		label: "发起时间",
		code: "startTime",
	},
	endTime: {
		label: "结束时间",
		code: "endTime",
	},
	durationInfo: {
		label: "耗时",
		code: "durationInfo",
	},
	currentActivityNames: {
		label: "当前节点",
		code: "currentActivityNames",
	},
	stateText: {
		label: "状态",
		code: "stateText",
	},
}
export const MY_APPLY_LIST_SHOW_FIELD_OPTS = [...Object.values(MY_APPLY_LIST_SHOW_FIELD)]

// 待办事项列表展示字段枚举
export const TODO_TASK_LIST_SHOW_FIELD = {
	title: {
		label: "流程标题",
		code: "title",
	},
	abstractTitle: {
		label: "摘要",
		code: "abstractTitle",
	},
	assignees: {
		label: "办理人",
		code: "assignees",
	},
	initiatorName: {
		label: "发起人",
		code: "initiatorName",
	},
	initiatorTime: {
		label: "发起时间",
		code: "initiatorTime",
	},
	initiatorOrgName: {
		label: "发起人组织",
		code: "initiatorOrgName",
	},
	initiatorPositionName: {
		label: "发起人职位",
		code: "initiatorPositionName",
	},
	currentActivityName: {
		label: "当前节点",
		code: "currentActivityName",
	},
}
export const TODO_TASK_LIST_SHOW_FIELD_OPTS = [...Object.values(TODO_TASK_LIST_SHOW_FIELD)]

// 已办事项列表展示字段枚举
export const DONE_TASK_LIST_SHOW_FIELD = {
	title: {
		label: "标题",
		code: "title",
	},
	abstractTitle: {
		label: "摘要",
		code: "abstractTitle",
	},
	doneActivityName: {
		label: "办理节点",
		code: "doneActivityName",
	},
	initiatorName: {
		label: "发起人",
		code: "initiatorName",
	},
	initiatorOrgName: {
		label: "发起人组织",
		code: "initiatorOrgName",
	},
	initiatorTime: {
		label: "发起时间",
		code: "initiatorTime",
	},
	doneTime: {
		label: "办理时间",
		code: "doneTime",
	},
}
export const DONE_TASK_LIST_SHOW_FIELD_OPTS = [...Object.values(DONE_TASK_LIST_SHOW_FIELD)]


// 抄送事项列表展示字段枚举
export const COPY_TASK_LIST_SHOW_FIELD = {
	title: {
		label: "流程标题",
		code: "title",
	},
	sn: {
		label: "流水号",
		code: "sn",
	},
	processDefinitionName: {
		label: "定义名称",
		code: "processDefinitionName",
	},
	processDefinitionVersion: {
		label: "定义版本",
		code: "processDefinitionVersion",
	},
	initiatorOrgName: {
		label: "发起组织",
		code: "initiatorOrgName",
	},
	initiatorPositionName: {
		label: "发起职位",
		code: "initiatorPositionName",
	},
	durationInfo: {
		label: "耗时",
		code: "durationInfo",
	},
	currentActivityNames: {
		label: "当前节点",
		code: "currentActivityNames",
	},
	stateText: {
		label: "状态",
		code: "stateText",
	},
	startTime: {
		label: "发起时间",
		code: "startTime",
	},
	endTime: {
		label: "结束时间",
		code: "endTime",
	},
}
export const COPY_TASK_LIST_SHOW_FIELD_OPTS = [...Object.values(COPY_TASK_LIST_SHOW_FIELD)]


// 流程监控列表展示字段枚举
export const PROCESS_LIST_SHOW_FIELD = {
	title: {
		label: "标题",
		code: "title",
	},
	abstractTitle: {
		label: "摘要",
		code: "abstractTitle",
	},
	processDefinitionName: {
		label: "定义名称",
		code: "processDefinitionName",
	},
	processDefinitionVersion: {
		label: "定义版本",
		code: "processDefinitionVersion",
	},
	initiatorName: {
		label: "发起人",
		code: "initiatorName",
	},
	initiatorOrgName: {
		label: "发起人组织",
		code: "initiatorOrgName",
	},
	initiatorPositionName: {
		label: "发起人职位",
		code: "initiatorPositionName",
	},
	startTime: {
		label: "发起时间",
		code: "startTime",
	},
	endTime: {
		label: "结束时间",
		code: "endTime",
	},
	currentActivityNames: {
		label: "当前节点",
		code: "currentActivityNames",
	},
	assignees: {
		label: "当前办理人",
		code: "assignees",
	},
	stateText: {
		label: "状态",
		code: "stateText",
	},
}
export const PROCESS_LIST_SHOW_FIELD_OPTS = [...Object.values(PROCESS_LIST_SHOW_FIELD)]