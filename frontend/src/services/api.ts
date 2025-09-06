import axios, { AxiosInstance, AxiosResponse } from 'axios';
import { 
  LoginRequest, 
  LoginResponse, 
  User, 
  Document, 
  ChatSession, 
  ChatMessage, 
  ChatRequest, 
  ChatResponse,
  PaginatedResponse,
  ApiError 
} from '../types';

class ApiService {
  private api: AxiosInstance;

  constructor() {
    this.api = axios.create({
      baseURL: '/api',
      timeout: 30000,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Request interceptor to add auth token
    this.api.interceptors.request.use(
      (config) => {
        const token = localStorage.getItem('token');
        if (token) {
          config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
      },
      (error) => {
        return Promise.reject(error);
      }
    );

    // Response interceptor to handle errors
    this.api.interceptors.response.use(
      (response: AxiosResponse) => response,
      (error) => {
        if (error.response?.status === 401) {
          localStorage.removeItem('token');
          localStorage.removeItem('user');
          window.location.href = '/login';
        }
        return Promise.reject(error);
      }
    );
  }

  // Authentication
  async login(credentials: LoginRequest): Promise<LoginResponse> {
    const response = await this.api.post<LoginResponse>('/auth/login', credentials);
    return response.data;
  }

  async getCurrentUser(): Promise<User> {
    const response = await this.api.get<User>('/auth/me');
    return response.data;
  }

  async logout(): Promise<void> {
    await this.api.post('/auth/logout');
  }

  // Documents
  async getDocuments(page: number = 0, size: number = 10): Promise<PaginatedResponse<Document>> {
    const response = await this.api.get<PaginatedResponse<Document>>(
      `/documents?page=${page}&size=${size}`
    );
    return response.data;
  }

  async uploadDocument(file: File, onProgress?: (progress: number) => void): Promise<Document> {
    const formData = new FormData();
    formData.append('file', file);

    const response = await this.api.post<Document>('/documents/upload', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
      onUploadProgress: (progressEvent) => {
        if (onProgress && progressEvent.total) {
          const progress = Math.round((progressEvent.loaded * 100) / progressEvent.total);
          onProgress(progress);
        }
      },
    });
    return response.data;
  }

  async deleteDocument(documentId: string): Promise<void> {
    await this.api.delete(`/documents/${documentId}`);
  }

  async searchDocuments(query: string, page: number = 0, size: number = 10): Promise<PaginatedResponse<Document>> {
    const response = await this.api.get<PaginatedResponse<Document>>(
      `/documents/search?q=${encodeURIComponent(query)}&page=${page}&size=${size}`
    );
    return response.data;
  }

  // Chat Sessions
  async getChatSessions(page: number = 0, size: number = 10): Promise<PaginatedResponse<ChatSession>> {
    const response = await this.api.get<PaginatedResponse<ChatSession>>(
      `/chat/sessions?page=${page}&size=${size}`
    );
    return response.data;
  }

  async createChatSession(title: string): Promise<ChatSession> {
    const response = await this.api.post<ChatSession>('/chat/sessions', { title });
    return response.data;
  }

  async getChatSession(sessionId: string): Promise<ChatSession> {
    const response = await this.api.get<ChatSession>(`/chat/sessions/${sessionId}`);
    return response.data;
  }

  async deleteChatSession(sessionId: string): Promise<void> {
    await this.api.delete(`/chat/sessions/${sessionId}`);
  }

  // Chat Messages
  async getChatMessages(sessionId: string): Promise<ChatMessage[]> {
    const response = await this.api.get<ChatMessage[]>(`/chat/sessions/${sessionId}/messages`);
    return response.data;
  }

  async sendMessage(request: ChatRequest): Promise<ChatResponse> {
    const response = await this.api.post<ChatResponse>('/chat/messages', request);
    return response.data;
  }

  // Health check
  async healthCheck(): Promise<{ status: string }> {
    const response = await this.api.get<{ status: string }>('/health');
    return response.data;
  }
}

export const apiService = new ApiService();
export default apiService;
