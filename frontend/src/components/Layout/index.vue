<template>
  <div class="layout-container">
    <!-- 顶部导航栏 -->
    <header class="layout-header">
      <div class="header-left">
        <div class="logo">
          <el-avatar :size="40" round>Logo</el-avatar>
          <span class="logo-title">LOGO TITLE</span>
        </div>
      </div>
      <div class="header-center">
        <div class="header-item">
          <span>版本</span>
          <el-select v-model="globalStore.version.current" class="ml-2" size="small" width = "150px">
            <el-option
              v-for="option in globalStore.version.options"
              :key="option"
              :label="option"
              :value="option"
            />
          </el-select>
        </div>
        <div class="header-item">
          <span>区域</span>
          <el-select v-model="globalStore.region.current" class="ml-2" size="small" width="150px">
            <el-option
              v-for="option in globalStore.region.options"
              :key="option"
              :label="option"
              :value="option"
            />
          </el-select>
        </div>
      </div>
      <div class="header-right">
        <el-dropdown>
          <span class="user-dropdown">
            {{ globalStore.user.name }}
            <el-icon class="el-icon--right"><arrow-down /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item
                v-for="option in globalStore.user.options"
                :key="option"
              >
                {{ option }}
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </header>

    <!-- 主内容区域 -->
    <div class="layout-main">
      <!-- 侧边栏 -->
      <aside class="layout-sidebar">
        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          @select="handleMenuSelect"
        >
          <el-menu-item index="/">
            <el-icon><data-board /></el-icon>
            <span>仪表盘</span>
          </el-menu-item>
          <el-menu-item index="/query">
            <el-icon><search /></el-icon>
            <span>查询检索</span>
          </el-menu-item>
          <el-menu-item index="/version">
            <el-icon><data-analysis /></el-icon>
            <span>版本对比</span>
          </el-menu-item>
          <el-menu-item index="/report">
            <el-icon><document /></el-icon>
            <span>报告导出</span>
          </el-menu-item>
          <el-menu-item index="/regulation">
            <el-icon><reading /></el-icon>
            <span>法规管理</span>
          </el-menu-item>
          <el-menu-item index="/system">
            <el-icon><setting /></el-icon>
            <span>系统运维</span>
          </el-menu-item>
        </el-menu>
      </aside>

      <!-- 内容区域 -->
      <main class="layout-content">
        <!-- 面包屑 -->
        <BreadCrumb />

        <!-- 功能区 -->
        <div class="content-body">
          <router-view />
        </div>
      </main>
    </div>

    <!-- 页脚 -->
    <footer class="layout-footer">
      <div class="footer-content">
        状态栏
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useGlobalStore } from '../../stores'
import BreadCrumb from './BreadCrumb.vue'
import { ArrowDown, DataBoard, Search, DataAnalysis, Document, Reading, Setting } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const globalStore = useGlobalStore()

const activeMenu = computed(() => {
  return route.path
})

const handleMenuSelect = (key) => {
  router.push(key)
}
</script>

<style scoped>
.layout-container {
  display: flex;
  flex-direction: column;
  height: 100vh;
  overflow: hidden;
}

.layout-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 60px;
  background-color: #1976d2;
  color: white;
  padding: 0 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header-left {
  display: flex;
  align-items: center;
}

.logo {
  display: flex;
  align-items: center;
}

.logo-title {
  margin-left: 10px;
  font-size: 18px;
  font-weight: bold;
}

.header-center {
  display: flex;
  align-items: center;
}

.header-item {
  margin-left: 20px;
  display: flex;
  align-items: center;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-dropdown {
  cursor: pointer;
  display: flex;
  align-items: center;
  color:white;
}

.layout-main {
  display: flex;
  flex: 1;
  overflow: hidden;
}

.layout-sidebar {
  width: 200px;
  background-color: #f5f5f5;
  border-right: 1px solid #e0e0e0;
  overflow-y: auto;
}

.sidebar-menu {
  height: 100%;
}

.layout-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.content-body {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}

.layout-footer {
  height: 40px;
  background-color: #1976d2;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .layout-sidebar {
    width: 60px;
  }

  .sidebar-menu span {
    display: none;
  }

  .header-center {
    display: none;
  }
}
</style>