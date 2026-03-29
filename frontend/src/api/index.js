import axios from 'axios'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// Document APIs
export const getDocuments = () => request.get('/documents')
export const getDocument = (id) => request.get(`/documents/${id}`)
export const createDocument = (data) => request.post('/documents', data)
export const updateDocument = (id, data) => request.put(`/documents/${id}`, data)
export const deleteDocument = (id) => request.delete(`/documents/${id}`)

// Comment APIs
export const getComments = (documentId) => request.get(`/comments/document/${documentId}`)
export const addComment = (data) => request.post('/comments', data)
export const deleteComment = (id) => request.delete(`/comments/${id}`)

export default request
