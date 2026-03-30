<template>
  <div>

    <div class="card" style="margin-bottom: 5px">
      <el-input style="width: 240px;margin-right: 10px" v-model="data.name" prefix-icon="Search" placeholder="请输入搜索名称查询"/>
      <el-button type="primary">查 询</el-button>
      <el-button type="warning">重 置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary">新 增</el-button>
      <el-button type="warning">批量删除</el-button>
      <el-button type="info">导入</el-button>
      <el-button type="success">导出</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table :data="data.tableData" stripe>
        <el-table-column label="日期" prop="date"/>
        <el-table-column label="姓名" prop="name"/>
        <el-table-column label="地址" prop="address"/>
      </el-table>
      <div style="margin-top: 15px">
        <el-pagination
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            :page-sizes="[2, 3, 4, 5]"
            background
            layout="total, sizes, prev, pager, next, jumper"
            :total="data.tableData.length"
        />
      </div>
    </div>
  </div>
</template>
<script setup>
import {Search} from "@element-plus/icons-vue";
import {reactive} from "vue";

const data = reactive({
  name:null,
  tableData:[
    {id:1,date:'2020-10-20',name:'张三',address:'安徽蚌埠'},
    {id:2,date:'2020-11-10',name:'李四',address:'安徽合肥'},
    {id:3,date:'2023-10-20',name:'王五',address:'安徽阜阳'},
  ],
  pageNum:1,
  pageSize:10,

})
</script>
<style scoped>


</style>