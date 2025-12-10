<template>
    <div id="app">
        <el-container class="app-container">
            <!-- Header -->
            <Header></Header>
            <el-container class="main-container">
                <!-- Sidebar -->
                <el-menu :router="true" :default-active="defaultActive" @select="handleMenuSelect"
                    background-color="#bf165e" :collapse="isCollapse" :unique-opened="true" :default-openeds="[0]">
                    <!-- Iterate over menuItems array -->
                    <template v-for="(menuItem, index) in menuItems" :key="index">
                        <el-sub-menu v-if="menuItem.submenu" :index="index" :default-active="defaultActive">
                            <template #title>
                                <span class="menu-item">
                                    <el-icon>
                                        <Search />
                                    </el-icon>
                                    {{ menuItem.text }}
                                </span>
                            </template>
                            <!-- Iterate over submenu items -->
                            <template v-for="(subItem, subIndex) in menuItem.items" :key="subIndex">
                                <el-tooltip :content="subItem.tooltip" effect="dark" placement="right">
                                    <el-menu-item :index="subItem.index" class="menu-item">
                                        <el-icon>
                                            <EditPen />
                                        </el-icon>
                                        {{ subItem.text }}
                                    </el-menu-item>
                                </el-tooltip>
                            </template>
                        </el-sub-menu>
                        <el-tooltip v-else :content="menuItem.tooltip" effect="dark" placement="right">
                            <el-menu-item :index="menuItem.index" class="menu-item">
                                <el-icon>
                                    <Edit />
                                </el-icon>
                                {{ menuItem.text }}
                            </el-menu-item>
                        </el-tooltip>
                    </template>
                </el-menu>
                <!-- Main content -->
                <el-main class="main-content">
                    <!-- Router view -->
                    <router-view></router-view>
                </el-main>
                <!-- Footer -->
                <Footer></Footer>
            </el-container>
        </el-container>
    </div>
</template>

<script setup lang="ts">
import Header from '@/components/public/header.vue'
import Footer from '@/components/public/footer.vue'
import { RouterView, useRouter } from 'vue-router';
import { ref } from 'vue';
import { onMounted } from 'vue';
import { EditPen } from '@element-plus/icons-vue';

// Declare array to store menu items
const menuItems = ref([
    {
        index: '1',
        text: 'Activity Trace',
        submenu: true,
        items: [
            { index: '/allThesisTeacher', tooltip: 'All Activities', text: 'All Activities' },
            { index: '/approveProposal', tooltip: 'Approve Proposal', text: 'Approve Proposal' },
            { index: '/approveDraft', tooltip: 'Approve Draft', text: 'Approve Draft' },
            { index: '/reviewResult', tooltip: 'Review Result', text: 'Review Result' },
            { index: '/approveDefense', tooltip: 'Approve Defense', text: 'Approve Defense' },
            { index: '/defenseResolution', tooltip: 'Defense Resolution', text: 'Defense Resolution' },
            { index: '/approveDeferred', tooltip: 'Approve Deferred', text: 'Approve Deferred' },
        ],
    },
    {
        index: '/studentList',
        tooltip: 'organizer information',
        text: 'organizer information',

    },
    {
        index: '2',
        text: 'Session',
        submenu: true,
        items: [
            { index: { name: 'TeacherLaunchSession' }, tooltip: 'Initiate a session', text: 'Initiate a session' },
            { index: { name: 'TeacherResponseSession' }, tooltip: 'Response a session', text: 'Response a session' },
        ],
    },
    {
        index: '/reviewManagement',
        tooltip: 'Review Management',
        text: 'Review Management',

    },
    {
        index: '3',
        text: 'Activity Defense Management',

        submenu: true,
        items: [
            { index: '/preliminaryResolution', tooltip: 'Preliminary Resolution', text: 'Preliminary Resolution' },
            { index: '/modifyResolution', tooltip: 'Modify Resolution', text: 'Modify Resolution' },
            { index: '/formalSubmission', tooltip: 'Formal Submission', text: 'Formal Submission' },
            { index: '/deferredApproval', tooltip: 'Deferred Approval', text: 'Deferred Approval' },
        ],
    },
]);

// Default active menu item
const defaultActive = ref('/allThesisTeacher');

// Handle menu selection
const handleMenuSelect = (index: string) => {
    // router.push(index);
};

const isCollapse = ref(false);

const router = useRouter();

onMounted(() => {
    // Update defaultActive when the page component is mounted
    router.push(defaultActive.value);
});
</script>

<style scoped>
/* Styles remain the same */
#app {
    height: 100vh;
    /* 使整个页面占满视口 */
    margin: 0;
    /* 去除默认的 margin */
}

.app-container {
    display: flex;
    flex-direction: column;
    height: 100%;
    /* 使容器占满 #app 的高度 */
}

.main-container {
    position: relative;
    /* 设置主容器为相对定位 */
    flex: 1;
    /* 使 main-container 占据剩余空间 */
}

.sidebar:not(.el-menu--collapse) {
    width: 200px;
    min-height: 400px;
    background-color: #73116f;
    height: 100%;
}

.menu-item {
    color: #ccc;
    /* 设置字体颜色为灰色 */
    display: flex;
    align-items: center;
    /* 将图标与文字垂直居中 */
}

.menu-item.is-active {
    background-color: #9F0D43;
    /* 设置被选中标签的背景颜色 */
    color: #fff;
    /* 设置字体颜色为白色 */
}

.menu-icon {
    margin-right: 10px;
    /* 图标与文字之间的间距 */
    font-size: 16px;
    /* 图标大小 */
}

.main-content {
    position: relative;
    /* 设置主内容为相对定位 */
    padding-bottom: 40px;
    /* 留出底部沉底块的空间 */
}
</style>

<style>
.el-sub-menu .el-sub-menu__icon-arrow {
    color: white;
}
</style>