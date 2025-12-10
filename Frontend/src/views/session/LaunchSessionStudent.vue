<template>
    <div>
    <el-form :inline="true" :model="search" class="demo-form-inline" id="input">
      <el-form-item label="Supervisor teacher ID">
        <el-input v-model="search.teacher_id" placeholder="Enter Supervisor teacher ID to search." clearable :prefix-icon="Search" />
      </el-form-item>
      <el-form-item label="Supervisor teacher name">
        <el-input v-model="search.teacher_name" placeholder="Enter Supervisor teacher name to search." clearable :prefix-icon="Search" />
      </el-form-item>
    </el-form>
  
    <el-table v-loading="loading" v-if="!loading" :data="filterTableData" style="width: 100%" stripe height="550"
      :header-cell-style="{ backgroundColor: '#FCE5D8' }" :default-sort="{ prop: 'teacher_id', order: 'increncing' }">
      <el-table-column label="Supervisor teacher name" prop="teacher_name" align="center"></el-table-column>
      <el-table-column label="Supervisor teacher ID" prop="teacher_id" sortable align="center"></el-table-column>
      <el-table-column label="Office phone number" prop="office_phone" align="center"></el-table-column>
      <el-table-column label="Phone number" prop="phone" align="center"></el-table-column>
      <el-table-column label="Email" prop="email" align="center"></el-table-column>
      <el-table-column label="Operation" align="center">
        <template #default="{ row }">
          <SessionForm :targetId="row.teacher_id" :targetName="row.teacher_name"/>
        </template>
      </el-table-column>
    </el-table>
  </div>
  </template>
  
  <script setup lang="ts">
  import { ref, computed, onMounted } from 'vue'
  import { getTeacherByStudentId } from '@/services/session'; // 导入获取学生的方法
  import { Search } from '@element-plus/icons-vue'
  import SessionForm from '@/views/session/SessionForm.vue'
  
  interface Teacher {
    teacher_id: string
    teacher_name: string
    office_phone: string
    phone: string
    email: string
  }
  
  // 使用ref创建响应式变量
  const loading = ref(true)
  const search = ref({
    teacher_id: '',
    teacher_name: '',
  });
  
  const fetchData = async () => {
    try {
      const account = sessionStorage.getItem('account') || ''; // 获取 sessionStorage 中的 account
      const data = await getTeacherByStudentId(account); // 调用获取教师的方法，并传入参数
      const teacher: Teacher[] = data.map((item: any) => ({
        teacher_name: item.teacherName,
        teacher_id: item.teacherId,
        office_phone: item.officePhone,
        phone: item.phone,
        email: item.email,
      }));
      tableData.value = teacher; // 更新 tableData
      loading.value = false; // 数据加载完成，loading 状态设为 false
    } catch (error) {
      console.error(error);
      // 处理错误
    }
  }
  
  // 在组件挂载后加载数据
  onMounted(() => {
    fetchData();
  });
  
  // 使用ref创建响应式变量
  const tableData = ref<Teacher[]>([]);
  
  // 计算属性，根据搜索条件过滤表格数据
  const filterTableData = computed(() =>
    tableData.value.filter(data =>
      (!search.value.teacher_id || data.teacher_id.toLowerCase().includes(search.value.teacher_id.toLowerCase())) &&
      (!search.value.teacher_name || data.teacher_name.toLowerCase().includes(search.value.teacher_name.toLowerCase()))
    )
  )
  
  </script>
  
  <style scoped></style>
  