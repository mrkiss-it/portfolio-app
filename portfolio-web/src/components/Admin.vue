<template>
  <div class="w-100 row m-0 p-0 vh-100">
    <div class="col-2 bg-secondary p-0 text-center text-white">
      <h2 class="text-lg font-bold mb-2 p-3 border-bottom">ADMIN</h2>
      <div>
        <LeftMenu v-for="node in menuTree" :key="node.id" :node="node" />
      </div>
    </div>
    <div class="col-10 p-0">
      <div>
        <TopMenu :userInfo="userInfo" />
      </div>
      <div class="container-fluid">
        <h1>Content here!</h1>
      </div>
    </div>
  </div>
</template>

<script setup>
import LeftMenu from "./LeftMenu.vue";
import TopMenu from "./TopMenu.vue";
  
const props = defineProps({
  menuTree: {
    type: Array,
    required: true
  },
  userInfo: {
    type: Object,
    required: true
  }
});
</script>
