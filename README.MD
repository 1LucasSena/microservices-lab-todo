<div align="center">

# 📝 To-Do List Microservices Lab

### Java Microservices | Spring Cloud | Distributed Systems

Ecossistema de microsserviços para gerenciamento de tarefas com notificações automáticas, focado em **comunicação síncrona** e **configuração centralizada**.

</div>

---

## 🏗️ Arquitetura do Sistema

O sistema é composto por **4 módulos principais**:

### **Service Main**
Responsável pela infraestrutura central da aplicação, reunindo:

- **Spring Cloud Config**
- **Service Discovery com Eureka**

É o núcleo do ecossistema. Sem ele, os demais serviços não conseguem obter configurações nem se registrar corretamente.

### **Service Tasks**
Serviço responsável pelo **CRUD de tarefas** e pela execução das regras de negócio relacionadas aos prazos.

Também conta com agendamento automático usando `@Scheduled` para verificação contínua de tarefas pendentes ou próximas do vencimento.

### **Service Notification**
Serviço encarregado de receber e processar alertas enviados pelos demais módulos.

A comunicação ocorre de forma síncrona por meio de **Feign Client**.

### **Config Server, GitHub**
Repositório remoto responsável por armazenar as propriedades externas dos microsserviços, permitindo centralização e flexibilidade na configuração do ambiente.

---

## 🚀 Como Rodar o Projeto

Para o sistema funcionar corretamente, os serviços devem ser iniciados na seguinte ordem:

### **1. Service Main, Porta 8888**
É o coração do sistema. Sem ele, os outros serviços não conseguem localizar as configurações nem se enxergar dentro do ecossistema.

### **2. Service Notification, Porta 8082**
Deve estar disponível para receber as chamadas realizadas via **Feign Client**.

### **3. Service Tasks, Porta 8081**
Responsável por processar as regras de negócio, persistir os dados e executar a lógica de verificação de prazos.

---

## 🛠️ Tecnologias Utilizadas

<div align="center">

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-Config%20%26%20Eureka-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![OpenFeign](https://img.shields.io/badge/OpenFeign-HTTP%20Client-blue?style=for-the-badge)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Persistence-success?style=for-the-badge)
![H2](https://img.shields.io/badge/H2-Database-003B57?style=for-the-badge)
![Lombok](https://img.shields.io/badge/Lombok-Productivity-red?style=for-the-badge)

</div>

---

## 💡 Objetivo do Laboratório

Este projeto foi estruturado com foco em prática e aprendizado de conceitos essenciais de arquitetura distribuída no ecossistema Java, incluindo:

- separação de responsabilidades entre serviços
- configuração centralizada
- descoberta de serviços
- comunicação entre microsserviços
- automação de rotinas com agendamento
- organização de aplicações escaláveis com Spring Cloud

---

## 📌 Fluxo Geral

O fluxo principal do sistema acontece da seguinte forma:

1. O **Service Tasks** gerencia o cadastro e atualização das tarefas
2. O agendamento interno verifica prazos automaticamente
3. Quando necessário, o serviço realiza chamadas síncronas para o **Service Notification**
4. As configurações dos serviços são carregadas pelo **Config Server**
5. O registro e descoberta entre serviços acontecem via **Eureka**

---

## 📚 Stack de estudo

Projeto ideal para prática dos seguintes tópicos:

- Microsserviços com Spring Boot
- Spring Cloud Config
- Eureka Server
- OpenFeign
- Agendamento com `@Scheduled`
- Persistência com Spring Data JPA
- Banco em memória com H2

---

## 👨‍💻 Autor

Desenvolvido por **Lucas Sena** 
