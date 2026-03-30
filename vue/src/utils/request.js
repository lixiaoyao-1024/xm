// request.js
import axios from "axios";
import { ElMessage } from "element-plus";

// 创建 axios 实例
const request = axios.create({
    baseURL: "http://localhost:9090", // 后端接口基础地址
    timeout: 30000, // 请求超时时间
});

// 请求拦截器：在发送请求前做统一处理
request.interceptors.request.use(
    (config) => {
        // 统一设置请求头
        config.headers["Content-Type"] = "application/json;charset=utf-8";
        // 这里可以添加 token 等认证信息
        // const token = localStorage.getItem("token");
        // if (token) {
        //   config.headers["Authorization"] = `Bearer ${token}`;
        // }
        return config;
    },
    (error) => {
        // 请求错误时的处理
        return Promise.reject(error);
    }
);

// 响应拦截器：在接口响应后做统一处理
request.interceptors.response.use(
    (response) => {
        let res = response.data;
        // 兼容服务端返回的字符串数据
        if (typeof res === "string") {
            res = res ? JSON.parse(res) : res;
        }
        // 可以在这里根据后端返回的 code 做统一错误提示
        // if (res.code !== 200) {
        //   ElMessage.error(res.msg || "请求失败");
        //   return Promise.reject(res);
        // }
        return res;
    },
    (error) => {
        if(error.response.status === 400){
            ElMessage.error("未找到请求接口");
        }else if(error.response.status === 500){
            ElMessage.error("系统异常，请查看后端控制台报错");
        }else{
            ElMessage.error(error.message);
        }

        return Promise.reject(error);
    }
);

export default request;