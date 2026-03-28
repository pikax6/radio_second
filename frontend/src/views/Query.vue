<template>
  <div class="query">
    <h2>查询检索</h2>
    
    <!-- 查询表单 -->
    <el-card class="query-form-card">
      <template #header>
        <div class="card-header">
          <span>查询检索频率频段</span>
        </div>
      </template>
      
      <!-- 区域选择 -->
      <div class="region-selector">
        <el-tag
          v-for="region in regions"
          :key="region"
          :type="selectedRegions.includes(region) ? 'primary' : ''"
          closable
          @close="toggleRegion(region)"
          @click="toggleRegion(region)"
        >
          {{ region }}
        </el-tag>
      </div>
      
      <!-- 频段查询 -->
      <div class="form-section">
        <h3> 频段查询 </h3>
        <div class="frequency-inputs">
          <el-form :inline="true" :model="frequencyForm">
            <el-form-item label="起始频率">
              <el-input v-model="frequencyForm.from" placeholder="0"></el-input>
              <el-select v-model="frequencyForm.fromUnit" size="small" class="unit-select">
                <el-option label="kHz" value="kHz"></el-option>
                <el-option label="MHz" value="MHz"></el-option>
                <el-option label="GHz" value="GHz"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="终止频率">
              <el-input v-model="frequencyForm.to" placeholder="0"></el-input>
              <el-select v-model="frequencyForm.toUnit" size="small" class="unit-select">
                <el-option label="kHz" value="kHz"></el-option>
                <el-option label="MHz" value="MHz"></el-option>
                <el-option label="GHz" value="GHz"></el-option>
              </el-select>
            </el-form-item>
          </el-form>
        </div>
        <div class="frequency-range">
          {{ frequencyForm.from }} {{ frequencyForm.fromUnit }} - {{ frequencyForm.to }} {{ frequencyForm.toUnit }}
        </div>
        
        <!-- 频段合并选项 -->
        <div class="merge-options">
          <el-checkbox v-model="mergeOptions.autoMerge">自动合并重叠波段</el-checkbox>
          <div class="merge-type" v-if="mergeOptions.autoMerge">
            <el-radio-group v-model="mergeOptions.mergeType">
              <el-radio label="union">扩大到频段并集</el-radio>
              <el-radio label="intersection">缩小到频段交集</el-radio>
            </el-radio-group>
          </div>
        </div>
      </div>
      
      <!-- 无线电通信服务 -->
      <div class="form-section">
        <h3> 无线电通信服务 </h3>
        <div class="service-options">
          <el-radio-group v-model="serviceOptions.matchType">
            <el-radio label="any">选择以下任意一项</el-radio>
            <el-radio label="all">选择以下所有项</el-radio>
          </el-radio-group>
        </div>
        
        <!-- 主要服务 -->
        <div class="service-list">
          <h4>主要服务</h4>
          <el-select
            v-model="selectedPrimaryServices"
            multiple
            filterable
            allow-create
            default-first-option
            placeholder="选择主要服务"
            class="service-select"
          >
            <el-option
              v-for="service in primaryServices"
              :key="service"
              :label="service"
              :value="service"
            ></el-option>
          </el-select>
        </div>
        
        <!-- 次要服务 -->
        <div class="service-list">
          <h4>次要服务</h4>
          <el-select
            v-model="selectedSecondaryServices"
            multiple
            filterable
            allow-create
            default-first-option
            placeholder="选择次要服务"
            class="service-select"
          >
            <el-option
              v-for="service in secondaryServices"
              :key="service"
              :label="service"
              :value="service"
            ></el-option>
          </el-select>
        </div>
        
        <!-- 深度搜索选项 -->
        <div class="deep-search-options">
          <el-checkbox v-model="searchOptions.deepUpward">在无线电通信服务上应用深度智能向上搜索</el-checkbox>
          <el-checkbox v-model="searchOptions.deepDownward">在无线电通信服务上应用深度智能向下搜索</el-checkbox>
        </div>
      </div>
      
      <!-- 脚注引用 -->
      <div class="form-section">
        <h3> 脚注引用 </h3>
        <el-select
          v-model="selectedFootnotes"
          multiple
          filterable
          allow-create
          default-first-option
          placeholder="选择脚注"
          class="footnote-select"
        >
          <el-option
            v-for="footnote in footnotes"
            :key="footnote"
            :label="footnote"
            :value="footnote"
          ></el-option>
        </el-select>
      </div>
      
      <!-- 操作按钮 -->
      <div class="form-actions">
        <el-button type="primary" @click="search">搜索</el-button>
        <el-button @click="saveQuery">保存查询...</el-button>
        <el-button @click="openQuery">打开查询...</el-button>
        <el-button @click="reset">重置</el-button>
        <el-button @click="cancel">取消</el-button>
      </div>
    </el-card>
    
    <!-- 查询结果弹窗 -->
    <el-dialog
      v-model="resultDialogVisible"
      title="查询结果"
      width="80%"
      :close-on-click-modal="false"
    >
      <div class="result-header">
        <div class="result-regions">
          <el-tag
            v-for="region in selectedRegions"
            :key="region"
            closable
            @close="removeRegionFromResult(region)"
          >
            {{ region }}
          </el-tag>
        </div>
        <div class="result-pagination">
          <span>页</span>
          <el-pagination
            :current-page="currentPage"
            :page-size="pageSize"
            :page-sizes="[10, 20, 50, 100]"
            layout="prev, pager, next, sizes"
            :total="totalResults"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          ></el-pagination>
        </div>
      </div>
      
      <div class="result-content">
        <el-table :data="filteredResults" style="width: 100%">
          <el-table-column
            v-for="region in selectedRegions"
            :key="region"
            :label="region"
            min-width="300"
          >
            <template #default="{ row }">
              <div class="region-result">
                <div class="table-name" v-if="Boolean(row[region]?.table)">
                  表格: {{ row[region].table }}
                </div>
                <div class="services" v-if="Boolean(row[region]?.services)">
                  <div
                    v-for="service in row[region].services"
                    :key="service"
                  >
                    {{ service }}
                  </div>
                </div>
                <div class="footnotes" v-if="Boolean(row[region]?.footnotes)">
                  <el-link
                    v-for="footnote in row[region].footnotes"
                    :key="footnote"
                    type="primary"
                    @click="showFootnoteDetail(footnote)"
                  >
                    {{ footnote }}
                  </el-link>
                </div>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="resultDialogVisible = false">关闭</el-button>
          <el-button type="primary" @click="exportReport">导出报告</el-button>
        </span>
      </template>
    </el-dialog>
    
    <!-- 脚注详情弹窗 -->
    <el-dialog
      v-model="footnoteDialogVisible"
      :title="`脚注: ${currentFootnote}`"
      width="60%"
    >
      <div class="footnote-detail">
        {{ footnoteDetails[currentFootnote] || '无可用详情' }}
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="footnoteDialogVisible = false">关闭</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

// 区域选项
const regions = ['Region 1', 'Region 2', 'Region 3']
const selectedRegions = ref(['Region 1', 'Region 2', 'Region 3'])

// 频段表单
const frequencyForm = ref({
  from: '13.23',
  fromUnit: 'GHz',
  to: '28',
  toUnit: 'GHz'
})

// 频段合并选项
const mergeOptions = ref({
  autoMerge: true,
  mergeType: 'union'
})

// 服务选项
const serviceOptions = ref({
  matchType: 'any'
})

// 主要服务列表
const primaryServices = ref([
  'AERONAUTICAL MOBILE (OR)',
  'AERONAUTICAL MOBILE (R)',
  'AERONAUTICAL MOBILE-SATELLITE (R)',
  'AERONAUTICAL RADIONAVIGATION',
  'AMATEUR',
  'AMATEUR-SATELLITE'
])

// 次要服务列表
const secondaryServices = ref([
  'Aeronautical mobile',
  'Aeronautical mobile (OR)',
  'Aeronautical radionavigation',
  'Amateur',
  'Amateur-satellite',
  'Amateur-satellite (space-to-Earth)',
  'Earth exploration-satellite'
])

// 选中的主要服务
const selectedPrimaryServices = ref([])

// 选中的次要服务
const selectedSecondaryServices = ref([])

// 搜索选项
const searchOptions = ref({
  deepUpward: false,
  deepDownward: false
})

// 脚注列表
const footnotes = ref([
  '5.53',
  '5.54',
  '5.54A',
  '5.54B',
  '5.54C'
])

// 选中的脚注
const selectedFootnotes = ref([])

// 结果弹窗
const resultDialogVisible = ref(false)

// 脚注详情弹窗
const footnoteDialogVisible = ref(false)
const currentFootnote = ref('')

// 分页
const currentPage = ref(1)
const pageSize = ref(10)
const totalResults = ref(50)

// 模拟脚注详情
const footnoteDetails = ref({
  '5.53': '脚注 5.53: 这是用于测试目的的示例脚注详情。',
  '5.54': '脚注 5.54: 这是另一个用于测试目的的示例脚注详情。',
  '5.54A': '脚注 5.54A: 这是用于测试目的的示例脚注详情。',
  '5.54B': '脚注 5.54B: 这是另一个用于测试目的的示例脚注详情。',
  '5.54C': '脚注 5.54C: 这是用于测试目的的示例脚注详情。'
})

// 模拟查询结果数据
const generateMockResults = () => {
  const results = []
  for (let i = 0; i < 50; i++) {
    const result = {}
    selectedRegions.value.forEach(region => {
      result[region] = {
        table: `${39.43 + i * 0.1} MHz`,
        services: ['FIXED', 'MOBILE', 'Radiolocation'],
        footnotes: ['5.132A', '5.159']
      }
    })
    results.push(result)
  }
  return results
}

// 模拟结果数据
const mockResults = ref(generateMockResults())

// 过滤后的结果
const filteredResults = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return mockResults.value.slice(start, end)
})

// 切换区域选择
const toggleRegion = (region) => {
  const index = selectedRegions.value.indexOf(region)
  if (index > -1) {
    selectedRegions.value.splice(index, 1)
  } else {
    selectedRegions.value.push(region)
  }
}

// 从结果中移除区域
const removeRegionFromResult = (region) => {
  const index = selectedRegions.value.indexOf(region)
  if (index > -1) {
    selectedRegions.value.splice(index, 1)
  }
}

// 搜索
const search = () => {
  // 这里可以添加实际的搜索逻辑
  resultDialogVisible.value = true
}

// 保存查询
const saveQuery = () => {
  // 这里可以添加保存查询的逻辑
  alert('保存查询功能将在后续实现')
}

// 打开查询
const openQuery = () => {
  // 这里可以添加打开查询的逻辑
  alert('打开查询功能将在后续实现')
}

// 重置
const reset = () => {
  // 重置表单
  frequencyForm.value = {
    from: '13.23',
    fromUnit: 'GHz',
    to: '28',
    toUnit: 'GHz'
  }
  mergeOptions.value = {
    autoMerge: true,
    mergeType: 'union'
  }
  serviceOptions.value = {
    matchType: 'any'
  }
  selectedPrimaryServices.value = []
  selectedSecondaryServices.value = []
  searchOptions.value = {
    deepUpward: false,
    deepDownward: false
  }
  selectedFootnotes.value = []
}

// 取消
const cancel = () => {
  // 这里可以添加取消的逻辑
  reset()
}

// 显示脚注详情
const showFootnoteDetail = (footnote) => {
  currentFootnote.value = footnote
  footnoteDialogVisible.value = true
}

// 导出报告
const exportReport = () => {
  // 这里可以添加导出报告的逻辑
  alert('导出报告功能将在后续实现')
}

// 分页处理
const handleSizeChange = (size) => {
  pageSize.value = size
}

const handleCurrentChange = (current) => {
  currentPage.value = current
}
</script>

<style scoped>
.query {
  padding: 20px;
}

.query-form-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.region-selector {
  margin-bottom: 20px;
}

.form-section {
  margin-bottom: 20px;
  padding: 15px;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
}

.form-section h3 {
  margin-top: 0;
  margin-bottom: 15px;
  font-size: 16px;
  font-weight: bold;
}

.frequency-inputs {
  margin-bottom: 10px;
}

.unit-select {
  width: 80px;
  margin-left: 10px;
}

.frequency-range {
  margin-bottom: 15px;
  padding: 10px;
  background-color: #f9f9f9;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
}

.merge-options {
  margin-top: 10px;
}

.merge-type {
  margin-left: 20px;
  margin-top: 10px;
}

.service-options {
  margin-bottom: 15px;
}

.service-list {
  margin-bottom: 15px;
}

.service-list h4 {
  margin-top: 0;
  margin-bottom: 10px;
  font-size: 14px;
  font-weight: bold;
}

.service-select {
  width: 100%;
}

.deep-search-options {
  margin-top: 10px;
}

.footnote-select {
  width: 100%;
}

.form-actions {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.result-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.result-regions {
  display: flex;
  gap: 10px;
}

.result-content {
  max-height: 500px;
  overflow-y: auto;
}

.region-result {
  padding: 10px;
}

.table-name {
  font-weight: bold;
  color: #1976d2;
  margin-bottom: 5px;
}

.services {
  margin-bottom: 5px;
}

.footnotes {
  margin-top: 5px;
}

.footnotes .el-link {
  margin-right: 10px;
}

.footnote-detail {
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 4px;
}
</style>