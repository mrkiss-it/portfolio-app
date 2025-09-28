<template>
  <div class="py-2 link rounded mx-2">
    <div class="flex items-center cursor-pointer hover:text-blue-600" @click="toggle">
      <span v-if="hasChildren">
        <span v-if="open">▼</span>
        <span v-else>▶</span>
      </span>
      <span v-else class="w-4"></span>

      <span class="">{{ node.name }}</span>
    </div>

    <div v-if="open && hasChildren" class="ml-4 border-l border-gray-300 pl-2">
      <LeftMenu
          v-for="child in node.children"
          :key="child.id"
          :node="child"
      />
    </div>
  </div>
</template>
  
<script setup>
import { ref, computed } from "vue"
import LeftMenu from "./LeftMenu.vue"

const props = defineProps({
  node: {
    type: Object,
    required: true
  }
})

const open = ref(false)
const hasChildren = computed(() => props.node.children && props.node.children.length > 0)

function toggle() {
  if (hasChildren.value) {
    open.value = !open.value
  }
}
</script>
