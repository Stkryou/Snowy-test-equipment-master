const noTokenBackUrl = "/pages/auth/login";
const hasTokenBackUrl = "/pages/home/index"
// 应用全局配置
export default {
	// 服务平台类型（SNOWY或SNOWY_CLOUD）
	SERVER_TYPE: 'SNOWY',
	// 是否是企业版
	IS_ENTTERPRISE: true,
	// 请求超时
	TIMEOUT: 10000,
	TOKEN_NAME: 'token',
	// Token前缀，注意最后有个空格，如不需要需设置空字符串 // Bearer
	TOKEN_PREFIX: '',
	// 系统基础配置，这些是数据库中保存起来的
	SYS_BASE_CONFIG: {
		// 默认logo
		SNOWY_SYS_LOGO: '/static/logo.png',
		// 背景图
		SNOWY_SYS_BACK_IMAGE: '',
		// 系统名称
		SNOWY_SYS_NAME: 'OA BPM系统',
		// 版本
		SNOWY_SYS_VERSION: '2.0',
		// 版权
		SNOWY_SYS_COPYRIGHT: '',
		// 版权跳转URL
		SNOWY_SYS_COPYRIGHT_URL: 'https://www.xiaonuo.vip',
		// 默认文件存储
		SNOWY_SYS_DEFAULT_FILE_ENGINE: 'LOCAL',
		// 是否开启验证码
		SNOWY_SYS_DEFAULT_CAPTCHA_OPEN: 'false',
		// 默认重置密码
		SNOWY_SYS_DEFAULT_PASSWORD: '123456'
	},
	// 是否启用环境配置页面
	ENABLE_CONFIG_PAGE: true,
	// 首页配置
	HOME_CONFIGS: [
		// 轮播
		{
			name: "轮播",
			code: "swiper",
			isShow: true,
		},
		// 公告
		{
			name: "公告",
			code: "notice",
			isShow: true,
		},
		// 待办
		{
			name: "待办",
			code: "todo",
			isShow: true,
		},
		// 待办事宜
		{
			name: "待办事宜",
			code: "todoContent",
			isShow: true,
		},
		// 日程
		{
			name: "日程",
			code: "schedule",
			isShow: true,
		},
		// 图表
		// {
		// 	name: "图表",
		// 	code: "chart",
		// 	isShow: true,
		// },
	],
	// 没有token访问退回页面
	NO_TOKEN_BACK_URL: noTokenBackUrl,
	// 不需要登录（没有token）页面白名单
	NO_TOKEN_WHITE_LIST: [
		noTokenBackUrl, 
		'/', 
		'/pages/config/index', 
		'/pages/config/form', 
		'/pages/common/webview/index',
		// '/pages/home/index',
	],
	// 有token访问退回页面
	HAS_TOKEN_BACK_URL: hasTokenBackUrl,
	// 登录（有token）可以访问的页面白名单
	HAS_TOKEN_WHITE_LIST: [
		hasTokenBackUrl, 
		'/pages/msg/index', 
		'/pages/msg/detail', 
		'/pages/work/index', 
		'/pages/mine/index', 
		'/pages/im/index',
		'/pages/im/chat/index',
		'/pages/im/contacts/groups',
		'/pages/im/contacts/group-setting',
		'/pages/im/components/group-member-select/index',
		'/pages/im/contacts/create-group',
		// '/pages/mine/setting/index', 
		'/pages/mine/info/edit', 
		'/pages/mine/home-config/index', 
		'/pages/mine/pwd/index', 
		'/pages/mine/info/index',
		"/pages/flw/task/newTask/index",
		"/pages/flw/task/newTask/start-process",
		"/pages/flw/task/myApply/index",
		"/pages/flw/task/myApply/detail-process",
		"/pages/flw/task/myApply/task-detail",
		"/pages/flw/task/todoTask/index",
		"/pages/flw/task/todoTask/todo-process",
		"/pages/flw/task/doneTask/index",
		"/pages/flw/task/doneTask/detail-process",
		"/pages/flw/task/doneTask/task-detail",
		"/pages/flw/task/copyTask/index",
		"/pages/flw/task/copyTask/task-detail",
		"/pages/flw/process/index",
		"/pages/flw/process/detail-process",
		"/pages/biz/notice/index",
		"/pages/biz/notice/detail"
		
	],
	LISENSE_CODE: "Mzk4MDUxMzcyQHFxLmNvbS3lm5vlt53lpKnln7rkupHogZTkv6Hmga/mioDmnK/mnInpmZDlhazlj7gtU25vd3ktTW9iaWxl5LyB5Lia54mILeenu+WKqOerry3liY3nq68tMjAyNDEwMTExMDMxMzA3MjctM2NhOGEzNzFiYzQzYTVhNDllNDVkOWZhZmFjYWQxOWFmZWQ1ZDIyYWExMDQ2NWJjMmYzN2JjNTM4NzZhNzA0NmNlZjA3NDM5NjhkZjFiYjIxMDJhNjFiMmUwYzMzYTlkZDc0NzcwZTEzMzJjNTA3ZmM2MTBkN2E1NTQ4ODk1Y2M="
}