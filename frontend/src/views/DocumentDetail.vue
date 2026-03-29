<template>
  <div class="detail-page">
    <el-card class="doc-card">
      <template #header>
        <div class="doc-header">
          <h1>{{ document.title }}</h1>
          <el-button type="primary" @click="$router.push(`/edit/${document.id}`)">编辑</el-button>
        </div>
      </template>
      <div class="doc-meta">
        <span>创建时间: {{ formatTime(document.createTime) }}</span>
        <span>更新时间: {{ formatTime(document.updateTime) }}</span>
      </div>
      
      <div v-if="document.audioData" class="audio-section">
        <h3>📢 录音</h3>
        <audio :src="document.audioData" controls style="width: 100%; margin: 10px 0;" />
      </div>
      
      <div v-if="document.audioTranscript" class="transcript-section">
        <h3>📝 语音转文字</h3>
        <div class="transcript-content">{{ document.audioTranscript }}</div>
      </div>
      
      <div class="doc-content markdown-body" v-html="renderMarkdown(document.content)"></div>
    </el-card>

    <el-card class="comment-card">
      <template #header>
        <span>留言评论 ({{ comments.length }})</span>
      </template>
      <el-form label-width="80px" @submit.prevent="submitComment">
        <el-form-item label="昵称">
          <el-input v-model="commentForm.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="commentForm.email" placeholder="选填，用于回复通知" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="commentForm.content" type="textarea" :rows="3" placeholder="请输入评论内容" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitComment">提交评论</el-button>
        </el-form-item>
      </el-form>

      <div class="comment-list">
        <div class="comment-item" v-for="comment in comments" :key="comment.id">
          <div class="comment-header">
            <strong>{{ comment.nickname }}</strong>
            <span class="comment-time">{{ formatTime(comment.createTime) }}</span>
          </div>
          <div class="comment-content">{{ comment.content }}</div>
        </div>
        <el-empty v-if="comments.length === 0" description="暂无评论，快来抢沙发吧"></el-empty>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { marked } from 'marked'
import { getDocument, getComments, addComment } from '../api'

const route = useRoute()
const router = useRouter()
const id = route.params.id

const document = ref({})
const comments = ref([])
const commentForm = ref({
  documentId: id,
  nickname: '',
  email: '',
  content: ''
})

const loadDocument = async () => {
  try {
    const res = await getDocument(id)
    document.value = res.data
  } catch (e) {
    ElMessage.error('加载文档失败')
    router.push('/')
  }
}

const loadComments = async () => {
  try {
    const res = await getComments(id)
    comments.value = res.data
  } catch (e) {
    ElMessage.error('加载评论失败')
  }
}

const submitComment = async () => {
  if (!commentForm.value.nickname.trim()) {
    ElMessage.warning('请输入昵称')
    return
  }
  if (!commentForm.value.content.trim()) {
    ElMessage.warning('请输入评论内容')
    return
  }
  try {
    await addComment(commentForm.value)
    ElMessage.success('评论成功')
    commentForm.value.content = ''
    loadComments()
  } catch (e) {
    ElMessage.error('评论失败')
  }
}

const renderMarkdown = (content) => {
  return marked.parse(content || '')
}

const formatTime = (time) => {
  return new Date(time).toLocaleString('zh-CN')
}

onMounted(() => {
  loadDocument()
  loadComments()
})
</script>

<style scoped>
.detail-page {
  max-width: 1000px;
  margin: 0 auto;
}
.doc-card {
  margin-bottom: 20px;
}
.doc-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.doc-header h1 {
  margin: 0;
  font-size: 28px;
  color: #303133;
}
.doc-meta {
  display: flex;
  gap: 24px;
  font-size: 14px;
  color: #909399;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #ebeef5;
}
.audio-section {
  margin-bottom: 20px;
  padding: 16px;
  background-color: #f5f7fa;
  border-radius: 8px;
}
.audio-section h3 {
  margin: 0 0 10px 0;
  font-size: 16px;
  color: #303133;
}
.transcript-section {
  margin-bottom: 20px;
  padding: 16px;
  background-color: #ecf5ff;
  border-radius: 8px;
}
.transcript-section h3 {
  margin: 0 0 10px 0;
  font-size: 16px;
  color: #409eff;
}
.transcript-content {
  color: #303133;
  line-height: 1.8;
  font-size: 15px;
  white-space: pre-wrap;
}
.doc-content {
  line-height: 1.8;
  color: #303133;
  font-size: 16px;
}
.doc-content :deep(h1) {
  font-size: 24px;
  margin: 24px 0 16px;
  padding-bottom: 8px;
  border-bottom: 1px solid #e5e7eb;
}
.doc-content :deep(h2) {
  font-size: 20px;
  margin: 20px 0 12px;
}
.doc-content :deep(h3) {
  font-size: 18px;
  margin: 16px 0 10px;
}
.doc-content :deep(p) {
  margin: 12px 0;
}
.doc-content :deep(ul), .doc-content :deep(ol) {
  padding-left: 24px;
  margin: 12px 0;
}
.doc-content :deep(li) {
  margin: 6px 0;
}
.doc-content :deep(code) {
  background-color: #f3f4f6;
  padding: 2px 6px;
  border-radius: 4px;
  font-family: 'Consolas', 'Monaco', monospace;
}
.doc-content :deep(pre) {
  background-color: #f3f4f6;
  padding: 16px;
  border-radius: 8px;
  overflow-x: auto;
  margin: 16px 0;
}
.doc-content :deep(pre code) {
  padding: 0;
  background: none;
}
.doc-content :deep(a) {
  color: #409eff;
  text-decoration: none;
}
.doc-content :deep(a:hover) {
  text-decoration: underline;
}
.doc-content :deep(blockquote) {
  border-left: 4px solid #409eff;
  padding-left: 16px;
  margin: 16px 0;
  color: #606266;
  background-color: #ecf5ff;
  padding: 12px 16px;
  border-radius: 4px;
}
.comment-card {
  margin-bottom: 20px;
}
.comment-item {
  padding: 16px 0;
  border-bottom: 1px solid #f0f2f5;
}
.comment-item:last-child {
  border-bottom: none;
}
.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.comment-time {
  font-size: 14px;
  color: #909399;
}
.comment-content {
  color: #303133;
  line-height: 1.6;
}
</style>
