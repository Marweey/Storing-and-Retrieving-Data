<template>
  <el-form :inline="true" :model="search" class="demo-form-inline" id="input">
    <el-form-item label="Title of the Activity">
      <el-input v-model="search.title" placeholder="Enter the activity name to search" clearable :prefix-icon="Search" />
    </el-form-item>
    <el-form-item label="The name of Students">
      <el-input v-model="search.student_name" placeholder="Enter the student name to search" clearable :prefix-icon="Search" />
    </el-form-item>
  </el-form>

  <el-table v-loading="loading" v-if="!loading" :data="filterTableData" style="width: 100%" stripe height="550"
    :header-cell-style="{ backgroundColor: '#FCE5D8' }" :default-sort="{ prop: 'thesis_id', order: 'increncing' }">
    <el-table-column label="Title of the Activity" prop="title" width="300"></el-table-column>
    <el-table-column label="Activity ID" prop="thesis_id" sortable align="center"></el-table-column>
    <el-table-column label="The name of Students" prop="student_name" align="center"></el-table-column>
    <el-table-column label="Student ID" prop="student_id" sortable align="center"></el-table-column>
    <el-table-column label="Reviewer's name" prop="teacher_name" align="center"></el-table-column>
    <el-table-column label="Reviewer's ID" prop="teacher_id" align="center"></el-table-column>
    <el-table-column label="Activity status" prop="status" align="center" width="110">
      <template #default="scope">
        <el-tag type="primary" disable-transitions>{{
          scope.row.status
        }}</el-tag>
      </template>
    </el-table-column>
    <el-table-column label="Number of reviews" prop="defense_times" width="110" sortable align="center"></el-table-column>
    <el-table-column label="Operation" align="center" #default="scope" width="210px" fixed="right">
      <el-button link type="primary" @click="download(scope.row)">Arrange printing</el-button>
    </el-table-column>
  </el-table>
</template>

<script setup lang="ts">
import { reactive, ref, computed, onMounted } from "vue";
import {
  getThesisByStatus,
} from "@/services/registrar";
import {
  downloadFile,
} from "@/services/teacher";
import { Search } from "@element-plus/icons-vue";
import type { FormProps } from "element-plus";
import { ElMessage } from "element-plus";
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


const download = async (row: Thesis) => {
  const url = await downloadFile(row.thesis_id, "thesis");
  if (url === "Error") {
    ElMessage.error('This file has not been uploaded yet');
    return;
  } else {
    const link = document.createElement("a");
    link.href = url; // 设置下载链接
    document.body.appendChild(link); // 将元素添加到文档中
    link.click(); // 触发下载
    document.body.removeChild(link); // 下载后移除元素
  }
};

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
