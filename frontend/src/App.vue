<script setup>
</script>

<template>
  <router-view />
</template>

<style>
/* 隐藏滚动条（兼容主流浏览器） */
::-webkit-scrollbar {
  display: none; /* Chrome/Safari/Edge */
}

html {
  -ms-overflow-style: none;  /* IE 10+ */
  scrollbar-width: none;     /* Firefox */
}

</style>