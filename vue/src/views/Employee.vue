<template>
<div>
  <div class="card" style="margin-bottom: 5px">
    <el-input style="width: 240px;margin-right: 10px" v-model="data.name" prefix-icon="Search" placeholder="请输入搜索名称查询"/>
    <el-button type="primary" @click="load">查 询</el-button>
    <el-button type="warning" @click="reset">重 置</el-button>
  </div>
  <div class="card" style="margin-bottom: 5px">
    <el-button type="primary" @click="handleAdd">新 增</el-button>
    <el-button type="danger" @click="delBatch">批量删除</el-button>
<!--    <el-button type="info">导入</el-button>-->
<!--    <el-button type="success">导出</el-button>-->
  </div>

  <div class="card" style="margin-bottom: 5px">
    <el-table :data="data.tableData" stripe @selection-change="handleSelectionChange">
      <el-table-column type="selection"  width="55" />
      <el-table-column label="账号" prop="username"/>
      <el-table-column label="名称" prop="name"/>
      <el-table-column label="性别" prop="sex"/>
      <el-table-column label="工号" prop="no"/>
      <el-table-column label="年龄" prop="age"/>
      <el-table-column label="个人介绍" prop="description" show-overflow-tooltip/>
      <el-table-column label="部门" prop="departmentName"/>
      <el-table-column label="操作" width="120">
        <template #default="scope">  <!-- 拿到行数据-->
          <el-button type="primary" circle :icon="Edit" @click="handleUpdate(scope.row)"></el-button>
          <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
        </template>
      </el-table-column>

    </el-table>
    <div style="margin-top: 15px">
      <el-pagination
          @current-change="load"
          @size-change="load"
          v-model:current-page="data.pageNum"
          v-model:page-size="data.pageSize"
          :page-sizes="[2, 3, 4, 5]"
          background
          layout="total, sizes, prev, pager, next, jumper"
          :total="data.total"
      />
    </div>
  </div>
<!--新增员工信息表带-->
  <el-dialog v-model="data.formVisible" title="员工信息" width="500" destroy-on-close="">
    <el-form ref="formRef" :rules="data.rules" :model="data.form" style="margin-right: 50px;padding-top: 10px">
      <el-form-item label="账号" prop="username">
        <el-input v-model="data.form.username" autocomplete="off" placeholder="请输入账号"/>
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入名称"/>
      </el-form-item>
      <el-form-item label="性别" >
        <el-radio-group v-model="data.form.sex">
          <el-radio value="男" label="男"></el-radio>
          <el-radio value="女" label="女"></el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="工号" prop="no">
        <el-input v-model="data.form.no" autocomplete="off" placeholder="请输入工号"/>
      </el-form-item>
      <el-form-item label="年龄" >
        <el-input-number style="width: 180px" :min="18" v-model="data.form.age" autocomplete="off" placeholder="请输入年龄"/>
      </el-form-item>
      <el-form-item label="个人介绍">
        <el-input rows="3" type="textarea" v-model="data.form.description" autocomplete="off" placeholder="请输入个人介绍"/>
      </el-form-item>

    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="data.formVisible = false">取消</el-button>
        <el-button type="primary" @click="save">
          保存
        </el-button>
      </div>
    </template>
  </el-dialog>


</div>
</template>

<script setup>
import {Delete, Edit, Search} from "@element-plus/icons-vue";
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  name:null,
  tableData:[],
  pageNum:1,
  pageSize:10,
  total:0,
  formVisible:false,
  form:{},
  ids:[],
  rules:{
    username:
        {required:true,message:'请输入账号',trigger:'blur'},
    name:
        {required:true,message:'请输入名称',trigger:'blur'},
    no:
        {required:true,message:'请输入工号',trigger:'blur'},
  }

})

const formRef = ref()

const load = ()=>{
  request.get('/employee/selectPage',{
    params:{
      pageNum:data.pageNum,
      pageSize:data.pageSize,
      name:data.name
    }
  }).then(res=>{
    // console.log(res.data)
    data.tableData = res.data.list
    data.total = res.data.total
  })

}
load()
const reset = ()=>{
  data.name = null;
  load()
}

const handleAdd = ()=>{
  data.formVisible = true
  data.form = {}
}

const save = ()=>{
  formRef.value.validate((value)=>{
    if (value){
      data.form.id?update():add()
    }
  })

}

const add = ()=>{
  //新增对象没有id
  request.post('/employee/add',data.form).then(res=>{
    if (res.code === '200'){
      data.formVisible  = false
      ElMessage.success("新增成功")
      load()
    }else{
      ElMessage.error(res.msg)
    }
  })
}
const update = ()=>{
  request.put('/employee/update',data.form).then(res=>{
    if (res.code === '200'){
      data.formVisible  = false
      ElMessage.success("更新成功")
      load()
    }else{
      ElMessage.error(res.msg)
    }
  })
}

const handleUpdate = (row)=>{
  // 不能直接赋值 data.form = row
  data.form = JSON.parse(JSON.stringify(row)) //深拷贝对象,不影响源对象
  data.formVisible = true
}

const del = (id)=>{
  // 再次确认删除
  ElMessageBox.confirm("删除数据后无法恢复，确认删除？","删除确认",{type:'warning'}).then(()=>{
    request.delete('/employee/deleteById/'+id).then(res=>{
      if (res.code === '200'){
        data.formVisible  = false
        ElMessage.success("删除成功")
        load()
      }else{
        ElMessage.error(res.msg)
      }
    })
  })
}

// 返回所有选中的行对象数组
const handleSelectionChange = (rows)=>{
  // console.log(rows)

  data.ids = rows.map(row => row.id)
  console.log(data.ids)
}

const delBatch = ()=>{
  if(data.ids.length === 0){
    ElMessage.warning("请先选择数据")
    return
  }
  ElMessageBox.confirm("删除数据后无法恢复，确认删除？","删除确认",{type:'warning'}).then(()=>{
    request.delete('/employee/deleteBatch',{data:data.ids}).then(res=>{
      if (res.code === '200'){
        data.formVisible  = false
        ElMessage.success("删除成功")
        load()
      }else{
        ElMessage.error(res.msg)
      }
    })
  })

}

</script>

<style scoped>

</style>