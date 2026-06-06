<template>
  <div>
    <el-card style="margin-bottom:20px">
      <template #header>
        <span>
          教师教学任务书
          <el-tag type="success" size="small" style="margin-left:8px" v-if="tasks.length">已发布</el-tag>
        </span>
      </template>
      <el-table :data="tasks" border stripe v-if="tasks.length">
        <el-table-column prop="teacherName" label="教师" width="100" />
        <el-table-column prop="teacherNo" label="工号" width="100" />
        <el-table-column prop="courseName" label="课程" width="150" />
        <el-table-column prop="className" label="班级" width="120" />
        <el-table-column prop="semester" label="学期" width="120" />
        <el-table-column prop="roleType" label="角色" width="80" />
        <el-table-column prop="totalHours" label="总学时" width="80" />
        <el-table-column prop="weeklyHours" label="周学时" width="80" />
        <el-table-column label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 2 ? 'success' : 'info'" size="small">
              {{ row.status === 2 ? '已发布' : '待发布' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-else description="暂无教学任务书数据，请先完成排课并点击「发布教学任务」" />
    </el-card>

    <el-card>
      <template #header><span>班级课表</span></template>
      <el-form :inline="true">
        <el-form-item label="学期">
          <el-select v-model="semester">
            <el-option v-for="s in semesters" :key="s" :label="s" :value="s" />
          </el-select>
        </el-form-item>
        <el-form-item label="班级">
          <el-select v-model="classId" style="width:200px" @change="loadSchedule">
            <el-option v-for="c in classList" :key="c.id" :label="c.className" :value="c.id" />
          </el-select>
        </el-form-item>
      </el-form>

      <ScheduleGrid :schedules="schedules" :loading="loading" :showTeacher="true" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import request from '../../utils/request'
import ScheduleGrid from '../../components/ScheduleGrid.vue'

const tasks = ref([])
const schedules = ref([])
const classList = ref([])
const semesters = ref(['2025-2026-1'])
const semester = ref('2025-2026-1')
const classId = ref(null)
const loading = ref(false)

async function loadSchedule() {
  if (!classId.value) return
  loading.value = true
  try {
    const data = await request.get(`/admin/reports/schedules/class/${classId.value}?semester=${semester.value}`)
    schedules.value = data || []
  } catch {
    schedules.value = []
  } finally {
    loading.value = false
  }
}

watch(semester, async () => {
  loadTasks()
  if (classId.value) loadSchedule()
})

async function loadTasks() {
  try { tasks.value = await request.get('/admin/reports/tasks') } catch { tasks.value = [] }
}

onMounted(async () => {
  try {
    [tasks.value, classList.value, semesters.value] = await Promise.all([
      request.get('/admin/reports/tasks'),
      request.get('/admin/plans/classes'),
      request.get('/admin/reports/semesters')
    ])
  } catch { /* handled */ }
})
</script>
