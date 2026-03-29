<template>
  <div class="edit-page">
    <el-card>
      <template #header>
        <div class="card-header">
          <div style="display: flex; align-items: center; gap: 12px;">
            <el-button @click="goBack">← 返回列表</el-button>
            <span>{{ id ? '编辑文档' : '新建文档' }}</span>
          </div>
          <el-button type="primary" @click="saveDoc">保存</el-button>
        </div>
      </template>
      <el-form label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="form.title" placeholder="请输入文档标题" />
        </el-form-item>
        <el-form-item label="摘要">
          <el-input v-model="form.summary" type="textarea" :rows="2" placeholder="请输入文档摘要" />
        </el-form-item>
        <el-form-item label="录音">
          <div class="audio-section">
            <el-button 
              :type="isRecording ? 'danger' : 'primary'"
              @mousedown="startRecording" 
              @mouseup="stopRecording"
              @mouseleave="stopRecording"
              @touchstart="startRecording"
              @touchend="stopRecording"
            >
              {{ isRecording ? '松开停止' : '按住录音' }}
            </el-button>
            <span v-if="isRecording" style="color: #f56c6c; margin-left: 10px;">🔴 正在录音{{ isRecognizing ? '，识别中...' : '' }}</span>
            
            <div v-if="form.audioData" class="audio-player">
              <audio :src="form.audioData" controls />
              <el-button type="danger" size="small" @click="deleteAudio">删除录音</el-button>
            </div>
            
            <div v-if="form.audioTranscript" class="transcript-section">
              <div style="font-weight: bold; margin-bottom: 8px;">语音转文字：</div>
              <el-input 
                v-model="form.audioTranscript" 
                type="textarea" 
                :rows="4" 
                placeholder="识别到的文字会显示在这里，可以手动编辑"
              />
            </div>
          </div>
        </el-form-item>
        <el-form-item label="内容">
          <Editor v-model="form.content" />
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getDocument, createDocument, updateDocument } from '../api'
import Editor from '../components/Editor.vue'

const route = useRoute()
const router = useRouter()
const id = route.params.id

const form = ref({
  title: '',
  summary: '',
  content: '',
  audioData: '',
  audioTranscript: '' // 存储语音识别的文字
})

const isRecording = ref(false)
const isRecognizing = ref(false)
let mediaRecorder = null
let audioChunks = []
let recognition = null

const loadDocument = async () => {
  if (!id) return
  try {
    const res = await getDocument(id)
    form.value = res.data
  } catch (e) {
    ElMessage.error('加载文档失败')
    router.push('/')
  }
}

const startRecording = async () => {
  try {
    const stream = await navigator.mediaDevices.getUserMedia({ audio: true })
    mediaRecorder = new MediaRecorder(stream)
    audioChunks = []
    
    mediaRecorder.ondataavailable = (event) => {
      audioChunks.push(event.data)
    }
    
    mediaRecorder.onstop = () => {
      const audioBlob = new Blob(audioChunks, { type: 'audio/webm' })
      const reader = new FileReader()
      reader.onload = (e) => {
        form.value.audioData = e.target.result
      }
      reader.readAsDataURL(audioBlob)
      
      stream.getTracks().forEach(track => track.stop())
    }
    
    // 启动语音识别
    startSpeechRecognition()
    
    mediaRecorder.start()
    isRecording.value = true
  } catch (e) {
    ElMessage.error('无法访问麦克风，请检查权限设置')
    console.error(e)
  }
}

const startSpeechRecognition = () => {
  if (!('webkitSpeechRecognition' in window) && !('SpeechRecognition' in window)) {
    ElMessage.warning('您的浏览器不支持语音识别功能')
    return
  }
  
  const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition
  recognition = new SpeechRecognition()
  recognition.continuous = true
  recognition.interimResults = true
  recognition.lang = 'zh-CN' // 中文识别
  
  let finalTranscript = ''
  
  recognition.onstart = () => {
    isRecognizing.value = true
  }
  
  recognition.onresult = (event) => {
    let interimTranscript = ''
    for (let i = event.resultIndex; i < event.results.length; i++) {
      if (event.results[i].isFinal) {
        finalTranscript += event.results[i][0].transcript
      } else {
        interimTranscript += event.results[i][0].transcript
      }
    }
    form.value.audioTranscript = finalTranscript + interimTranscript
  }
  
  recognition.onerror = (event) => {
    console.error('Speech recognition error:', event.error)
    if (event.error !== 'no-speech') {
      ElMessage.error('语音识别出错: ' + event.error)
    }
  }
  
  recognition.onend = () => {
    isRecognizing.value = false
  }
  
  recognition.start()
}

const stopRecording = () => {
  if (mediaRecorder && isRecording.value) {
    mediaRecorder.stop()
    isRecording.value = false
  }
  if (recognition) {
    recognition.stop()
  }
}

const deleteAudio = () => {
  form.value.audioData = ''
}

const goBack = () => {
  router.push('/')
}

const saveDoc = async () => {
  if (!form.value.title.trim()) {
    ElMessage.warning('请输入标题')
    return
  }
  if (!form.value.content.trim()) {
    ElMessage.warning('请输入内容')
    return
  }
  try {
    if (id) {
      await updateDocument(id, form.value)
      ElMessage.success('更新成功')
    } else {
      const res = await createDocument(form.value)
      ElMessage.success('创建成功')
      router.push(`/document/${res.data.id}`)
      return
    }
    router.push('/')
  } catch (e) {
    ElMessage.error('保存失败')
  }
}

onMounted(() => {
  loadDocument()
})
</script>

<style scoped>
.edit-page {
  max-width: 1000px;
  margin: 0 auto;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.audio-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.audio-player {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-top: 10px;
}
.transcript-section {
  margin-top: 16px;
  width: 100%;
}
</style>
