<template>
    <div class="bottom-block">
        City University of Hong Kong
    </div>
</template>

<script setup>
import { ref } from 'vue';

</script>


<style>
.bottom-block {
    position: fixed;
    /* 固定定位 */
    bottom: 0;
    /* 距离底部距离为0 */
    left: 0;
    /* 距离左侧距离为0 */
    width: 100%;
    /* 宽度占满整个页面 */
    background-image: linear-gradient(to left,#fff 0, #DF7433 25%, #DA562B 50%, #CC103C 75%, #9F0D43 100%);
    color: #fff;
    text-align: center;
    padding: 10px 0;
    box-shadow: 0px -5px 5px rgba(0, 0, 0, 0.1);
    /* 添加阴影效果 */
    z-index: 9;
}
</style>