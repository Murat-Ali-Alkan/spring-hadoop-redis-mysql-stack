# Spring Boot–Based Employee Management System Integrating Hadoop HDFS, Redis, and Docker


This repository contains a containerized Employee Management System developed using **Spring Boot**, integrating **MySQL**, **Apache Hadoop HDFS**, and **Redis**.  
The project aims to demonstrate how classical enterprise backend architectures can be extended with distributed storage and in-memory caching technologies.

---

## Project Summary

- Employee metadata is stored in a relational database (MySQL)
- Employee profile images are stored in a distributed file system (HDFS)
- Redis is used as a caching layer for frequently accessed data
- The entire system is deployed using Docker and Docker Compose
- File access is handled via WebHDFS

---

## Project Overview

This project explores the integration of traditional relational data management systems with Big Data technologies within a modern Java-based backend application.

Employee-related information such as identifiers, names, and roles are persisted in a relational schema, while binary data (profile images) is stored separately in **Apache Hadoop HDFS**.  
This architectural separation reflects real-world enterprise systems where large binary objects are offloaded to distributed storage solutions for scalability and performance reasons.

---

## Technical Architecture

### Backend Framework
- Spring Boot 3.x  
- Java 17  

### Data and Storage
- MySQL 8.0 — relational storage for employee metadata  
- Apache Hadoop 3.2.1 (HDFS) — distributed storage for image files  
- Redis — in-memory cache for frequently accessed employee data  

### Infrastructure
- Docker and Docker Compose  
- WebHDFS for distributed file access  

---

## Key Features

- **Distributed File Management**  
  Employee profile images are physically stored on HDFS using a structured directory hierarchy.

- **Relational Metadata Management**  
  Employee attributes and corresponding HDFS file paths are persisted in MySQL.

- **Transactional Consistency**  
  Service-layer logic ensures consistency between database records and HDFS file operations.

- **Caching Layer**  
  Redis is used to reduce database load by caching frequently requested employee information.

- **Containerized Deployment**  
  All components, including Spring Boot, Hadoop NameNode/DataNode, MySQL, and Redis, are deployed using Docker Compose.

---

## Visual Documentation

### Employee Management Operations

<p align="center">
  <img src="screenshots/image-1.png" width="800" alt="Main Dashboard" />
  <br />
  <em>Main application dashboard.</em>
</p>

<p align="center">
  <img src="screenshots/image-2.png" width="400" alt="Add Employee" />
  <img src="screenshots/image-3.png" width="400" alt="Update Employee" />
  <br />
  <em>Creating and updating employee records.</em>
</p>

<p align="center">
  <img src="screenshots/image-5.png" width="400" alt="Delete Confirmation" />
  <img src="screenshots/image-6.png" width="400" alt="Operation Result" />
  <br />
  <em>Deletion workflow and operation feedback.</em>
</p>

<p align="center">
  <img src="screenshots/image-7.png" width="400" alt="Hadoop Overview" />
  <img src="screenshots/image-8.png" width="400" alt="DataNode Health" />
  <br />
  <em>Hadoop NameNode interface and DataNode health monitoring.</em>
</p>

### Infrastructure and Storage Monitoring

<p align="center">
  <img src="screenshots/image-9.png" width="800" alt="HDFS File System" />
  <br />
  <em>HDFS directory structure on a single-node Hadoop deployment.</em>
</p>

---

## Installation and Deployment

### Prerequisites
- Docker Desktop  
- Java Development Kit (JDK) 17 or higher  
- Git  

### Deployment Steps

Clone the repository:
```bash
git clone https://github.com/username/repository-name.git
cd repository-name

```
Start the entire stack:
```
docker-compose up -d --build
```

### Accessing the Application

After the containers are successfully started, the application can be accessed via:

- **Web Interface / REST API:**  
  http://localhost:8080

---

## HDFS Storage Structure

Employee profile images are stored in HDFS using the following directory hierarchy:

```text
/user/pc_unix/scott/images/
└── {employee_id}/
    └── profile-image.jpg
```



Images are retrieved through WebHDFS, enabling direct browser-to-DataNode communication.
This approach minimizes the load on the backend application server and improves overall system performance.


Academic Purpose

This project was developed for educational purposes to explore:

Practical usage of Big Data technologies

Distributed file storage integration

Container-based infrastructure design

Transactional consistency across heterogeneous systems

It aims to bridge the gap between classical enterprise Java applications and modern distributed architectures.

## License
This project is open-source and available under the [MIT License](LICENSE).