
<template>
  <div>
      <el-button @click="router.back()" type="primary">
        返回主页
      </el-button>
  </div>
  <div style="font-size: 20px">
    {{data}}
    {{data.a}}
    {{data.b}}
  </div>

  <div>
    <input type="text" name="zhangsan" v-model="data.name">
  </div>
  <div>
    <span v-if="data.name=='z'">1111</span>
    <span v-else>2222</span>
    <span>3333</span>

  </div>
  <div style="display: flex;margin-bottom: 30px">
    <div @click="show(item)" style="width: 300px;height: 300px;background-color: skyblue;margin: 5px" v-for="item in data.arr">
      {{item}}
    </div>

    <div>
      <button @click="cli">点我</button>

    </div>

    <div>
      <div :style="data.box"></div>
      <div>
        <img :src="data.img" alt="">
      </div>
    </div>
  </div>

  <div style="margin: 30px" class="dark">
    <el-button @click="clickData" :style="{color:data.color}">Default</el-button>
    <el-button color="#626aef" type="primary" plain>Test </el-button>
    <el-button type="success" plain>Success</el-button>
    <el-button type="info">Info</el-button>
    <el-button type="warning">Warning</el-button>
    <el-button type="danger">Danger</el-button>
  </div>


  <div>
    <el-icon color="#222" size="20px" style="top: 4px"><View /></el-icon>100
    <el-button type="primary">
      <el-icon style="vertical-align: middle">
        <Search />
      </el-icon>
      <span style="vertical-align: middle"> Search </span>

    </el-button>
    <el-button :icon="Delete"></el-button>
  </div>
</template>

<script setup>

import {reactive, ref,onMounted} from "vue";
import {Delete} from "@element-plus/icons-vue";
import router from "@/router/index.js";

const a  = ref(1)
const b  = ref("test")

const data = reactive({
  id:router.currentRoute.value.query.id,  //获取路由传过来的参数
  name:router.currentRoute.value.query.name,
  a:123,
  b:"test",
  // name:"z",
  arr:[1,2,3],
  box:{
    width:'100px',
    height:'100px',
    backgroundColor:'red'
  },
  img:'https://automation.vuejs.org/images/vuejobs.avif',
  color:'black'
})

console.log("获取传过来的id="+data.id)
console.log("获取传过来的id="+data.name)
onMounted(()=>{
  console.log("页面加载完成")
})
const show = (value) => {
  alert(value)
}
const cli = ()=>{
  alert("好运加1")
}

const clickData = () => {
  alert("111")
}
</script>