<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const health = ref('正在请求后端...')

onMounted(async () => {
  const res = await axios.get('/api/health')
  health.value = JSON.stringify(res.data)
})
</script>

<template>
  <div>
    <h1>InsightForge AI</h1>
    <p>{{ health }}</p>
  </div>
</template>