<template>
  <div>
    <el-form :inline="true" :model="search" class="demo-form-inline" id="input">
      <el-form-item label="Defense ID">
        <el-input v-model="search.defenseId" placeholder="Please enter defense ID to search" clearable :prefix-icon="Search" />
      </el-form-item>
      <el-form-item label="Defense Chair">
        <el-input v-model="search.teacher1" placeholder="Please enter defense chair to search" clearable :prefix-icon="Search" />
      </el-form-item>
    </el-form>
    <el-table v-loading="loading" v-if="!loading" :data="filterTableData" style="width: 100%" stripe height="550"
              :header-cell-style="{ backgroundColor: '#FCE5D8' }" :default-sort="{ prop: 'thesis_id', order: 'increncing' }">
      <el-table-column label="Defense ID" prop="defenseId" sortable align="center"></el-table-column>
      <el-table-column label="Activity ID" prop="thesisId" sortable align="center"></el-table-column>
      <el-table-column label="Secretary" prop="secretary" align="center"></el-table-column>
      <el-table-column label="Defense Teacher 1" prop="teacher1" align="center"></el-table-column>
<!--      <el-table-column label="Defense Teacher 2" prop="teacher2" align="center"></el-table-column>-->
<!--      <el-table-column label="Defense Teacher 3" prop="teacher3" align="center"></el-table-column>-->
<!--      <el-table-column label="status" prop="status" align="center">-->
<!--        <template #default="scope">-->
<!--          <el-tag type="primary" disable-transitions>{{ scope.row.status }}</el-tag>-->
<!--        </template>-->
<!--      </el-table-column>-->
      <el-table-column label="Action" align="center">
        <template #default="{ row }">
          <editDefense :defenseId="row.defenseId" />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { allDefenseThesisTeacher } from '@/services/teacher'; // 导入获取教师相关论文的方法
import { Search } from '@element-plus/icons-vue'
import editDefense from '@/views/teacher/defensemanagement/editDefense.vue'

interface Thesis {
  defenseId: number
  thesisId: number
  secretary: string
  teacher1: string
  // teacher2: string
  // teacher3: string
  // status: string
}

// 使用ref创建响应式变量
const loading = ref(true)
const search = ref({
  defenseId: '',
  teacher1: '',
});

const fetchData = async () => {
  try {
    const account = sessionStorage.getItem('account') || ''; // 获取 sessionStorage 中的 account
    const data = await allDefenseThesisTeacher(account); // 调用获取教师相关论文的方法，并传入参数
    const theses: Thesis[] = data.map((item: any) => ({
      defenseId: item.defenseId,
      thesisId: item.thesisId,
      secretary: item.secretary,
      teacher1: item.teacher1,
      // teacher2: item.teacher2,
      // teacher3: item.teacher3,
      // status: item.status,
    }));
    tableData.value = theses; // 更新 tableData
    loading.value = false; // 数据加载完成，loading 状态设为 false
  } catch (error) {
    console.error(error);
    // 处理错误
  }
}

// 在组件挂载后加载数据
onMounted(() => {
  fetchData();
  // console.log(row.thesis_id)
});

// 使用ref创建响应式变量
const tableData = ref<Thesis[]>([]);

// 计算属性，根据搜索条件过滤表格数据
const filterTableData = computed(() =>
    tableData.value.filter(data =>
        (!search.value.defenseId || data.defenseId === parseInt(search.value.defenseId)) &&
        (!search.value.teacher1 || data.teacher1.toLowerCase().includes(search.value.teacher1.toLowerCase()))
    )
)

</script>

<style scoped></style>
