# 🚀 Agentic RAG - AI-Powered Knowledge Assistant

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-18-blue.svg)](https://reactjs.org/)
[![TypeScript](https://img.shields.io/badge/TypeScript-5.2-blue.svg)](https://www.typescriptlang.org/)

## 🎯 Overview

**Agentic RAG** is an enterprise-ready AI Knowledge Assistant that combines Retrieval-Augmented Generation (RAG) with agentic reasoning to provide intelligent document search and analysis capabilities. The system goes beyond simple document retrieval by enabling multi-step reasoning, action execution, and proactive suggestions.

## ✨ Key Features

### ✅ Implemented Features
- 🏗️ **Complete Project Structure** - Full-stack application with Docker setup
- 📄 **Document Management** - Multi-format support (PDF, Word, text, Markdown)
- 🔍 **Vector Database Integration** - PostgreSQL with pgvector extension
- 🔐 **Authentication Framework** - JWT-based auth with role-based access control
- 📊 **User Dashboard** - Basic dashboard with navigation and user management
- 🐳 **Docker Deployment** - Complete containerization with Docker Compose
- 📚 **Comprehensive Documentation** - Setup guides, API docs, and architecture

### 🚧 In Development
- 🤖 **Intelligent Chat Interface** - Natural language queries with context-aware responses
- 🧠 **Agentic Reasoning** - Multi-step reasoning and action execution
- ⚡ **Real-time Streaming** - WebSocket-based response streaming
- 🎯 **Smart Actions** - Document summarization, data extraction, ticket generation
- 🔍 **RAG Pipeline** - Embedding generation and semantic search implementation

## 🏗️ Architecture

```mermaid
graph TB
    subgraph "Frontend Layer"
        UI[React Frontend]
        Chat[Chat Interface]
        Upload[Document Upload]
        Dashboard[User Dashboard]
    end
    
    subgraph "Backend Layer"
        API[Spring Boot API]
        Auth[Authentication Service]
        DocService[Document Service]
        ChatService[Chat Service]
        AgentService[Agent Service]
    end
    
    subgraph "AI Layer"
        Embedding[Embedding Model]
        LLM[Large Language Model]
        Agent[Agentic Framework]
        RAG[RAG Pipeline]
    end
    
    subgraph "Data Layer"
        Postgres[(PostgreSQL)]
        VectorDB[(Vector Database)]
        FileStorage[(File Storage)]
    end
    
    UI --> API
    Chat --> ChatService
    Upload --> DocService
    Dashboard --> API
    
    API --> Auth
    API --> DocService
    API --> ChatService
    API --> AgentService
    
    DocService --> Embedding
    DocService --> VectorDB
    
    ChatService --> RAG
    RAG --> VectorDB
    RAG --> LLM
    RAG --> Agent
    
    AgentService --> Agent
    Agent --> LLM
```

## 🛠️ Tech Stack

### Backend
- **Java 17** - Modern Java features
- **Spring Boot 3.2** - Application framework
- **Spring Security** - Authentication & authorization
- **PostgreSQL** - Database with pgvector extension
- **Redis** - Caching and session storage
- **LangChain4j** - AI/ML framework
- **Apache Tika** - Document processing

### Frontend
- **React 18** - UI framework
- **TypeScript** - Type safety
- **Material-UI** - Component library
- **React Query** - State management
- **Socket.io** - WebSocket communication

### DevOps
- **Docker** - Containerization
- **Docker Compose** - Multi-container orchestration
- **Nginx** - Reverse proxy
- **Flyway** - Database migrations

## 🚀 Quick Start

### Prerequisites
- Docker & Docker Compose
- OpenAI API Key

### 1. Clone the Repository
```bash
git clone <repository-url>
cd AgenticRAG
```

### 2. Configure Environment
```bash
cp env.example .env
# Edit .env with your OpenAI API key
```

### 3. Start the Application
```bash
docker-compose up -d
```

### 4. Access the Application
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api
- **API Docs**: http://localhost:8080/api/swagger-ui.html

### 5. Default Login
- **Username**: `admin`
- **Password**: `admin123`

## 📊 Current Project Status

### ✅ What's Ready to Use
- **Complete Project Structure**: Full-stack application with proper organization
- **Database Schema**: All entities, relationships, and migrations ready
- **Docker Setup**: Multi-container environment with PostgreSQL, Redis, Nginx
- **Authentication Framework**: JWT-based auth structure with role management
- **API Structure**: REST endpoints defined with proper DTOs and repositories
- **Frontend Foundation**: React app with Material-UI, routing, and basic components
- **Documentation**: Comprehensive setup guides and API documentation

### 🚧 What Needs Implementation
- **AI Services**: RAG pipeline, embedding generation, LLM integration
- **Chat Functionality**: Real-time messaging and response generation
- **Document Processing**: File upload, parsing, and indexing
- **Agentic Reasoning**: Multi-step reasoning and action execution
- **WebSocket Streaming**: Real-time communication for chat responses

### 🎯 Ready for Development
The project provides a solid foundation with:
- All database models and relationships
- Complete API structure and endpoints
- Docker environment for local development
- Authentication and security framework
- Frontend component structure
- Comprehensive documentation

**You can start implementing the AI features immediately using the existing structure!**

## 📚 Documentation

- [📖 Setup Guide](docs/setup-guide.md) - Complete installation guide
- [🏗️ Architecture Overview](docs/architecture-overview.md) - System design
- [🔌 API Documentation](docs/api-documentation.md) - API reference
- [📋 Project Overview](docs/project-overview.md) - Detailed project info

## 🔑 Core Features

### 1. ✅ Document Upload & Processing (Foundation Ready)
- **Implemented**: Database schema, entity models, repository interfaces
- **Ready for**: File upload endpoints, document processing pipeline
- **Supports**: PDF, Word, text, and Markdown files
- **Database**: PostgreSQL with pgvector extension for embeddings

### 2. 🚧 Intelligent Chat Interface (In Development)
- **Implemented**: Chat session and message entities, API structure
- **In Progress**: Natural language query processing
- **Planned**: Context-aware responses with citations
- **Planned**: Real-time streaming responses via WebSocket

### 3. 🚧 Agentic Reasoning (Framework Ready)
- **Implemented**: Agent action entities and database schema
- **In Progress**: Multi-step query processing framework
- **Planned**: Action execution (summarize, extract, generate)
- **Planned**: Workflow orchestration and proactive suggestions

### 4. 🚧 Smart Actions (Structure Ready)
- **Implemented**: Action type definitions and database models
- **Planned**: Document summarization
- **Planned**: Data extraction from documents
- **Planned**: Ticket generation and policy comparison
- **Planned**: Extensible custom action framework

### 5. ✅ User Management (Implemented)
- **Complete**: Role-based access control (Admin, User, Viewer)
- **Complete**: JWT authentication framework
- **Complete**: User entities and repository interfaces
- **Complete**: Session management structure

## 🔒 Security Features

- JWT-based authentication
- Role-based authorization
- Input validation and sanitization
- Rate limiting on API endpoints
- CORS configuration
- Security headers (XSS, CSRF protection)
- Secure file upload handling

## 📊 Performance Optimizations

- Database indexing for fast queries
- Vector similarity search optimization
- Redis caching for frequently accessed data
- Connection pooling
- Component memoization
- Code splitting and lazy loading

## 🚀 Next Steps & Development Roadmap

### Phase 1: Core AI Implementation (Priority: High)
1. **RAG Pipeline Implementation**
   - Document processing service with Apache Tika
   - Embedding generation using OpenAI API
   - Vector similarity search implementation
   - Document chunking and indexing

2. **Chat Service Implementation**
   - Chat controller and service layer
   - Message processing and storage
   - Integration with RAG pipeline
   - Response generation with citations

3. **Authentication & Security**
   - JWT token generation and validation
   - Spring Security configuration
   - User authentication endpoints
   - Role-based access control implementation

### Phase 2: Advanced Features (Priority: Medium)
4. **Real-time Communication**
   - WebSocket configuration for streaming
   - Real-time chat response streaming
   - Connection management and error handling

5. **Agentic Framework**
   - Agent orchestrator implementation
   - Multi-step reasoning engine
   - Action execution framework
   - Workflow management

6. **Smart Actions**
   - Document summarization service
   - Data extraction capabilities
   - Ticket generation integration
   - Policy comparison functionality

### Phase 3: UI/UX Enhancement (Priority: Medium)
7. **Frontend Implementation**
   - Chat interface components
   - Document upload interface
   - User dashboard completion
   - Real-time UI updates

8. **Advanced Features**
   - Query history and search
   - User preferences and settings
   - Advanced document management
   - Analytics and reporting

### Phase 4: Production Readiness (Priority: Low)
9. **Testing & Quality**
   - Unit test implementation
   - Integration test suite
   - End-to-end testing
   - Performance optimization

10. **Deployment & Monitoring**
    - Production configuration
    - Monitoring and logging
    - Backup and recovery
    - Security hardening

## 🧪 Testing

```bash
# Backend tests
cd backend
mvn test

# Frontend tests
cd frontend
npm test

# Integration tests
docker-compose -f docker-compose.test.yml up --abort-on-container-exit
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- OpenAI for providing the AI models
- Spring Boot team for the excellent framework
- React team for the amazing UI library
- PostgreSQL team for vector support
- All contributors and the open-source community

## 📞 Support

- 📧 Email: support@agenticrag.com
- 🐛 Issues: [GitHub Issues](https://github.com/your-repo/issues)
- 📖 Documentation: [Project Wiki](https://github.com/your-repo/wiki)

---

**Built with ❤️ for the enterprise knowledge management community**

