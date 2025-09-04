## Overview

A simple **Java 21 CRUD application** for managing products with **PostgreSQL**, following software engineering best practices. The project uses **Docker** for containerization and **Terraform** for infrastructure provisioning.

---

## Features

- CRUD products.
- Pagination support.
- Validation: stock > 0, price > 0.
- Dockerized for consistent environments.
- Terraform scripts for EC2, RDS, and security groups.


## Prerequisites

- Java 21
- Maven
- Docker
- Terraform
- AWS CLI configured

---

## Running Locally

```bash
./mvnw clean package
docker build -t java-crud-app .
docker run -p 8080:8080 java-crud-app
```

## Running Terraform

```bash
cd infra/terraform
terraform init
terraform apply
```