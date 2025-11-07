# DevCalc API

## Objetivo do Projeto
A DevCalc é uma API REST simples, escrita em Java com o framework Javalin, que disponibiliza operações matemáticas básicas. O objetivo principal deste projeto é servir como base para a implementação de um pipeline de Integração Contínua e Entrega Contínua (CI/CD) usando GitHub Actions e Docker.

## Ferramenta de Build
**Maven** (Apache Maven)

## Como Executar Localmente

**Pré-requisitos:**
* Java Development Kit (JDK) 17 ou superior
* Apache Maven

1.  **Build do Projeto:**
    ```bash
    mvn clean package
    ```
2.  **Execução:**
    O comando acima gera um arquivo JAR executável na pasta `target/`.
    ```bash
    java -jar target/devcalc-api-1.0-SNAPSHOT-jar-with-dependencies.jar
    ```
3.  A API estará disponível em `http://localhost:7000`.

## Endpoints Disponíveis
* `GET /add?a=10&b=5`
* `GET /subtract?a=10&b=5`
* `GET /multiply?a=10&b=5`
* `GET /divide?a=10&b=5`


## Imagens Docker e Docker Hub

As imagens da aplicação `devcalc-api` foram construídas e enviadas para o Docker Hub, comprovando a etapa de empacotamento do pipeline de CI/CD.

* **Usuário Docker Hub:** `nayand4`
* **Repositório:** `nayand4/devcalc-api`
* **Link Direto:** [Acessar Imagens no Docker Hub](https://hub.docker.com/r/nayand4/devcalc-api)
* **Tags Publicadas:** `1.0.0` (sem multistage) e `latest` (para deploy).

