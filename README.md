# CloudTok - Scalable Cloud-Native Video Sharing Application (COM769)

## Overview
A scalable, cloud-native video-sharing web application built with **Java 17 & Spring Boot 3**, designed for deployment on **Microsoft Azure** using free/student-tier cloud services.

## Architecture & Tech Stack
* **Compute:** Azure App Service (Linux Docker Container)
* **Backend Framework:** Spring Boot 3.2.5 (Web, Spring Cache, Actuator)
* **Frontend UI:** HTML5, Tailwind CSS, Vanilla JavaScript (`src/main/resources/static/index.html`)
* **Media Storage:** Azure Blob Storage (`azure-storage-blob` SDK)
* **Metadata Database:** Azure Cosmos DB for NoSQL (`spring-cloud-azure-starter-data-cosmos`)
* **CI/CD & Testing:** GitHub Actions, JUnit 5 + Spring MockMvc, GitHub Container Registry (`ghcr.io`)

## Project Structure
```text
tiktok-cloud-app/
├── .github/workflows/ci-cd.yml
├── src/main/java/com/ulster/tiktok/
│   ├── TiktokApplication.java
│   ├── controller/VideoController.java
│   ├── model/VideoMetadata.java
│   ├── repository/VideoRepository.java
│   └── service/
│       ├── BlobStorageService.java
│       └── VideoService.java
├── src/main/resources/
│   ├── application.properties
│   └── static/index.html
├── src/test/java/com/ulster/tiktok/VideoControllerTest.java
├── Dockerfile
└── pom.xml
```

## Azure Setup & Deployment
1. **Azure Storage Account:** Create a standard LRS storage account and copy the **Connection String**.
2. **Azure Cosmos DB:** Create an Azure Cosmos DB for NoSQL account (Free Tier), add database `TiktokDB` and container `videos` with partition key `/category`. Copy the **URI** and **Primary Key**.
3. **Azure App Service:** Create a Linux Web App configured for Docker Container (`ghcr.io/<your-github-username>/tiktok-cloud-app:latest`). Add the following environment variables under **Settings > Environment variables**:
   * `AZURE_STORAGE_CONNECTION_STRING`
   * `AZURE_COSMOS_ENDPOINT`
   * `AZURE_COSMOS_KEY`
4. **GitHub Secrets:** Download the App Service **Publish Profile** and add `AZURE_WEBAPP_NAME` and `AZURE_WEBAPP_PUBLISH_PROFILE` to your GitHub repository secrets.
5. **Deploy:** Push to `main` to automatically run `mvn test`, build the Docker image, and deploy to Azure.
