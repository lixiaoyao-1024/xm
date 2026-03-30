<template>
  <div class="login-container">
    <div class="login-box">
      <div style="padding:20px;background-color: white;border-radius: 10px;box-shadow: 0 0 10px rgba(0,0,0,0.2)">
        <el-form ref="formRef" :rules="data.rules" :model="data.form" style="width: 400px;">
          <div style="margin-bottom: 30px;font-size: 25px;color: #0742b1;font-weight: bold;text-align: center">欢 迎 注 册</div>
          <el-form-item prop="username">
            <el-input size="large" v-model="data.form.username" placeholder="请输入账号" prefix-icon="User"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input size="large" show-password="" v-model="data.form.password" placeholder="请输入密码" prefix-icon="Lock"></el-input>
          </el-form-item>
          <el-form-item prop="confirmPassword">
            <el-input size="large" show-password="" v-model="data.form.confirmPassword" placeholder="请确认密码" prefix-icon="Lock"></el-input>
          </el-form-item>
          <div>
            <el-button @click="register" size="large" style="width: 100%" type="primary">注册</el-button>
          </div>
          <div style="text-align: right;margin-top: 5px">已有账号，请<a href="/login" style="color: #0742b1;text-decoration: none">登录</a></div>
        </el-form>
      </div>

    </div>
  </div>
</template>

<script setup>
import {User,Lock} from "@element-plus/icons-vue";
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const validatePass = (rule,value,callback)=>{
  if(!value){
    callback(new Error('请再次确认密码!'))
  }else if(value !== data.form.password){
    callback(new Error('两次输入的密码不一致!'))
  }else{
    callback()
  }
}
const data = reactive({
    form:{},
    rules:{
      username:{
        required:true,message:'请输入账号',trigger:'blur'
      },
      password:{
        required:true,message:'请输入密码',trigger:'blur'
      },
      confirmPassword:
          {validator:validatePass,trigger:'blur'}
    }
})

const formRef = ref()

const register = ()=>{
  formRef.value.validate((value)=>{
    if (value){
      request.post('/register',data.form).then(res=>{
        if (res.code === '200'){
          ElMessage.success("注册成功")
        }else {
          ElMessage.error(res.data)
        }
      })
    }
  })
}

</script>

<style scope>
.login-container{
  height: 100vh;
  overflow: hidden;
  background-image: url("@/assets/bg.png");
  background-size: cover;
  background-position: 0 -50px;
}
.login-box{
  display: flex;
  align-items: center;
  width: 50%;
  height: 100%;
  right: 200px;
  bottom: 180px;
  position: absolute;
}
</style>