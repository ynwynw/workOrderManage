<template>
  <div class="home_view">
    <div class="projectTitle">欢迎使用 {{ projectName }}</div>
    <div class="card_list"></div>
  </div>
</template>

<script setup>
import { inject, nextTick, ref, getCurrentInstance } from 'vue'
const context = getCurrentInstance()?.appContext.config.globalProperties
const projectName = context.$project.projectName
//权限验证
const btnAuth = (e, a) => {
  return context?.$toolUtil.isAuth(e, a)
}
const init = () => {}
init()
</script>
<style lang="scss" scoped>
// 首页盒子
.home_view {
}
.home_view .projectTitle {
}

.showIcons {
  transition: transform 0.3s;
  margin-right: 10px;
}

.showIcons1 {
  transform: rotate(-180deg);
}

// 总数盒子
.count_list {
  // 总数card
  .card_view {
    // card头部
    .el-card__header {
      // 头部盒子
      .index_card_head {
        // 标题
        .card_head_title {
        }
        // 按钮盒子
        .card_head_right {
          // 按钮
          .el-icon {
          }
        }
      }
    }
    // body
    .el-card__body {
      // body盒子
      .count_item {
        // 总数标题
        .count_title {
        }
        // 总数数字
        .count_num {
        }
      }
    }
  }
}

// 统计图盒子
.card_list {
  // 统计图card
  .card_view {
    // 头部
    .el-card__header {
      // 头部盒子
      .index_card_head {
        // 标题
        .card_head_title {
        }
        // 按钮盒子
        .card_head_right {
          // 按钮
          .el-icon {
          }
        }
      }
    }
    // body
    .el-card__body {
      // body盒子
      .card_item {
      }
    }
  }
}
</style>
<style>
.home_view .projectTitle {
  display: none;
}

.home_view .el-card__header {
  display: none;
}

.home_view .count_list {
  display: flex;
  column-gap: 30px;
  order: 1;
  min-width: 30%;
  flex-wrap: wrap;
  align-items: flex-start;
  flex: 1;
}

.home_view {
  padding: 30px;
  display: flex;
  row-gap: 30px;
  column-gap: 30px;
  flex-wrap: wrap;
  background: #fff !important;
}

.home_view .count_list .card_view {
  flex: 1;
  height: 100px;
  min-width: 34%;
  border: 2px solid #ebf2fc;
  border-radius: 0;
  box-shadow: none;
}

.home_view .count_title {
  font-weight: 400;
  font-size: 14px;
  order: 1;
  color: #969696;
}

.home_view .count_num {
  font-size: 30px;
  color: #000000;
}

.home_view .count_item {
  display: flex;
  flex-direction: column;
  padding: 0 60px 0 0;
}

.home_view .card_list {
  order: 4;
  display: grid;
  grid-template-columns: 1fr 1fr;
  column-gap: 30px;
  row-gap: 30px;
  position: relative;
  width: 100%;
}

.home_view .card_list .card_view:first-child {
  position: absolute;
  top: -335px;
  height: 305px;
  width: calc(100% - 530px);
}

.home_view .card_list .card_view:first-child .Echart {
  height: 270px !important;
}

.home_view .count_list .el-card .el-card__body:after {
  content: '';
  width: 50px;
  height: 50px;
  position: absolute;
  right: 26px;
  top: 26px;
  background-image: url(http://localhost:8080/workOrderManage/file/cede8d8761ae48dbb08b5686c72190b2.webp);
  background-size: 100% 100%;
}

.home_view .count_list .el-card__body {
  position: relative;
}

.chart-item {
  order: 3;
  flex: 1;
  min-width: 30%;
  box-shadow: none !important;
  border-radius: 0px 0px 0px 0px;
  border: 2px solid #ebf2fc;
}

.chart-item .el-card__body {
  padding: 0;
}
.home-calendar {
  border: 0px solid rgb(238, 238, 238);
  box-shadow: rgba(0, 0, 0, 0.1) 0px 0px 0px;
  margin: 0px auto 30px;
  border-radius: 0px;
  color: rgb(102, 102, 102);
  background: none;
  width: calc(100% - 310px);
  font-size: inherit;
  height: auto;
  flex: 1;
}
.home-calendar .header {
  padding: 17px 40px;
  border-color: rgba(126, 96, 16, 0.1);
  flex-wrap: wrap;
  background: linear-gradient(
    90deg,
    rgb(203, 237, 255) 0%,
    rgb(132, 251, 255) 50%,
    rgb(184, 223, 166) 100%
  );
  border-width: 0px 0px 1px;
  display: flex;
  width: 100%;
  border-style: solid;
  justify-content: space-between;
  height: auto;
}
.home-calendar .header .btn {
  cursor: pointer;
  border: 0px solid rgb(153, 153, 153);
  padding: 0px 0px 0px 12px;
  align-items: center;
  color: rgb(102, 102, 102);
  border-radius: 4px;
  display: flex;
  width: auto;
  font-size: inherit;
  justify-content: center;
}
.home-calendar .header .title {
  padding: 0px 10px;
  font-size: 22px;
  align-items: center;
  justify-content: center;
  display: flex;
  color: rgb(51, 51, 51);
}
.home-calendar table {
  width: 100%;
  padding: 0px 0px 20px;
  height: auto;
}
.home-calendar tbody,
.home-calendar thead {
  width: 100%;
}
.home-calendar tr {
  width: 100%;
  align-items: center;
  justify-content: center;
  display: flex;
}
.home-calendar th {
  align-items: center;
  flex: 1;
  display: flex;
  line-height: 50px;
  justify-content: center;
}
.home-calendar td {
  cursor: pointer;
  padding: 6px 12px 12px;
  flex: 1;
  display: flex;
  justify-content: center;
  text-align: center;
  height: 56px;
}
.home-calendar {
  order: 2;
  min-width: 500px;
  margin: 0;
  min-height: 400px;
  background: #fff;
  padding: 0;
  border-radius: 0px 0px 0px 0px;
  border: 2px solid #ebf2fc;
}
.home-calendar .header {
  background: var(--theme);
  border-radius: 0px 0px 30px 30px;
}

.home-calendar .header * {
  color: #fff !important;
}

.home-calendar table {
  font-size: 15px;
  line-height: 15px;
}
.home-calendar .old {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  text-overflow: ellipsis;
}
</style>
