<template>
  <div>
    <el-form :inline="true" :model="search" class="demo-form-inline" id="input">
      <el-form-item label="Account">
        <el-input v-model="search.account" placeholder="Enter account to search" clearable :prefix-icon="Search" />
      </el-form-item>
      <el-form-item label="Name">
        <el-input v-model="search.name" placeholder="Enter name to search" clearable :prefix-icon="Search" />
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" v-if="!loading" :data="filterTableData" style="width: 100%" stripe border height="550"
      :header-cell-style="{ backgroundColor: '#FCE5D8' }" :default-sort="{ prop: 'student_id', order: 'increncing' }">
      <el-table-column label="No." sortable align="center" type="index" width="100px"></el-table-column>
      <el-table-column label="Account" prop="account" sortable align="center"></el-table-column>
      <el-table-column label="Name" prop="name" align="center"></el-table-column>
      <el-table-column label="Role" prop="status" align="center">
        <template #default="scope">
          <el-tag type="primary" disable-transitions>{{
            scope.row.power
          }}</el-tag>
        </template>
      </el-table-column>

      <el-table-column label="Operation" align="center" #default="scope">
        <el-button type="primary" plain @click="openDialog(scope.row)">Enter Info</el-button>
      </el-table-column>
    </el-table>
  </div>

  <el-dialog v-model="dialogVisible" title="Information Entry" width="60%" :before-close="handleClose" center :append-to-body="true"
    align-center>
    <el-descriptions class="margin-top" :column="2" :size="size" border>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <user />
            </el-icon>
            Organizer Name
          </div>
        </template>
        <el-input v-model="dialogTableData.studentName" placeholder="Please enter" disabled></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Location />
            </el-icon>
            Organizer ID
          </div>
        </template>
        <el-input v-model="dialogTableData.studentId" placeholder="Please enter" disabled></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <user />
            </el-icon>
            School
          </div>
        </template>
        <el-input v-model="dialogTableData.grade" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Iphone />
            </el-icon>
            TEL.
          </div>
        </template>
        <el-input v-model="dialogTableData.phone" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Iphone />
            </el-icon>
            Office phone
          </div>
        </template>
        <el-input v-model="dialogTableData.officePhone" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Iphone />
            </el-icon>
            Person in Charge Phone
          </div>
        </template>
        <el-input v-model="dialogTableData.homePhone" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <WarningFilled />
            </el-icon>
            Emergency Contact
          </div>
        </template>
        <el-input v-model="dialogTableData.emergencyContactName" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <WarningFilled />
            </el-icon>
            Emergency Contact Phone
          </div>
        </template>
        <el-input v-model="dialogTableData.emergencyContactPhone" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Message />
            </el-icon>
            Email1
          </div>
        </template>
        <el-input v-model="dialogTableData.email1" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Message />
            </el-icon>
            Email2
          </div>
        </template>
        <el-input v-model="dialogTableData.email2" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <OfficeBuilding />
            </el-icon>
            Office address
          </div>
        </template>
        <el-input v-model="dialogTableData.company" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <OfficeBuilding />
            </el-icon>
            Type
          </div>
        </template>
        <el-input v-model="dialogTableData.position" placeholder="Please enter"></el-input>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Tickets />
            </el-icon>
            Years in Operation
          </div>
        </template>
        <el-input-number v-model="dialogTableData.excellentCourses" placeholder="Please enter" :min="0"></el-input-number>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Tickets />
            </el-icon>
            Events Hosted
          </div>
        </template>
        <el-input-number v-model="dialogTableData.goodCourses" placeholder="Please enter" :min="0"></el-input-number>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Tickets />
            </el-icon>
            Number of Members
          </div>
        </template>
        <el-input-number :min="0" v-model="dialogTableData.fairCourses" placeholder="Please enter"></el-input-number>
      </el-descriptions-item>

      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Tickets />
            </el-icon>
            Maximum Event Capacity
          </div>
        </template>
        <el-input-number v-model="dialogTableData.passCourses" placeholder="Please enter" :min="0"></el-input-number>
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">
            <el-icon :style="iconStyle">
              <Tickets />
            </el-icon>
            Accepts Venue Assignment
          </div>
        </template>
        <el-input v-model="dialogTableData.distribute" placeholder="Please enter" disabled></el-input>
      </el-descriptions-item>
    </el-descriptions>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="cancel">Cancel</el-button>
        <el-button type="primary" @click="submit"> Submit </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from "vue";
import { getUnenteredStudents, submitStudentPO } from "@/services/registrar"; // 导入获取学生的方法
import { Search } from "@element-plus/icons-vue";
import StudentInfo from "@/views/public/studentInfo.vue";

interface Student {
  account: string;
  name: string;
  power: string;
}
interface dialogDate {
  studentId: string;
  studentName: string;
  grade: string;
  phone: string;
  officePhone: string;
  homePhone: string;
  emergencyContactName: string;
  emergencyContactPhone: string;
  email1: string;
  email2: string;
  company: string;
  position: string;
  distribute: string;
  excellentCourses: number;
  goodCourses: number;
  fairCourses: number;
  passCourses: number;
}
const dialogVisible = ref(false);
const dialogTableData = ref<dialogDate>({
  studentId: "",
  studentName: "",
  grade: "",
  phone: "",
  officePhone: "",
  homePhone: "",
  emergencyContactName: "",
  emergencyContactPhone: "",
  email1: "",
  email2: "",
  company: "",
  position: "",
  distribute: "否",
  excellentCourses: 0,
  goodCourses: 0,
  fairCourses: 0,
  passCourses: 0,
});

const handleClose = (done: () => void) => {
  done();
};
const size = ref("default");
const iconStyle = computed(() => {
  const marginMap = {
    large: "8px",
    default: "6px",
    small: "4px",
  };
  return {
    marginRight: marginMap[size.value] || marginMap.default,
  };
});
// 使用ref创建响应式变量
const loading = ref(true);
const search = ref({
  account: "",
  name: "",
});

const fetchData = async () => {
  try {
    tableData.value = await getUnenteredStudents(); // 更新 tableData
    loading.value = false; // 数据加载完成，loading 状态设为 false
  } catch (error) {
    console.error(error);
    // 处理错误
  }
};

// 在组件挂载后加载数据
onMounted(() => {
  fetchData();
});
const openDialog = (row: Student) => {
  dialogTableData.value.studentName = row.name;
  dialogTableData.value.studentId = row.account;
  dialogVisible.value = true;
};

// 使用ref创建响应式变量
const tableData = ref<Student[]>([]);

const cancel = () => {
  dialogTableData.value = {
    studentId: "",
    studentName: "",
    grade: "",
    phone: "",
    officePhone: "",
    homePhone: "",
    emergencyContactName: "",
    emergencyContactPhone: "",
    email1: "",
    email2: "",
    company: "",
    position: "",
    distribute: "否",
    excellentCourses: 0,
    goodCourses: 0,
    fairCourses: 0,
    passCourses: 0,
  };

  dialogVisible.value = false;
};

const submit = async () => {
  await submitStudentPO(dialogTableData.value);
  await fetchData();
  cancel();
};
// 计算属性，根据搜索条件过滤表格数据
const filterTableData = computed(() =>
  tableData.value.filter(
    (data) =>
      (!search.value.account ||
        data.account
          .toLowerCase()
          .includes(search.value.account.toLowerCase())) &&
      (!search.value.name ||
        data.name.toLowerCase().includes(search.value.name.toLowerCase()))
  )
);
</script>

<style scoped></style>
