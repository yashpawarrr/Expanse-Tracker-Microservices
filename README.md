🚀 AI-Powered Expense Tracker (Microservices + Kubernetes)

An event-driven microservices system for managing users and analyzing expenses using AI.
Built with Spring Boot, Kafka, MySQL, LangChain, and deployed using Kubernetes.

🧠 High-Level Architecture
          ┌─────────────┐
          │ auth-service│
          └─────┬───────┘
                │ UserCreatedEvent
                ▼
             ┌───────┐
             │ Kafka │
             └───┬───┘
                 │
        ┌────────▼────────┐
        │ user-service    │
        └─────┬──────────┘
              │ ExpenseEvent
              ▼
     ┌──────────────────┐
     │ langchain-service│
     └──────────────────┘

Databases:
auth-service → auth-mysql  
user-service → user-mysql  

🏗️ Microservices
🔐 auth-service

Handles:

Signup / Login

JWT & Refresh Token

Stores auth data in MySQL

Produces Kafka event:

UserCreatedEvent

👤 user-service

Consumes:

UserCreatedEvent

Stores:

User profile data in MySQL

Produces:

ExpenseEvent when a new expense is created

🤖 langchain-service

Consumes:

ExpenseEvent

Uses:

LangChain + AI logic

Purpose:

Auto-categorize expenses

Detect patterns (salary, EMI, subscriptions)

⚙️ Tech Stack
Layer	Tech
Backend	Spring Boot
Messaging	Apache Kafka
Database	MySQL
AI	LangChain
Orchestration	Kubernetes
Scaling	HPA
Config	ConfigMaps & Secrets
🔄 Communication Pattern

✔ Service → DB (via Kubernetes Service DNS)
✔ Service → Service (via Kafka, NOT REST)
✔ No service accesses another service’s DB
✔ Event-driven architecture

Example:

auth-service → kafka → user-service
user-service → kafka → langchain-service

📦 Kubernetes Components

Deployments:

auth-service

user-service

langchain-service

kafka

zookeeper

auth-mysql

user-mysql

Services:

auth-service

user-service

kafka

auth-mysql

user-mysql

Storage:

PersistentVolume (PV)

PersistentVolumeClaim (PVC)

Scaling:

HPA for microservices

🗂️ Project Structure
k8s/
 ├── auth-service.yaml
 ├── user-service.yaml
 ├── langchain-service.yaml
 ├── k8s-Infra /


🔑 Environment Variables Example
SPRING_DATASOURCE_URL=jdbc:mysql://auth-mysql:3306/authservice
KAFKA_BOOTSTRAP_SERVERS=kafka:9092


Kubernetes DNS resolves:

auth-mysql → MySQL Pod
kafka → Kafka Broker

📈 Scalability

Stateless services → scale horizontally

Kafka buffers messages

HPA scales based on CPU usage

🧪 Future Improvements

Add API Gateway

Add Prometheus + Grafana

Add Redis cache

Add Schema Registry

Secure secrets using Vault

Observability (Tracing + Logs)
