<template>
  <div>
    <el-card style="margin-bottom: 5px">
      <el-input v-model="data.name" style="width: 240px" placeholder="请输入名称进行查询" prefix-icon="Search" />
      <el-button type="primary" style="margin-left: 5px" @click="load">查询</el-button>
      <el-button type="warning" style="margin-left: 5px" @click="reset">重置</el-button>
    </el-card>

    <el-card style="margin-bottom: 5px">
      <el-button @click="handleAdd" type="primary" style="margin-left: 5px">新增</el-button>
      <el-button @click="delBatch" type="warning" style="margin-left: 5px">批量删除</el-button>
      <el-upload
          action="http://localhost:8082/employee/import"
          :show-file-list="false"
          :on-success="importSuccess"
          style="display: inline-block;"
      >
        <el-button type="info" style="margin-left: 5px">导入</el-button>
      </el-upload>

      <el-button @click="exportData" type="success" style="margin-left: 5px">导出</el-button>

    </el-card>

    <el-card style="margin-bottom: 5px">
      <el-table :data="data.tableData" stripe style="width: 100%"  @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55"></el-table-column>
        <el-table-column label="用户名" prop="username"></el-table-column>
        <el-table-column label="姓名" prop="name"></el-table-column>
        <el-table-column label="头像" prop="avatar">
          <template #default="scope">
            <el-image
                v-if="scope.row.avatar"
                style="width: 50px; height: 50px;border-radius: 50%"
                :src="scope.row.avatar"
                :preview-src-list="[scope.row.avatar]"
            />
          </template>
        </el-table-column>
        <el-table-column label="性别" prop="sex"></el-table-column>
        <el-table-column label="工号" prop="no"></el-table-column>
        <el-table-column label="年龄" prop="age"></el-table-column>
        <el-table-column label="个人介绍" prop="description" show-overflow-tooltip></el-table-column>
        <el-table-column label="部门" prop="departmentName"></el-table-column>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" link type="primary" size="small" :icon="Edit">编辑</el-button>
            <el-button @click="del(scope.row.id)" link type="danger" size="small" :icon="Delete">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-card style="margin-top: 10px">
      <el-pagination
          @size-change="load"
          @current-change="load"
          v-model:current-page="data.pageNum"
          v-model:page-size="data.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :page-sizes="[5, 10, 15, 20]"
          :page-size="10"
          :total="data.total"
      >
      </el-pagination>
    </el-card>
    <el-dialog v-model="data.formVisible" title="员工信息" width="500" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" style="padding-top: 20px; padding-right: 50px" label-width="80px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="data.form.username" autocomplete="off" placeholder="请输入名称"/>
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入名称"/>
        </el-form-item>
        <el-form-item label="部门">
          <el-select style="width: 100%" v-model="data.form.departmentId">
            <el-option v-for="item in data.departmentList" :key="item.id" :label="item.name" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="头像">
          <el-upload
              action="http://localhost:8082/files/upload"
              list-type="picture"
              :on-success="handleAvatarSuccess"
          >
            <el-button type="primary">上传</el-button>
          </el-upload>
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
        <el-form-item label="年龄">
          <el-input-number style="width: 180px" :min="18" v-model="data.form.age" autocomplete="off" placeholder="请输入年龄"/>
        </el-form-item>
        <el-form-item label="个人介绍">
          <el-input :rows ="3" type="textarea" v-model="data.form.description" autocomplete="off" placeholder="请输入个人介绍"/>
        </el-form-item>

      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.formVisible = false">取消</el-button>
          <el-button type="primary" @click="save">提交</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive,ref} from "vue";
import {Delete, Edit, Plus, Search} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  rules:{
    username: [
      { required: true, message: '请输入账号', trigger: 'blur' },
    ],
    name: [
      { required: true, message: '请输入姓名', trigger: 'blur' },
    ],
    no: [
      { required: true, message: '请输入工号', trigger: 'blur' },
    ],
  },
  form:{},
  formVisible:false,
  name: null,
  tableData:[],
  pageNum: 1,
  pageSize: 5,
  total:0,
  selectList:[],
  departmentList:[],
});

const exportData = () => {
  window.open('http://localhost:8082/employee/export')
};


request.get('/department/selectAll').then(res => {
  data.departmentList = res.data;
})

const handleAvatarSuccess = (res) => {
  console.log(res.data)
  data.form.avatar = res.data;
};

const load =  () => {
  request.get('/employee/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name
    }
  }).then(res => {
    console.log(res)
    data.tableData = res.data.list;
    data.total = res.data.total;
  })
};
load();

const reset =  () => {
  data.name = null;
  load();
};

const handleAdd = () => {
  data.formVisible = true;
  data.form = {};

};
const save = () => {
  formRef.value.validate(valid => {
    if (valid) {
      data.form.id ? update() : add();
    }
  });
};

const add = () =>{
  request.post('/employee/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('添加成功')
      load();
      data.formVisible = false;
    }else{
      ElMessage.error('添加失败')
    }

  })
}

const update = () =>{
  request.put('/employee/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('修改成功')
      load();
      data.formVisible = false;
    }else{
      ElMessage.error('修改失败')
    }

  })
}

const handleUpdate = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true;

};

const del = (id) =>{
  ElMessageBox.confirm('此操作将永久删除该数据, 是否继续?', '提示', {type: 'warning'}).then(() => {
    request.delete('/employee/delete/'+id).then(res => {
      if (res.code === '200') {
        ElMessage.success('删除成功')
        load();
      }else{
        ElMessage.error('删除失败')
      }
    })
  }).catch(() => {
    ElMessage.info('已取消删除')
  });

}

const handleSelectionChange = (rows) => {
  console.log(rows)
  data.selectList = rows.map(row => row.id)
  console.log(data.selectList)
}

const delBatch = () => {
  if(!data.selectList.length) {
    ElMessage.warning('请选择要删除的行')
    return
  }
  ElMessageBox.confirm('此操作将永久删除数据, 是否继续?', '提示', {type: 'warning'}).then(() => {
    request.delete('/employee/deleteBatch',{data: data.selectList}).then(res => {
      if (res.code === '200') {
        ElMessage.success('删除成功')
        load();
      }else{
        ElMessage.error('删除失败')
      }
    })
  }).catch(() => {
    ElMessage.info('已取消删除')
  });

}

const formRef = ref()

const importSuccess = () => {
  ElMessage.success('导入成功')
  load();
}
</script>
