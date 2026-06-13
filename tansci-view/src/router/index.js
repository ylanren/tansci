import { createRouter, createWebHistory} from 'vue-router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

import Layout from '@/layout/Layout.vue'
import {menuList} from '@/api/systemApi'
import {useMenuStore} from '@/store/settings'

// 路由按模块分类
import common from './common'

// createRouter 创建路由实例
const router = createRouter({
    /**
     * hash模式：createWebHashHistory，
     * history模式：createWebHistory
     */
    history: createWebHistory(),
    routes:[
        ...common
    ]
})

NProgress.inc(0.2)
NProgress.configure({ easing: 'ease', speed: 600, showSpinner: false })

let flag = true // 刷新标识
router.beforeEach(async (to, from, next) => {
    // 启动进度条
    NProgress.start()

    // 是否登陆（支持从 localStorage 读取以方便调试）
    let _token = sessionStorage.getItem('token') || localStorage.getItem('token');
    let _user = sessionStorage.getItem('user') || localStorage.getItem('user');
    if (_token && !sessionStorage.getItem('token')) {
        sessionStorage.setItem('token', _token);
    }
    if (_user && !sessionStorage.getItem('user')) {
        sessionStorage.setItem('user', _user);
    }
    if (!sessionStorage.getItem('token') && to.path !== "/login") {
        return next({ path: "/login" });
    };

    // 设置头部
    if (to.meta.title) {
        document.title = to.meta.title
    } else {
        document.title = "tansci"
    }

    // 动态添加路由
    if(sessionStorage.getItem('token') && flag){
        const menuStore = useMenuStore();
        await menuList({types:'1,2,3', status: 1}).then((res)=>{
            let result = routerFilter(res.result)

            // 根据角色过滤菜单
            let _user = JSON.parse(sessionStorage.getItem('user') || '{}');
            const filterMenus = (menus) => {
                return menus.filter(item => {
                    // 移除工作台
                    if (item.name === 'home') return false;
                    // 管理员（type=1）不需要我要报修和我的报修
                    if (_user.userType === 1 && ['addRepair', 'myRepair'].includes(item.name)) return false;
                    // 非管理员（type=2）只显示我要报修和我的报修
                    if (_user.userType === 2 && !['addRepair', 'myRepair'].includes(item.name)) return false;
                    if (item.children && item.children.length) {
                        item.children = filterMenus(item.children);
                    }
                    return true;
                });
            };
            result = filterMenus(result);

            result.push({path:'/:pathMatch(.*)*', redirect:'/404'})
            result.forEach((item) => {
                router.addRoute(item)
            })
            menuStore.setMenu([...result])
            flag = false
            next({ ...to, replace: true })
        })
    } else{
        next()
    }
})

router.afterEach(() => {
    // 关闭进度条
    NProgress.done()
})


// 格式化路由
let modules = import.meta.glob('../views/**/**/*.vue')
export function routerFilter(data) {
    data.forEach((item)=>{
        let flag = false;
        if(item.parentId == '0'){
            item.path = '/' + item.name;
            item.name = item.name;
            item.chineseName = item.chineseName;
            item.englishName = item.englishName;
            item.icon = item.icon;
            item.meta = { title: item.chineseName };
            item.component = Layout;
            if(!item.children || item.children.length == 0){
                item.children = [{
                    path: '/' + item.name,
                    name: item.englishName,
                    icon: item.icon,
                    chineseName: item.chineseName,
                    englishName: item.englishName,
                    meta: { title: item.chineseName },
                    // component: () => import('../views' + item.url + '.vue')
                    component: modules['../views' + item.url + '.vue']
                }];
                flag = true;
            }
            // 设置默认重定向到第一个子路由
            item.redirect = item.children[0]?.path || item.name;
        } else {
            item.path = '/' + item.name;
            item.name = item.name;
            item.chineseName = item.chineseName;
            item.englishName = item.englishName;
            item.icon = item.icon;
            item.meta = { title: item.chineseName };
            // item.component = () => import('../views' + item.url + '.vue');
            item.component = modules['../views' + item.url + '.vue'];
        }
        if(item.children && item.children.length && !flag){
            routerFilter(item.children)
        }
    })
    return data;
}

export default router
