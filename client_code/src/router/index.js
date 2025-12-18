import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import aboutusList from '@/views/pages/aboutus/list'
import aboutusDetail from '@/views/pages/aboutus/formModel'
import aboutusAdd from '@/views/pages/aboutus/formAdd'
import systemintroList from '@/views/pages/systemintro/list'
import systemintroDetail from '@/views/pages/systemintro/formModel'
import systemintroAdd from '@/views/pages/systemintro/formAdd'
import syslogList from '@/views/pages/syslog/list'
import syslogDetail from '@/views/pages/syslog/formModel'
import syslogAdd from '@/views/pages/syslog/formAdd'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import chulirenyuanList from '@/views/pages/chulirenyuan/list'
import chulirenyuanDetail from '@/views/pages/chulirenyuan/formModel'
import chulirenyuanAdd from '@/views/pages/chulirenyuan/formAdd'
import fenxiyuanList from '@/views/pages/fenxiyuan/list'
import fenxiyuanDetail from '@/views/pages/fenxiyuan/formModel'
import fenxiyuanAdd from '@/views/pages/fenxiyuan/formAdd'
import bumenList from '@/views/pages/bumen/list'
import bumenDetail from '@/views/pages/bumen/formModel'
import bumenAdd from '@/views/pages/bumen/formAdd'
import xinjiangongdanList from '@/views/pages/xinjiangongdan/list'
import xinjiangongdanDetail from '@/views/pages/xinjiangongdan/formModel'
import xinjiangongdanAdd from '@/views/pages/xinjiangongdan/formAdd'
import gongdanfenleiList from '@/views/pages/gongdanfenlei/list'
import gongdanfenleiDetail from '@/views/pages/gongdanfenlei/formModel'
import gongdanfenleiAdd from '@/views/pages/gongdanfenlei/formAdd'
import chuligongdanList from '@/views/pages/chuligongdan/list'
import chuligongdanDetail from '@/views/pages/chuligongdan/formModel'
import chuligongdanAdd from '@/views/pages/chuligongdan/formAdd'
import tijiaogongdanList from '@/views/pages/tijiaogongdan/list'
import tijiaogongdanDetail from '@/views/pages/tijiaogongdan/formModel'
import tijiaogongdanAdd from '@/views/pages/tijiaogongdan/formAdd'
import gongdanmobanList from '@/views/pages/gongdanmoban/list'
import gongdanmobanDetail from '@/views/pages/gongdanmoban/formModel'
import gongdanmobanAdd from '@/views/pages/gongdanmoban/formAdd'
import guanbigongdanList from '@/views/pages/guanbigongdan/list'
import guanbigongdanDetail from '@/views/pages/guanbigongdan/formModel'
import guanbigongdanAdd from '@/views/pages/guanbigongdan/formAdd'
import gongdanbaobiaoList from '@/views/pages/gongdanbaobiao/list'
import gongdanbaobiaoDetail from '@/views/pages/gongdanbaobiao/formModel'
import gongdanbaobiaoAdd from '@/views/pages/gongdanbaobiao/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'aboutusList',
			component: aboutusList
		}, {
			path: 'aboutusDetail',
			component: aboutusDetail
		}, {
			path: 'aboutusAdd',
			component: aboutusAdd
		}
		, {
			path: 'systemintroList',
			component: systemintroList
		}, {
			path: 'systemintroDetail',
			component: systemintroDetail
		}, {
			path: 'systemintroAdd',
			component: systemintroAdd
		}
		, {
			path: 'syslogList',
			component: syslogList
		}, {
			path: 'syslogDetail',
			component: syslogDetail
		}, {
			path: 'syslogAdd',
			component: syslogAdd
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'chulirenyuanList',
			component: chulirenyuanList
		}, {
			path: 'chulirenyuanDetail',
			component: chulirenyuanDetail
		}, {
			path: 'chulirenyuanAdd',
			component: chulirenyuanAdd
		}
		, {
			path: 'fenxiyuanList',
			component: fenxiyuanList
		}, {
			path: 'fenxiyuanDetail',
			component: fenxiyuanDetail
		}, {
			path: 'fenxiyuanAdd',
			component: fenxiyuanAdd
		}
		, {
			path: 'bumenList',
			component: bumenList
		}, {
			path: 'bumenDetail',
			component: bumenDetail
		}, {
			path: 'bumenAdd',
			component: bumenAdd
		}
		, {
			path: 'xinjiangongdanList',
			component: xinjiangongdanList
		}, {
			path: 'xinjiangongdanDetail',
			component: xinjiangongdanDetail
		}, {
			path: 'xinjiangongdanAdd',
			component: xinjiangongdanAdd
		}
		, {
			path: 'gongdanfenleiList',
			component: gongdanfenleiList
		}, {
			path: 'gongdanfenleiDetail',
			component: gongdanfenleiDetail
		}, {
			path: 'gongdanfenleiAdd',
			component: gongdanfenleiAdd
		}
		, {
			path: 'chuligongdanList',
			component: chuligongdanList
		}, {
			path: 'chuligongdanDetail',
			component: chuligongdanDetail
		}, {
			path: 'chuligongdanAdd',
			component: chuligongdanAdd
		}
		, {
			path: 'tijiaogongdanList',
			component: tijiaogongdanList
		}, {
			path: 'tijiaogongdanDetail',
			component: tijiaogongdanDetail
		}, {
			path: 'tijiaogongdanAdd',
			component: tijiaogongdanAdd
		}
		, {
			path: 'gongdanmobanList',
			component: gongdanmobanList
		}, {
			path: 'gongdanmobanDetail',
			component: gongdanmobanDetail
		}, {
			path: 'gongdanmobanAdd',
			component: gongdanmobanAdd
		}
		, {
			path: 'guanbigongdanList',
			component: guanbigongdanList
		}, {
			path: 'guanbigongdanDetail',
			component: guanbigongdanDetail
		}, {
			path: 'guanbigongdanAdd',
			component: guanbigongdanAdd
		}
		, {
			path: 'gongdanbaobiaoList',
			component: gongdanbaobiaoList
		}, {
			path: 'gongdanbaobiaoDetail',
			component: gongdanbaobiaoDetail
		}, {
			path: 'gongdanbaobiaoAdd',
			component: gongdanbaobiaoAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
