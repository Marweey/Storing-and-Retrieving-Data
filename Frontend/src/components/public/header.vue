<template>
    <el-header class="header">
        <!-- Logo -->
        <div class="logo">
            <!-- 限制 Logo 图片宽度，避免挤压标题 -->
            <img
                    src="https://template.cityu.edu.hk/template/logo/CityU/CityU_Horizontal_Logo_CMYK.svg"
                    alt="Logo"
                    class="logo-img"
            >
            <span class="title">Campus Activity Review Management System</span>
        </div>

        <el-dropdown @command="handleCommand" size="large">
            <div class="avatar-container">
                <el-icon color="#ffffff" size="20px">
                    <User />
                </el-icon>
                <span class="username" style="font-size: 16px;">{{ name }}</span>
                <el-icon color="#ffffff" size="16px">
                    <ArrowDownBold />
                </el-icon>
            </div>
            <template #dropdown>
                <el-dropdown-menu>
                    <EditProfile />
                    <StudentProfile :student_id="student_id" />
                    <el-dropdown-item command="exit">Exit</el-dropdown-item>
                </el-dropdown-menu>
            </template>
        </el-dropdown>
    </el-header>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus'
import EditProfile from '@/views/public/editProfile.vue'
import StudentProfile from '@/components/student/StudentProfile.vue'
import { User, ArrowDownBold } from '@element-plus/icons-vue' // 补充引入图标（避免报错）

const router = useRouter()
const name = sessionStorage.getItem('name')
const student_id = sessionStorage.getItem("account");

const handleCommand = (command: string | number | object) => {
    switch (command) {
        case "exit":
            ElMessageBox.confirm(
                '您确认要登出?',
                '警告',
                {
                    confirmButtonText: '确认',
                    cancelButtonText: '取消',
                    type: 'warning',
                }
            )
                .then(() => {
                    ElMessage({
                        type: 'success',
                        message: '成功登出',
                    })
                    handleLogout()
                })
                .catch(() => {
                    ElMessage({
                        type: 'info',
                        message: '取消登出',
                    })
                })
            break;
        default:
            break;
    }

    function handleLogout() {
        sessionStorage.clear();
        router.replace("/")
    }
}
</script>

<style scoped>
.header {
    background-image: linear-gradient(to right,#fff 0, #DF7433 25%, #DA562B 50%, #CC103C 75%, #9F0D43 100%);
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 20px;
    position: relative;
    z-index: 2;
    height: 80px; /* 固定头部高度，避免内容溢出 */
}

.logo {
    display: flex;
    align-items: center;
    flex: 1; /* 让 logo 容器占据剩余空间（关键） */
    gap: 20px; /* 增加图片和标题的间距，替代 margin-left */
}

/* 限制 Logo 宽度，避免挤压标题 */
.logo-img {
    width: 200px; /* 根据实际需求调整，比如 180px/220px */
    height: auto;
}

.title {
    color: #fff;
    font-size: 20px;
    white-space: nowrap; /* 强制文字不换行（可选，也可设为 normal 允许换行） */
    overflow: hidden; /* 超出隐藏（可选） */
    text-overflow: ellipsis; /* 超出显示省略号（可选） */
    min-width: 300px; /* 给标题最小宽度，避免被过度挤压 */
}

.avatar-container {
    display: flex;
    align-items: center;
    white-space: nowrap; /* 头像区域文字不换行 */
}

.username {
    color: #fff;
    margin-left: 10px;
    margin-right: 10px;
}
</style>