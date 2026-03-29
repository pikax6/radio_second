import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Layout',
    component: () => import('../components/Layout/index.vue'),
    children: [
      {
        path: '',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue'),
        meta: { title: '仪表盘' }
      },
      {
        path: 'query',
        name: 'Query',
        component: () => import('../views/Query.vue'),
        meta: { title: '查询检索' }
      },
      {
        path: 'version',
        name: 'Version',
        component: () => import('../views/Version.vue'),
        meta: { title: '版本对比' }
      },
      {
        path: 'report',
        name: 'Report',
        component: () => import('../views/Report.vue'),
        meta: { title: '报告导出' }
      },
      {
        path: 'regulation',
        name: 'Regulation',
        component: () => import('../views/Regulation.vue'),
        meta: { title: '法规管理' }
      },
      {
        path: 'system',
        name: 'System',
        component: () => import('../views/System.vue'),
        meta: { title: '系统运维' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router