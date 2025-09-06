# Agentic RAG - Setup Guide

## Prerequisites

Before setting up the Agentic RAG application, ensure you have the following installed:

- **Docker** (version 20.10 or higher)
- **Docker Compose** (version 2.0 or higher)
- **Node.js** (version 18 or higher) - for local development
- **Java 17** - for local development
- **Maven** (version 3.8 or higher) - for local development
- **PostgreSQL** (version 14 or higher) - for local development

## Quick Start with Docker

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd AgenticRAG
   ```

2. **Set up environment variables**
   ```bash
   cp env.example .env
   # Edit .env file with your configuration
   ```

3. **Configure OpenAI API Key**
   ```bash
   # Edit .env file and add your OpenAI API key
   OPENAI_API_KEY=your-openai-api-key-here
   ```

4. **Start the application**
   ```bash
   docker-compose up -d
   ```

5. **Access the application**
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080/api
   - Database: localhost:5432

## Local Development Setup

### Backend Setup

1. **Navigate to backend directory**
   ```bash
   cd backend
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Set up database**
   ```bash
   # Start PostgreSQL with pgvector extension
   docker run --name postgres-pgvector -e POSTGRES_PASSWORD=password -e POSTGRES_DB=agentic_rag -p 5432:5432 -d pgvector/pgvector:pg16
   ```

4. **Run database migrations**
   ```bash
   mvn flyway:migrate
   ```

5. **Start the application**
   ```bash
   mvn spring-boot:run
   ```

### Frontend Setup

1. **Navigate to frontend directory**
   ```bash
   cd frontend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start development server**
   ```bash
   npm start
   ```

## Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `OPENAI_API_KEY` | OpenAI API key for AI functionality | Required |
| `JWT_SECRET` | Secret key for JWT token signing | `mySecretKey` |
| `DB_USERNAME` | Database username | `agentic_rag` |
| `DB_PASSWORD` | Database password | `password` |
| `SPRING_PROFILES_ACTIVE` | Spring profile | `dev` |

### Database Configuration

The application uses PostgreSQL with the pgvector extension for vector similarity search. The database schema is managed by Flyway migrations.

### OpenAI Configuration

You need an OpenAI API key to use the AI features. Get your API key from [OpenAI Platform](https://platform.openai.com/api-keys).

## Default Credentials

The application comes with a default admin user:

- **Username**: `admin`
- **Password**: `admin123`

**Important**: Change these credentials in production!

## API Documentation

Once the application is running, you can access the API documentation at:
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api/v3/api-docs

## Troubleshooting

### Common Issues

1. **Database Connection Issues**
   - Ensure PostgreSQL is running
   - Check database credentials in configuration
   - Verify pgvector extension is installed

2. **OpenAI API Issues**
   - Verify your API key is correct
   - Check your OpenAI account has sufficient credits
   - Ensure the API key has the required permissions

3. **Port Conflicts**
   - Change ports in docker-compose.yml if needed
   - Ensure no other services are using the same ports

4. **Memory Issues**
   - Increase Docker memory allocation
   - Check system resources

### Logs

View application logs:
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
docker-compose logs -f frontend
```

## Production Deployment

For production deployment:

1. **Use environment-specific configuration**
2. **Set up proper SSL certificates**
3. **Configure proper database credentials**
4. **Set up monitoring and logging**
5. **Use a reverse proxy (Nginx)**
6. **Enable security headers**
7. **Set up backup strategies**

## Support

For issues and questions:
1. Check the troubleshooting section
2. Review the logs
3. Create an issue in the repository
4. Contact the development team
