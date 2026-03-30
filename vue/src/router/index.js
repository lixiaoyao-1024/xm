import { createRouter, createWebHistory } from 'vue-router'
import HomeTest from '../views/Home.vue'
import Home from '../views/HomeTest.vue'
import Data from  '@/views/Data.vue'
import Employee from  '@/views/Employee.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path:'/',
      redirect:'/login'  //重定向,设置默认跳转路由
    },
    {
      path:'/manager',
      component:()=>import('@/views/Manager.vue'),
      children:[
        {
          path: 'home',
          name: 'home',
          component: HomeTest,
          meta:{title:'主页'}
        },
        {
          path: 'test',
          name: 'test',
          component: Home,
          meta:{title: '测试'}
        },
        {
          path: 'data',
          name: 'data',
          component: Data,
          meta:{title: '数据展示页面'}
        },
        {
          path: 'employee',
          name: 'employee',
          component: Employee,
          meta:{title: '员工信息页面'}
        },
      ]
    },
    {
      path:'/login',
      name:'login',
      meta:{title: '登录'},
      component:()=>import('@/views/Login.vue')
    },
    {
      path:'/register',
      name:'register',
      meta:{title: '注册'},
      component:()=>import('@/views/Register.vue')
    },
    {
      path:'/404',
      name:'NotFound',
      meta:{title: '404找不到页面'},
      component:()=>import('@/views/404.vue')
    },
    {
      path: '/:pathMatch(.*)',  //匹配所有路由
      redirect:'/404'
    }

  ],
})

//表示跳转之前的操作
router.beforeEach((to,from,next)=>{
  document.title = to.meta.title
  next()    //必须调用这个函数才能跳转
})

export default router
