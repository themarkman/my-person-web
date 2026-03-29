<template>
  <div class="stock-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>📈 我的收藏</span>
          <el-button type="primary" @click="showAddDialog = true">+ 添加股票</el-button>
        </div>
      </template>
      
      <div v-if="stocks.length === 0" style="text-align: center; padding: 40px;">
        <el-empty description="暂无收藏股票，点击上方添加" />
      </div>
      
      <div v-else class="stock-grid">
        <el-card 
          v-for="stock in stocks" 
          :key="stock.id" 
          class="stock-card"
          shadow="hover"
          @click="goToDetail(stock.id)"
        >
          <div class="stock-info">
            <div class="stock-name">{{ stock.name }}</div>
            <div class="stock-code">{{ stock.market }}{{ stock.code }}</div>
          </div>
          <div class="stock-actions">
            <el-button type="danger" size="small" link @click.stop="deleteStock(stock.id)">删除</el-button>
          </div>
        </el-card>
      </div>
    </el-card>

    <!-- 添加股票对话框 -->
    <el-dialog v-model="showAddDialog" title="添加股票" width="400px">
      <el-form :model="newStock" label-width="80px">
        <el-form-item label="股票代码">
          <el-input v-model="newStock.code" placeholder="如：600519" />
        </el-form-item>
        <el-form-item label="股票名称">
          <el-input v-model="newStock.name" placeholder="如：贵州茅台" />
        </el-form-item>
        <el-form-item label="市场">
          <el-select v-model="newStock.market" placeholder="选择市场">
            <el-option label="上海" value="SH" />
            <el-option label="深圳" value="SZ" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="addStock">添加</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStocks, createStock, deleteStock as deleteStockApi } from '../api/stock'

const router = useRouter()
const stocks = ref([])
const showAddDialog = ref(false)
const newStock = ref({
  code: '',
  name: '',
  market: 'SH'
})

const loadStocks = async () => {
  try {
    const res = await getStocks()
    stocks.value = res.data
  } catch (e) {
    ElMessage.error('加载股票列表失败')
  }
}

const goToDetail = (id) => {
  router.push(`/stock/${id}`)
}

const addStock = async () => {
  if (!newStock.value.code.trim() || !newStock.value.name.trim()) {
    ElMessage.warning('请填写完整信息')
    return
  }
  try {
    await createStock(newStock.value)
    ElMessage.success('添加成功')
    showAddDialog.value = false
    newStock.value = { code: '', name: '', market: 'SH' }
    loadStocks()
  } catch (e) {
    ElMessage.error('添加失败')
  }
}

const deleteStock = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这只股票吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteStockApi(id)
    ElMessage.success('删除成功')
    loadStocks()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

onMounted(() => {
  loadStocks()
})
</script>

<style scoped>
.stock-list {
  max-width: 1000px;
  margin: 0 auto;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.stock-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 16px;
}
.stock-card {
  cursor: pointer;
}
.stock-info {
  flex: 1;
}
.stock-name {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}
.stock-code {
  font-size: 14px;
  color: #909399;
}
.stock-actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 12px;
}
</style>
