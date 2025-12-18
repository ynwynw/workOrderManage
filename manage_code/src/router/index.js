	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import aboutus from '@/views/aboutus/list'
	import gongdanbaobiao from '@/views/gongdanbaobiao/list'
	import fenxiyuan from '@/views/fenxiyuan/list'
	import gongdanmoban from '@/views/gongdanmoban/list'
	import tijiaogongdan from '@/views/tijiaogongdan/list'
	import gongdanfenlei from '@/views/gongdanfenlei/list'
	import syslog from '@/views/syslog/list'
    import menu_manage from '@/views/menu_manage/list'
	import users from '@/views/users/list'
	import xinjiangongdan from '@/views/xinjiangongdan/list'
	import chuligongdan from '@/views/chuligongdan/list'
	import systemintro from '@/views/systemintro/list'
	import yonghu from '@/views/yonghu/list'
	import guanbigongdan from '@/views/guanbigongdan/list'
	import bumen from '@/views/bumen/list'
	import chulirenyuan from '@/views/chulirenyuan/list'
	import config from '@/views/config/list'
	import usersCenter from '@/views/users/center'
	import chulirenyuanRegister from '@/views/chulirenyuan/register'
	import chulirenyuanCenter from '@/views/chulirenyuan/center'
	import fenxiyuanRegister from '@/views/fenxiyuan/register'
	import fenxiyuanCenter from '@/views/fenxiyuan/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/chulirenyuanCenter',
			name: '处理人员个人中心',
			component: chulirenyuanCenter
		}
		,{
			path: '/fenxiyuanCenter',
			name: '分析员个人中心',
			component: fenxiyuanCenter
		}
		,{
			path: '/news',
			name: '新闻资讯',
			component: news
		}
		,{
			path: '/aboutus',
			name: '发展历程',
			component: aboutus
		}
		,{
			path: '/gongdanbaobiao',
			name: '工单报表',
			component: gongdanbaobiao
		}
		,{
			path: '/fenxiyuan',
			name: '分析员',
			component: fenxiyuan
		}
		,{
			path: '/gongdanmoban',
			name: '工单模板',
			component: gongdanmoban
		}
		,{
			path: '/tijiaogongdan',
			name: '提交工单',
			component: tijiaogongdan
		}
		,{
			path: '/gongdanfenlei',
			name: '工单分类',
			component: gongdanfenlei
		}
		,{
			path: '/syslog',
			name: '操作日志',
			component: syslog
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/xinjiangongdan',
			name: '新建工单',
			component: xinjiangongdan
		}
		,{
			path: '/chuligongdan',
			name: '处理工单',
			component: chuligongdan
		}
		,{
			path: '/systemintro',
			name: '网站介绍',
			component: systemintro
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/guanbigongdan',
			name: '关闭工单',
			component: guanbigongdan
		}
		,{
			path: '/bumen',
			name: '部门',
			component: bumen
		}
		,{
			path: '/chulirenyuan',
			name: '处理人员',
			component: chulirenyuan
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		]
	},
	{
		path: '/chulirenyuanRegister',
		name: '处理人员注册',
		component: chulirenyuanRegister
	},
	{
		path: '/fenxiyuanRegister',
		name: '分析员注册',
		component: fenxiyuanRegister
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
