// User types
export interface User {
  id: string;
  username: string;
  email: string;
  role: 'ADMIN' | 'USER' | 'VIEWER';
  isActive: boolean;
  createdAt: string;
  updatedAt: string;
}

// Authentication types
export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  token: string;
  tokenType: string;
  expiresIn: number;
  user: User;
}

// Document types
export interface Document {
  id: string;
  filename: string;
  originalFilename: string;
  contentType: string;
  fileSize: number;
  status: 'UPLOADED' | 'PROCESSING' | 'INDEXED' | 'FAILED';
  processingError?: string;
  uploadedAt: string;
  chunkCount?: number;
}

export interface DocumentUploadResponse {
  documentId: string;
  message: string;
}

// Chat types
export interface ChatSession {
  id: string;
  userId: string;
  title: string;
  description?: string;
  createdAt: string;
  updatedAt: string;
  messageCount?: number;
}

export interface ChatMessage {
  id: string;
  sessionId: string;
  role: 'USER' | 'ASSISTANT' | 'SYSTEM';
  content: string;
  citations?: Citation[];
  tokenCount?: number;
  processingTimeMs?: number;
  createdAt: string;
}

export interface Citation {
  documentId: string;
  documentName: string;
  chunkContent: string;
  relevanceScore: number;
  pageNumber?: number;
}

export interface ChatRequest {
  sessionId: string;
  message: string;
  streamResponse?: boolean;
  context?: string;
}

export interface ChatResponse {
  messageId: string;
  content: string;
  citations: Citation[];
  actions: AgentAction[];
  tokenCount: number;
  processingTimeMs: number;
  createdAt: string;
  isStreaming: boolean;
}

// Agent types
export interface AgentAction {
  actionId: string;
  actionType: 'DOCUMENT_SEARCH' | 'DOCUMENT_SUMMARIZE' | 'DATA_EXTRACTION' | 'TICKET_GENERATION' | 'POLICY_COMPARISON' | 'CUSTOM_ACTION';
  description: string;
  result: any;
  status: 'PENDING' | 'RUNNING' | 'COMPLETED' | 'FAILED';
  createdAt: string;
}

// API Response types
export interface ApiResponse<T> {
  data: T;
  message?: string;
  success: boolean;
}

export interface PaginatedResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
  first: boolean;
  last: boolean;
}

// Error types
export interface ApiError {
  message: string;
  status: number;
  timestamp: string;
  path: string;
}

// WebSocket types
export interface WebSocketMessage {
  type: 'CHAT_RESPONSE' | 'AGENT_ACTION' | 'ERROR';
  data: any;
  sessionId: string;
}

// File upload types
export interface FileUploadProgress {
  file: File;
  progress: number;
  status: 'uploading' | 'processing' | 'completed' | 'error';
  error?: string;
}
