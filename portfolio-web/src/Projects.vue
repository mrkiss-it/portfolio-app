<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const projects = ref([])

onMounted(async () => {
  const res = await axios.get('http://localhost:8080/api/projects')
  projects.value = res.data
})
</script>

<template>
  <section class="p-4">
    <h1 class="text-2xl font-bold mb-4">My Projects</h1>
    <ul>
      <li v-for="p in projects" :key="p.id">
        <a :href="p.link" target="_blank" class="text-blue-500">{{ p.name }}</a>
        <p>{{ p.description }}</p>
      </li>
    </ul>
  </section>
</template>
