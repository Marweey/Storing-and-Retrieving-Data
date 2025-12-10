<template>
  <el-form :inline="true" :model="search" class="demo-form-inline" id="input">
    <el-form-item label="Title of the activity">
      <el-input v-model="search.title" placeholder="Enter the title of the activity to search" clearable :prefix-icon="Search" />
    </el-form-item>
    <el-form-item label="Student's name">
      <el-input v-model="search.student_name" placeholder="Enter the name of the students to search" clearable :prefix-icon="Search" />
    </el-form-item>
  </el-form>

  <el-table v-loading="loading" v-if="!loading" :data="filterTableData" style="width: 100%" stripe height="550"
    :header-cell-style="{ backgroundColor: '#FCE5D8' }" :default-sort="{ prop: 'thesis_id', order: 'increncing' }">
    <el-table-column label="Title of the activity" prop="title" width="300"></el-table-column>
    <el-table-column label="Activity ID" prop="thesis_id" sortable align="center"></el-table-column>
    <el-table-column label="Student's name" prop="student_name" align="center"></el-table-column>
    <el-table-column label="Student id" prop="student_id" sortable align="center"></el-table-column>
    <el-table-column label="Reviewer's name" prop="teacher_name" align="center"></el-table-column>
    <el-table-column label="Reviewer ID" prop="teacher_id" align="center"></el-table-column>
    <el-table-column label="Activity status" prop="status" align="center" width="110">
      <template #default="scope">
        <el-tag type="primary" disable-transitions>{{
          scope.row.status
          }}</el-tag>
      </template>
    </el-table-column>
    <el-table-column label="Review rounds" prop="defense_times" width="110" sortable align="center"></el-table-column>
    <el-table-column label="Operations" align="center" width="210px" fixed="right">
      <template #default="scope">
        <el-button link type="primary" @click="handleReview(scope.row.thesis_id, scope.row.student_id)">
          Generate a "Three ones" evaluation
        </el-button>
      </template>
    </el-table-column>
  </el-table>

</template>

<script setup lang="ts">
import { reactive, ref, computed, onMounted } from "vue";
import {
  getThesisByStatus, generateEvaluation
} from "@/services/registrar"; // 导入获取教师相关论文的方法
import { Search } from "@element-plus/icons-vue";
import type { FormProps } from "element-plus";
import { ElMessage } from 'element-plus'

interface Thesis {
  title: string;
  thesis_id: string;
  student_name: string;
  student_id: string;
  teacher_name: string;
  teacher_id: string;
  status: string;
  defense_times: string;
  proposal_url: string;
  thesis_url: string;
}


const formLabelWidth = "100px";
// 使用ref创建响应式变量
const loading = ref(true);
const search = ref({
  title: "",
  student_name: "",
});
const dialogFormVisible = ref(false);

const labelPosition = ref<FormProps["labelPosition"]>("left");

const handleReview = async (thesis_id: string, student_id: string) => {
  try {
    const data = await generateEvaluation(thesis_id, student_id); // 调用获取教师相关论文的方法，并传入参数
    if (data === "Error") {
      ElMessage.error('This file has not been uploaded');
    } else {
      window.open(data);
    }
  } catch (error) {
    console.error(error);
  }
};

const fetchData = async () => {
  try {
    const data = await getThesisByStatus("The final version will be determined after review"); // 调用获取教师相关论文的方法，并传入参数
    tableData.value = data; // 更新 tableData
    loading.value = false; // 数据加载完成，loading 状态设为 false
  } catch (error) {
    console.error(error);
  }
};

// 在组件挂载后加载数据
onMounted(() => {
  fetchData();
});

// 使用ref创建响应式变量
const tableData = ref<Thesis[]>([]);


const filterTableData = computed(() =>
  tableData.value.filter(
    (data) =>
      (!search.value.title ||
        data.title.toLowerCase().includes(search.value.title.toLowerCase())) &&
      (!search.value.student_name ||
        data.student_name
          .toLowerCase()
          .includes(search.value.student_name.toLowerCase()))
  )
);
</script>

<style scoped>
/* Add any necessary styles */
</style>
