<template>
	<a-card title="党员教育课程">
	  <a-table :columns="courseColumns" :data-source="educationData.courses">
		<template #bodyCell="{ column, record }">
		  <template v-if="column.dataIndex === 'progress'">
			<a-progress :percent="record.studyProgress" size="small" />
		  </template>
		  <template v-if="column.dataIndex === 'status'">
			<a-tag :color="getStatusColor(record.status)">
			  {{ record.status }}
			</a-tag>
		  </template>
		</template>
	  </a-table>
	</a-card>
  </template>

  <script setup>
  const courseColumns = [
	{ title: '课程名称', dataIndex: 'title' },
	{ title: '课程类型', dataIndex: 'type' },
	{ title: '学习进度', dataIndex: 'progress' },
	{ title: '课程状态', dataIndex: 'status' }
  ];

  // 学习教育模块数据
const educationData = {
  // 课程管理
  courses: [
    {
      id: "C001",
      title: "习近平新时代中国特色社会主义思想专题",
      category: "政治理论",
      type: "必修",
      instructor: "中央党校教授",
      duration: "12小时",
      studyProgress: 65, // 学习进度百分比
      status: "进行中", // 进行中/已完成/未开始
      coverImage: "/images/course1.jpg",
      description: "系统学习习近平新时代中国特色社会主义思想的核心要义",
      chapters: [
        { id: 1, title: "开篇：新时代的历史方位", duration: "1.5小时" },
        { id: 2, title: "八个明确与十四个坚持", duration: "2小时" },
        { id: 3, title: "新时代党的建设总要求", duration: "1.5小时" }
      ]
    },
    {
      id: "C002",
      title: "党的二十大精神解读",
      category: "政策法规",
      type: "必修",
      instructor: "中央宣讲团成员",
      duration: "8小时",
      studyProgress: 100,
      status: "已完成",
      coverImage: "/images/course2.jpg",
      description: "深入解读二十大报告的核心内容和精神实质",
      chapters: [
        { id: 1, title: "过去五年的工作和新时代十年的伟大变革", duration: "1小时" },
        { id: 2, title: "开辟马克思主义中国化时代化新境界", duration: "1.5小时" }
      ]
    }
  ],

  // 学习资料
  materials: [
    {
      id: "M001",
      title: "党章全文（2022版）",
      type: "政策文件",
      category: "基础理论",
      filePath: "/files/constitution.pdf",
      fileSize: "2.3MB",
      downloadCount: 234,
      tags: ["党章", "政策法规"],
      publishDate: "2024-03-15"
    },
    {
      id: "M002",
      title: "党史学习教育视频合集",
      type: "视频课程",
      category: "党史教育",
      filePath: "/videos/history.mp4",
      duration: "2小时30分",
      playCount: 156,
      thumbnail: "/images/video1.jpg",
      publishDate: "2024-02-28"
    }
  ],

  // 学习记录
  learningRecords: [
    {
      id: "R001",
      userId: "001",
      courseId: "C001",
      completedChapters: [1, 2],
      lastLearned: "2024-03-20T14:30:00",
      progress: 65,
      status: "进行中"
    },
    {
      id: "R002",
      userId: "002",
      courseId: "C002",
      completedChapters: [1, 2],
      lastLearned: "2024-03-18T09:15:00",
      progress: 100,
      status: "已完成"
    }
  ],

  // 学习排行榜
  learningRanking: [
    { userId: "001", name: "张三", score: 98, rank: 1 },
    { userId: "003", name: "王五", score: 87, rank: 2 },
    { userId: "002", name: "李四", score: 76, rank: 3 }
  ]
};

  const getStatusColor = (status) => {
	const colors = {
	  '进行中': 'orange',
	  '已完成': 'green',
	  '未开始': 'default'
	};
	return colors[status];
  };
  </script>
