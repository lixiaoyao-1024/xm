<template>
  <div>
    <div style="margin-bottom: 20px">
      <RouterLink to="/test">
        跳转
      </RouterLink>
    </div>

    <div>
      <el-button type="primary" @click="router.push('/manager/test')">
        跳转到新的页面
      </el-button>
      <el-button type="primary" @click="router.replace('/manager/test')">
        replace跳转到新的页面
      </el-button>
    </div>

    <div style="margin-top: 20px">
      <el-button type="primary" @click="router.push('/manager/test?id=1&name=zhangsan')">
        路由传参id=1&name=zhangsan
      </el-button>
      <el-button type="primary" @click="router.push({path:'/manager/test',query:{id:12,name:'lisi'}})">
        路由传参id=12&name=lisi
      </el-button>
    </div>
      <div style="margin: 30px">
        <el-input v-model="data.input" style="width: 240px" placeholder="Please input"  :prefix-icon="Search"/>
        {{data.input}}
        <el-input style="width: 200px" :suffix-icon="Calendar"></el-input>
<!--        多行文本 type = area-->
      </div>

    <div style="margin: 20px">
      <el-select multiple="" v-model="data.value" placeholder="Select" style="width: 240px"size="large">
        <el-option
            v-for="item in data.options"
            :key="item"
            :label="item"
            :value="item"
        />
      </el-select>
    </div>

    <div style="margin: 20px;">
      <el-radio-group v-model="data.radio1">
        <el-radio value="tom">Option 1</el-radio>
        <el-radio label="mary">Option 2</el-radio>
      </el-radio-group>
<br>
      <el-radio-group v-model="data.tag" size="large" fill="#409eff">
        <el-radio-button label="New York" value="1" />
        <el-radio-button label="Washington" value="2" />
        <el-radio-button label="Los Angeles" value="3" />
        <el-radio-button label="Chicago" value="4" />
      </el-radio-group>
    </div>

    <div>
      <div>
        <el-checkbox-group v-model="data.checkList">
          <el-checkbox v-for="item in data.options" :value="item"  :label="item" size="large" />
        </el-checkbox-group>
        <span>{{data.checkList}}</span>
      </div>
    </div>

    <div>
<!--      //开启预览需要的是数组，里面可放置多张图片-->
      <el-image :src='img' style="width: 100px;height: 100px" :preview-src-list="[img]"/>
    </div>

<!--    轮播图-->
    <div style="margin: 20px 0">
      <el-carousel height="250px" style="width: 500px">
        <el-carousel-item v-for="item in data.imgs" :key="item">
          <img :src="item" style="width: 100%;height: 550px">
        </el-carousel-item>
      </el-carousel>
    </div>


    <div>

<!--      使用format指定输入框的格式。 使用value-format指定绑定值的格式。-->
      <el-date-picker
          v-model="data.date"
          type="date"
          placeholder="Select date and time"
          format="YYYY-MM-DD"
          value-format="YYYY-MM-DD"
      />
      {{data.date}}

      <el-date-picker
          style="margin-left: 120px"
          v-model="data.date1"
          type="datetime"
          placeholder="Select date and time"
          format="YYYY-MM-DD HH:mm:ss"
          value-format="YYYY-MM-DD HH:mm:ss"
      />
      {{data.date1}}
    </div>

    <div>
      <el-table :data="data.tableData" style="width: 100%" stripe="">
        <el-table-column prop="date" label="Date" width="180" />
        <el-table-column prop="name" label="Name" width="180" />
        <el-table-column prop="address" label="Address" />
        <el-table-column label="option">
          <template #default="scope">
            <el-button type="danger" icon="Delete" circle @click="del(scope.row.name)"></el-button>
            <el-button type="success" icon="Edit" circle @click="edit(scope.row)"></el-button>
          </template>
        </el-table-column>
      </el-table>
      <div>
        <el-pagination
            v-model:current-page="data.currentPage"
            v-model:page-size="data.pageSize"
            :page-sizes="[2, 3, 4, 5]"
            background
            layout="total, sizes, prev, pager, next, jumper"
            :total="data.tableData.length"
        />
      </div>
    </div>


    <el-dialog v-model="data.visible" title="hello" width="500">
        <div>
          {{data.d.address}}
          {{data.d.name}}
          {{data.d.date}}
        </div>
    </el-dialog>
  </div>
</template>


<script setup>

import {reactive} from "vue";
import {Calendar, Delete, Edit, Search} from "@element-plus/icons-vue";
import img from '@/assets/logo.svg'
import img1 from '@/assets/img1.png'
import img2 from '@/assets/img2.png'
import img3 from '@/assets/img3.png'
import router from "@/router/index.js";
import request from "@/utils/request.js";

const data = reactive({
  input:null,
  value:'apple',
  options:['apple','banana','pear','yuan'],
  radio1:'tom',
  tag:'1',
  checkList:[],
  imgs:[img1,img2,img3],
  date:'',
  date1:'',
  tableData:[
    {
      date: '2016-05-03',
      name: 'Tom',
      address: '安徽省',
    },
    {
      date: '2016-05-02',
      name: 'Tom',
      address: '安徽省',
    },

  ],
  currentPage:1,
  pageSize:3,
  visible:false,
  d:null,
  empList:[]
})

// request.get('/employee/selectAll').then(res=>{
//   console.log(res)
//   data.empList = res.data
// })
const del = (value) => {
  console.log(value)
}
const edit = (value) => {
  data.d = value
  data.visible = true
}


</script>