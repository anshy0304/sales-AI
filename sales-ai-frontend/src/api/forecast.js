import apiClient from './client'

export async function getProducts() {
  // Opens its own Databricks connection server-side (a few seconds of
  // overhead on its own); give it more room than the client's 10s default.
  const { data } = await apiClient.get('/products', { timeout: 20000 })
  return data
}

export async function getStores() {
  const { data } = await apiClient.get('/stores', { timeout: 20000 })
  return data
}

export async function getForecastWithHistory(productId, storeId, historyDays = 90) {
  const { data } = await apiClient.get('/forecast', {
    params: {
      product_id: productId,
      store_id: storeId,
      include_history: true,
      history_days: historyDays,
    },
  })
  return data
}

export async function explainForecast(productId, storeId, userQuestion) {
  // Multiple Databricks queries plus an LLM call routinely take well over the
  // client's default 10s timeout -- give this one significantly more room.
  const { data } = await apiClient.post(
    '/forecast/explain',
    {
      product_id: productId,
      store_id: storeId,
      user_question: userQuestion,
    },
    { timeout: 60000 },
  )
  return data
}
