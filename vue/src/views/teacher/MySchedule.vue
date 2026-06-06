<template>
  <div>
    <el-card>
      <template #header><span>我的课表</span></template>

      <el-form :inline="true" style="margin-bottom:16px">
        <el-form-item label="学期">
          <el-select v-model="semester">
            <el-option v-for="s in semesters" :key="s" :label="s" :value="s" />
          </el-select>
        </el-form-item>
      </el-form>

      <ScheduleGrid :schedules="schedules" :loading="loading" :showTeacher="false" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import request from '../../utils/request'
import ScheduleGrid from '../../components/ScheduleGrid.vue'

const schedules = ref([])
const semesters = ref(['2025-2026-1'])
const semester = ref('2025-2026-1')
const loading = ref(false)

watch(semester, loadSchedule)

async function loadSchedule() {
  loading.value = true
  try {
    const data = await request.get(`/teacher/schedules?semester=${semester.value}`)
    schedules.value = data || []
  } catch {
    schedules.value = []
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  try {
    semesters.value = await request.get('/common/colleges/semesters')
  } catch { /* ignore */ }
  loadSchedule()
})
</script>
