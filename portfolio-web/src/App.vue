<template>
  <div class="min-h-screen bg-gray-100 p-6">
    <Admin :menuTree="menuTree" :userInfo="userInfo" v-if="!loading" />
    <div v-else class="text-gray-500">Loading menu...</div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue"
import axios from "axios"
import Admin from "./components/Admin.vue"

const userInfo = ref({})
const menuTree = ref([])
const loading = ref(true)

onMounted(async () => {
  try {
    const userId = "u123" // 👈 user login id (có thể lấy từ JWT/localStorage)
    let res = await axios.get(`http://localhost:8080/api/users/${userId}`)
    userInfo.value = res.data;
    
    res = await axios.get(`http://localhost:8080/api/menus/tree/${userId}`)
    menuTree.value = res.data
  } catch (e) {
    console.error("Error fetching menu", e)
  } finally {
    loading.value = false
  }
})
</script>
