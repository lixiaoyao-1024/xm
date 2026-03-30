<template>
  <div style="text-align: center">
    <img  :src="error"/>
<!--    <el-button type="primary" @click="router.replace('/manager/home')">-->
<!--      返回主页-->
<!--    </el-button>-->
    <el-button type="primary" @click="goHome()">
      返回主页
    </el-button>
  </div>
</template>

<script setup>
import error from '@/assets/404.png'
import router from "@/router/index.js";

const goHome = () => {
  location.href = '/manager/home'
}

</script>