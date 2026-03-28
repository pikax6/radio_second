<template>
  <div class="breadcrumb-container">
    <el-breadcrumb separator="/">
      <el-breadcrumb-item
        v-for="(item, index) in breadcrumbList"
        :key="index"
        :to="item.path"
      >
        {{ item.title }}
      </el-breadcrumb-item>
    </el-breadcrumb>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { useRoute } from 'vue-router'

// Props接口设计
const props = defineProps({
  // 自定义面包屑数据，如果不提供则从路由自动生成
  breadcrumbList: {
    type: Array,
    default: () => []
  },
  // 自定义样式类
  customClass: {
    type: String,
    default: ''
  }
})

const route = useRoute()

// 从路由自动生成面包屑
const autoBreadcrumbList = computed(() => {
  const matched = route.matched
  return matched.map(item => ({
    title: item.meta.title || '页面',
    path: item.path
  }))
})

// 最终使用的面包屑数据
const breadcrumbList = computed(() => {
  return props.breadcrumbList.length > 0 ? props.breadcrumbList : autoBreadcrumbList.value
})
</script>

<style scoped>
.breadcrumb-container {
  padding: 15px 20px;
  background-color: #f9f9f9;
  border-bottom: 1px solid #e0e0e0;
}

:deep(.el-breadcrumb) {
  font-size: 14px;
}

:deep(.el-breadcrumb__item:last-child .el-breadcrumb__inner) {
  color: #1976d2;
  font-weight: bold;
}
</style>