# AI-Powered Knowledge Assistant - Architecture Overview

## System Architecture Diagram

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
    
    subgraph "External Services"
        OpenAI[OpenAI API]
        Tika[Apache Tika]
    end
    
    UI --> API
    Chat --> ChatService
    Upload --> DocService
    Dashboard --> API
    
    API --> Auth
    API --> DocService
    API --> ChatService
    API --> AgentService
    
    DocService --> Tika
    DocService --> Embedding
    DocService --> VectorDB
    
    ChatService --> RAG
    RAG --> VectorDB
    RAG --> LLM
    RAG --> Agent
    
    AgentService --> Agent
    Agent --> LLM
    Agent --> OpenAI
    
    Auth --> Postgres
    DocService --> FileStorage
    ChatService --> Postgres
```

## Data Flow Diagram

```mermaid
sequenceDiagram
    participant User
    participant Frontend
    participant Backend
    participant VectorDB
    participant LLM
    participant Agent
    
    User->>Frontend: Upload Document
    Frontend->>Backend: POST /api/documents
    Backend->>Backend: Parse Document
    Backend->>VectorDB: Store Embeddings
    Backend->>Frontend: Upload Success
    
    User->>Frontend: Ask Question
    Frontend->>Backend: POST /api/chat
    Backend->>VectorDB: Similarity Search
    VectorDB->>Backend: Relevant Chunks
    Backend->>LLM: Generate Response
    LLM->>Backend: Response
    Backend->>Agent: Process Actions
    Agent->>Backend: Action Results
    Backend->>Frontend: Stream Response
    Frontend->>User: Display Answer
```

## Component Architecture

```mermaid
graph LR
    subgraph "Frontend Components"
        App[App Component]
        Chat[Chat Component]
        Upload[Upload Component]
        History[History Component]
    end
    
    subgraph "Backend Services"
        Controller[Controller Layer]
        Service[Service Layer]
        Repository[Repository Layer]
        Entity[Entity Layer]
    end
    
    subgraph "AI Components"
        EmbeddingService[Embedding Service]
        RetrievalService[Retrieval Service]
        GenerationService[Generation Service]
        AgentOrchestrator[Agent Orchestrator]
    end
    
    App --> Chat
    App --> Upload
    App --> History
    
    Controller --> Service
    Service --> Repository
    Repository --> Entity
    
    Service --> EmbeddingService
    Service --> RetrievalService
    Service --> GenerationService
    Service --> AgentOrchestrator
```

## Database Schema

```mermaid
erDiagram
    USER {
        uuid id PK
        string username
        string email
        string password_hash
        string role
        timestamp created_at
        timestamp updated_at
    }
    
    DOCUMENT {
        uuid id PK
        string filename
        string content_type
        string file_path
        uuid user_id FK
        timestamp uploaded_at
        string status
    }
    
    DOCUMENT_CHUNK {
        uuid id PK
        uuid document_id FK
        string content
        vector embedding
        int chunk_index
        json metadata
    }
    
    CHAT_SESSION {
        uuid id PK
        uuid user_id FK
        string title
        timestamp created_at
        timestamp updated_at
    }
    
    CHAT_MESSAGE {
        uuid id PK
        uuid session_id FK
        string role
        string content
        json citations
        timestamp created_at
    }
    
    AGENT_ACTION {
        uuid id PK
        uuid message_id FK
        string action_type
        json parameters
        json result
        string status
        timestamp created_at
    }
    
    USER ||--o{ DOCUMENT : uploads
    DOCUMENT ||--o{ DOCUMENT_CHUNK : contains
    USER ||--o{ CHAT_SESSION : creates
    CHAT_SESSION ||--o{ CHAT_MESSAGE : contains
    CHAT_MESSAGE ||--o{ AGENT_ACTION : triggers
```

## Deployment Architecture

```mermaid
graph TB
    subgraph "Production Environment"
        LB[Load Balancer]
        
        subgraph "Application Tier"
            App1[App Instance 1]
            App2[App Instance 2]
            App3[App Instance 3]
        end
        
        subgraph "Database Tier"
            PostgresMaster[(PostgreSQL Master)]
            PostgresSlave[(PostgreSQL Slave)]
            Redis[(Redis Cache)]
        end
        
        subgraph "Storage Tier"
            S3[(Object Storage)]
            VectorDB[(Vector Database)]
        end
        
        subgraph "External Services"
            OpenAI[OpenAI API]
            Monitoring[Monitoring]
        end
    end
    
    LB --> App1
    LB --> App2
    LB --> App3
    
    App1 --> PostgresMaster
    App2 --> PostgresMaster
    App3 --> PostgresMaster
    
    PostgresMaster --> PostgresSlave
    
    App1 --> Redis
    App2 --> Redis
    App3 --> Redis
    
    App1 --> S3
    App2 --> S3
    App3 --> S3
    
    App1 --> VectorDB
    App2 --> VectorDB
    App3 --> VectorDB
    
    App1 --> OpenAI
    App2 --> OpenAI
    App3 --> OpenAI
    
    Monitoring --> App1
    Monitoring --> App2
    Monitoring --> App3
```
