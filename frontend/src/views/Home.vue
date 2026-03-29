<template>
  <div class="home">
    <!-- 导航菜单 -->
    <el-card class="nav-card" shadow="hover">
      <el-radio-group v-model="currentModule" size="large">
        <el-radio-button @click="$router.push('/')">📄 个人文档</el-radio-button>
        <el-radio-button @click="$router.push('/stocks')">📈 股票分析</el-radio-button>
      </el-radio-group>
    </el-card>

    <el-card class="video-card" shadow="hover">
      <div style="display: flex; align-items: center; gap: 16px; margin-bottom: 16px;">
        <h2 style="margin: 0;">🎬 趣味视频</h2>
        <el-button type="warning" @click="showVideo = !showVideo">
          {{ showVideo ? '隐藏视频' : '播放小猪发飙视频' }}
        </el-button>
      </div>
      <video v-if="showVideo" controls width="100%" style="border-radius: 8px;">
        <source src="/angry_pig.mp4" type="video/mp4">
        您的浏览器不支持视频播放
      </video>
    </el-card>
    <el-card v-for="doc in documents" :key="doc.id" class="doc-card" shadow="hover">
      <div class="doc-header">
        <div style="display: flex; align-items: center; gap: 10px;">
          <h2 class="doc-title" @click="goToDetail(doc.id)">{{ doc.title }}</h2>
          <span v-if="doc.audioData" class="audio-badge" title="包含录音">🎙️</span>
        </div>
        <div class="doc-actions">
          <el-button type="primary" link @click="goToEdit(doc.id)">编辑</el-button>
          <el-button type="danger" link @click="deleteDoc(doc.id)">删除</el-button>
        </div>
      </div>
      <p class="doc-summary">{{ doc.summary || '暂无摘要' }}</p>
      <div class="doc-meta">
        <span>创建时间: {{ formatTime(doc.createTime) }}</span>
        <span>更新时间: {{ formatTime(doc.updateTime) }}</span>
      </div>
    </el-card>
    <el-empty v-if="documents.length === 0" description="暂无文档，点击右上角新建文档开始创作"></el-empty>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDocuments, deleteDocument } from '../api'

const router = useRouter()
const documents = ref([])
const showVideo = ref(false)
const currentModule = ref('doc')

const loadDocuments = async () => {
  try {
    const res = await getDocuments()
    documents.value = res.data.sort((a, b) => new Date(b.updateTime) - new Date(a.updateTime))
  } catch (e) {
    ElMessage.error('加载文档列表失败')
  }
}

const goToDetail = (id) => {
  router.push(`/document/${id}`)
}

const goToEdit = (id) => {
  router.push(`/edit/${id}`)
}

const deleteDoc = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这篇文档吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteDocument(id)
    ElMessage.success('删除成功')
    loadDocuments()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const formatTime = (time) => {
  return new Date(time).toLocaleString('zh-CN')
}

onMounted(() => {
  loadDocuments()
})
</script>

<style scoped>
.nav-card {
  margin-bottom: 24px;
  text-align: center;
}
.video-card {
  margin-bottom: 24px;
  background: linear-gradient(135deg, #fdfbfb 0%, #ebedee 100%);
}
.doc-card {
  margin-bottom: 16px;
  cursor: pointer;
  transition: all 0.3s;
}
.doc-card:hover {
  transform: translateY(-2px);
}
.doc-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
.doc-title {
  font-size: 20px;
  color: #303133;
  margin: 0;
}
.doc-title:hover {
  color: #409eff;
}
.doc-summary {
  color: #606266;
  line-height: 1.6;
  margin-bottom: 12px;
}
.doc-meta {
  display: flex;
  gap: 24px;
  font-size: 14px;
  color: #909399;
}
.audio-badge {
  font-size: 18px;
  cursor: pointer;
}
</style>
