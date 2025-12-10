<template>
  <div>
    <div class="button-container">
      <div class="left-buttons">
        <button class="addButton" @click="addRow">
          <span>
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" width="20" height="20">
              <path fill="none" d="M0 0h24v24H0z"></path>
              <path fill="currentColor" d="M11 11V5h2v6h6v2h-6v6h-2v-6H5v-2z"></path>
            </svg>
            Add
          </span>
        </button>
        <button class="refreshButton" type="button" @click="refresh">
          <span class="button__text">Refresh</span>
          <span class="button__icon"><svg xmlns="http://www.w3.org/2000/svg" width="48" viewBox="0 0 48 48" height="48"
              class="svg">
              <path
                d="M35.3 12.7c-2.89-2.9-6.88-4.7-11.3-4.7-8.84 0-15.98 7.16-15.98 16s7.14 16 15.98 16c7.45 0 13.69-5.1 15.46-12h-4.16c-1.65 4.66-6.07 8-11.3 8-6.63 0-12-5.37-12-12s5.37-12 12-12c3.31 0 6.28 1.38 8.45 3.55l-6.45 6.45h14v-14l-4.7 4.7z">
              </path>
              <path fill="none" d="M0 0h48v48h-48z"></path>
            </svg></span>
        </button>
        <p>Total maximum score: {{ totalMaxScore }}</p>
      </div>
      <el-button type="success" class="submitButton" @click="preserve">Save</el-button>
    </div>
    <el-table v-loading="loading" v-if="!loading" :data="tableData" style="width: 100%" stripe border height="550"
      :header-cell-style="{ backgroundColor: '#FCE5D8' }" :default-sort="{ prop: 'student_id', order: 'increncing' }">
      <el-table-column label="Serial number" sortable align="center" type="index" width="100px"></el-table-column>
      <el-table-column label="Evaluation project" prop="reviewItem" align="center" width="300px"></el-table-column>
      <el-table-column label="Evaluation elements" prop="reviewElement" align="center"></el-table-column>
      <el-table-column label="Full marks for individual items" prop="maxScore" align="center" width="100px">
      </el-table-column>

      <el-table-column label="Operations" align="center" #default="scope" width="200px">
        <el-button type="primary" plain @click="openDialog(scope.row)">Edit</el-button>
        <el-button type="warning" plain @click="deleteRow(scope.$index)">Delete</el-button>
      </el-table-column>
    </el-table>
  </div>

  <el-dialog v-model="dialogVisible" :title="title" width="40%" :before-close="handleClose" center
    :append-to-body="true">
    <el-form :model="dialogTableData" label-width="auto">
      <el-form-item label="Evaluation project">
        <el-input v-model="dialogTableData.reviewItem" />
      </el-form-item>
      <el-form-item label="Evaluation elements">
        <el-input v-model="dialogTableData.reviewElement" :rows="5" type="textarea" />
      </el-form-item>
      <el-form-item label="Full marks for individual items">
        <el-input-number v-model="dialogTableData.maxScore" :min="0" :max="100" size="small" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="cancel">Cancel</el-button>
        <el-button type="primary" @click="submit"> submit </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from "vue";
import { ElMessageBox, ElMessage } from "element-plus";
import { getReviewRules, updateReviewRule } from "@/services/registrar"; // 导入获取学生的方法
import { Search } from "@element-plus/icons-vue";
import StudentInfo from "@/views/public/studentInfo.vue";

interface rule {
  reviewItem: string;
  reviewElement: string;
  maxScore: number;
}
interface dialogDate {
  reviewItem: string;
  reviewElement: string;
  maxScore: number;
}
const dialogVisible = ref(false);
const dialogTableData = ref<dialogDate>({
  reviewItem: "",
  reviewElement: "",
  maxScore: 0,
});
const totalMaxScore = computed(() => {
  return tableData.value.reduce((sum, current) => sum + current.maxScore, 0);
});
const title = ref("");

const handleClose = (done: () => void) => {
  done();
};

// 使用ref创建响应式变量
const loading = ref(true);
const search = ref({
  account: "",
  name: "",
});

const fetchData = async () => {
  try {
    tableData.value = await getReviewRules(); // 更新 tableData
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
const openDialog = (row: rule) => {
  title.value = "Rule modification";
  dialogTableData.value.reviewItem = row.reviewItem;
  dialogTableData.value.reviewElement = row.reviewElement;
  dialogTableData.value.maxScore = row.maxScore;
  dialogVisible.value = true;
};
const addRow = () => {
  title.value = "Rule addition";
  dialogTableData.value = {
    reviewItem: "",
    reviewElement: "",
    maxScore: 0,
  };
  dialogVisible.value = true;
};
// 使用ref创建响应式变量
const tableData = ref<rule[]>([]);

const cancel = () => {
  dialogTableData.value = {
    reviewItem: "",
    reviewElement: "",
    maxScore: 0,
  };

  dialogVisible.value = false;
};
const preserve = async () => {
  if (totalMaxScore.value !== 100) {
    ElMessageBox.alert(
      "The total score must be equal to 100 points. Please check and modify the scores in the review rules",
      "Save error", // 错误对话框的标题
      {
        confirmButtonText: "confirm",
        type: "error", // 使用错误类型的图标
      }
    );
    return; // 提前退出函数，不执行保存操作
  }
  ElMessageBox.confirm(
    "Are you sure you want to save the review rules？", // 显示的消息内容
    "Warning", // 对话框的标题
    {
      confirmButtonText: "confirm",
      cancelButtonText: "Cancel",
      type: "warning", // 使用警告类型的图标
    }
  )
    .then(() => {
      // 用户点击“确定”
      updateReviewRule(tableData.value);
      ElMessage.success("Saved successfully！")
    })
    .catch(() => {
      // 用户点击“取消”或关闭对话框
      console.log("The save operation has been cancelled");
    });
};
const deleteRow = (index: number) => {
  ElMessageBox.confirm(
    "Must this rule be deleted？", // 显示的消息内容
    "Warning", // 对话框的标题
    {
      confirmButtonText: "confirm",
      cancelButtonText: "Cancel",
      type: "warning", // 使用警告类型的图标
    }
  )
    .then(() => {
      // 用户点击“确定”
      ElMessage.success("Deleted successfully")
      tableData.value.splice(index, 1);
    })
    .catch(() => {
      // 用户点击“取消”或关闭对话框
      console.log("The deletion operation has been cancelled");
    });
};
const submit = () => {
  if (dialogTableData.value.reviewElement == '' || dialogTableData.value.reviewItem == ''){
    ElMessage.error("Please fill in the evaluation items and elements completely")
    return;
  }
  const index = tableData.value.findIndex(
    (item) => item.reviewItem === dialogTableData.value.reviewItem
  );
  if (index !== -1) {
    // 更新该行的数据
    tableData.value[index] = { ...dialogTableData.value };
  } else {
    tableData.value.push({ ...dialogTableData.value });
  }
  ElMessage.success("The rule modification was successful")
  cancel();
};

const refresh = async () => {
  ElMessageBox.confirm(
    "Are you sure you want to refresh the data? This will reload all the data in the table.",
    "Refresh the data",
    {
      confirmButtonText: "confirm",
      cancelButtonText: "cancel",
      type: "warning",
    }
  )
    .then(() => {
      fetchData(); // 当用户确认时，调用 fetchData 函数加载数据
      ElMessage.success("Refresh successful")
    })
    .catch(() => {
      console.log("The refresh operation has been cancelled");
      // 这里可以添加用户取消操作的后续处理逻辑
    });
};
</script>

<style scoped>
.addButton {
  height: 35px;
  width: 75px;
  border: 2px solid #24b4fb;
  background-color: #24b4fb;
  border-radius: 0.7em;
  padding: 0.3em 0.4em 0.5em 0.2em;
  transition: all ease-in-out 0.2s;
  font-size: 15px;
}

.addButton span {
  display: flex;
  justify-content: center;
  align-items: center;
  color: #fff;
  font-weight: 450;
}

.addButton:hover {
  background-color: #0071e2;
}

.refreshButton {
  position: relative;
  width: 75px;
  height: 35px;
  cursor: pointer;
  display: flex;
  align-items: center;
  border: 2px solid #24b4fb;
  border-radius: 0.7em;
  background-color: #24b4fb;
  overflow: hidden;
}

.refreshButton,
.button__icon,
.button__text {
  transition: all 0.3s;
}

.refreshButton .button__text {
  transform: translateX(16px);
  color: #fff;
  font-weight: 450;
  font-size: 15px;
}

.refreshButton .button__icon {
  position: absolute;
  transform: translateX(100px);
  height: 100%;
  width: 39px;
  background-color: #0078e8;
  display: flex;
  align-items: center;
  justify-content: center;
}

.refreshButton .svg {
  width: 20px;
  fill: #fff;
}

.refreshButton:hover {
  background: #0078e8;
}

.refreshButton:hover .button__text {
  color: transparent;
}

.refreshButton:hover .button__icon {
  width: 30px;
  transform: translateX(15px);
}

.refreshButton:active .button__icon {
  background-color: #006cd0;
}

.refreshButton:active {
  border: 1px solid #006cd0;
}

.button-container {
  display: flex;
  height: 50px;
  justify-content: space-between;
}

.button-container .addButton,
.button-container .refreshButton,
.submitButton {
  margin: 5px;
}

.submitButton {
  height: 35px;
  width: 75px;
  font-size: 15px;
  border-radius: 0.7em;
  padding: 0.8em 0.4em 0.5em 0.4em;
}

.left-buttons {
  display: flex;
  /* 确保左侧按钮紧挨在一起 */
}
</style>
