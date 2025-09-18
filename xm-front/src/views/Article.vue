<template>
  <div>
    <el-card style="margin-bottom: 5px">
      <el-input v-model="data.title" style="width: 240px" placeholder="请输入标题进行查询" prefix-icon="Search" />
      <el-button type="primary" style="margin-left: 5px" @click="load">查询</el-button>
      <el-button type="warning" style="margin-left: 5px" @click="reset">重置</el-button>
    </el-card>

    <el-card style="margin-bottom: 5px">
      <el-button @click="handleAdd" type="primary" style="margin-left: 5px">新增</el-button>
      <el-button @click="delBatch" type="warning" style="margin-left: 5px">批量删除</el-button>
    </el-card>

    <el-card style="margin-bottom: 5px">
      <el-table :data="data.tableData" stripe style="width: 100%"  @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55"></el-table-column>
        <el-table-column label="标题" prop="title"></el-table-column>
        <el-table-column label="封面" prop="img">
          <template #default="scope">
            <el-image
                v-if="scope.row.img"
                style="width: 50px; height: 50px;border-radius: 50%"
                :src="scope.row.img"
                :preview-src-list="[scope.row.img]"
                preview-teleported
            />
          </template>
        </el-table-column>
        <el-table-column label="简介" prop="description" show-overflow-tooltip></el-table-column>
        <el-table-column label="内容" prop="content" show-overflow-tooltip>
          <template #default="scope">
            <el-button @click="view(scope.row.content)" type="primary">查看内容</el-button>
          </template>
        </el-table-column>
        <el-table-column label="发布时间" prop="time"></el-table-column>
        <el-table-column label="操作" prop="departmentName">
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
    <el-dialog v-model="data.formVisible" title="文章信息" width="500" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" style="padding-top: 20px; padding-right: 50px" label-width="80px">
        <el-form-item label="标题" prop="title">
            <el-input :disabled="data.form.id" v-model="data.form.title" autocomplete="off" placeholder="请输入标题"/>
        </el-form-item>
        <el-form-item label="封面">
          <el-upload
              action="http://localhost:8082/files/upload"
              list-type="picture"
              :on-success="handleAvatarSuccess"
          >
            <el-button type="primary">上传</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item label="简介" prop="description">
          <el-input :rows="3" type="textarea" :disabled="data.form.id" v-model="data.form.description" autocomplete="off" placeholder="请输入简介"/>
        </el-form-item>
        <el-form-item label="内容">
          <div style="border: 1px solid #ccc;width: 100%">
            <Toolbar
                style="border-bottom: 1px solid #ccc"
                :editor="editorRef"
                :mode="mode"
            />
            <Editor
                style="height: 500px;overflow-y: hidden;"
                v-model="data.form.content"
                :mode="mode"
                :defaultConfig="editorConfig"
                @onCreated="handleCreated"
            />

          </div>
        </el-form-item>

      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.formVisible = false">取消</el-button>
          <el-button type="primary" @click="save">提交</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog v-model="data.viewVisible" title="文章内容" width="50%" :close-on-click-modal=false destroy-on-close>
      <div class="editor-content-view" style="padding: 20px" v-html="data.content"></div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.viewVisible = false">关闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive,ref} from "vue";
import {Delete, Edit, Search} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

import '@wangeditor/editor/dist/css/style.css'
import {onBeforeUnmount,shallowRef} from "vue";
import {Editor,Toolbar} from "@wangeditor/editor-for-vue";
import '@/assets/view.css'

const data = reactive({
  rules:{
    username: [
      { required: true, message: '请输入账号', trigger: 'blur' },
    ],
    name: [
      { required: true, message: '请输入姓名', trigger: 'blur' },
    ],
  },
  form:{},
  formVisible:false,
  title: null,
  tableData:[],
  pageNum: 1,
  pageSize: 5,
  total:0,
  selectList:[],
  viewVisible:false,
  content:null,
});



const baseUrl = 'http://localhost:8082';
const editorRef = shallowRef()
const mode = 'default'
const editorConfig = { MENU_CONF:{}}

editorConfig.MENU_CONF['uploadImage'] = {
  server: baseUrl + '/files/wang/upload',
  fieldName: 'file',
}

onBeforeUnmount(() => {
  const editor = editorRef.value
  if (editor == null) return
  editor.destroy()
})

const handleCreated = (editor) => {
  editorRef.value = editor
};



const view = (content) => {
  data.content = content
  data.viewVisible = true
};

const handleAvatarSuccess = (res) => {
  data.form.img = res.data;
};

const load =  () => {
  request.get('/article/selectPage', {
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
  data.form.id ? update() : add();
};

const add = () =>{
  request.post('/article/add', data.form).then(res => {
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
  request.put('/article/update', data.form).then(res => {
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
    request.delete('/article/delete/'+id).then(res => {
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
    request.delete('/article/deleteBatch',{data: data.selectList}).then(res => {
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

</script>
