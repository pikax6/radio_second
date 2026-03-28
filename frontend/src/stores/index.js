import { defineStore } from 'pinia'

export const useGlobalStore = defineStore('global', {
  state: () => ({
    // 版本信息
    version: {
      current: '选项一',
      options: ['选项一', '选项二', '选项三']
    },
    // 区域信息
    region: {
      current: '选项一',
      options: ['选项一', '选项二', '选项三']
    },
    // 用户信息
    user: {
      name: '用户名',
      options: ['个人中心', '设置', '退出登录']
    }
  }),
  actions: {
    setVersion(version) {
      this.version.current = version
    },
    setRegion(region) {
      this.region.current = region
    },
    setUser(user) {
      this.user.name = user
    }
  }
})