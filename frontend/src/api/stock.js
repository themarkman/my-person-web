import request from './index'

// 股票相关接口
export const getStocks = () => {
  return request.get('/stocks')
}

export const getStock = (id) => {
  return request.get(`/stocks/${id}`)
}

export const createStock = (data) => {
  return request.post('/stocks', data)
}

export const updateStock = (id, data) => {
  return request.put(`/stocks/${id}`, data)
}

export const deleteStock = (id) => {
  return request.delete(`/stocks/${id}`)
}

// 股票价格相关接口
export const getStockPrices = (stockId) => {
  return request.get(`/stocks/${stockId}/prices`)
}

export const getStockPricesLast30Days = (stockId) => {
  return request.get(`/stocks/${stockId}/prices/last30days`)
}

export const createStockPrice = (stockId, data) => {
  return request.post(`/stocks/${stockId}/prices`, data)
}

export const createStockPricesBatch = (stockId, data) => {
  return request.post(`/stocks/${stockId}/prices/batch`, data)
}

export const deleteStockPrice = (id) => {
  return request.delete(`/stocks/prices/${id}`)
}

// 股票分析相关接口
export const getStockAnalyses = (stockId) => {
  return request.get(`/stocks/${stockId}/analyses`)
}

export const getStockAnalysisByDate = (stockId, date) => {
  return request.get(`/stocks/${stockId}/analyses/date/${date}`)
}

export const createStockAnalysis = (stockId, data) => {
  return request.post(`/stocks/${stockId}/analyses`, data)
}

export const createStockAnalysesBatch = (stockId, data) => {
  return request.post(`/stocks/${stockId}/analyses/batch`, data)
}

export const updateStockAnalysis = (id, data) => {
  return request.put(`/stocks/analyses/${id}`, data)
}

export const deleteStockAnalysis = (id) => {
  return request.delete(`/stocks/analyses/${id}`)
}
