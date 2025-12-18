const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '新建工单管理',
					icon: '',
					child:[

						{
							name:'新建工单',
                            url:'/index/xinjiangongdanList'

						},
					]
				},
				{
					name: '工单模板管理',
					icon: '',
					child:[

						{
							name:'工单模板',
                            url:'/index/gongdanmobanList'

						},
					]
				},
				{
					name: '新闻资讯管理',
					icon: '',
					child:[

						{
							name:'新闻资讯',
                            url:'/index/newsList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `工单管理系统`
        } 
    }
}
export default config
