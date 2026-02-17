# Expanse-Tracker-Microservices
🚀 Expense Tracker – Microservices Architecture   Designed and developed a microservices-based system using Spring Boot, featuring secure JWT-based authentication with refresh tokens, event-driven communication via Kafka, and AI-powered expense insights using LangChain. Containerized services with Docker and deployed locally using Kubernetes.


Expense Tracker Microservices
Project Overview

Expense Tracker is a microservices-based application developed using Java and Spring Boot. It allows users to manage and analyze their expenses with secure authentication, real-time event-driven updates, and AI-powered insights.

Key features:

JWT-based authentication with refresh token rotation

Microservices architecture: Auth Service, User Service, Expense Service, AI Analytics Service

Event-driven communication via Apache Kafka

AI-powered expense insights using LangChain

Containerized with Docker and deployed locally with Kubernetes

Architecture
+----------------+         +----------------+        +-----------------+
|  Auth Service  | <-----> |  User Service  |        | Expense Service |
| JWT + Refresh  |         | CRUD Users     | <----> | CRUD Expenses   |
+----------------+         +----------------+        +-----------------+
        |                                              |
        v                                              v
+----------------+                             +----------------+
|   Kafka Topic  | -------------------------> | AI/Analytics   |
|  Expense Events|                             | Service        |
+----------------+                             | LangChain AI   |
                                               +----------------+


Auth Service: Handles registration, login, JWT issuance, and refresh token rotation

User Service: Manages user profiles and role-based access

Expense Service: CRUD operations for expenses, publishes events to Kafka

AI/Analytics Service: Consumes expense events, generates spending insights via LangChain

Tech Stack

Backend: Java, Spring Boot, Spring Security

Messaging/Event Streaming: Apache Kafka

AI/Analytics: LangChain for expense insights

Database: MySQL / PostgreSQL (configurable)

Containerization: Docker

Orchestration: Kubernetes (local Minikube / kind setup)

Testing: JUnit 5, Mockito

Features

Secure Authentication: JWT + refresh tokens

Event-driven updates: Real-time notifications and analytics via Kafka

AI-powered insights: Spending patterns, category trends, and recommendations

Microservices separation: Decoupled services for scalability and maintainability

Docker + Kubernetes: Easy local deployment and orchestration

Setup Instructions
Prerequisites

Java 17+

Docker & Docker Compose

Kubernetes (Minikube / kind)

Kafka

MySQL / PostgreSQL



Expense Service: CRUD operations, Kafka event publishing

AI/Analytics Service: Event consumption and LangChain analytics tests

Future Enhancements

Add frontend dashboard

Deploy on cloud (AWS / GCP / Azure)

Add rate limiting and API gateway

Support real-time notifications via WebSocket

Add refresh token revocation list

Key Learnings

Designing microservices architecture with secure authentication

Implementing JWT + refresh tokens

Using Kafka for event-driven communication

Integrating LangChain for AI-powered insights

Dockerizing services and deploying locally using Kubernetes
