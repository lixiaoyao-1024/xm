<template>
  <div>
    <!--    头部区域-->
    <div style="height: 60px;background-color: #3c7fff;display: flex;align-items: center">
      <div style="width: 200px;display: flex;align-items: center;margin-left: 10px">
        <img src="@/assets/Rice.png" style="width: 35px"/>
        <span style="font-size: 20px;color: white;margin-left: 5px">后台管理系统</span>
      </div>
      <div style="flex: 1"></div>
      <div style="width: fit-content;display: flex;align-items: center;padding-right: 10px">
        <img :src="img" style="width: 40px;height: 40px">
        <span style="color: white;margin-left: 5px">{{data.user.username}}</span>
      </div>
    </div>

<!--    主体区域-->
    <div style="display: flex">
<!--      左侧导航栏-->
      <div style="width: 200px;border-right: 1px solid #ddd;min-height: calc(100vh - 60px)">
<!--        启用路由 router 默认展开子项 openeds-->
        <el-menu router :default-openeds="['1']" :default-active="router.currentRoute.value.path" style="border: none">
          <el-menu-item index="/manager/home">
            <el-icon><House /></el-icon>
            系统首页
          </el-menu-item>
          <el-menu-item index="/manager/data">
            <el-icon><DataAnalysis /></el-icon>
            数据统计
          </el-menu-item>
          <el-sub-menu index="1">
            <template #title>
              <el-icon><User /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item>管理员信息</el-menu-item>
            <el-menu-item index="/manager/employee">员工信息</el-menu-item>
          </el-sub-menu>

          <el-menu-item index="/manager/person">
            <el-icon><UserFilled /></el-icon>
            个人信息
          </el-menu-item>
          <el-menu-item index="/login">
            <el-icon><SwitchButton /></el-icon>
            退出登录
          </el-menu-item>
        </el-menu>

      </div>

<!--      右侧数据展示区域-->
      <div style="flex: 1;width: 0;background-color:#f5f7ff;padding: 10px">
        <RouterView />
      </div>

    </div>
  </div>
</template>

<script setup>
import router from "@/router/index.js";
import img from '@/assets/logo.svg';
import {reactive} from "vue";

const data = reactive({
  user:JSON.parse(localStorage.getItem("xm-pro-user"))
})
</script>

<style scope>
.el-menu .is-active{
  background-color: #e6ecf7;
}
</style>