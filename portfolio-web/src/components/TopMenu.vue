<template>
  <div class="border-bottom border-2 px-3 pt-2" style="height: 16vh;">
      <div class="d-flex justify-content-end fw-bold">{{userInfo.username}}</div>
      <div class="d-flex justify-content-end fw-bold">{{userInfo.email}}</div>
  </div>
</template>
<script setup>
const props = defineProps({
  userInfo: {
    type: Object,
    required: true
  }
});
</script>