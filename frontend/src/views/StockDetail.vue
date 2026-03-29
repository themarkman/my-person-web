<template>
  <div class="stock-detail">
    <el-card>
      <template #header>
        <div class="card-header">
          <el-button @click="$router.push('/stocks')">← 返回列表</el-button>
          <span>{{ stock?.name }} ({{ stock?.market }}{{ stock?.code }})</span>
          <span></span>
        </div>
      </template>

      <!-- 30天股价趋势 -->
      <el-card class="section-card">
        <template #header>
          <span>📊 最近30天股价趋势</span>
        </template>
        <div v-if="prices.length === 0" style="text-align: center; padding: 40px;">
          <el-empty description="暂无价格数据" />
        </div>
        <div v-else class="price-chart">
          <div class="price-list">
            <div 
              v-for="price in prices" 
              :key="price.id" 
              class="price-item"
              :class="{ 'up': price.changePercent > 0, 'down': price.changePercent < 0 }"
            >
              <div class="price-date">{{ formatDate(price.date) }}</div>
              <div class="price-info">
                <span class="price-close">{{ price.closePrice?.toFixed(2) }}</span>
                <span class="price-change">
                  {{ price.changePercent > 0 ? '+' : '' }}{{ price.changePercent?.toFixed(2) }}%
                </span>
              </div>
            </div>
          </div>
        </div>
      </el-card>

      <!-- 每日涨跌分析 -->
      <el-card class="section-card">
        <template #header>
          <span>📝 每日涨跌分析</span>
        </template>
        <div v-if="analyses.length === 0" style="text-align: center; padding: 40px;">
          <el-empty description="暂无分析数据" />
        </div>
        <div v-else class="analysis-list">
          <div v-for="analysis in analyses" :key="analysis.id" class="analysis-item">
            <div class="analysis-date">{{ formatDate(analysis.date) }}</div>
            <div class="analysis-title" v-if="analysis.title">{{ analysis.title }}</div>
            <div class="analysis-content" v-if="analysis.analysis">{{ analysis.analysis }}</div>
            <!-- 趋势数据显示区域 -->
            <div class="trend-data" v-if="analysis.trendData">
              <div class="trend-title">📈 趋势数据</div>
              <div class="trend-list">
                <div v-for="(item, index) in parseTrendData(analysis.trendData)" :key="index" class="trend-item">
                  <span class="trend-label">{{ item.label }}:</span>
                  <span class="trend-value">{{ item.value }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-card>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { 
  getStock, 
  getStockPricesLast30Days, 
  getStockAnalyses 
} from '../api/stock'

const route = useRoute()
const stockId = route.params.id

const stock = ref(null)
const prices = ref([])
const analyses = ref([])

const loadStock = async () => {
  try {
    const res = await getStock(stockId)
    stock.value = res.data
  } catch (e) {
    ElMessage.error('加载股票信息失败')
  }
}

const loadPrices = async () => {
  try {
    const res = await getStockPricesLast30Days(stockId)
    prices.value = res.data
  } catch (e) {
    ElMessage.error('加载价格数据失败')
  }
}

const loadAnalyses = async () => {
  try {
    const res = await getStockAnalyses(stockId)
    analyses.value = res.data
  } catch (e) {
    ElMessage.error('加载分析数据失败')
  }
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN', { 
    month: 'short', 
    day: 'numeric' 
  })
}

const parseTrendData = (trendDataStr) => {
  try {
    return JSON.parse(trendDataStr)
  } catch (e) {
    console.error('解析趋势数据失败:', e)
    return []
  }
}

onMounted(() => {
  loadStock()
  loadPrices()
  loadAnalyses()
})
</script>

<style scoped>
.stock-detail {
  max-width: 1000px;
  margin: 0 auto;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.section-card {
  margin-bottom: 20px;
}
.price-list {
  max-height: 400px;
  overflow-y: auto;
}
.price-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 16px;
  border-bottom: 1px solid #f0f0f0;
}
.price-item:last-child {
  border-bottom: none;
}
.price-item.up .price-change {
  color: #f56c6c;
}
.price-item.down .price-change {
  color: #67c23a;
}
.price-date {
  color: #909399;
  font-size: 14px;
}
.price-info {
  display: flex;
  align-items: center;
  gap: 12px;
}
.price-close {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
}
.price-change {
  font-size: 16px;
  font-weight: bold;
}
.analysis-list {
  max-height: 500px;
  overflow-y: auto;
}
.analysis-item {
  padding: 16px;
  border-bottom: 1px solid #f0f0f0;
}
.analysis-item:last-child {
  border-bottom: none;
}
.analysis-date {
  color: #409eff;
  font-weight: bold;
  margin-bottom: 8px;
}
.analysis-title {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 12px;
}
.analysis-content {
  color: #606266;
  line-height: 1.8;
  white-space: pre-wrap;
  margin-bottom: 16px;
}
.trend-data {
  background-color: #f5f7fa;
  border-radius: 8px;
  padding: 16px;
}
.trend-title {
  font-weight: bold;
  color: #303133;
  margin-bottom: 12px;
}
.trend-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 12px;
}
.trend-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 12px;
  background-color: white;
  border-radius: 4px;
}
.trend-label {
  color: #909399;
}
.trend-value {
  font-weight: bold;
  color: #303133;
}
</style>
