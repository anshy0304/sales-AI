import apiClient from './client'

// Uploads (and the job trigger itself) can take a few seconds longer than
// the client's default 10s timeout -- same reasoning as the chat/explain
// endpoints elsewhere in this app.
const PIPELINE_TIMEOUT_MS = 60000

export async function uploadPipelineFiles(files) {
  const formData = new FormData()
  files.forEach((file) => formData.append('files', file))
  const { data } = await apiClient.post('/pipeline/upload', formData, {
    timeout: PIPELINE_TIMEOUT_MS,
  })
  return data
}

export async function triggerPipeline() {
  const { data } = await apiClient.post('/pipeline/trigger', null, {
    timeout: PIPELINE_TIMEOUT_MS,
  })
  return data
}

export async function uploadAndTriggerPipeline(files) {
  const formData = new FormData()
  files.forEach((file) => formData.append('files', file))
  const { data } = await apiClient.post('/pipeline/upload-and-trigger', formData, {
    timeout: PIPELINE_TIMEOUT_MS,
  })
  return data
}

export async function getPipelineStatus(runId) {
  const { data } = await apiClient.get(`/pipeline/status/${runId}`, {
    timeout: 20000,
  })
  return data
}
