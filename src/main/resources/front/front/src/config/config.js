export default {
	baseUrl: 'http://localhost:8080/springboots9pp1fop/',
	name: '/springboots9pp1fop',
	indexNav: [
		{
			name: '购物商城',
			url: '/index/gouwushangcheng',
		},
		{
			name: '通知公告',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '购物商城',
			refTable: 'shangpinfenlei',
			refColumn: 'shangpinfenlei',
		},
		{
			name: '通知公告',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
