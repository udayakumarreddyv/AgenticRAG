# Agentic RAG - API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication

The API uses JWT (JSON Web Token) for authentication. Include the token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## Endpoints

### Authentication

#### POST /auth/login
Login with username and password.

**Request Body:**
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 86400000,
  "user": {
    "id": "uuid",
    "username": "admin",
    "email": "admin@agenticrag.com",
    "role": "ADMIN",
    "isActive": true,
    "createdAt": "2024-01-01T00:00:00Z",
    "updatedAt": "2024-01-01T00:00:00Z"
  }
}
```

#### GET /auth/me
Get current user information.

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
{
  "id": "uuid",
  "username": "admin",
  "email": "admin@agenticrag.com",
  "role": "ADMIN",
  "isActive": true,
  "createdAt": "2024-01-01T00:00:00Z",
  "updatedAt": "2024-01-01T00:00:00Z"
}
```

#### POST /auth/logout
Logout current user.

**Headers:**
```
Authorization: Bearer <token>
```

### Documents

#### GET /documents
Get paginated list of documents.

**Query Parameters:**
- `page` (optional): Page number (default: 0)
- `size` (optional): Page size (default: 10)

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
{
  "content": [
    {
      "id": "uuid",
      "filename": "document.pdf",
      "originalFilename": "Company Policy 2024.pdf",
      "contentType": "application/pdf",
      "fileSize": 1024000,
      "status": "INDEXED",
      "uploadedAt": "2024-01-01T00:00:00Z",
      "chunkCount": 15
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0,
  "first": true,
  "last": true
}
```

#### POST /documents/upload
Upload a new document.

**Headers:**
```
Authorization: Bearer <token>
Content-Type: multipart/form-data
```

**Request Body:**
```
file: <binary-file-data>
```

**Response:**
```json
{
  "id": "uuid",
  "filename": "document.pdf",
  "originalFilename": "Company Policy 2024.pdf",
  "contentType": "application/pdf",
  "fileSize": 1024000,
  "status": "UPLOADED",
  "uploadedAt": "2024-01-01T00:00:00Z"
}
```

#### GET /documents/search
Search documents by filename.

**Query Parameters:**
- `q`: Search query
- `page` (optional): Page number (default: 0)
- `size` (optional): Page size (default: 10)

**Headers:**
```
Authorization: Bearer <token>
```

#### DELETE /documents/{documentId}
Delete a document.

**Headers:**
```
Authorization: Bearer <token>
```

### Chat Sessions

#### GET /chat/sessions
Get paginated list of chat sessions.

**Query Parameters:**
- `page` (optional): Page number (default: 0)
- `size` (optional): Page size (default: 10)

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
{
  "content": [
    {
      "id": "uuid",
      "userId": "uuid",
      "title": "Company Policy Questions",
      "description": "Questions about company policies",
      "createdAt": "2024-01-01T00:00:00Z",
      "updatedAt": "2024-01-01T00:00:00Z",
      "messageCount": 5
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0,
  "first": true,
  "last": true
}
```

#### POST /chat/sessions
Create a new chat session.

**Headers:**
```
Authorization: Bearer <token>
Content-Type: application/json
```

**Request Body:**
```json
{
  "title": "New Chat Session"
}
```

**Response:**
```json
{
  "id": "uuid",
  "userId": "uuid",
  "title": "New Chat Session",
  "createdAt": "2024-01-01T00:00:00Z",
  "updatedAt": "2024-01-01T00:00:00Z"
}
```

#### GET /chat/sessions/{sessionId}
Get a specific chat session.

**Headers:**
```
Authorization: Bearer <token>
```

#### DELETE /chat/sessions/{sessionId}
Delete a chat session.

**Headers:**
```
Authorization: Bearer <token>
```

### Chat Messages

#### GET /chat/sessions/{sessionId}/messages
Get messages for a chat session.

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
[
  {
    "id": "uuid",
    "sessionId": "uuid",
    "role": "USER",
    "content": "What is the company vacation policy?",
    "createdAt": "2024-01-01T00:00:00Z"
  },
  {
    "id": "uuid",
    "sessionId": "uuid",
    "role": "ASSISTANT",
    "content": "Based on the company policy document, employees are entitled to...",
    "citations": [
      {
        "documentId": "uuid",
        "documentName": "Company Policy 2024.pdf",
        "chunkContent": "Vacation Policy: Employees are entitled to...",
        "relevanceScore": 0.95,
        "pageNumber": 5
      }
    ],
    "tokenCount": 150,
    "processingTimeMs": 2500,
    "createdAt": "2024-01-01T00:01:00Z"
  }
]
```

#### POST /chat/messages
Send a message to the AI assistant.

**Headers:**
```
Authorization: Bearer <token>
Content-Type: application/json
```

**Request Body:**
```json
{
  "sessionId": "uuid",
  "message": "What is the company vacation policy?",
  "streamResponse": false,
  "context": "Additional context if needed"
}
```

**Response:**
```json
{
  "messageId": "uuid",
  "content": "Based on the company policy document, employees are entitled to...",
  "citations": [
    {
      "documentId": "uuid",
      "documentName": "Company Policy 2024.pdf",
      "chunkContent": "Vacation Policy: Employees are entitled to...",
      "relevanceScore": 0.95,
      "pageNumber": 5
    }
  ],
  "actions": [
    {
      "actionId": "uuid",
      "actionType": "DOCUMENT_SEARCH",
      "description": "Searched company policy documents",
      "result": {
        "documentsFound": 3,
        "relevanceScore": 0.95
      },
      "status": "COMPLETED",
      "createdAt": "2024-01-01T00:01:00Z"
    }
  ],
  "tokenCount": 150,
  "processingTimeMs": 2500,
  "createdAt": "2024-01-01T00:01:00Z",
  "isStreaming": false
}
```

### Health Check

#### GET /health
Check application health.

**Response:**
```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP"
    },
    "diskSpace": {
      "status": "UP"
    }
  }
}
```

## Error Responses

All error responses follow this format:

```json
{
  "timestamp": "2024-01-01T00:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/documents/upload"
}
```

## Rate Limiting

The API implements rate limiting:
- General API endpoints: 10 requests per second
- Login endpoint: 5 requests per minute

Rate limit headers are included in responses:
```
X-RateLimit-Limit: 10
X-RateLimit-Remaining: 9
X-RateLimit-Reset: 1640995200
```

## WebSocket Support

For real-time chat responses, WebSocket connections are supported at:
```
ws://localhost:8080/api/ws/chat
```

**Connection Headers:**
```
Authorization: Bearer <token>
```

**Message Format:**
```json
{
  "type": "CHAT_RESPONSE",
  "data": {
    "content": "Streaming response content...",
    "isComplete": false
  },
  "sessionId": "uuid"
}
```
