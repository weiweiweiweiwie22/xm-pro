<template>
  <div style="margin-bottom: 20px">
    <div>
      <RouterLink to="/manager/test">跳转到Test</RouterLink>
    </div>
    <div>
      <el-button type="primary" @click="router.push('/manager/test')"></el-button>
    </div>
    <div>
      <el-button type="primary" @click="router.push('/manager/test?id=2&name=喂喂喂')"></el-button>
    </div>

  </div>

  <div style="margin-bottom: 20px">
    <div>
      <el-input v-model="data.input" style="width: 240px" placeholder="Please input" :prefix-icon="Search"/> {{data.input}}
      <el-input v-model="data.input" style="width: 240px" placeholder="Please input" :suffix-icon="Search"/>
      <el-input type="textarea" v-model="data.desc" style="width: 240px" placeholder="Please input" :suffix-icon="Search"/>
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
      <el-select clearable multiple v-model="data.value" placeholder="选择" style="width: 240px">
        <el-option
            v-for="item in data.options"
            :key="item.name"
            :label="item.name"
            :value="item.name"
        />
      </el-select>{{data.value}}
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
      <el-radio-group v-model="data.sex">
        <el-radio value="男">男</el-radio>
        <el-radio value="女">女</el-radio>
      </el-radio-group>
    <span style="margin-left: 50px">{{data.sex}}</span>

    <el-radio-group style="margin-left: 50px" v-model="data.tags" size="large">
      <el-radio-button label="我的作品" value="1" />
      <el-radio-button label="我的喜欢" value="2" />
    </el-radio-group>{{data.tags}}
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
        <el-checkbox-group v-model="data.checkList">
          <el-checkbox v-for="item in data.options" :value="item.name" :label="item.name" ></el-checkbox>" />
        </el-checkbox-group>{{data.checkList}}
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
      <img src="@/assets/logo.svg" alt="" style="width: 100px">
      <el-image :src="img" style="width: 100px; height: 100px" :preview-src-list="data.imgList" />
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
      <el-carousel  height="300px" style="width: 500px">
        <el-carousel-item v-for="item in data.imgs" :key="item">
          <img width="100%" height="300px" :src="item" alt=""></img>
        </el-carousel-item>
      </el-carousel>
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
      <el-date-picker
          v-model="data.date"
          type="datetime"
          placeholder="请选择日期"
          format="YYYY/MM/DD HH:mm:ss"
          value-format="YYYY/MM/DD HH:mm:ss"
      />{{data.date}}

      <el-date-picker
          v-model="data.dateRange"
          type="datetimerange"
          range-separator="To"
          format="YYYY/MM/DD HH:mm:ss"
          value-format="YYYY/MM/DD HH:mm:ss"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
      />{{data.dateRange?.length ? data.dateRange[0] : ''}}
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <div>
      <el-table :data="data.tableData" style="width: 100%" stripe border>
        <el-table-column prop="date" label="日期" width="180" />
        <el-table-column prop="name" label="姓名" width="180" />
        <el-table-column prop="address" label="住址" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button type="primary" @click="edit(scope.row)">
              <el-icon> <Edit /></el-icon>
            </el-button>
            <el-button type="danger" @click="del(scope.row.id)">
              <el-icon> <Delete /></el-icon>
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>

  <el-dialog v-model="data.dialogTableVisible" title="Shipping address" width="800">
    <div>
      {{data.row.date}}日期
    </div>
    <div>
      {{data.row.name}}姓名
    </div>
    <div>
      {{data.row.address}}住址
    </div>
  </el-dialog>

F
</template>

<script setup>
import {reactive} from "vue";
import {Delete, Edit, Search} from "@element-plus/icons-vue";
import img from '@/assets/logo.svg'
import lun1 from '@/assets/img.png'
import lun2 from '@/assets/img_1.png'
import lun3 from '@/assets/img_2.png'
import router from "@/router/index.js";
import request from "@/utils/request.js";




const edit = (row) => {
  data.row = row
  data.dialogTableVisible = true
}

const del = (id) => {
  // data.tableData = data.tableData.filter(item => item.id !== id)
  alert('删除ID为'+ id + '的数据')
}

const data = reactive({
  input: 1,
  desc:'谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和谁都会奥委会又把口味和',
  options: [{name:'苹果'} ,{name:'香蕉'},{name:'梨子'}],
  value: '',
  sex:'男',
  tags:'1',
  checkList: [],
  imgList: [img,'https://fuss10.elemecdn.com/a/3f/3302e58f9a181d2509f3dc0fa68b0jpeg.jpeg',],
  imgs:[lun1,lun2,lun3],
  date: '',
  dateRange: [],
  tableData:[
    {id:1,date: '2016-05-02', name: '王小虎', address: '上海市普陀区金沙江路 1518 弄'},
    {id:2,date: '2016-05-04', name: 'zh小虎', address: '上海市普陀区金沙江路 1517 弄'},
    {id:3,date: '2016-05-01', name: 'wi小虎', address: '上海市普陀区金沙江路 1519 弄'},
  ],
  dialogTableVisible: false,
  employeeList: [],


})

request.get('/employee/selectAll').then(res => {
  console.log(res)
  data.employeeList = res.data
})

</script>
